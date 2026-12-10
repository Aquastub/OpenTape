package com.owner.tapee

import android.graphics.SurfaceTexture
import android.opengl.GLES11Ext
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.os.Handler
import android.os.Looper
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import java.util.concurrent.atomic.AtomicBoolean
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class GlPreviewRenderer : GLSurfaceView.Renderer {
    @Volatile var surfaceTexture: SurfaceTexture? = null
        private set
    @Volatile var onSurfaceReady: ((SurfaceTexture) -> Unit)? = null
    @Volatile var onFrameAvailable: (() -> Unit)? = null
    @Volatile var selectedFilterIndex: Int = 0
    @Volatile var intensity: Float = 1f

    private val frameAvailable = AtomicBoolean(false)
    private val transform = FloatArray(16)
    private val vertices = floatBuffer(floatArrayOf(-1f, -1f, 1f, -1f, -1f, 1f, 1f, 1f))
    private val textureCoordinates = floatBuffer(floatArrayOf(0f, 1f, 1f, 1f, 0f, 0f, 1f, 0f))
    private var textureId = 0
    private var program = 0
    private var positionHandle = 0
    private var textureCoordinateHandle = 0
    private var textureMatrixHandle = 0
    private var samplerHandle = 0
    private var filterHandle = 0
    private var intensityHandle = 0
    private var timeHandle = 0
    private var startTimeNanos = 0L

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glClearColor(0f, 0f, 0f, 1f)
        textureId = createExternalTexture()
        program = createProgram(VERTEX_SHADER, FRAGMENT_SHADER)
        positionHandle = GLES20.glGetAttribLocation(program, "aPosition")
        textureCoordinateHandle = GLES20.glGetAttribLocation(program, "aTexCoord")
        textureMatrixHandle = GLES20.glGetUniformLocation(program, "uTextureMatrix")
        samplerHandle = GLES20.glGetUniformLocation(program, "uTexture")
        filterHandle = GLES20.glGetUniformLocation(program, "uFilter")
        intensityHandle = GLES20.glGetUniformLocation(program, "uIntensity")
        timeHandle = GLES20.glGetUniformLocation(program, "uTime")
        startTimeNanos = System.nanoTime()

        val texture = SurfaceTexture(textureId)
        texture.setOnFrameAvailableListener({
            frameAvailable.set(true)
            onFrameAvailable?.invoke()
        }, Handler(Looper.getMainLooper()))
        surfaceTexture = texture
        onSurfaceReady?.invoke(texture)
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES20.glViewport(0, 0, width, height)
    }

    override fun onDrawFrame(gl: GL10?) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT)
        val texture = surfaceTexture ?: return
        if (frameAvailable.compareAndSet(true, false)) {
            try {
                texture.updateTexImage()
                texture.getTransformMatrix(transform)
            } catch (_: RuntimeException) {
                return
            }
        }

        GLES20.glUseProgram(program)
        vertices.position(0)
        GLES20.glEnableVertexAttribArray(positionHandle)
        GLES20.glVertexAttribPointer(positionHandle, 2, GLES20.GL_FLOAT, false, 0, vertices)
        textureCoordinates.position(0)
        GLES20.glEnableVertexAttribArray(textureCoordinateHandle)
        GLES20.glVertexAttribPointer(textureCoordinateHandle, 2, GLES20.GL_FLOAT, false, 0, textureCoordinates)

        GLES20.glActiveTexture(GLES20.GL_TEXTURE0)
        GLES20.glBindTexture(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, textureId)
        GLES20.glUniform1i(samplerHandle, 0)
        GLES20.glUniformMatrix4fv(textureMatrixHandle, 1, false, transform, 0)
        GLES20.glUniform1i(filterHandle, selectedFilterIndex)
        GLES20.glUniform1f(intensityHandle, intensity.coerceIn(0f, 1f))
        GLES20.glUniform1f(timeHandle, (System.nanoTime() - startTimeNanos) / 1_000_000_000f)
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)

        GLES20.glDisableVertexAttribArray(positionHandle)
        GLES20.glDisableVertexAttribArray(textureCoordinateHandle)
        GLES20.glBindTexture(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, 0)
    }

    fun release() {
        surfaceTexture?.setOnFrameAvailableListener(null)
        surfaceTexture?.release()
        surfaceTexture = null
    }

    private fun createExternalTexture(): Int {
        val ids = IntArray(1)
        GLES20.glGenTextures(1, ids, 0)
        GLES20.glBindTexture(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, ids[0])
        GLES20.glTexParameteri(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR)
        GLES20.glTexParameteri(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR)
        GLES20.glTexParameteri(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE)
        GLES20.glTexParameteri(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE)
        return ids[0]
    }

    private fun createProgram(vertexSource: String, fragmentSource: String): Int {
        val vertex = compileShader(GLES20.GL_VERTEX_SHADER, vertexSource)
        val fragment = compileShader(GLES20.GL_FRAGMENT_SHADER, fragmentSource)
        val linkedProgram = GLES20.glCreateProgram()
        GLES20.glAttachShader(linkedProgram, vertex)
        GLES20.glAttachShader(linkedProgram, fragment)
        GLES20.glLinkProgram(linkedProgram)
        val status = IntArray(1)
        GLES20.glGetProgramiv(linkedProgram, GLES20.GL_LINK_STATUS, status, 0)
        if (status[0] == 0) {
            val log = GLES20.glGetProgramInfoLog(linkedProgram)
            GLES20.glDeleteProgram(linkedProgram)
            throw IllegalStateException("Could not link preview shader: $log")
        }
        GLES20.glDeleteShader(vertex)
        GLES20.glDeleteShader(fragment)
        return linkedProgram
    }

    private fun compileShader(type: Int, source: String): Int {
        val shader = GLES20.glCreateShader(type)
        GLES20.glShaderSource(shader, source)
        GLES20.glCompileShader(shader)
        val status = IntArray(1)
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, status, 0)
        if (status[0] == 0) {
            val log = GLES20.glGetShaderInfoLog(shader)
            GLES20.glDeleteShader(shader)
            throw IllegalStateException("Could not compile preview shader: $log")
        }
        return shader
    }

    private fun floatBuffer(values: FloatArray): FloatBuffer =
        ByteBuffer.allocateDirect(values.size * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().apply {
            put(values)
            position(0)
        }

    companion object {
        private const val VERTEX_SHADER = """
            attribute vec4 aPosition;
            attribute vec4 aTexCoord;
            uniform mat4 uTextureMatrix;
            varying vec2 vTexCoord;
            void main() {
                gl_Position = aPosition;
                vTexCoord = (uTextureMatrix * aTexCoord).xy;
            }
        """

        private const val FRAGMENT_SHADER = """
            #extension GL_OES_EGL_image_external : require
            precision highp float;
            uniform samplerExternalOES uTexture;
            uniform int uFilter;
            uniform float uIntensity;
            uniform float uTime;
            varying vec2 vTexCoord;

            float hash(vec2 p) {
                return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453123);
            }
            vec3 saturateColor(vec3 color, float amount) {
                float luma = dot(color, vec3(0.299, 0.587, 0.114));
                return mix(vec3(luma), color, amount);
            }
            void main() {
                vec2 uv = vTexCoord;
                vec2 centered = uv - 0.5;
                if (uFilter == 9 || uFilter == 10 || uFilter == 11) {
                    float radius = dot(centered, centered);
                    uv = 0.5 + centered * (1.0 + radius * 0.34);
                }
                if (uFilter == 19 || uFilter == 20 || uFilter == 27) {
                    float band = floor(uv.y * 26.0);
                    float shift = (hash(vec2(band, floor(uTime * 7.0))) - 0.5) * 0.018;
                    uv.x += shift * uIntensity;
                }
                vec3 original = texture2D(uTexture, uv).rgb;
                vec3 color = original;
                float luma = dot(color, vec3(0.299, 0.587, 0.114));
                float grain = (hash(gl_FragCoord.xy + floor(uTime * 24.0)) - 0.5) * 0.10;

                if (uFilter == 0) {
                    color = saturateColor(vec3(color.r * 1.10, color.g * 1.02, color.b * 0.88), 1.16);
                } else if (uFilter == 1) {
                    color = vec3(color.r * 0.88, color.g * 1.12, color.b * 0.88);
                } else if (uFilter == 2) {
                    color = vec3(color.r * 0.88, color.g * 0.98, color.b * 1.15);
                } else if (uFilter == 3 || uFilter == 4 || uFilter == 5 ||
                           uFilter == 12 || uFilter == 13 || uFilter == 20 || uFilter == 25) {
                    float scan = sin(gl_FragCoord.y * 3.14159) * 0.035;
                    float noise = grain * (uFilter == 5 ? 1.8 : 1.0);
                    color = saturateColor(color, 0.82) + vec3(noise + scan);
                    color.r += 0.025;
                    color.b -= 0.018;
                } else if (uFilter == 6) {
                    color = saturateColor(color, 0.76);
                } else if (uFilter == 7) {
                    color = (saturateColor(color, 1.28) - 0.5) * 1.10 + 0.5;
                } else if (uFilter == 8 || uFilter == 10) {
                    color = vec3(luma * 0.35, luma * 1.18, luma * 0.42) + vec3(grain * 0.18);
                } else if (uFilter == 14 || uFilter == 17) {
                    color = saturateColor(vec3(color.r * 0.78, color.g * 0.88, color.b * 1.16), 0.88);
                } else if (uFilter == 15) {
                    color = mix(saturateColor(color, 0.92), vec3(1.0, 0.93, 0.82), 0.06);
                } else if (uFilter == 16) {
                    color = saturateColor(color, 0.30) * (0.76 + grain * 0.35);
                } else if (uFilter == 18 || uFilter == 24) {
                    float field = mod(floor(gl_FragCoord.y), 2.0);
                    color *= field < 1.0 ? 0.96 : 1.0;
                } else if (uFilter == 21 || uFilter == 22) {
                    color = vec3(color.r * 1.12, color.g * 1.02, color.b * 0.82);
                    color += vec3(grain * (uFilter == 22 ? 0.20 : 0.12));
                    float vignette = 1.0 - smoothstep(0.18, 0.78, length(centered));
                    color *= mix(0.72, 1.0, vignette);
                } else if (uFilter == 23) {
                    color = pow(max(saturateColor(color, 1.10), 0.0), vec3(0.94));
                } else if (uFilter == 26 || uFilter == 27) {
                    vec3 redSample = texture2D(uTexture, uv + vec2(0.005, 0.0)).rgb;
                    vec3 blueSample = texture2D(uTexture, uv - vec2(0.005, 0.0)).rgb;
                    color = vec3(redSample.r, color.g, blueSample.b);
                }

                float edgeNoise = step(0.992, hash(vec2(floor(gl_FragCoord.y), floor(uTime * 10.0))));
                if (uFilter == 4 || uFilter == 5 || uFilter == 13 || uFilter == 16 || uFilter == 20) {
                    color += vec3(edgeNoise * 0.12);
                }
                gl_FragColor = vec4(clamp(mix(original, color, uIntensity), 0.0, 1.0), 1.0);
            }
        """
    }
}
