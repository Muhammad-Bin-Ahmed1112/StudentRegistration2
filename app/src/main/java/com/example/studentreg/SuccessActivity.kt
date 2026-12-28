package com.example.studentreg

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.studentreg.databinding.ActivitySuccessBinding

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.name.text = intent.getStringExtra("name")
        b.email.text = intent.getStringExtra("email")
        b.roll.text = intent.getStringExtra("roll")
        b.home.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP))
            finish()
        }
    }
}
