package com.slideshow.maker.features.intro

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.google.firebase.ktx.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.get
import com.google.firebase.remoteconfig.ktx.remoteConfig
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.VideoMakerApp


import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.eventbus.EventBusData
import com.slideshow.maker.eventbus.RxBus
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.splash.SplashActivity
import com.slideshow.maker.model.SliderItem
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.Contants
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityIntroBinding
import com.zhpan.indicator.enums.IndicatorStyle
import com.zhpan.indicator.utils.IndicatorUtils

class IntroActivity : BaseActivity<ActivityIntroBinding, NoneViewModel>() {

    private var normalWidth: Float = 0f
    private var checkedWidth: Float = 0f
    private var introAdapter: IntroAdapter = IntroAdapter()
    private var currentScreen="IntroScreen"
    private var countdownTime: Long = 0L
    override fun initView() {
//        binding.next.isEnabled = false
        binding.tvSkip.isEnabled = false
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                )
        window.statusBarColor = Color.TRANSPARENT

    }

    override fun initData() {

        initIntroAdapter()
        initAdapterAds()
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)
        countdownTime=SplashActivity.AppConfig.countdownTime
        updateUI(0)
    }
    private fun initAdapterAds() {
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn || FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn || FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn ) {
            val adsViewAdapter = AdsViewAdapter(this@IntroActivity)
            adsViewAdapter.addFragment(0)
            adsViewAdapter.addFragment(1)
            adsViewAdapter.addFragment(2)
            adsViewAdapter.addFragment(3)
            binding.viewPagerAds.adapter = adsViewAdapter
            binding.viewPagerAds.registerOnPageChangeCallback(object :
                ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    adsViewAdapter.getCurrentFragment(position).loadAds()
                    updateUIAds(position)
                }
            })
            binding.viewPagerAds.offscreenPageLimit = 1
            binding.viewPagerAds.isUserInputEnabled = false
        }
    }

    private fun updateUIAds(position: Int) {
        binding.next.isEnabled = true
        binding.tvSkip.isEnabled = true
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn  && position == 0) {
            View.VISIBLE
        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn  && position == 1) {
            View.VISIBLE

        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn  && position == 2) {
            View.VISIBLE

        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4).isOn  && position == 3) {
            View.VISIBLE

        }
    }

    private fun initIntroAdapter() {
        val titleArray = resources.getStringArray(R.array.title_intro)
        val contentArray = resources.getStringArray(R.array.content_intro)
        val list = mutableListOf<SliderItem>()

        System.out.println("XXXXXXXX_1" + AdsIntroUtils.instance?.nativeAdsPool?.pop())
        list.add(SliderItem(R.drawable.cici))
        list.add(SliderItem(R.drawable.onb2))
//            list.add(SliderItem(0, AdsIntroUtils.instance?.nativeAdsPool?.pop()))
        list.add(SliderItem(R.drawable.onb3))
        list.add(SliderItem(R.drawable.onb4))
        reloadNativeAd()

        introAdapter.setList(list)
        binding.viewPager.adapter = introAdapter
        binding.viewPager.setPageTransformer(MarginPageTransformer(20))
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels)
                if (positionOffset == 0f) {
                    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn ) {
                        if (position == 2) {
                            binding.viewPagerAds.visibility = View.GONE
                            binding.bottomHeader.visibility = View.GONE
                        }
                        else {
                            val pos = if (position == 3) 2 else position
                            binding.titleIntro.text = titleArray[pos]
                            binding.contentIntro.text = contentArray[pos]
                            binding.next.text =
                                if (position == getLastPosition()) getString(R.string.label_get_started) else getString(
                                    R.string.label_next
                                )
                            binding.viewPagerAds.setCurrentItem(pos, false)
                            binding.viewPagerAds.visibility = View.VISIBLE
                            binding.bottomHeader.visibility = View.VISIBLE
                        }
                    }
                }
            }

            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (binding.viewPagerAds.currentItem != position) {
                    binding.viewPagerAds.setCurrentItem(position, false)  // Không dùng animation để tránh loop
                }
            }
        })
        binding.viewPager.isUserInputEnabled=false
        binding.dotsIndicator.setupWithViewPager(binding.viewPager)
        setupRoundRectIndicator()

    }
    private fun updateUI(position: Int) {
        val titleArray = resources.getStringArray(R.array.title_intro)
        val contentArray = resources.getStringArray(R.array.content_intro)

        binding.titleIntro.text = titleArray[position]
        binding.contentIntro.text = contentArray[position]

        // Kiểm tra lần đầu mở ứng dụng
        val isFirstLaunch = StorageLocal.get<Boolean>("isFirstLaunch", true)

        // Cập nhật background và text style
        when (position) {
            0 -> {
                binding.contentIntro.setTextColor(Color.parseColor("#F5EAA9"))
                binding.contentIntro.setTextSize(15F)
                binding.contentIntro.setTypeface(null, Typeface.BOLD)
            }
            1 -> {
                binding.contentIntro.setTextColor(Color.WHITE)
                binding.contentIntro.setTextSize(12F)
                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                // Ẩn hoặc hiện nút Skip tùy vào lần mở app
                if (isFirstLaunch) {
                    binding.tvSkip.visibility = View.INVISIBLE // Ẩn Skip trong lần đầu tiên
                    binding.tvSkip.isEnabled = false
                } else {
                    binding.tvSkip.visibility = View.VISIBLE // Hiện Skip cho các lần sau
                    binding.tvSkip.isEnabled = true
                }
            }
            2 -> {
                binding.contentIntro.setTextColor(Color.WHITE)
                binding.contentIntro.setTextSize(12F)
                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                if (isFirstLaunch) {
                    binding.tvSkip.visibility = View.INVISIBLE
                    binding.tvSkip.isEnabled = false
                } else {
                    binding.tvSkip.visibility = View.VISIBLE
                    binding.tvSkip.isEnabled = true
                }
            }
            3 -> {
                binding.contentIntro.setTextColor(Color.WHITE)
                binding.contentIntro.setTextSize(12F)
                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                if (isFirstLaunch) {
                    binding.tvSkip.visibility = View.INVISIBLE
                    binding.tvSkip.isEnabled = false
                } else {
                    binding.tvSkip.visibility = View.VISIBLE
                    binding.tvSkip.isEnabled = true
                }
            }
        }

        // Cập nhật text của nút "Next"
        binding.next.text =
            if (position == getLastPosition()) getString(R.string.label_get_started)
            else getString(R.string.label_next)

        // Cập nhật trạng thái quảng cáo nếu có
        updateUIAds(position)
        startCountdown()

        // Đánh dấu lần đầu mở app là đã hoàn thành
        if (isFirstLaunch && position == 3) {
            StorageLocal.put("isFirstLaunch", false) // Đánh dấu không phải lần đầu nữa
        }
    }

    //    private fun updateUI(position: Int) {
