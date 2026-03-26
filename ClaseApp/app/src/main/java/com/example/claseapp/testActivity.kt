package com.example.claseapp

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.log

class testActivity : AppCompatActivity() {

    lateinit var button: Button



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_test)

        button = findViewById<Button>(R.id.boton) //
        val editText = findViewById<AppCompatEditText>(R.id.name)
        button.setOnClickListener {

            val name = editText.text.toString()

            if(name.isNotEmpty()) {

                val prueba = Intent(this, resultActivity::class.java)
                prueba.putExtra("extra", name)
                startActivity(prueba)


            }

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}