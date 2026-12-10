package com.owner.tapee

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Rect
import android.graphics.SurfaceTexture
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraCaptureSession
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraDevice
import android.hardware.camera2.CameraManager
import android.hardware.camera2.CaptureRequest
import android.hardware.camera2.params.MeteringRectangle
import android.os.Handler
import android.os.HandlerThread
import android.util.Size
import android.view.Surface

class CameraController(context: Context, private val onError: (String) -> Unit) {
    private val manager = context.applicationContext.getSystemService(Context.CAMERA_SERVICE) as CameraManager
    private val thread = HandlerThread("OpenTape-Camera").apply { start() }
    private val handler = Handler(thread.looper)

    private var device: CameraDevice? = null
    private var session: CameraCaptureSession? = null
    private var surface: Surface? = null
    private var texture: SurfaceTexture? = null
    private var characteristics: CameraCharacteristics? = null
    private var requestBuilder: CaptureRequest.Builder? = null

    @Volatile private var front = false
    @Volatile private var flash = false
    @Volatile private var autofocus = true
    @Volatile private var zoom = 1f
    @Volatile private var released = false

    fun open(surfaceTexture: SurfaceTexture) {
        if (released) return
        texture = surfaceTexture
        handler.post { openInternal() }
    }

    fun toggleCamera() {
        front = !front
        handler.post { openInternal() }
    }

    fun setFlashEnabled(enabled: Boolean) {
        flash = enabled
        handler.post { updateRepeatingRequest() }
    }

    fun setAutoFocusEnabled(enabled: Boolean) {
        autofocus = enabled
        handler.post { updateRepeatingRequest() }
    }

    fun changeZoom(delta: Float) {
        zoom = (zoom + delta).coerceIn(1f, 8f)
        handler.post { updateRepeatingRequest() }
    }

