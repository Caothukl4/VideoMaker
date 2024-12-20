package com.slideshow.maker.features.language

import android.net.ConnectivityManager
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.intro.AdsIntroUtils
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding

class LanguageDupActivity : BaseActivity<ActivityLanguageBinding, LanguageViewModel>() {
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
        stopCheck()
    }

    override fun onResume() {
        super.onResume()
        // Kiểm tra kết nối mạng
        if (isNetworkAvailable()) {
            if (reloadAds) {
                startCheckPreloadNative()
            }
            binding.itemLoading.mainAds.visibility = View.VISIBLE // Hiển thị loading nếu có internet
        } else {
            binding.bannerAds.visibility = View.GONE // Ẩn quảng cáo nếu không có internet
            binding.itemLoading.mainAds.visibility = View.GONE // Ẩn loading nếu không có internet
            removeAds()
        }
        reloadAds = true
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

        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP).isOn || FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP_HIGH).isOn) {
            startCheckPreloadNative()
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
        if (AdsIntroUtils.instance.nativeLanguageDupHigh?.isAdLoaded == true && AdsIntroUtils.instance.nativeLanguageDupHigh?.isAdShowed != true) {
            this@LanguageDupActivity.runOnUiThread {
                val parent =
                    AdsIntroUtils.instance.nativeLanguageDupHigh!!.parent as? ViewGroup
                parent?.removeView(AdsIntroUtils.instance.nativeLanguageDupHigh) // Remove it from its current parent
                binding.bannerAds.removeAllViews()
                binding.bannerAds.addView(AdsIntroUtils.instance.nativeLanguageDupHigh!!)
                binding.itemLoading.mainAds.visibility = View.GONE
            }

            return true
        }
        if ((AdsIntroUtils.instance.nativeLanguageDupHigh?.isAdLoadedFailed == true || !FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP_HIGH).isOn || checkCount >= maxCheckCount) && AdsIntroUtils.instance.nativeLanguageDup?.isAdLoaded == true && AdsIntroUtils.instance.nativeLanguageDup?.isAdShowed != true) {
            this@LanguageDupActivity.runOnUiThread {
                val parent =
                    AdsIntroUtils.instance.nativeLanguageDup!!.parent as? ViewGroup
                parent?.removeView(AdsIntroUtils.instance.nativeLanguageDup) // Remove it from its current parent
                binding.bannerAds.removeAllViews()
                binding.bannerAds.addView(AdsIntroUtils.instance.nativeLanguageDup!!)
                binding.itemLoading.mainAds.visibility = View.GONE
            }

            return true
        }
        if ((AdsIntroUtils.instance.nativeLanguageDupHigh?.isAdLoadedFailed == true || !FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP_HIGH).isOn) && (AdsIntroUtils.instance.nativeLanguageDup?.isAdLoadedFailed == true || !FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP).isOn)) {
            this@LanguageDupActivity.runOnUiThread {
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
            LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
            openActivity(IntroActivity::class.java, true)
        }
    }


}