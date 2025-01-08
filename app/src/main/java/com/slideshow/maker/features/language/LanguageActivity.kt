package com.slideshow.maker.features.language

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadLanguage
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadLanguageDup
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.WorkingManager
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.LanguageUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityLanguageBinding
import java.util.Objects

class  LanguageActivity : BaseActivity<ActivityLanguageBinding, LanguageViewModel>() {
    private var nativeSmallViewLight: NativeSmallViewLight? = null
    private val languageAdapter by lazy { LanguageAdapter() }
    private var reloadAds = false

    override fun initView() {
        intent?.extras?.let {
            if (it.containsKey(SettingActivity::class.java.name)) {
                binding.back.visibility = View.VISIBLE
                binding.btnChecked.visibility = View.VISIBLE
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
        if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {
            Objects.requireNonNull(NativeUtils_PreloadLanguageDup.instance)
                ?.loadAdsCustomNative(
                    getString(R.string.key_ads_native_language_dup),
                    getString(R.string.key_ads_native_language_dup2),
                    getString(R.string.key_ads_native_language_dup3),

                    )
        }
    }
    override fun onResume() {
        super.onResume()
    }


    override fun initData() {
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

        try {
            val nativeCustomView: NativeSmallViewLight? =
                NativeUtils_PreloadLanguageDup.instance?.nativeCustom1 ?: NativeUtils_PreloadLanguageDup.instance?.nativeCustom2
                ?: NativeUtils_PreloadLanguageDup.instance?.nativeCustom3?:null
            if (isFinishing || isDestroyed) {
                return;
            }
            if (nativeCustomView == null) {
                binding.bannerAds.visibility = View.GONE
                return
            }
            try {
                binding.bannerAds.removeAllViews()

                if (nativeCustomView.parent != null) {
                    (nativeCustomView.parent as ViewGroup).removeView(nativeCustomView)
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
            if (viewModel.lang == null) {
                showCustomSnackbar()
            } else {
                LanguageUtils.saveLanguageModel(this, Lang::class.java.simpleName, viewModel.lang)
                if (binding.back.visibility == View.VISIBLE) {
                    WorkingManager.finishAll()
                    openActivity(SettingActivity::class.java)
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