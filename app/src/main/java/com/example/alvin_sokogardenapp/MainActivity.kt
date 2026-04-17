package com.example.alvin_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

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

        //code comes

        //initialize mobile ads
        MobileAds.initialize(applicationContext)

        //variable for the ad
        val adRequest = AdRequest.Builder().build()

        //variable for the view
//        val adView : AdView = findViewById(R.id.adview)

        //show the ad
//        adView.loadAd(adRequest)


        //val for sign up button
        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        // end of sign up button

        //sign in btn
        val signInBtn : Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        //end of sign in

        //contact us btn
        val contactUsBtn : Button = findViewById(R.id.contact_us)
        contactUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
        //end of contact

        //about us btn
        val aboutUsBtn : Button = findViewById(R.id.about_us)
        aboutUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
        //end of about us

        //log out btn
        val logOutBtn : Button = findViewById(R.id.log_out)
        logOutBtn.setOnClickListener {
            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        //end of logout btn

        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        val username = prefs.getString("username", "")

        val usernameTxt : TextView = findViewById(R.id.username_txt)

        if (username == "") {
            logOutBtn.visibility = View.GONE
            usernameTxt.visibility = View.GONE
        } else {
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logOutBtn.visibility = View.VISIBLE
            usernameTxt.visibility = View.VISIBLE
            usernameTxt.text = "Welcome $username"
        }

        // find the views for the progressbar and recycler view
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

        //api end point for get products
        val api = "https://alvinnjiru.alwaysdata.net/api/get_products"

        // get the api helper rto fetch the products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerView, progressBar)

    }
}