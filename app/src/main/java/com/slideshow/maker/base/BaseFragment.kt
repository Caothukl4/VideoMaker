package com.slideshow.maker.base

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.viewbinding.ViewBinding
import com.slideshow.maker.base.viewmodel.BaseViewModel
import java.lang.reflect.ParameterizedType

abstract class BaseFragment<VB : ViewBinding, VM : BaseViewModel> : Fragment(),
    DefaultLifecycleObserver {

    private var isLoaded = false
    private var _binding: VB? = null
    protected val binding
        get() = _binding ?: BindingReflex.reflexViewBinding(
            javaClass, layoutInflater
        )

    @Suppress("UNCHECKED_CAST")
    private fun <KClass> genericViewModel(): Class<KClass> {
        return (javaClass.genericSuperclass as ParameterizedType).actualTypeArguments[1] as Class<KClass>
    }

    protected lateinit var viewModel: VM

    protected var activity: Activity? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        activity = context as Activity
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        try {
            viewModel = ViewModelProvider(this)[genericViewModel()]
            lifecycle.addObserver(viewModel)
            if (null == _binding) {
                _binding = BindingReflex.reflexViewBinding(javaClass, layoutInflater)
                initView()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return binding.root
    }

    override fun onResume() {
        super<Fragment>.onResume()
        if (!isLoaded && !isHidden) {
            lifecycleScope.launchWhenResumed {
                initData()
            }
            isLoaded = true
        }
        println("SCREEN_APP $this")
    }


    abstract fun initView()


    abstract fun initData()

    override fun onDestroy() {
        isLoaded = false
        super<Fragment>.onDestroy()
    }

    override fun onDetach() {
        _binding = null
        lifecycle.removeObserver(this)
        super.onDetach()
    }
}