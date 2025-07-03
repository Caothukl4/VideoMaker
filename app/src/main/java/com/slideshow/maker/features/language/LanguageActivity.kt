package com.slideshow.maker.features.language

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import com.google.android.gms.ads.AdSize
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
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding

class  LanguageActivity : BaseActivity<ActivityLanguageBinding, LanguageViewModel>() {
    private val languageAdapter by lazy { LanguageAdapter() }
    var bannerHome = mutableListOf<String>()
    var nativeStudio = mutableListOf<String>()
    override fun initView() {
        intent?.extras?.let {
            if (it.containsKey(SettingActivity::class.java.name)) {
                binding.back.visibility = View.VISIBLE
                binding.btnChecked.visibility = View.VISIBLE

            }
        }
        RecyclerUtils.setLinearLayoutManager(this, binding.rcvLang, languageAdapter)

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
//            BannerAdManager_preloadLiveData.showPreload(
//                this,
//                getString(R.string.key_ads_banner_language),
//                AdSize.MEDIUM_RECTANGLE,
//                findViewById(R.id.bannerAds),true
//            )


        NativeAdManager_preloadLiveData.showAdsHighNomal(
             this,
             findViewById(R.id.bannerAds),
             NativeAdManager.NativeAdType.NORMAL,
             Config_ad.nativeAdPropertiesDefault,
             getString(R.string.key_ads_native_language_high),
             getString(R.string.key_ads_native_language), object : AdLoad_NativeCallback {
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
                 ) {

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

        bannerHome.add(getString(R.string.key_ads_home_banner))
        nativeStudio.add(getString(R.string.permission_native))
        nativeStudio.add(getString(R.string.permission_native_high))

        BannerAdManager_preloadLiveData.preloadBanner(
            this,
            AdSize.MEDIUM_RECTANGLE,
            bannerHome
        )
        NativeAdManager_preloadLiveData.preloadAd(
            this,
            nativeStudio
        )
    }

    override fun onDestroy() {
        super.onDestroy()

    }
    override fun onResume() {
        super.onResume()
    }


    override fun initData() {

    }



    private fun restartApp() {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
        intent?.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finishAffinity()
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
                    startActivity(Intent(this,HomeActivityV2::class.java))
//                    restartApp()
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