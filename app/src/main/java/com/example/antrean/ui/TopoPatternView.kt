package com.example.antrean.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

class TopoPatternView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.WHITE
        alpha = 48
        strokeWidth = 2f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width * 0.78f
        val centerY = height * 0.92f
        val step = max(width, height) / 6.5f

        for (ring in 0 until 12) {
            val radius = (ring + 1) * step
            val path = Path()
            val segments = 96

            for (i in 0..segments) {
                val angle = i.toFloat() / segments * 2f * Math.PI.toFloat()
                val wobble = 1f +
                    0.05f * sin(angle * 3f + ring * 0.55f) +
                    0.025f * sin(angle * 5f - ring * 0.3f)
                val x = centerX + cos(angle) * radius * wobble
                val y = centerY + sin(angle) * radius * wobble * 0.72f
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }

            path.close()
            canvas.drawPath(path, linePaint)
        }
    }
}
