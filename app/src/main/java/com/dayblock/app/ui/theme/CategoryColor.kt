package com.dayblock.app.ui.theme

import androidx.compose.ui.graphics.Color
import kotlin.math.cos
import kotlin.math.pow

data class BlockColors(
    val bg: Color,
    val fg: Color,
    val dot: Color,
)

object CategoryColorUtil {

    fun blockColors(hue: Int, isDark: Boolean, shadeIdx: Int = 1): BlockColors {
        val lightSet = listOf(
            Pair(0.94f, 0.04f),
            Pair(0.91f, 0.05f),
            Pair(0.86f, 0.07f),
        )
        val darkSet = listOf(
            Pair(0.76f, 0.09f),
            Pair(0.70f, 0.11f),
            Pair(0.63f, 0.12f),
        )
        val set = if (isDark) darkSet[shadeIdx] else lightSet[shadeIdx]
        val fgL = if (isDark) 0.20f else 0.32f

        return BlockColors(
            bg = oklchToColor(set.first, set.second, hue.toFloat()),
            fg = oklchToColor(fgL, 0.07f, hue.toFloat()),
            dot = if (isDark) oklchToColor(0.76f, 0.10f, hue.toFloat())
                  else oklchToColor(0.82f, 0.07f, hue.toFloat()),
        )
    }

    fun shadeForId(idOrText: String?): Int {
        if (idOrText == null) return 1
        var h = 0
        for (ch in idOrText) {
            h = (h * 31 + ch.code) and 0x7FFFFFFF
        }
        return h % 3
    }

    fun eventBlockColors(hue: Int, isDark: Boolean, eventId: String? = null): BlockColors {
        val idx = if (eventId != null) shadeForId(eventId) else 1
        return blockColors(hue, isDark, idx)
    }

    private fun oklchToColor(l: Float, c: Float, h: Float): Color {
        val hRad = Math.toRadians(h.toDouble())
        val a = (c * cos(hRad)).toFloat()
        val b = (c * kotlin.math.sin(hRad)).toFloat()
        return oklabToColor(l, a, b)
    }

    private fun oklabToColor(L: Float, a: Float, b: Float): Color {
        val l_ = L + 0.3963377774f * a + 0.2158037573f * b
        val m_ = L - 0.1055613458f * a - 0.0638541728f * b
        val s_ = L - 0.0894841775f * a - 1.2914855480f * b

        val l = l_ * l_ * l_
        val m = m_ * m_ * m_
        val s = s_ * s_ * s_

        var r = +4.0767416621f * l - 3.3077115913f * m + 0.2309699292f * s
        var g = -1.2684380046f * l + 2.6097574011f * m - 0.3413193965f * s
        var bl = -0.0041960863f * l - 0.7034186147f * m + 1.7076147010f * s

        r = linearToSrgb(r)
        g = linearToSrgb(g)
        bl = linearToSrgb(bl)

        return Color(
            red = r.coerceIn(0f, 1f),
            green = g.coerceIn(0f, 1f),
            blue = bl.coerceIn(0f, 1f),
        )
    }

    private fun linearToSrgb(x: Float): Float {
        return if (x >= 0.0031308f) {
            1.055f * x.pow(1f / 2.4f) - 0.055f
        } else {
            12.92f * x
        }
    }
}
