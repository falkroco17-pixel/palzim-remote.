
package com.palzim.remote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseApp.initializeApp(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(11, 16, 32))

        val title = TextView(this)
        title.text = "PALZIM CLIENT"
        title.textSize = 28f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        status = TextView(this)
        status.text = "Menunggu koneksi..."
        status.textSize = 17f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        val approve = Button(this)
        approve.text = "SETUJUI KONEKSI"

        val reject = Button(this)
        reject.text = "TOLAK KONEKSI"

        approve.setOnClickListener {
            status.text = "Persetujuan lokal dicatat. Pairing belum aktif."
        }

        reject.setOnClickListener {
            status.text = "Koneksi ditolak."
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(approve)
        layout.addView(reject)

        setContentView(layout)

        FirebaseAuth.getInstance().signInAnonymously()
            .addOnSuccessListener {
                status.text = "Firebase terhubung. Menunggu koneksi..."
            }
            .addOnFailureListener {
                status.text = "Login gagal: ${it.message}"
            }
    }
}
