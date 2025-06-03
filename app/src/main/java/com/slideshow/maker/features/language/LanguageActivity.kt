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
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.intro.AdsIntroUtils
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
    var bannerOBD = mutableListOf<String>()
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


        if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE).isOn()) {
            BannerAdManager_preloadLiveData.showPreload(
                this,
                getString(R.string.key_ads_banner_language),
                AdSize.MEDIUM_RECTANGLE,
                findViewById(R.id.bannerAds),true
            )
        }

        if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn) {
            bannerOBD.add(getString(R.string.key_ads_banner_onboard_1))
        }
        if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
            bannerOBD.add(getString(R.string.key_ads_banner_onboard_2))
        }
        if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
            bannerOBD.add(getString(R.string.key_ads_banner_onboard_3))
        }
        if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4).isOn) {
            bannerOBD.add(getString(R.string.key_ads_banner_onboard_4))
        }
        if (find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn) {
            AdsIntroUtils.instance.loadAll()
        }
        BannerAdManager_preloadLiveData.preloadBanner(
            this,
            AdSize.MEDIUM_RECTANGLE,
            bannerOBD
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