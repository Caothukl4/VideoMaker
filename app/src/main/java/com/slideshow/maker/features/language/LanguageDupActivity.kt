package com.slideshow.maker.features.language

import android.content.res.ColorStateList
import android.net.ConnectivityManager
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.google.type.Color
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_livedata_reloadImprove.NativeAdManager_preloadLiveData
import com.slideshow.maker.analyze.AnalyticsHelper

import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding
import com.triple.photo.video.maker.databinding.ActivityLanguageDupBinding

class LanguageDupActivity : BaseActivity<ActivityLanguageDupBinding, LanguageViewModel>() {
    private val languageAdapter by lazy { LanguageAdapter() }
    private var reloadAds = false
    private var selectedLang: Int = -1
    private lateinit var analyticsHelper: AnalyticsHelper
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



    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetworkInfo
        return activeNetwork?.isConnected == true
    }


    override fun initData() {
        analyticsHelper= AnalyticsHelper.getInstance(this)
        analyticsHelper.logScreenView("LanguageDup","LanguageDupActivity")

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

        val adUnitIdsNative: MutableList<String> = ArrayList()
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {

            adRequestTime = SystemClock.elapsedRealtime();
            analyticsHelper.logAdRequested( getString(R.string.key_ads_native_language_dup), "native");
            NativeAdManager_preloadLiveData.showPreloadedAd(
                this,
                findViewById(R.id.bannerAds),
                adconfig.layoutTemplate,
                nativeAdProperties,
                getString(R.string.key_ads_native_language_dup), object : AdLoad_NativeCallback {



                    override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {

                    }

                    override fun onAdFailedToLoad(
                        adId: String,
                        adError: LoadAdError,
                        logAdLoadFailure: AdData.LogAdLoadFailure
                    ) {

                    }

                    override fun onAdImpression(
                        adId: String,
                        logImpression: AdData.LogAdImpression
                    ) {

                    }

                    override fun onAdLoaded(
                        adId: String,
                        responseInfo: ResponseInfo,
                        logSuccess: AdData.LogAdLoaded
                    ) {                val loadTime: Long = SystemClock.elapsedRealtime() - adRequestTime

                        analyticsHelper.logAdLoaded(adId,"Native",loadTime,true)

                    }

                    override fun onPaidEvent(
                        adValue: AdValue,
                        adUnitId: String,
                        ad: NativeAd,
                        logPaid: AdData.LogAdRevenue,
                        logBiddingAuction: AdData.LogBiddingAuction
                    ) {
                    }

                    override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                    }
                }
            )
        }
    }




    override fun initListener() {
        binding.btnChecked.setOnClickListener {
            LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
            openActivity(IntroActivity::class.java, true)
        }
    }


}