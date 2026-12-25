package com.example.thimblesai

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import kotlin.math.abs

class MarkerService : Service() {
    private lateinit var wm: WindowManager
    private var marker: TextView? = null
    private lateinit var params: WindowManager.LayoutParams

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (marker != null) return START_NOT_STICKY
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        marker = TextView(this).apply {
            text = "●"
            textSize = 38f
            gravity = Gravity.CENTER
            setTextColor(Color.RED)
            background = GradientDrawable().apply {
                setColor(Color.TRANSPARENT)
                setStroke(5, Color.RED)
                shape = GradientDrawable.OVAL
            }
            contentDescription = "نشانگر قرمز؛ برای جابه‌جایی بکشید"
        }
        params = WindowManager.LayoutParams(
            100, 100,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.START; x = 260; y = 700 }
        marker!!.setOnTouchListener(object : View.OnTouchListener {
            var downX = 0f; var downY = 0f; var startX = 0; var startY = 0
            override fun onTouch(v: View, e: MotionEvent): Boolean {
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> { downX = e.rawX; downY = e.rawY; startX = params.x; startY = params.y; return true }
                    MotionEvent.ACTION_MOVE -> { params.x = startX + (e.rawX-downX).toInt(); params.y = startY + (e.rawY-downY).toInt(); wm.updateViewLayout(v, params); return true }
                    MotionEvent.ACTION_UP -> return true
                }
                return false
            }
        })
        wm.addView(marker, params)
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        marker?.let { wm.removeView(it) }
        marker = null
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
