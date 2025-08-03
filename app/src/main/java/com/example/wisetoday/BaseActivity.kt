package com.example.wisetoday

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.ViewModelProvider

abstract class BaseActivity<VM : BaseViewModel, VB : ViewDataBinding> : AppCompatActivity(){
    protected lateinit var binding: VB
    protected lateinit var viewModel: VM

    abstract fun getLayoutResId(): Int
    abstract fun getViewModelClass(): Class<VM>
    open fun observeViewModel() {}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(this, getLayoutResId())
        binding.lifecycleOwner = this

        viewModel = ViewModelProvider(this)[getViewModelClass()]
        observeViewModel()
    }


    fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}