package com.example.kindisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //extract/retrieve/receive that passed product data from the intent
        val name=intent.getStringExtra("product_name")
        val product_photo=intent.getStringExtra("product_photo")
        val description=intent.getStringExtra("product_description")
        val cost=intent.getIntExtra("product_cost",0)
        val imageUrl="https://yvonne.alwaysdata.net/static/images/${product_photo}"

        // finding views textviews
        val txtName=findViewById<TextView>(R.id.txt_product_name)
        val imgProduct=findViewById<ImageView>(R.id.imgProduct)
        val  txtDescription= findViewById<TextView>(R.id.txt_product_description)
        val txtCost=findViewById<TextView>(R.id.txt_product_cost)

        // update textviews with values passed via the intent
        txtName.text=name
        txtDescription.text=description
        txtCost.text="Ksh $cost"

        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(imgProduct)

         val edtPhone= findViewById<EditText>(R.id.edt_phone)
        val payBtn= findViewById<Button>(R.id.pay)

        // set click listener
        payBtn.setOnClickListener {
            val api="https://kindi.alwaysdata.net/api/make_payment"
            val data= RequestParams()
            data.put("phone",edtPhone.text.toString().trim())
            data.put("amount",cost)
             // helper object from API helper class
            val helper= ApiHelper(applicationContext)
            helper.post(api,data)




        }

    }
}