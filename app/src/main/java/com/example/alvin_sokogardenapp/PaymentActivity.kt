package com.example.alvin_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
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

        //code comes here

        // create variables for the views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescriptionTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImageView : ImageView = findViewById(R.id.product_photo)

        // retrieve product info from the intent
        val productName = intent.getStringExtra("product_name")
        val productDescription = intent.getStringExtra("product_description")
        val productImage = intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost", 0)

        // put the product information in the corresponding view
        productNameTxt.text = productName
        productDescriptionTxt.text = productDescription
        productCostTxt.text = "Ksh $productCost"

        // for the image we define the image url
        val imgUrl = "https://kmuturi.alwaysdata.net/static/images/$productImage"

        // use glide to load the image
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImageView)

        //end of product image

        //handle mpesa payment
        val phoneEditText : EditText = findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)
        payBtn.setOnClickListener {
            // create data container to send to api
            val data = RequestParams()

            // retrieve data from view
            val phone  = phoneEditText.text.toString()

            if (phone.length < 10) {
                Toast.makeText(applicationContext, "Enter a valid number", Toast.LENGTH_SHORT)
                    .show()

            } else {
                // add data ie phone and amount to the data container
                data.put("phone", phone)
                data.put("amount", productCost)

                //define endpoint url for mpesa payment
                val api = "https://kmuturi.alwaysdata.net/api/mpesa_payment"

                //get helper to send the data to the api
                val helper = ApiHelper(applicationContext)
                helper.post(api,data)
            }
        }

    }
}