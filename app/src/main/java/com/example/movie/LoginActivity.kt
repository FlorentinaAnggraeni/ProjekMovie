package com.example.movie

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)



        val buttonKembali = findViewById<ImageButton>(R.id.button_kembali)

        // Atur listener klik
        buttonKembali.setOnClickListener {
            finish() // Perintah 'finish()' berarti "tutup layar ini"
        }
    }
}