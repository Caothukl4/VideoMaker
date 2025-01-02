package com.slideshow.maker.features.language

import android.content.res.ColorStateList
import android.net.ConnectivityManager
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.type.Color
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadLanguage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding
import com.triple.photo.video.maker.databinding.ActivityLanguageDupBinding

class LanguageDupActivity : BaseActivity<ActivityLanguageDupBinding, LanguageViewModel>() {
    private val languageAdapter by lazy { LanguageAdapter() }
    private var reloadAds = false
    private var selectedLang: Int = -1

    override fun initView() {
        binding.btnChecked.isEnabled = false
        binding.back.visibility = View.GONE
        binding.btnChecked.visibility = View.VISIBLE
        Handler(Looper.getMainLooper()).postDelayed({
            binding.btnChecked.isEnabled = true
        }, 3000L)
        intent?.extras?.let {
            selectedLang = it.getInt("selectedLang", -1)
        }

    }

    override fun onDestroy() {
        super.onDestroy()
    }

    override fun onResume() {
        super.onResume()
    }

    private fun removeAds() {
        binding.bannerAds.removeAllViews() // Loại bỏ tất cả các quảng cáo
    }


    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetworkInfo
        return activeNetwork?.isConnected == true
    }


    override fun initData() {
        RecyclerUtils.setLinearLayoutManager(this, binding.rcvLang, languageAdapter)
        languageAdapter.setOnClickItemRecyclerView { lang, _ ->
            languageAdapter.setSelectLang(lang)
            viewModel.lang = lang
        }
        viewModel.getLang {
            languageAdapter.addData(it)
            if (selectedLang != -1) {
                languageAdapter.setSelectLang(selectedLang)
                viewModel.lang = it[selectedLang]
            }
        }

        try {
            val nativeCustomView: NativeSmallViewLight? =
                NativeUtils_PreloadLanguage.instance?.nativeCustom1 ?: NativeUtils_PreloadLanguage.instance?.nativeCustom2
                ?: NativeUtils_PreloadLanguage.instance?.nativeCustom3?:null
            if (isFinishing || isDestroyed) {
                return;
            }
            if (nativeCustomView == null) {
                binding.bannerAds.visibility = View.GONE
                return
            }
            try {

                binding.bannerAds.removeAllViews()

                if (nativeCustomView.getParent() != null) {
                    (nativeCustomView.getParent() as ViewGroup).removeView(nativeCustomView)
                }
                binding.bannerAds.addView(nativeCustomView)
            } catch (e: Exception) {
                e.printStackTrace()
                binding.bannerAds.visibility = View.GONE
            }

        } catch (e: Exception) {
            e.printStackTrace()
            binding.bannerAds.visibility = View.GONE
        }
    }




    override fun initListener() {
        binding.btnChecked.setOnClickListener {
            LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
            openActivity(IntroActivity::class.java, true)
        }
    }


}