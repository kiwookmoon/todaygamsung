package com.gamsung.today

import android.app.WallpaperManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import android.graphics.Typeface
import android.hardware.display.DisplayManager
import android.util.DisplayMetrics
import android.view.Display
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Milestone 3 spike: draw one sample card and set it as the wallpaper.
// The card shows the target and time so we can tell which run ended up where.

private const val SAMPLE_PLACE = "샘플 장소 · 어느 바닷가 마을"
private val SAMPLE_QUOTE = listOf("천천히 걸어도 괜찮아요", "오늘의 노을은", "오늘만 볼 수 있으니까")

/** Returns the new wallpaper id, or 0 if the system refused it. */
fun applySampleCard(context: Context, which: Int, target: String): Int {
    val (w, h) = screenSize(context)
    val time = SimpleDateFormat("HH:mm:ss", Locale.KOREA).format(Date())
    val bitmap = drawSampleCard(w, h, "테스트 카드 · $target · $time")
    return WallpaperManager.getInstance(context).setBitmap(bitmap, null, true, which)
}

/** Full panel size in portrait, usable from any context (later also from a background worker). */
private fun screenSize(context: Context): Pair<Int, Int> {
    val display = context.getSystemService(DisplayManager::class.java).getDisplay(Display.DEFAULT_DISPLAY)
    val m = DisplayMetrics()
    @Suppress("DEPRECATION")
    display.getRealMetrics(m)
    return minOf(m.widthPixels, m.heightPixels) to maxOf(m.widthPixels, m.heightPixels)
}

private fun drawSampleCard(w: Int, h: Int, label: String): Bitmap {
    val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)

    val sky = Paint().apply {
        shader = LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            intArrayOf(0xFF2E2A4F.toInt(), 0xFF6C5B7B.toInt(), 0xFFF2A65A.toInt()),
            floatArrayOf(0f, 0.55f, 1f),
            Shader.TileMode.CLAMP,
        )
    }
    canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), sky)

    val sun = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xC8F6E7D8.toInt() }
    canvas.drawCircle(w * 0.5f, h * 0.5f, w * 0.1f, sun)

    val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
    }
    val cx = w / 2f
    var y = h * 0.64f

    text.textSize = w * 0.038f
    canvas.drawText(SAMPLE_PLACE, cx, y, text)

    text.textSize = w * 0.055f
    text.typeface = Typeface.DEFAULT_BOLD
    y += text.textSize * 0.6f
    for (line in SAMPLE_QUOTE) {
        y += text.textSize * 1.5f
        canvas.drawText(line, cx, y, text)
    }

    text.textSize = w * 0.03f
    text.typeface = Typeface.DEFAULT
    text.alpha = 190
    canvas.drawText(label, cx, y + text.textSize * 3f, text)

    return bitmap
}
