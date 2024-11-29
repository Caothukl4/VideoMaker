package com.slideshow.maker.features.language

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.slideshow.maker.ads.AdsAppListener
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.intro.AdsIntroUtils
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding
import com.google.android.material.snackbar.Snackbar

class LanguageActivity : BaseActivity<ActivityLanguageBinding, LanguageViewModel>() {
    private var nativeSmallViewLight: NativeSmallViewLight? = null
    private val languageAdapter by lazy { LanguageAdapter() }
    private var reloadAds = false

    override fun initView() {
        intent?.extras?.let {
            if (it.containsKey(SettingActivity::class.java.name)) {
                binding.back.visibility = View.VISIBLE
                binding.btnChecked.visibility = View.INVISIBLE
                nativeSmallViewLight = NativeSmallViewLight(
                    this,
                    R.layout.layout_native_preview_light,
                    R.layout.layout_native_meta_1
                )
                nativeSmallViewLight?.isLoadBeforeAds = false
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopCheck()
    }

    override fun onResume() {
        super.onResume()
        if (binding.back.visibility == View.VISIBLE) {
            if (FbRemoteConfig.remoteConfig.isNativeLanguage && nativeSmallViewLight != null) {
                nativeSmallViewLight!!.keyAds = getString(R.string.key_ads_native_language)
                nativeSmallViewLight!!.setAdListener(object : AdsAppListener {
                    override fun onLoaded(isLoaded: Boolean) {
                        binding.itemLoading.mainAds.visibility = View.GONE
                    }

                    override fun onClick() {}
                })
                binding.itemLoading.mainAds.visibility = View.VISIBLE
                nativeSmallViewLight?.loadAds()
            }
        } else {
            if (reloadAds) {
                startCheckPreloadNative()
            }
            reloadAds = true
        }
    }

    override fun initData() {
        AdsIntroUtils.instance.loadAll()
        RecyclerUtils.setLinearLayoutManager(this, binding.rcvLang, languageAdapter)
        languageAdapter.setOnClickItemRecyclerView { lang, pos ->
            if (binding.back.visibility == View.VISIBLE) {
                languageAdapter.setSelectLang(lang)
                viewModel.lang = lang
            } else {
                val bundle = Bundle()
                bundle.putInt("selectedLang", pos)
                openActivity(
                    LanguageDupActivity::class.java, bundle
                )
                finish()
            }
        }
        viewModel.getLang { languageAdapter.addData(it) }

        if (FbRemoteConfig.remoteConfig.isNativeLanguage || FbRemoteConfig.remoteConfig.isNativeLanguageHigh) {
            try {
                if (binding.back.visibility == View.VISIBLE) {
                    if (nativeSmallViewLight != null) {
                        val parent = nativeSmallViewLight?.parent as? ViewGroup
                        parent?.removeView(nativeSmallViewLight) // Remove it from its current parent

                        // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                        if (nativeSmallViewLight?.parent == null) {
                            binding.bannerAds.removeAllViews()
                            binding.bannerAds.addView(nativeSmallViewLight)
                        }
                    }
                } else {
                    startCheckPreloadNative()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else {
            binding.bannerAds.visibility = View.GONE
        }
    }

    private var maxCheckCount: Int = 20
    private var checkCount: Int = 0
    private var handler: Handler? = null
    private val checkPreloadNativeRunnable = object : Runnable {
        override fun run() {
            if (handler == null) {
                return
            }
            val result = checkPreloadNativeAds()
            if (result) {
                stopCheck()
                return
            }
            handler!!.postDelayed(this, 500)
        }
    }

    private fun stopCheck() {
        handler?.removeCallbacks(checkPreloadNativeRunnable)
        handler = null
    }

    private fun startCheckPreloadNative() {
        if (handler != null) {
            return
        }

        checkCount = 0
        handler = Handler(Looper.getMainLooper())
        handler!!.post(checkPreloadNativeRunnable)
    }

    private fun checkPreloadNativeAds(): Boolean {
        if (AdsIntroUtils.instance.nativeLanguageHigh?.isAdLoaded == true && AdsIntroUtils.instance.nativeLanguageHigh?.isAdShowed != true) {
            this@LanguageActivity.runOnUiThread {
                val parent = AdsIntroUtils.instance.nativeLanguageHigh!!.parent as? ViewGroup
                parent?.removeView(AdsIntroUtils.instance.nativeLanguageHigh) // Remove it from its current parent
                binding.bannerAds.removeAllViews()
                binding.bannerAds.addView(AdsIntroUtils.instance.nativeLanguageHigh!!)
                binding.itemLoading.mainAds.visibility = View.GONE
            }
            return true
        }
        if ((AdsIntroUtils.instance.nativeLanguageHigh?.isAdLoadedFailed == true || !FbRemoteConfig.remoteConfig.isNativeLanguageHigh || checkCount >= maxCheckCount) && AdsIntroUtils.instance.nativeLanguage?.isAdLoaded == true && AdsIntroUtils.instance.nativeLanguage?.isAdShowed != true) {
            this@LanguageActivity.runOnUiThread {
                val parent = AdsIntroUtils.instance.nativeLanguage!!.parent as? ViewGroup
                parent?.removeView(AdsIntroUtils.instance.nativeLanguage) // Remove it from its current parent
                binding.bannerAds.removeAllViews()
                binding.bannerAds.addView(AdsIntroUtils.instance.nativeLanguage!!)
                binding.itemLoading.mainAds.visibility = View.GONE
            }
            return true
        }
        if ((AdsIntroUtils.instance.nativeLanguageHigh?.isAdLoadedFailed == true || !FbRemoteConfig.remoteConfig.isNativeLanguageHigh) && (AdsIntroUtils.instance.nativeLanguage?.isAdLoadedFailed == true || !FbRemoteConfig.remoteConfig.isNativeLanguage)) {
            this@LanguageActivity.runOnUiThread {
                binding.bannerAds.visibility = View.GONE
            }
            return true
        }
        if (checkCount >= maxCheckCount) {
            return true
        }
        checkCount++
        return false
    }

    override fun initListener() {
        binding.btnChecked.setOnClickListener {
            if (viewModel.lang == null) {
                showCustomSnackbar()
            } else {
                LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
                if (binding.back.visibility == View.VISIBLE) {
                    finish()
                } else {
                    openActivity(IntroActivity::class.java, true)
                }
            }
        }
        binding.back.setOnClickListener {
            finish()
        }
    }



    private fun showCustomSnackbar() {
        // Inflate custom layout
        val customSnackbarView = LayoutInflater.from(this).inflate(R.layout.custom_snackbar, null)

        val snackbar = Snackbar.make(binding.root, "", Snackbar.LENGTH_SHORT)

        val snackbarLayout = snackbar.view as Snackbar.SnackbarLayout

        snackbarLayout.setPadding(0, 0, 0, 0)

        snackbarLayout.addView(customSnackbarView, 0)


        snackbar.show()
    }
}
