package com.example.zayyancontactapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zayyancontactapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)

        prefManager = PrefManager.getInstance(this)

        setContentView(binding.root)

        with(binding){

            txtRegister.setOnClickListener {
                startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
                finish()
            }

            btnLogin.setOnClickListener {
                val username = edtUsername.text.toString()
                val password = edtPassword.text.toString()
                val usernameOld = prefManager.getUsername()
                val passwordOld = prefManager.getPassword()

                if (username.isEmpty() || password.isEmpty()){
                    Toast.makeText(
                        this@LoginActivity,
                        "Form Harus Diisi!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (username == usernameOld && password == passwordOld){
                    prefManager.setLoggedIn(true)

                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                    finish()
                }
            }
        }
    }
}