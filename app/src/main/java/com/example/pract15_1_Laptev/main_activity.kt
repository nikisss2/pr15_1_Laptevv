package com.example.pract15_1_Laptev

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageButton
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class main_activity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        val btnMenu = findViewById<AppCompatImageButton>(R.id.btnMenu)
        val imageView4 = findViewById<AppCompatImageButton>(R.id.imageView4)
        val btnAvatar = findViewById<AppCompatImageButton>(R.id.btnAvatar)

        btnMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        imageView4.setOnClickListener {
            Toast.makeText(this, "Главная", Toast.LENGTH_SHORT).show()
        }

        btnAvatar.setOnClickListener {
            startActivity(Intent(this, profile::class.java))
        }

        val navHome = findViewById<AppCompatImageButton>(R.id.navHome)
        val navSound = findViewById<AppCompatImageButton>(R.id.navSound)
        val navProfile = findViewById<AppCompatImageButton>(R.id.navProfile)

        navHome.setOnClickListener { }
        navSound.setOnClickListener {
            Toast.makeText(this, "Звуки (скоро)", Toast.LENGTH_SHORT).show()
        }
        navProfile.setOnClickListener {
            startActivity(Intent(this, profile::class.java))
        }

        findViewById<View>(R.id.detailsbutton).setOnClickListener {
            Toast.makeText(this, "Подробнее 1", Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.detailsbutton1).setOnClickListener {
            Toast.makeText(this, "Подробнее 2", Toast.LENGTH_SHORT).show()
        }

        val moodClick = View.OnClickListener {
            Toast.makeText(this, "Настроение выбрано", Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.btnCalm).setOnClickListener(moodClick)
        findViewById<View>(R.id.btnRelax).setOnClickListener(moodClick)
        findViewById<View>(R.id.btnFocus).setOnClickListener(moodClick)
        findViewById<View>(R.id.btnAnxious).setOnClickListener(moodClick)


    }

    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}