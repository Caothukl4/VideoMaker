package com.slideshow.maker.features.language

import android.annotation.SuppressLint
import androidx.core.content.ContextCompat
import com.slideshow.maker.base.adapter.BaseRecyclerViewAdapter
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.features.intro.OnboardingActivity
import com.slideshow.maker.features.splash.SplashActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.storage.data.StorageLocal
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ItemLanguageBinding

class LanguageAdapter : BaseRecyclerViewAdapter<Lang, ItemLanguageBinding>() {

    override fun bindData(binding: ItemLanguageBinding, item: Lang, position: Int) {
        val isIntro: Boolean = StorageLocal.get(OnboardingActivity::class.java.simpleName, false)
        val isLang1= context.javaClass.name == LanguageActivity::class.java.name
        if(!isIntro && isLang1){
            item.isChecked = false
        }
        binding.name.text = item.name
        binding.flag.setImageResource(item.flag)
        binding.name.setTextColor(
            ContextCompat.getColor(
                context,
                if (item.isChecked) R.color.color_text_language_choose else R.color.color_text_language
            )
        )
        binding.check.setImageResource(if (item.isChecked) R.drawable.ic_round_check else R.drawable.ic_un_checked)
        binding.content.setBackgroundResource(if (item.isChecked) R.drawable.bg_language_selected else R.drawable.bg_language_un_selected)
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setSelectLang(lang: Lang) {
        dataList.forEachIndexed { _, item ->
            item.isChecked = lang.code == item.code
        }
        notifyDataSetChanged()
    }


    @SuppressLint("NotifyDataSetChanged")
    fun setSelectLang(position: Int) {
        dataList.forEachIndexed { index, item ->
            item.isChecked = position == index
        }
        notifyDataSetChanged()
    }
}