package com.example.alvin_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //variables for all the views
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.login_btn)
        val signupTxt : TextView = findViewById(R.id.signup_txt)

        // intent to open sign up activity
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
        }
        //end of signup activity intent

        //handle login
        loginBtn.setOnClickListener {
            //create user data variable
            val userData = RequestParams()

            //retrieve the values ie ...email& password from the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email != "" && password != "") {
                //add email and password to user data variable
                userData.put("email", email)
                userData.put("password", password)

                // api signin endpoint
                val api = "https://alvinnjiru.alwaysdata.net/api/signin"


                //send user data to api
                val  helper = ApiHelper(applicationContext)
                helper.post_login(api, userData)
            } else {
                Toast.makeText(applicationContext, "Please fill the form completely", Toast.LENGTH_SHORT).show()
            }

        }
    }
}