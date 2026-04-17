package com.example.kindisokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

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
        // find our views
        val signIn = findViewById<Button>(R.id.sign_in)
        signIn.setOnClickListener {
            //intent to signin activity
            val intent = Intent(applicationContext, Signin::class.java)
            startActivity(intent)
        }
        val signUp = findViewById<Button>(R.id.sign_up)
        signUp.setOnClickListener {
            //intent to signup activity
            val intent = Intent(applicationContext, Signup::class.java)
            startActivity(intent)
        }
        val aboutBtn= findViewById<Button>(R.id.about)
        aboutBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }
        val progressBar=findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)

        val url="https://yvonne.alwaysdata.net/api/get_product_details"
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(url,recyclerView,progressBar)
        // to access the function loadproducts inside the class api helper and to access it we first
    // find the views it entails e.g url,recyclerview,progressbars variables then invoke through the
        //helper object
    }
}