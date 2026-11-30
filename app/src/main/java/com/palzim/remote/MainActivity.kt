package com.palzim.remote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 25, 25, 25)
        layout.setBackgroundColor(Color.rgb(11, 16, 32))

        val title = TextView(this)
        title.text = "PALZIM CLIENT"
        title.textSize = 28f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        val info = TextView(this)
        info.text = "Perangkat siap untuk pairing dengan persetujuan pengguna."
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(info)

        setContentView(layout)
    }
}
