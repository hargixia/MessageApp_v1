package com.example.messageapp_v1

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.messageapp_v1.ui.AuthLogin
import com.example.messageapp_v1.ui.Dashboard
import java.time.LocalDate

class MainActivity : AppCompatActivity() {

    private lateinit var ds         : SharedPreferences

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Handler(Looper.getMainLooper()).postDelayed({
            val ndate = LocalDate.now()

            ds                  = getSharedPreferences("SMV1", Context.MODE_PRIVATE)
            val ds_login_exp    = ds.getString("login_exp","2025-01-01")
            val ds_login_stat   = ds.getInt("login_status",0)

            if(ds_login_stat == 0 || ndate.toString() == ds_login_exp){
                val dse         = ds.edit()
                dse.clear()
                dse.apply()
                startActivity(Intent(this@MainActivity, AuthLogin::class.java))
            }else{
                startActivity(Intent(this@MainActivity, Dashboard::class.java))
            }

            //Toast.makeText(this@MainActivity,"ref : ${ds_login_stat} \n ${ndate.toString()} == ${ds_login_exp}",Toast.LENGTH_LONG).show()

        },3000L)
    }
}