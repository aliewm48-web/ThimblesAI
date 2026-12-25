package com.example.thimblesai

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        layout.addView(TextView(this).apply {
            text = "Thimbles AI — نسخه آزمایشی\n\nاین نسخه نشانگر قرمز شناور و قابل‌جابجایی دارد. ردیابی خودکار توپ هنوز پیاده‌سازی/اعتبارسنجی نشده است."
            textSize = 18f
        })
        layout.addView(Button(this).apply {
            text = "۱) اجازه نمایش روی برنامه‌ها"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                }
            }
        })
        layout.addView(Button(this).apply {
            text = "۲) نمایش نشانگر شناور"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) startService(Intent(this@MainActivity, MarkerService::class.java))
                else text = "اول مجوز نمایش را فعال کن"
            }
        })
        layout.addView(Button(this).apply {
            text = "خاموش‌کردن نشانگر"
            setOnClickListener { stopService(Intent(this@MainActivity, MarkerService::class.java)) }
        })
        setContentView(layout)
    }
}
