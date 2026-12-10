package com.owner.tapee

import android.Manifest
import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.view.Gravity
import android.view.PixelCopy
import android.view.SurfaceView
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import android.opengl.GLSurfaceView
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var preview: GLSurfaceView
    private lateinit var renderer: GlPreviewRenderer
    private lateinit var camera: CameraController
    private lateinit var filterTitle: TextView
    private lateinit var dateStamp: TextView
    private lateinit var filterButtons: List<TextView>

    private var selectedFilter = 0
    private var flashEnabled = false
    private var cameraStarted = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK

        camera = CameraController(this) { message ->
            runOnUiThread { Toast.makeText(this, message, Toast.LENGTH_SHORT).show() }
        }

        val root = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        renderer = GlPreviewRenderer()
        preview = GLSurfaceView(this).apply {
            setEGLContextClientVersion(2)
            setEGLConfigChooser(8, 8, 8, 8, 16, 0)
            holder.setFormat(PixelFormat.OPAQUE)
            preserveEGLContextOnPause = true
            setRenderer(renderer)
            renderMode = GLSurfaceView.RENDERMODE_WHEN_DIRTY
        }
        renderer.onFrameAvailable = { preview.requestRender() }
        renderer.onSurfaceReady = { texture ->
            runOnUiThread {
                if (hasCameraPermission()) {
                    camera.open(texture)
                    cameraStarted = true
                }
            }
        }
        root.addView(preview, FrameLayout.LayoutParams(-1, -1))

        dateStamp = TextView(this).apply {
            textSize = 12f
            setTextColor(Color.WHITE)
            typeface = android.graphics.Typeface.MONOSPACE
            setShadowLayer(dp(3).toFloat(), 0f, dp(1).toFloat(), Color.BLACK)
            text = SimpleDateFormat("yyyy.MM.dd", Locale.US).format(Date())
            visibility = View.GONE
        }
        root.addView(dateStamp, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.END).apply {
            topMargin = dp(18)
            marginEnd = dp(100)
        })

        filterTitle = TextView(this).apply {
            text = FilterCatalog.presets.first().title.uppercase(Locale.US)
            textSize = 13f
            setTextColor(Color.WHITE)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(dp(14), dp(8), dp(14), dp(8))
            background = roundedBackground(0x99000000.toInt(), 12)
        }
        root.addView(filterTitle, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.CENTER_HORIZONTAL).apply {
            topMargin = dp(16)
        })

        root.addView(buildLeftRail())
        root.addView(buildRightRail())
        root.addView(buildFilterPanel())
        setContentView(root)

        refreshSettings()
        updateFilterSelection()
        if (!hasCameraPermission()) requestPermissions(arrayOf(Manifest.permission.CAMERA), REQUEST_CAMERA)
    }

    override fun onResume() {
        super.onResume()
        if (::preview.isInitialized) {
            preview.onResume()
            refreshSettings()
            if (hasCameraPermission() && !cameraStarted) {
                renderer.surfaceTexture?.let {
                    camera.open(it)
                    cameraStarted = true
                }
            }
        }
    }

    override fun onPause() {
        if (::camera.isInitialized) {
            camera.close()
            cameraStarted = false
        }
        if (::preview.isInitialized) preview.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        if (::camera.isInitialized) camera.release()
        if (::renderer.isInitialized) renderer.release()
        super.onDestroy()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_CAMERA) {
            if (grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
                renderer.surfaceTexture?.let {
                    camera.open(it)
                    cameraStarted = true
                }
            } else {
                Toast.makeText(this, "Camera permission is needed for the live preview.", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun buildLeftRail(): View {
        val rail = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(7), dp(12), dp(7), dp(12))
            background = roundedBackground(0xB8000000.toInt(), 16)
        }
        rail.addView(control("SETTINGS") {
            startActivity(Intent(this, SettingsActivity::class.java))
        }, railParams())
        rail.addView(spacer(10))
        rail.addView(control("IMPORT") { openImportPicker() }, railParams())
        return FrameLayout(this).apply {
            addView(rail, FrameLayout.LayoutParams(dp(82), -2, Gravity.CENTER_VERTICAL or Gravity.START).apply {
                marginStart = dp(10)
            })
        }
    }

    private fun buildRightRail(): View {
        val rail = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(7), dp(12), dp(7), dp(12))
            background = roundedBackground(0xB8000000.toInt(), 16)
        }
        rail.addView(control("SWITCH") { camera.toggleCamera() }, railParams())
        rail.addView(spacer(8))
        rail.addView(control("FLASH") {
            flashEnabled = !flashEnabled
            camera.setFlashEnabled(flashEnabled)
            Toast.makeText(this, if (flashEnabled) "Flash on" else "Flash off", Toast.LENGTH_SHORT).show()
        }, railParams())
        rail.addView(spacer(8))
        rail.addView(control("ZOOM +") { camera.changeZoom(0.25f) }, railParams())
        rail.addView(spacer(8))
        rail.addView(control("ZOOM −") { camera.changeZoom(-0.25f) }, railParams())
        rail.addView(spacer(8))
        rail.addView(control("CAPTURE", accent = true) { capturePreview() }, railParams())
        return FrameLayout(this).apply {
            addView(rail, FrameLayout.LayoutParams(dp(88), -2, Gravity.CENTER_VERTICAL or Gravity.END).apply {
                marginEnd = dp(10)
            })
        }
    }

    private fun buildFilterPanel(): View {
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(10), dp(6), dp(10), dp(8))
            background = roundedBackground(0xB8000000.toInt(), 16)
        }
        val intensity = SeekBar(this).apply {
            max = 100
            progress = 100
            progressTintList = android.content.res.ColorStateList.valueOf(0xFFE8D8B5.toInt())
            thumbTintList = android.content.res.ColorStateList.valueOf(Color.WHITE)
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, value: Int, fromUser: Boolean) {
                    renderer.intensity = value / 100f
                    preview.requestRender()
                }
                override fun onStartTrackingTouch(seekBar: SeekBar?) = Unit
                override fun onStopTrackingTouch(seekBar: SeekBar?) = Unit
            })
        }
        panel.addView(intensity, LinearLayout.LayoutParams(dp(260), dp(28)))

        val scroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
            overScrollMode = View.OVER_SCROLL_NEVER
        }
        val strip = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        filterButtons = FilterCatalog.presets.mapIndexed { index, preset ->
            val item = TextView(this).apply {
                text = preset.title.uppercase(Locale.US)
                textSize = 10f
                gravity = Gravity.CENTER
                setTextColor(Color.LTGRAY)
                setPadding(dp(11), dp(11), dp(11), dp(11))
                background = roundedBackground(0x66222222, 10)
                setOnClickListener { selectFilter(index) }
            }
            strip.addView(item, LinearLayout.LayoutParams(dp(94), dp(42)).apply {
                marginStart = dp(3)
                marginEnd = dp(3)
            })
            item
        }
        scroll.addView(strip)
        panel.addView(scroll, LinearLayout.LayoutParams(-1, dp(48)))

        return FrameLayout(this).apply {
            addView(panel, FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL).apply {
                marginStart = dp(110)
                marginEnd = dp(110)
                bottomMargin = dp(10)
            })
        }
    }

    private fun selectFilter(index: Int) {
        selectedFilter = index.coerceIn(FilterCatalog.presets.indices)
        renderer.selectedFilterIndex = selectedFilter
        filterTitle.text = FilterCatalog.presets[selectedFilter].title.uppercase(Locale.US)
        preview.requestRender()
        updateFilterSelection()
    }

    private fun updateFilterSelection() {
        if (!::filterButtons.isInitialized) return
        filterButtons.forEachIndexed { index, button ->
            button.setTextColor(if (index == selectedFilter) Color.BLACK else Color.LTGRAY)
            button.background = roundedBackground(
                if (index == selectedFilter) 0xFFE8D8B5.toInt() else 0x66222222,
                10
            )
        }
    }

    private fun capturePreview() {
        if (preview.width <= 0 || preview.height <= 0) return
        val bitmap = Bitmap.createBitmap(preview.width, preview.height, Bitmap.Config.ARGB_8888)
        PixelCopy.request(preview as SurfaceView, bitmap, { result ->
            if (result == PixelCopy.SUCCESS) saveBitmap(bitmap)
            else {
                bitmap.recycle()
                Toast.makeText(this, "Could not capture the preview.", Toast.LENGTH_SHORT).show()
            }
        }, Handler(Looper.getMainLooper()))
    }

    private fun saveBitmap(bitmap: Bitmap) {
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "Tapee_\${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            if (Build.VERSION.SDK_INT >= 29) {
                put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Tapee")
            }
        }
        try {
            val uri: Uri? = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            if (uri == null) throw IllegalStateException("Could not create the photo file")
            contentResolver.openOutputStream(uri)?.use { output ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 94, output)
            } ?: throw IllegalStateException("Could not open the photo output stream")
            bitmap.recycle()
            Toast.makeText(this, "Saved to Pictures/Tapee", Toast.LENGTH_SHORT).show()
        } catch (error: Exception) {
            bitmap.recycle()
            Toast.makeText(this, error.localizedMessage ?: "Could not save photo", Toast.LENGTH_LONG).show()
        }
    }

    private fun openImportPicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "video/*"))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivityForResult(intent, REQUEST_IMPORT)
    }

    @Deprecated("Legacy result API keeps this first rewrite dependency-free.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_IMPORT && resultCode == Activity.RESULT_OK && data?.data != null) {
            Toast.makeText(this, "Media selected. The import editor is planned for the next stage.", Toast.LENGTH_LONG).show()
        }
    }

    private fun refreshSettings() {
        val preferences = getSharedPreferences("tapee_settings", MODE_PRIVATE)
        if (::camera.isInitialized) camera.setAutoFocusEnabled(preferences.getBoolean("auto_focus", true))
        if (::dateStamp.isInitialized) {
            dateStamp.visibility = if (preferences.getBoolean("show_date_stamp", false)) View.VISIBLE else View.GONE
        }
    }

    private fun hasCameraPermission(): Boolean =
        checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED

    private fun control(label: String, accent: Boolean = false, action: () -> Unit): TextView =
        TextView(this).apply {
            text = label
            textSize = 10f
            gravity = Gravity.CENTER
            setTextColor(if (accent) Color.BLACK else Color.WHITE)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setPadding(dp(5), dp(12), dp(5), dp(12))
            background = roundedBackground(if (accent) 0xFFE8D8B5.toInt() else 0xFF242424.toInt(), 10)
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }

    private fun roundedBackground(color: Int, radiusDp: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radiusDp).toFloat()
        }

    private fun railParams() = LinearLayout.LayoutParams(-1, dp(42))
    private fun spacer(heightDp: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(heightDp))
    }
    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    companion object {
        private const val REQUEST_CAMERA = 10
        private const val REQUEST_IMPORT = 11
    }
}