//        val titleArray = resources.getStringArray(R.array.title_intro)
//        val contentArray = resources.getStringArray(R.array.content_intro)
//
//        binding.titleIntro.text = titleArray[position]
//        binding.contentIntro.text = contentArray[position]
//
//        // Cập nhật background và text style
//        when (position) {
//            0 -> {
////                binding.tvMain.setBackgroundResource(R.drawable.img_bg_ob1)
//                binding.contentIntro.setTextColor(Color.parseColor("#F5EAA9"))
//                binding.contentIntro.setTextSize(15F)
//                binding.contentIntro.setTypeface(null, Typeface.BOLD)
//            }
//            1 -> {
////                binding.tvMain.setBackgroundResource(R.drawable.img_bg_ob2)
//                binding.contentIntro.setTextColor(Color.WHITE)
//                binding.contentIntro.setTextSize(12F)
//                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
//                binding.tvSkip.visibility=View.VISIBLE
//                binding.tvSkip.isEnabled = true
//            }
//            2 -> {
////                binding.tvMain.setBackgroundResource(R.drawable.img_bg_ob3)
//                binding.contentIntro.setTextColor(Color.WHITE)
//                binding.contentIntro.setTextSize(12F)
//                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
//                binding.tvSkip.visibility=View.VISIBLE
//                binding.tvSkip.isEnabled = true
//            }
//            3 -> {
////                binding.tvMain.setBackgroundResource(R.drawable.img_bg_ob4)
//                binding.contentIntro.setTextColor(Color.WHITE)
//                binding.contentIntro.setTextSize(12F)
//                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
//                binding.tvSkip.visibility=View.VISIBLE
//                binding.tvSkip.isEnabled = true
//            }
//        }
//
//        // Cập nhật text của nút "Next"
//        binding.next.text =
//            if (position == getLastPosition()) getString(R.string.label_get_started)
//            else getString(R.string.label_next)
//
//        // Cập nhật trạng thái quảng cáo nếu có
//        updateUIAds(position)
//        startCountdown()
//    }
    private fun getLastPosition(): Int {
        return introAdapter.dataList.size - 1;
    }

    private fun reloadNativeAd() {
        AdsIntroUtils.instance?.nativeAdsPool?.setOnPoolRefreshedListener {
            introAdapter.reloadNativeAd(position = 2)
        }
    }

    override fun initListener() {
        binding.next.setOnClickListener {
            val nextPosition = binding.viewPager.currentItem + 1
            if (nextPosition <= getLastPosition()) {
                binding.viewPager.setCurrentItem(nextPosition, true)
                VideoMakerApp.getAdEventTracker().logButtonClick(R.id.next.toString(),Contants.KEY_ONBOARDING_CLICK_NEXT,Contants.ONBOARDING)
                updateUI(nextPosition)
            } else {
                VideoMakerApp.getAdEventTracker().logButtonClick(R.id.next.toString(),Contants.KEY_ONBOARDING_CLICK_STARTED,Contants.ONBOARDING)

                gotoMain()
            }
        }

        binding.tvSkip.setOnClickListener {
            gotoMain()
        }
    }
    private fun startCountdown() {
        if (countdownTime > 0) {
//            binding.next.isEnabled = false
            object : CountDownTimer(countdownTime * 1000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    binding.next.isEnabled = false
                    binding.next.setTextColor(ContextCompat.getColor(applicationContext, R.color.text_inactive))
                    binding.next.background=getDrawable(R.drawable.background_btn_intro)
                    binding.next.text = getString(R.string.label_next) + " (${millisUntilFinished / 1000})"
                }

                override fun onFinish() {
                    binding.next.isEnabled = true
                    binding.next.background=getDrawable(R.drawable.background_btn_intro_active)
                    binding.next.setTextColor(ContextCompat.getColor(applicationContext, R.color.colorPrimary))
                    binding.next.text = if (binding.viewPager.currentItem == getLastPosition())
                        getString(R.string.label_get_started)
                    else getString(R.string.label_next)
                }
            }.start()
        } else {
            binding.next.background=getDrawable(R.drawable.background_btn_intro_active)
            binding.next.setTextColor(ContextCompat.getColor(applicationContext, R.color.colorPrimary))
            binding.next.isEnabled = true
            binding.next.text = if (binding.viewPager.currentItem == getLastPosition())
                getString(R.string.label_get_started)
            else getString(R.string.label_next)
        }
    }
    private fun gotoMain() {
        StorageLocal.put(IntroActivity::class.java.simpleName, true)
        StorageLocal.put("Key", true)
        val locate = StorageLocal.get<String>("countryLocate")
//        if (FbRemoteConfig_v2.IsV1ListCountry.contains(locate.lowercase())) {
//            openActivity(
//                HomeActivity::class.java, true
//            )
//        }else{
        openActivity(
            HomeActivityV2::class.java, true
        )
//        }
    }

    private fun setupRoundRectIndicator() {
        normalWidth = resources.getDimension(com.intuit.sdp.R.dimen._8sdp)
        checkedWidth = resources.getDimension(com.intuit.sdp.R.dimen._28sdp)
        binding.dotsIndicator.apply {
            setIndicatorStyle(IndicatorStyle.ROUND_RECT)
            setSliderGap(IndicatorUtils.dp2px(4f).toFloat())
            setSliderHeight(
                resources.getDimensionPixelOffset(com.intuit.sdp.R.dimen._8sdp).toFloat()
            )
            setSliderWidth(normalWidth, checkedWidth)
            notifyDataChanged()
        }
    }


    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();

    }
    override fun onDestroy() {
        super.onDestroy()
//        if (FbRemoteConfig.remoteConfig.isInterHome) {
//            AdMobManage.getInstance().loadPopupAds(getString(R.string.key_ads_inter_home))
//        }
    }

}