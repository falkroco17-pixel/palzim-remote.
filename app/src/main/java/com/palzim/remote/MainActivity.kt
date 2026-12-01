package com.palzim.remote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import android.content.Intent
import android.content.pm.PackageManager
import android.Manifest
import android.hardware.camera2.CameraManager
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class MainActivity : Activity() {

    private var flashOn = false
    private var flashId: String? = null
    private lateinit var status: TextView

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

        val cameraButton = Button(this)
        cameraButton.text = "Buka Kamera"

        val flashButton = Button(this)
        flashButton.text = "Flash ON / OFF"

        status = TextView(this)
        status.text = "Menghubungkan ke Firebase..."
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(codeInput)
        layout.addView(connectButton)
        layout.addView(cameraButton)
        layout.addView(flashButton)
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
            status.text = if (code.length == 6 && code.all { it.isDigit() }) {
                "Kode diterima. Pairing belum aktif."
            } else {
                "Masukkan kode 6 digit yang benar"
            }
        }

        cameraButton.setOnClickListener {
            val intent = Intent("android.media.action.IMAGE_CAPTURE")
            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                status.text = "Aplikasi kamera tidak ditemukan"
            }
        }

        flashButton.setOnClickListener {
            if (checkSelfPermission(Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(Manifest.permission.CAMERA), 100
                )
            } else {
                toggleFlash()
            }
        }
    }

    private fun toggleFlash() {
        try {
            val manager = getSystemService(CAMERA_SERVICE) as CameraManager

            if (flashId == null) {
                flashId = manager.cameraIdList.firstOrNull { id ->
                    manager.getCameraCharacteristics(id)
                        .get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
                }
            }

            val id = flashId
            if (id == null) {
                status.text = "Flash tidak tersedia"
                return
            }

            flashOn = !flashOn
            manager.setTorchMode(id, flashOn)
            status.text = if (flashOn) "Flash menyala" else "Flash mati"

        } catch (e: Exception) {
            status.text = "Flash gagal: ${e.message}"
            flashOn = false
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode, permissions, grantResults
        )

        if (requestCode == 100 &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            toggleFlash()
        } else if (requestCode == 100) {
            status.text = "Izin kamera ditolak"
        }
    }

    override fun onDestroy() {
        if (flashOn && flashId != null) {
            try {
                val manager = getSystemService(CAMERA_SERVICE) as CameraManager
                manager.setTorchMode(flashId!!, false)
            } catch (_: Exception) {}
        }
        super.onDestroy()
    }
}
