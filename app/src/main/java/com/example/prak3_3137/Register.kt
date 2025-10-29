package com.example.prak3_3137


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast
import com.example.prak3_3137.Dashboard
import com.example.prak3_3137.R

class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        val et_username: EditText = findViewById(R.id.et_reg_username)
        val et_password: EditText = findViewById(R.id.et_reg_password)
        val btn_register: Button = findViewById(R.id.btn_register)
        val gender: RadioGroup = findViewById(R.id.gender)
        val centang: CheckBox = findViewById(R.id.centang)
        val spinner: Spinner = findViewById( R.id.spinnerDomisili)


        btn_register.setOnClickListener {
            val username = et_username.text.toString()

            val pindah: Intent = Intent (this, Dashboard::class.java)

            pindah.putExtra("nama", username)

            startActivity(pindah)

            val pilihgenderID = gender.checkedRadioButtonId
            val pilihgender = when (pilihgenderID){
                R.id.lanang -> "Pria"
                R.id.woman -> "wanita"
                else -> "Tidak diketahui"
            }

            val diCentang = centang.isChecked

            val kota = spinner.selectedItem.toString()
            Toast.makeText(this, "Kota: $kota", Toast.LENGTH_SHORT).show()
        }
    }
}