package com.slideshow.maker.features.setting

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.language.LanguageActivity
import com.triple.photo.video.maker.databinding.ActivitySettingBinding

class SettingActivity : BaseActivity<ActivitySettingBinding, NoneViewModel>() {


    override fun initData() {

    }

    override fun initListener() {
        binding.itemLanguage.setOnClickListener {
            val bundle = Bundle()
            bundle.putBoolean(SettingActivity::class.java.name, true)
            openActivity(
                LanguageActivity::class.java, bundle
            )
        }

        binding.itemPrivacyPolicy.setOnClickListener{
            openUrl("https://www.ichime.dev/en/policy")
        }

        binding.itemContactUs.setOnClickListener {
            openUrl("https://www.ichime.dev/en")
        }

        binding.back.setOnClickListener {
            finish()
        }
    }

    private fun openUrl(url : String) {
        val uri = Uri.parse(url)
        val intent = Intent(Intent.ACTION_VIEW, uri)
        startActivity(intent)
    }

    override fun initView() {

    }
}