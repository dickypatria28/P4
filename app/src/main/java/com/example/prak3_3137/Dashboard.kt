package com.example.prak3_3137


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.net.Uri
import com.example.prak3_3137.R

class Dashboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dashboard)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DashboardFragment())
            .commit()


//        val tv_ucapan: TextView = findViewById(R.id.tv_ucapan)

        val usename = intent.getStringExtra("nama")

        val btn_web = findViewById<Button>(R.id.btn_web)
        btn_web.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://amikom.ac.id"))
            startActivity(intent)
        }
    }
}