package com.chika.smartusers

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signinbtn=findViewById<Button>(R.id.btn1)
        val signupbtn=findViewById<Button>(R.id.btn2)
        val img=findViewById<ImageView>(R.id.move)
        val txt=findViewById<TextView>(R.id.move2)

        img.setOnClickListener {
            val intent= Intent(this, SignUp::class.java)
            startActivity(intent)
        }
        txt.setOnClickListener {
            val intent= Intent(this, SignUp::class.java)
            startActivity(intent)
        }
        signinbtn.setOnClickListener {
            val intent= Intent(this, SignIn::class.java)
            startActivity(intent)
        }
        signupbtn.setOnClickListener {
            val intent= Intent(this, SignUp::class.java)
            startActivity(intent)
        }
    }
}