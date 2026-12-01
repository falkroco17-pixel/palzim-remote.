package com.palzim.remote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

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

        val info = TextView(this)
        info.text = "Menghubungkan ke Firebase..."
        info.setTextColor(Color.WHITE)

        layout.addView(title)
        layout.addView(info)
        setContentView(layout)

        try {
            FirebaseApp.initializeApp(this)

            FirebaseAuth.getInstance()
                .signInAnonymously()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val uid = FirebaseAuth.getInstance().currentUser?.uid

                        if (uid != null) {
                            FirebaseDatabase.getInstance()
                                .reference.child("users")
                                .child(uid)
                                .child("status")
                                .setValue("online")
                        }

                        info.text = "Firebase terhubung. UID: $uid"
                    } else {
                        info.text = "Login gagal: ${task.exception?.message}"
                    }
                }
        } catch (e: Exception) {
            info.text = "Error: ${e.message}"
        }
    }
}
