package com.example.cosmicportal

import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.cosmicportal.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        startAnimations()

        binding.btnBack.setOnClickListener {
            finish()
            overridePendingTransition(R.anim.portal_enter, R.anim.portal_exit)
        }
    }

    private fun startAnimations() {
        with(binding) {
            planet1.startAnimation(AnimationUtils.loadAnimation(this@SecondActivity, R.anim.float_slow))
            planet2.startAnimation(AnimationUtils.loadAnimation(this@SecondActivity, R.anim.float_medium))
            planet4.startAnimation(AnimationUtils.loadAnimation(this@SecondActivity, R.anim.float_fast))
            stars.startAnimation(AnimationUtils.loadAnimation(this@SecondActivity, R.anim.stars_fade))
            bgSpace.startAnimation(AnimationUtils.loadAnimation(this@SecondActivity, R.anim.shine))
        }
    }
}