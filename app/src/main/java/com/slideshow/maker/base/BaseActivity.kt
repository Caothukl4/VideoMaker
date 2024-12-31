package com.slideshow.maker.base

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.view.WindowManager
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.viewbinding.ViewBinding
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.base.viewmodel.BaseViewModel
//import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
//import com.slideshow.maker.base.viewmodel.BaseViewModel
import com.slideshow.maker.ex.getGenericSuperclass
import com.slideshow.maker.model.Lang
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.LanguageUtils
import kotlinx.coroutines.launch

abstract class BaseActivity<VB : ViewBinding, VM : BaseViewModel> : MakerActivity() {

    open val viewModel: VM by lazy {
        ViewModelProvider(this)[getGenericSuperclass(1)]
    }


    protected val binding: VB by lazy(mode = LazyThreadSafetyMode.NONE) {
        BindingReflex.reflexViewBinding(javaClass, layoutInflater)
    }
    fun changeBinding(newBindingClass: Class<out ViewBinding>) {
        val method = newBindingClass.getMethod("inflate", LayoutInflater::class.java)
        val newBinding = method.invoke(null, layoutInflater) as ViewBinding
        setContentView(newBinding.root)

    }
    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        window.setFlags(1024, 1024)
        setContentView(binding.root)

        lifecycle.addObserver(viewModel)
        lifecycleScope.launch {
            initView()
            initListener()
            initData()
        }

        println("SCREEN_APP $this")
    }

    abstract fun initData()

    abstract fun initListener()

    abstract fun initView()


    override fun onStart() {
        super.onStart()
        hideNavigationBar()
        showStatusBar()
    }

    @Suppress("DEPRECATION")
    private fun hideNavigationBar() {
        val decorView: View = window.decorView
        val uiOptions =
            (View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY)
        decorView.systemUiVisibility = uiOptions
    }

    @Suppress("DEPRECATION")
    private fun showStatusBar() {
        val window: Window = window
        window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
        val view: View = window.decorView
        view.systemUiVisibility = view.systemUiVisibility or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    override fun attachBaseContext(newBase: Context?) {
        super.attachBaseContext(LanguageUtils.getInstance().setLocale(newBase))
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        LanguageUtils.getInstance().setLocale(this)
    }
}
