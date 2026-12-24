package com.example.animationrenderer.effects

import android.content.Context
import android.opengl.GLES20
import androidx.media3.common.VideoFrameProcessingException
import androidx.media3.common.util.GlProgram
import androidx.media3.common.util.Size
import androidx.media3.common.util.UnstableApi
import androidx.media3.effect.BaseGlShaderProgram
import androidx.media3.effect.GlEffect

/** GPU-only cartoon/cel-shading effect. All processing happens in an OpenGL ES fragment shader. */
@UnstableApi
class CartoonEffect(
    private val strength: Float = 0.82f,
    private val colourLevels: Float = 5f,
    private val edgeStrength: Float = 1.35f,
    private val preset: Preset = Preset.CARTOON
) : GlEffect {

    enum class Preset { CARTOON, COMIC, CEL_SHADE, NEON }

    override fun toGlShaderProgram(context: Context, useHdr: Boolean): BaseGlShaderProgram {
        return CartoonShaderProgram(strength.coerceIn(0f, 1f), colourLevels.coerceIn(2f, 12f), edgeStrength.coerceIn(0f, 3f), preset)
    }

    @UnstableApi
    private class CartoonShaderProgram(
        private val strength: Float,
        private val levels: Float,
        private val edgeStrength: Float,
        private val preset: Preset
    ) : BaseGlShaderProgram(false, 3) {
        private var program: GlProgram? = null
        private var width = 1
        private var height = 1

        override fun configure(inputWidth: Int, inputHeight: Int): Size {
            width = inputWidth
            height = inputHeight
            if (program == null) program = GlProgram(VERTEX_SHADER, FRAGMENT_SHADER)
            return Size(inputWidth, inputHeight)
        }

        override fun drawFrame(inputTexId: Int, presentationTimeUs: Long) {
            val gl = requireNotNull(program) { "Shader was not initialized" }
            gl.use()
            gl.setSamplerTexIdUniform("uTexture", inputTexId, 0)
            gl.setFloatUniform("uTexelX", 1f / width.toFloat())
            gl.setFloatUniform("uTexelY", 1f / height.toFloat())
            gl.setFloatUniform("uStrength", strength)
            gl.setFloatUniform("uLevels", levels)
            gl.setFloatUniform("uEdge", edgeStrength)
            gl.setFloatUniform("uPreset", preset.ordinal.toFloat())
            gl.setBufferAttribute("aPosition", POSITIONS, 2)
            gl.setBufferAttribute("aTexCoord", TEX_COORDS, 2)
            gl.bindAttributesAndUniforms()
            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)
        }

        override fun release() {
            program?.delete()
            program = null
            super.release()
        }

        companion object {
            private val POSITIONS = floatArrayOf(-1f, -1f, 1f, -1f, -1f, 1f, 1f, 1f)
            private val TEX_COORDS = floatArrayOf(0f, 0f, 1f, 0f, 0f, 1f, 1f, 1f)
            private const val VERTEX_SHADER = """
                attribute vec4 aPosition;
                attribute vec2 aTexCoord;
                varying vec2 vTexCoord;
                void main() {
                    gl_Position = aPosition;
                    vTexCoord = aTexCoord;
                }
            """
            private const val FRAGMENT_SHADER = """
                precision mediump float;
                varying vec2 vTexCoord;
                uniform sampler2D uTexture;
                uniform float uTexelX;
                uniform float uTexelY;
                uniform float uStrength;
                uniform float uLevels;
                uniform float uEdge;
                uniform float uPreset;

                float luminance(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }
                void main() {
                    vec2 uv = vTexCoord;
                    vec3 c = texture2D(uTexture, uv).rgb;
                    vec3 n = texture2D(uTexture, uv + vec2(0.0, uTexelY)).rgb;
                    vec3 s = texture2D(uTexture, uv - vec2(0.0, uTexelY)).rgb;
                    vec3 e = texture2D(uTexture, uv + vec2(uTexelX, 0.0)).rgb;
                    vec3 w = texture2D(uTexture, uv - vec2(uTexelX, 0.0)).rgb;
                    float edge = abs(luminance(n)-luminance(s)) + abs(luminance(e)-luminance(w));
                    float ink = smoothstep(0.10, 0.42, edge * (1.0 + uEdge * 2.0));
                    vec3 poster = floor(c * uLevels + 0.5) / uLevels;
                    vec3 result = mix(c, poster, uStrength);
                    if (uPreset > 0.5 && uPreset < 1.5) {
                        result *= (1.0 - ink * 0.88);
                        result = mix(result, vec3(0.035,0.025,0.055), ink * 0.35);
                    } else if (uPreset > 1.5 && uPreset < 2.5) {
                        result *= (1.0 - ink * 0.96);
                    } else if (uPreset > 2.5) {
                        vec3 neon = vec3(result.r * 1.25, result.g * 0.78, min(1.0, result.b * 1.35 + 0.08));
                        result = mix(neon, vec3(0.02,0.01,0.06), ink * 0.78);
                    } else {
                        result = mix(result, vec3(0.025,0.025,0.03), ink * 0.82);
                    }
                    gl_FragColor = vec4(clamp(result, 0.0, 1.0), 1.0);
                }
            """
        }
    }
}
