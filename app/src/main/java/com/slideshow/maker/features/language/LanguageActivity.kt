package com.slideshow.maker.features.language

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.material.snackbar.Snackbar
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding

class  LanguageActivity : BaseActivity<ActivityLanguageBinding, LanguageViewModel>() {
    private val languageAdapter by lazy { LanguageAdapter() }
    private var reloadAds = false
    private var currentScreen = "LanguageScreen"
    private var adRequestTime: Long = 0
    override fun initView() {
        intent?.extras?.let {
            if (it.containsKey(SettingActivity::class.java.name)) {
                binding.back.visibility = View.VISIBLE
                binding.btnChecked.visibility = View.VISIBLE

            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()

    }
    override fun onResume() {
        super.onResume()
    }


    override fun initData() {
        RecyclerUtils.setLinearLayoutManager(this, binding.rcvLang, languageAdapter)
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)

        languageAdapter.setOnClickItemRecyclerView { lang, pos ->
            if (binding.back.visibility == View.VISIBLE) {
                languageAdapter.setSelectLang(lang)
                viewModel.lang = lang


            } else {
                val bundle = Bundle()
                bundle.putInt("selectedLang", pos)
                openActivity(LanguageDupActivity::class.java, bundle)
                finish()
            }
        }
        viewModel.getLang { languageAdapter.addData(it) }


        val adconfig: Config_ad =
            FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVELANGUAGE)

        val nativeAdProperties =
            NativeAdManager.NativeAdProperties(
                adconfig.ctaColor,
                adconfig.backGroundColor,
                adconfig.textContentColor,
                adconfig.textCTAColor
            )

        val adUnitIdsNative: MutableList<String> = ArrayList()
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVELANGUAGE).isOn()) {
            adRequestTime = SystemClock.elapsedRealtime();
//            analyticsHelper.logAdRequested(getString(R.string.key_ads_native_language), "native");
            NativeAdManager_preloadLiveData.showPreloadedAd(
                this,
                findViewById(R.id.bannerAds),
                adconfig.layoutTemplate,
                nativeAdProperties,
                getString(R.string.key_ads_native_language), object : AdLoad_NativeCallback {

                    override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                        VideoMakerApp.getRoasManager().addAdClick("native")
                        VideoMakerApp.getAdEventTracker().logAdClick(logImpression.adUnitId,"native",logImpression.adType,currentScreen)
                    }

                    override fun onAdFailedToLoad(
                        adId: String,
                        adError: LoadAdError,
                        logAdLoadFailure: AdData.LogAdLoadFailure
                    ) {
                        VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.adUnitId,"native",logAdLoadFailure.adType,currentScreen,logAdLoadFailure.errorCode,logAdLoadFailure.errorMessage)

                    }

                    override fun onAdImpression(
                        adId: String,
                        logImpression: AdData.LogAdImpression
                    ) {
                        VideoMakerApp.getRoasManager().addAdImpression("native")
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                        VideoMakerApp.getAdEventTracker().logAdImpression(logImpression.adUnitId,"native",logImpression.revenue,logImpression.currency,logImpression.adType,currentScreen)


                    }

                    override fun onAdLoaded(
                        adId: String,
                        responseInfo: ResponseInfo,
                        logSuccess: AdData.LogAdLoaded
                    ) {

                        VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"native",logSuccess.adType,currentScreen)


                    }

                    override fun onPaidEvent(
                        adValue: AdValue,
                        adUnitId: String,
                        ad: NativeAd,
                        logPaid: AdData.LogAdRevenue,
                        logBiddingAuction: AdData.LogBiddingAuction
                    ) {
                        VideoMakerApp.getRoasManager().addAdRevenue("native",logPaid.revenue)

                        VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"native",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)

                    }

                    override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {

                        VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                    }
                }
            )
        }
    }




    override fun initListener() {
        binding.btnChecked.setOnClickListener {
            if (viewModel.lang == null) {
                showCustomSnackbar()
            } else {
                LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
                if (binding.back.visibility == View.VISIBLE) {
                   // WorkingManager.finishAll()
                   finish()
                } else {
                    Toast.makeText(this, "Please select language!", Toast.LENGTH_SHORT).show()

//                    openActivity(IntroActivity::class.java, true)
                }
            }
        }
        binding.back.setOnClickListener {
            finish()
        }
    }

    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();

    }

    @SuppressLint("RestrictedApi")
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