package com.slideshow.maker.features.intro

import android.content.Intent
import android.os.Bundle
import android.os.Looper
import android.view.View
import androidx.viewpager2.widget.ViewPager2
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding1
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding2
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding3
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.eventbus.EventBusData
import com.slideshow.maker.eventbus.RxBus
import com.slideshow.maker.features.home.HomeActivity
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.model.SliderItem
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.storage.data.StorageLocal
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityIntroBinding
import com.zhpan.indicator.enums.IndicatorStyle
import com.zhpan.indicator.utils.IndicatorUtils

class IntroActivity : BaseActivity<ActivityIntroBinding, NoneViewModel>() {

    private var normalWidth: Float = 0f
    private var checkedWidth: Float = 0f

    private var introAdapter: IntroAdapter = IntroAdapter()

    override fun initView() {
//        binding.next.isEnabled = false
          binding.tvSkip.isEnabled = false
    }

    override fun initData() {
        initIntroAdapter()
        initAdapterAds()
    }

    private fun initAdapterAds() {
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn || FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn || FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn ) {
            val adsViewAdapter = AdsViewAdapter(this@IntroActivity)
            adsViewAdapter.addFragment(0)
            adsViewAdapter.addFragment(1)
            adsViewAdapter.addFragment(2)
            binding.viewPagerAds.adapter = adsViewAdapter
            binding.viewPagerAds.registerOnPageChangeCallback(object :
                ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    adsViewAdapter.getCurrentFragment(position).loadAds()
                    updateUIAds(position)
                }
            })
            binding.viewPagerAds.offscreenPageLimit = 3
            binding.viewPagerAds.isUserInputEnabled = false

