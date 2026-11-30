package com.palzim.remote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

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
        info.text = "Perangkat siap menerima permintaan pairing"
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER

        val code = EditText(this)
        code.hint = "Masukkan kode 6 angka"
        code.inputType = 2

        val connect = Button(this)
        connect.text = "Minta koneksi"

        val approve = Button(this)
        approve.text = "Setujui koneksi"

        val status = TextView(this)
        status.text = "Belum terhubung"
        status.setTextColor(Color.YELLOW)
        status.gravity = Gravity.CENTER

        connect.setOnClickListener {
            status.text = "Permintaan pairing belum dikirim ke Firebase."
        }

        approve.setOnClickListener {
            status.text = "Belum ada permintaan untuk disetujui."
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(code)
        layout.addView(connect)
        layout.addView(approve)
        layout.addView(status)

        setContentView(layout)
    }
}
