package com.example.lab5

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.view.MotionEvent
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var bitmap: Bitmap
    private lateinit var canvas: Canvas
    private val paint = Paint().apply {
        color = Color.WHITE
        strokeWidth = 8f
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
    }

    @SuppressLint("ClickableViewAccessibility", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val drawableView = findViewById<ImageView>(R.id.canvas)
        val colorPalette = findViewById<LinearLayout>(R.id.color_palette)

        drawableView.post {
            bitmap = Bitmap.createBitmap(drawableView.width, drawableView.height, Bitmap.Config.ARGB_8888)
            canvas = Canvas(bitmap)
            drawableView.setImageBitmap(bitmap)

            var historyX = 0F
            var historyY = 0F

            drawableView.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        canvas.drawPoint(event.x, event.y, paint)
                        drawableView.invalidate()
                        historyX = event.x
                        historyY = event.y
                        true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        canvas.drawLine(historyX, historyY, event.x, event.y, paint)
                        drawableView.invalidate()
                        historyX = event.x
                        historyY = event.y
                        true
                    }
                    else -> false
                }
            }
        }

        val colors = listOf(Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.BLACK, Color.MAGENTA, Color.CYAN, Color.GRAY)
        colors.forEach { color ->
            val colorView = ImageView(this).apply {
                layoutParams = LinearLayout.LayoutParams(100, 100).apply {
                    setMargins(16, 16, 16, 16)
                }
                setBackgroundColor(color)
                setOnClickListener { paint.color = color }
            }
            colorPalette.addView(colorView)
        }
    }
}
