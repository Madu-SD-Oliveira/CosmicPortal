package com.example.cosmicportal

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.cosmicportal.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        startAnimations()

        binding.btnPortal.setOnClickListener {

            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)

            overridePendingTransition(
                R.anim.portal_enter,
                R.anim.portal_exit
            )
        }
    }

    private fun startAnimations() {

        val animationBg = AnimationUtils.loadAnimation(this, R.anim.shine)
        binding.bgSpace.startAnimation(animationBg)
    }
}