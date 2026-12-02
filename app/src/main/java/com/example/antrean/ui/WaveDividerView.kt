package com.example.antrean.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View
import com.example.antrean.R

class WaveDividerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val wavePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = context.getColor(R.color.soft_blue_light)
    }

    private val highlightPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = context.getColor(R.color.soft_blue_highlight)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()

        val back = Path().apply {
            moveTo(0f, h * 0.18f)
            cubicTo(w * 0.22f, h * 0.95f, w * 0.45f, h * 0.05f, w * 0.68f, h * 0.42f)
            cubicTo(w * 0.84f, h * 0.7f, w * 0.94f, h * 0.62f, w, h * 0.3f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        canvas.drawPath(back, highlightPaint)

        val front = Path().apply {
            moveTo(0f, h * 0.58f)
            cubicTo(w * 0.2f, h * 0.08f, w * 0.44f, h * 1.1f, w * 0.7f, h * 0.5f)
            cubicTo(w * 0.85f, h * 0.12f, w * 0.95f, h * 0.28f, w, h * 0.48f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        canvas.drawPath(front, wavePaint)
    }
}
