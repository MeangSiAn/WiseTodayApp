package com.example.wisetoday

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.ViewModelProvider
import com.example.wisetoday.databinding.ActivityBaseBinding
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.initialization.InitializationStatus
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener


abstract class BaseActivity<VB : ViewDataBinding, VM : BaseViewModel> : AppCompatActivity(){
    private lateinit var baseBinding: ActivityBaseBinding
    protected lateinit var binding: VB
    protected lateinit var viewModel: VM

    abstract fun getLayoutResId(): Int
    abstract fun getViewModelClass(): Class<VM>
    abstract fun observeViewModel()
    abstract fun getBindingVariable(): Int

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        baseBinding = DataBindingUtil.setContentView(this, R.layout.activity_base)
        baseBinding.lifecycleOwner = this

        val container = baseBinding.clContainer
        val inflatedBinding = DataBindingUtil.inflate<ViewDataBinding>(
            layoutInflater,
            getLayoutResId(),
            container,
            true
        )
        binding = inflatedBinding as VB
        binding.lifecycleOwner = this

        viewModel = ViewModelProvider(this)[getViewModelClass()]
        binding.setVariable(getBindingVariable(), viewModel)

        observeViewModel()
        googleAddMobInit()
    }


    private fun googleAddMobInit() {
        MobileAds.initialize(this, object : OnInitializationCompleteListener {

            override fun onInitializationComplete(p0: InitializationStatus) {
                Log.d("TestApp@@","--> onInitializationComplete : ${p0}")
            }
        })

        MobileAds.initialize(this@BaseActivity) {
            Log.d("TestApp@@","--> init")
            val adRequest = AdRequest.Builder().build()
            baseBinding.adView.loadAd(adRequest)
        }
    }
    fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

}