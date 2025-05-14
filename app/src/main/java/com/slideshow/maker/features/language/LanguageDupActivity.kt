package com.slideshow.maker.features.language

import android.net.ConnectivityManager
import android.os.SystemClock
import android.view.View
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityLanguageDupBinding

class LanguageDupActivity : BaseActivity<ActivityLanguageDupBinding, LanguageViewModel>() {
    private val languageAdapter by lazy { LanguageAdapter() }
    private var reloadAds = false
    private var selectedLang: Int = -1
private var currentScreen="LangDupScreen"
    private var adRequestTime: Long = 0
    override fun initView() {
        binding.back.visibility = View.GONE
        binding.btnChecked.visibility = View.VISIBLE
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

    override fun onStop() {
        super.onStop()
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

        val adconfig: Config_ad =
            FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT)

        val nativeAdProperties =
            NativeAdManager.NativeAdProperties(
                adconfig.ctaColor,
                adconfig.backGroundColor,
                adconfig.textContentColor,
                adconfig.textCTAColor
            )

        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {
            BannerAdManager_preloadLiveData.showPreload(
                this,
                getString(R.string.key_ads_banner_language_dup),
                AdSize.MEDIUM_RECTANGLE,
                findViewById(R.id.bannerAds),true
            )
        }
    }


    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();

    }
    override fun initListener() {
        binding.btnChecked.setOnClickListener {
            LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
            openActivity(IntroActivity::class.java, true)
        }
    }


}