    fun focusAt(x: Float, y: Float) {
        handler.post {
            val activeSession = session ?: return@post
            val builder = requestBuilder ?: return@post
            val bounds = characteristics?.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)
                ?: return@post
            val px = (x.coerceIn(0f, 1f) * bounds.width()).toInt()
            val py = (y.coerceIn(0f, 1f) * bounds.height()).toInt()
            val box = (bounds.width() * 0.08f).toInt().coerceAtLeast(40)
            val left = (px - box / 2).coerceIn(bounds.left, bounds.right - box)
            val top = (py - box / 2).coerceIn(bounds.top, bounds.bottom - box)
            val region = MeteringRectangle(
                Rect(left, top, left + box, top + box),
                MeteringRectangle.METERING_WEIGHT_MAX
            )
            try {
                builder.set(CaptureRequest.CONTROL_AF_REGIONS, arrayOf(region))
                builder.set(CaptureRequest.CONTROL_AF_TRIGGER, CaptureRequest.CONTROL_AF_TRIGGER_START)
                activeSession.capture(builder.build(), null, handler)
                builder.set(CaptureRequest.CONTROL_AF_TRIGGER, CaptureRequest.CONTROL_AF_TRIGGER_IDLE)
                activeSession.setRepeatingRequest(builder.build(), null, handler)
            } catch (error: CameraAccessException) {
                onError(error.localizedMessage ?: "Could not focus the camera")
            }
        }
    }

    fun close() {
        if (!released) handler.post { closeInternal() }
    }

    fun release() {
        if (released) return
        released = true
        handler.post {
            closeInternal()
            thread.quitSafely()
        }
    }

    @SuppressLint("MissingPermission")
    private fun openInternal() {
        closeInternal()
        val targetTexture = texture ?: return
        try {
            val cameraId = manager.cameraIdList.firstOrNull { id ->
                val facing = manager.getCameraCharacteristics(id).get(CameraCharacteristics.LENS_FACING)
                if (front) facing == CameraCharacteristics.LENS_FACING_FRONT
                else facing == CameraCharacteristics.LENS_FACING_BACK
            } ?: manager.cameraIdList.firstOrNull() ?: run {
                onError("No camera was found")
                return
            }

            val info = manager.getCameraCharacteristics(cameraId)
            characteristics = info
            val map = info.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)
            val sizes = map?.getOutputSizes(SurfaceTexture::class.java)?.toList().orEmpty()
            val chosen = sizes.filter { it.width <= 1920 && it.height <= 1080 }
                .maxByOrNull { it.width.toLong() * it.height }
                ?: sizes.maxByOrNull { it.width.toLong() * it.height }
                ?: Size(1280, 720)

            targetTexture.setDefaultBufferSize(chosen.width, chosen.height)
            surface = Surface(targetTexture)
            manager.openCamera(cameraId, object : CameraDevice.StateCallback() {
                override fun onOpened(camera: CameraDevice) {
                    device = camera
                    createPreviewSession()
                }
                override fun onDisconnected(camera: CameraDevice) {
                    camera.close()
                    device = null
                    onError("Camera disconnected")
                }
                override fun onError(camera: CameraDevice, error: Int) {
                    camera.close()
                    device = null
                    onError("Camera could not be opened (code $error)")
                }
            }, handler)
        } catch (_: SecurityException) {
            onError("Camera permission is required")
        } catch (error: CameraAccessException) {
            onError(error.localizedMessage ?: "Could not access the camera")
        } catch (error: IllegalArgumentException) {
            onError(error.localizedMessage ?: "Unsupported camera configuration")
        }
    }

    private fun createPreviewSession() {
        val camera = device ?: return
        val target = surface ?: return
        try {
            camera.createCaptureSession(listOf(target), object : CameraCaptureSession.StateCallback() {
                override fun onConfigured(configured: CameraCaptureSession) {
                    if (device !== camera) {
                        configured.close()
                        return
                    }
                    session = configured
                    updateRepeatingRequest()
                }
                override fun onConfigureFailed(failed: CameraCaptureSession) {
                    failed.close()
                    onError("Camera preview could not be configured")
                }
            }, handler)
        } catch (error: CameraAccessException) {
            onError(error.localizedMessage ?: "Could not start the camera preview")
        }
    }

    private fun updateRepeatingRequest() {
        val camera = device ?: return
        val activeSession = session ?: return
        val target = surface ?: return
        try {
            val builder = camera.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW)
            builder.addTarget(target)
            builder.set(
                CaptureRequest.CONTROL_AF_MODE,
                if (autofocus) CaptureRequest.CONTROL_AF_MODE_CONTINUOUS_VIDEO
                else CaptureRequest.CONTROL_AF_MODE_OFF
            )
            builder.set(CaptureRequest.CONTROL_AE_MODE, CaptureRequest.CONTROL_AE_MODE_ON)
            val hasFlash = characteristics?.get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
            builder.set(
                CaptureRequest.FLASH_MODE,
                if (flash && hasFlash) CaptureRequest.FLASH_MODE_TORCH
                else CaptureRequest.FLASH_MODE_OFF
            )

            val bounds = characteristics?.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)
            val maxZoom = characteristics?.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM) ?: 1f
            if (bounds != null && maxZoom > 1f) {
                val factor = zoom.coerceIn(1f, maxZoom)
                val width = (bounds.width() / factor).toInt()
                val height = (bounds.height() / factor).toInt()
                val left = bounds.centerX() - width / 2
                val top = bounds.centerY() - height / 2
                builder.set(CaptureRequest.SCALER_CROP_REGION, Rect(left, top, left + width, top + height))
            }
            requestBuilder = builder
            activeSession.setRepeatingRequest(builder.build(), null, handler)
        } catch (error: CameraAccessException) {
            onError(error.localizedMessage ?: "Could not update camera preview")
        } catch (_: IllegalStateException) {
            onError("Camera preview is no longer active")
        }
    }

    private fun closeInternal() {
        try { session?.stopRepeating() } catch (_: Exception) {}
        try { session?.close() } catch (_: Exception) {}
        session = null
        requestBuilder = null
        try { device?.close() } catch (_: Exception) {}
        device = null
        try { surface?.release() } catch (_: Exception) {}
        surface = null
    }
}
