package com.example.wisetoday.screen.main

import android.os.Bundle
import android.text.Html
import androidx.activity.enableEdgeToEdge
import androidx.core.view.isVisible
import com.airbnb.lottie.LottieDrawable
import com.example.wisetoday.BR
import com.example.wisetoday.BaseActivity
import com.example.wisetoday.R
import com.example.wisetoday.databinding.ActivityMainBinding

class MainActivity : BaseActivity<ActivityMainBinding, MainViewModel>() {
    override fun getLayoutResId() = R.layout.activity_main
    override fun getViewModelClass() = MainViewModel::class.java
    override fun getBindingVariable(): Int = BR.mainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        lottieStart()
    }

    override fun observeViewModel() {
        viewModel.advice.observe(this) {
            lottieEnd()
            binding.lottie.isVisible = false
            binding.clLottie.isVisible = false

            binding.clWiseContents.isVisible = true
            binding.tvMessage.text = getString(R.string.wise_message,it.message)
            binding.tvAuthor.text = it.author
            binding.authorProfile.text = it.authorProfile
        }
    }

    private fun lottieStart() {
        binding.lottie.repeatCount = LottieDrawable.INFINITE
        binding.lottie.repeatMode = LottieDrawable.RESTART
        binding.lottie.playAnimation()
    }

    private fun lottieEnd() {
        binding.lottie.cancelAnimation()
    }
}