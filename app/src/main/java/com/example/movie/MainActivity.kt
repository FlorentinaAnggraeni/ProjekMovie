package com.example.movie

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Cari komponen navigasi bawah berdasarkan ID-nya
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // 2. Atur listener untuk mendengarkan klik
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Pengguna mengklik "Home"
                    // (Kita tidak melakukan apa-apa dulu)
                    true // Mengembalikan 'true' artinya klik sudah ditangani
                }
                R.id.nav_account -> {
                    // Pengguna mengklik "Akun"
                    // Pindah ke LoginActivity
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    true // Mengembalikan 'true'
                }
                else -> false // Untuk klik lain (jika ada)
            }
        }
    }
}