package com.example.zayyancontactapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zayyancontactapp.databinding.ActivityMainBinding
import com.example.zayyancontactapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRegisterBinding.inflate(layoutInflater)

        setContentView(binding.root)

        prefManager = PrefManager.getInstance(this)

        with(binding){
            txtLogin.setOnClickListener {
                startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                finish()
            }

            btnRegister.setOnClickListener {
                val username = edtUsername.text.toString()
                val password = edtPassword.text.toString()
                val passwordConfirm = edtPasswordConfirm.text.toString()

                if (username.isEmpty() || password.isEmpty() || passwordConfirm.isEmpty()) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Semua Form Harus Diisi!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (password != passwordConfirm) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Password tidak sama!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    prefManager.saveUsername(username)
                    prefManager.savePassword(password)

                    prefManager.setLoggedIn(true)
                    checkLoginStatus()
                }
            }
        }
    }

    fun checkLoginStatus(){
        val isLoggedIn = prefManager.isLoggedIn()
        if (isLoggedIn){
            Toast.makeText(
                this@RegisterActivity,
                "Register Berhasil!",
                Toast.LENGTH_SHORT
            ).show()
            val intent = Intent(this@RegisterActivity, MainActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(
                this@RegisterActivity,
                "Register Gagal",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}