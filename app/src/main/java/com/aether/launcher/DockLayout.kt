package com.aether.launcher

/** Geometry and app order shared by the rendered dock and touch handling. */
internal class DockLayout(
    private val entries: List<String>,
    private val left: Float,
    private val top: Float,
    private val right: Float,
    private val bottom: Float,
) {
    private val cell = (right - left) / entries.size.coerceAtLeast(1)

    fun centerX(index: Int) = left + (index + 0.5f) * cell

    fun hit(x: Float, y: Float): String? {
        if (x < left || x >= right || y < top || y >= bottom) return null
        return entries.getOrNull(((x - left) / cell).toInt())
    }
}