//            RxBus.getDefault().subscribe(this, object : RxBus.Callback<EventBusData>() {
//                override fun onEvent(event: EventBusData?) {
//                    println("EventBusData$event")
//                    event?.let {
//                        if (event.key.equals(pRE::class.java.simpleName) && !isFinishing) {
//                            updateUIAds(binding.viewPager.currentItem)
//                        }
//                    }
//                }
//
//            });
        }
    }

    private fun updateUIAds(position: Int) {
//        var needTimeout = false
//        if (position == 0
//            && NativeUtils_PreloadOnBoarding1.instance?.native1Loaded != true
//        ) {
//            needTimeout = true
//        } else if (position == 1
//            && NativeUtils_PreloadOnBoarding1.instance?.native2Loaded != true
//        ) {
//            needTimeout = true
//        } else if (position == 2
//            && NativeUtils_PreloadOnBoarding1.instance?.native3Loaded != true
//        ) {
//            needTimeout = true
//        }
//        if (needTimeout) {
//            binding.next.isEnabled = false
//            binding.tvSkip.isEnabled = false
////            binding.next.setTextColor(Color.RED)
//            handleRelease()
//        } else {
            binding.next.isEnabled = true
            binding.tvSkip.isEnabled = true
//            binding.next.setTextColor(Color.BLACK)
//        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn  && position == 0) {
            View.VISIBLE
//            if (NativeUtils_PreloadOnBoarding1.instance?.nativeCustom1 == null) {
//                binding.viewPagerAds.visibility = View.GONE
//            } else if (NativeUtils_PreloadOnBoarding1.instance?.nativeCustom1 != null) {
//                binding.viewPagerAds.visibility =
//                    if (NativeUtils_PreloadOnBoarding1.instance?.native1Loaded == true) View.VISIBLE else View.GONE
//            }
        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn  && position == 1) {
//            if (NativeUtils_PreloadOnBoarding2.instance?.nativeCustom1 == null) {
//                binding.viewPagerAds.visibility = View.GONE
//            } else if (NativeUtils_PreloadOnBoarding2.instance?.nativeCustom1 != null) {
//                binding.viewPagerAds.visibility =
//                    if (NativeUtils_PreloadOnBoarding2.instance?.native1Loaded == true) View.VISIBLE else View.GONE
//            }
            View.VISIBLE

        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn  && position == 2) {
//            if (NativeUtils_PreloadOnBoarding3.instance?.nativeCustom1 == null) {
//                binding.viewPagerAds.visibility = View.GONE
//            } else if (NativeUtils_PreloadOnBoarding3.instance?.nativeCustom1 != null) {
//                binding.viewPagerAds.visibility =
//                    if (NativeUtils_PreloadOnBoarding3.instance?.native1Loaded == true) View.VISIBLE else View.GONE
//            }
            View.VISIBLE

        }
    }

    private fun initIntroAdapter() {
//        val introAdapter = IntroAdapter()
        val titleArray = resources.getStringArray(R.array.title_intro)
        val contentArray = resources.getStringArray(R.array.content_intro)
        val list = mutableListOf<SliderItem>()
        if (!FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn ) {
            list.add(SliderItem(R.drawable.bg_intro_four))
            list.add(SliderItem(R.drawable.bg_intro_five))
            list.add(SliderItem(R.drawable.bg_intro_six))
        } else {
            System.out.println("XXXXXXXX_1" + AdsIntroUtils.instance?.nativeAdsPool?.pop())
            list.add(SliderItem(R.drawable.bg_intro_four))
            list.add(SliderItem(R.drawable.bg_intro_five))
            list.add(SliderItem(0, AdsIntroUtils.instance?.nativeAdsPool?.pop()))
            list.add(SliderItem(R.drawable.bg_intro_six))
            reloadNativeAd()
        }
        introAdapter.setList(list)
        binding.viewPager.adapter = introAdapter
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
//                        var pos = position
//                        if (position == 3) {
//                            pos = 2
//                            AdsIntroUtils.instance?.nativeAdsPool?.refresh(1)
//                        } else if (position != 2) {
//                            pos = position
//                            AdsIntroUtils.instance?.nativeAdsPool?.refresh(1)
//                        }
//                        binding.titleIntro.text = titleArray[pos]
//                        //println("InitIntroAdapter" + contentArray[position])
//                        binding.contentIntro.text = contentArray[pos]
//                        binding.next.text =
//                            if (position == getLastPosition()) getString(R.string.label_get_started) else getString(
//                                R.string.label_next
//                            )
//                        binding.viewPagerAds.setCurrentItem(position, false)
////                        updateUIAds(pos)
//                        binding.viewPagerAds.visibility =
//                            if (position == 2) View.GONE else View.VISIBLE
                        binding.tvSkip.visibility = if (position == 2) View.GONE else View.VISIBLE
//                        binding.bottomHeader.visibility =
//                            if (position == 2) View.GONE else View.VISIBLE
                    } else {
                        binding.titleIntro.text = titleArray[position]
                        //println("InitIntroAdapter" + contentArray[position])
                        binding.contentIntro.text = contentArray[position]
                        binding.next.text =
                            if (position == getLastPosition()) getString(R.string.label_get_started) else getString(
                                R.string.label_next
                            )
                        binding.viewPagerAds.setCurrentItem(position, false)
                        updateUIAds(position)
                    }
                }
            }
        })

        binding.dotsIndicator.setupWithViewPager(binding.viewPager)
        setupRoundRectIndicator()

    }

    private fun getLastPosition(): Int {
        return introAdapter.dataList.size - 1;
    }

    private fun reloadNativeAd() {
        AdsIntroUtils.instance?.nativeAdsPool?.setOnPoolRefreshedListener {
//                list[2].nativeAd = AdsIntroUtils.instance?.nativeAdsPool?.pop()
//                introAdapter.notifyItemChanged(2)
//                introAdapter.notifyItemChanged(2, list[2])
            introAdapter.reloadNativeAd(position = 2)
        }
    }

    override fun initListener() {

        binding.next.setOnClickListener {
            if (binding.viewPager.currentItem == getLastPosition()) {
                gotoMain()
            } else {
                binding.viewPager.setCurrentItem(binding.viewPager.currentItem + 1, true)
            }
        }

        binding.tvSkip.setOnClickListener {
           gotoMain()
        }

        handleRelease()
    }

    private fun handleRelease() {
        android.os.Handler(Looper.getMainLooper()).postDelayed({
            binding.next.isEnabled = true
        }, 3000L)

        android.os.Handler(Looper.getMainLooper()).postDelayed({
           binding.tvSkip.isEnabled = true
        }, 3000L)
    }

    private fun gotoMain() {
        StorageLocal.put(IntroActivity::class.java.simpleName, true)
        val locate = StorageLocal.get<String>("countryLocate")
        if (FbRemoteConfig_v2.IsV1ListCountry.contains(locate.lowercase())) {
            openActivity(
                HomeActivity::class.java, true
            )
        }else{
            openActivity(
                HomeActivityV2::class.java, true
            )
        }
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



    override fun onDestroy() {
        super.onDestroy()
//        if (FbRemoteConfig.remoteConfig.isInterHome) {
//            AdMobManage.getInstance().loadPopupAds(getString(R.string.key_ads_inter_home))
//        }
    }
}