package com.example.kifarusoko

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

class Payment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the 3 textview , 1 button , 1 edit text
        val product_name = findViewById<TextView>(R.id.product_name)
        val product_description = findViewById<TextView>(R.id.product_description)
        val product_cost = findViewById<TextView>(R.id.product_cost)
        val phone = findViewById<EditText>(R.id.phone)
        val puchasebuttton = findViewById<Button>(R.id.purchase)
        val product_photo = findViewById<ImageView>(R.id.product_photo)

//        receive product details from the main activity
        val productname = intent.getStringExtra("product_name")
        val productdescription = intent.getStringExtra("Product_photo")
        val productphoto = intent.getStringExtra("product_photo")
        val productcost = intent.getIntExtra("product_cost" , 0)

//        assign the views the actual values
        product_name.text = productname
        product_description.text = productdescription
        product_cost.text = "ksh $productcost"
//        product_photo. = productphoto  we will put the image later
        val imageUrl = "https://ryankifaru.alwaysdata.net/static/images/${productphoto}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(product_photo)

//        mpesa payment logic
        puchasebuttton.setOnClickListener {
//            define your api
            val api = "https://ryankifaru.alwaysdata.net/api/mpesapayment"
//            create empty envelope
            val data = RequestParams()
            data.put("phone", phone.text.toString())
            data.put("cost", productcost)

// define helper and post data
         val helper = ApiHelper(applicationContext)
         helper.post(api , data)



        }
    }
}