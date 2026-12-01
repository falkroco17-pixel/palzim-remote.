
package com.palzim.remote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseApp.initializeApp(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 25, 25, 25)
        layout.setBackgroundColor(Color.rgb(11, 16, 32))

        val title = TextView(this)
        title.text = "PALZIM CLIENT"
        title.textSize = 28f
        title.setTextColor(Color.CYAN)

        val codeInput = EditText(this)
        codeInput.hint = "Masukkan kode 6 digit"
        codeInput.setTextColor(Color.WHITE)
        codeInput.setHintTextColor(Color.LTGRAY)
        codeInput.inputType = 2

        val connectButton = Button(this)
        connectButton.text = "Hubungkan"

        val status = TextView(this)
        status.text = "Menghubungkan ke Firebase..."
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(codeInput)
        layout.addView(connectButton)
        layout.addView(status)

        setContentView(layout)

        FirebaseAuth.getInstance()
            .signInAnonymously()
            .addOnSuccessListener {
                status.text = "Firebase terhubung"
            }
            .addOnFailureListener {
                status.text = "Login gagal: ${it.message}"
            }

        connectButton.setOnClickListener {
            val code = codeInput.text.toString().trim()

            if (code.length != 6 || !code.all { it.isDigit() }) {
                status.text = "Masukkan kode 6 digit yang benar"
            } else {
                status.text =
                    "Kode diterima. Sistem pairing belum diaktifkan."
            }
        }
    }
}
