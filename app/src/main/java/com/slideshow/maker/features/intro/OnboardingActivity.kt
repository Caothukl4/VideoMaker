package com.slideshow.maker.features.intro

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.viewpager2.widget.ViewPager2
import com.google.android.gms.ads.AdSize
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.slideshow.maker.Activitie.PermissionActivity
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.Contants
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityOnboardingBinding

class OnboardingActivity : BaseActivity<ActivityOnboardingBinding, NoneViewModel>() {
    private lateinit var nextButton: TextView
    private lateinit var viewPager: ViewPager2
    private var countdownTime: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        initUI()
    }

    private fun initUI() {
        val list = listOf(R.drawable.cici, R.drawable.onb2, R.drawable.onb3, R.drawable.onb4)
        nextButton = binding.nextbtn
        viewPager = binding.viewPager
        val tabLayout = binding.tabLayout

        val adapter = ViewPagerCustomAdapter(list, this)
        viewPager.adapter = adapter
        viewPager.isUserInputEnabled = false

        TabLayoutMediator(tabLayout, viewPager) { _, _ -> }.attach()
        tabLayout.setOnTouchListener { _, _ -> true }

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateUI(position, adapter.itemCount)
            }
        })
    }

    private fun updateUI(position: Int, maxPage: Int) {
        val titleArray = resources.getStringArray(R.array.title_intro)
        val contentArray = resources.getStringArray(R.array.content_intro)

        if (position < titleArray.size) {
            binding.titleIntro.text = titleArray[position]
            binding.contentIntro.text = contentArray[position]
        }

        binding.contentIntro.apply {
            setTextColor(Color.parseColor("#F5EAA9"))
            textSize = 15f
            setTypeface(null, Typeface.BOLD)
        }

        val adContainer = findViewById<FrameLayout>(R.id.adContainer)
        val adContainerItem = findViewById<LinearLayout>(R.id.adContainer_item)
        val imageView = findViewById<ImageView>(R.id.imageView)

        nextButton.visibility = View.VISIBLE
        binding.tabLayout.visibility = View.VISIBLE
        adContainer.visibility = View.VISIBLE
        adContainerItem.visibility = View.GONE
        imageView.visibility = View.VISIBLE

        val adKey = when (position) {
            0 -> getString(R.string.key_ads_banner_onboard_1)
            1 -> getString(R.string.key_ads_banner_onboard_2)
            2 -> getString(R.string.key_ads_banner_onboard_3)
            else -> getString(R.string.key_ads_banner_onboard_4)
        }
        showAd(adKey)

        when (position) {
            0, 1, 2 -> {
                nextButton.text = getString(R.string.next)
                nextButton.setOnClickListener {
                    if (viewPager.currentItem < maxPage - 1) {
                        viewPager.setCurrentItem(viewPager.currentItem + 1, true)
                    }
                }
            }

            3 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn) {
                    nextButton.visibility = View.GONE
                    binding.tabLayout.visibility = View.GONE
                    adContainer.visibility = View.GONE
                    imageView.visibility = View.GONE
                    adContainerItem.visibility = View.VISIBLE

                    Handler(Looper.getMainLooper()).postDelayed({
                        if (viewPager.currentItem < maxPage - 1) {
                            viewPager.setCurrentItem(viewPager.currentItem + 1, true)
                        }
                    }, (countdownTime.coerceAtLeast(3)) * 1000L)
                } else {
                    nextButton.text = getString(R.string.label_get_started)
                    nextButton.setOnClickListener { goNextActivity() }
                }
            }

            else -> {
                nextButton.text = getString(R.string.label_get_started)
                nextButton.setOnClickListener { goNextActivity() }
            }
        }
    }

    private fun showAd(adId: String) {
        val adConfig = when (adId) {
            getString(R.string.key_ads_banner_onboard_1) -> FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING_1)
            getString(R.string.key_ads_banner_onboard_2) -> FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING_2)
            getString(R.string.key_ads_banner_onboard_3) -> FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING_3)
            getString(R.string.key_ads_banner_onboard_4) -> FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING_4)
            else -> null
        }

        if (adConfig?.isOn == true) {
            val adContainer = findViewById<FrameLayout>(R.id.adContainer)
            adContainer.post {
                BannerAdManager_preloadLiveData.showPreload(
                    this,
                    adId,
                    AdSize.MEDIUM_RECTANGLE,
                    adContainer,
                    false,
                    reload = true
                )
            }
        }
    }


    private fun goNextActivity() {
        StorageLocal.put(OnboardingActivity::class.java.simpleName, true)
        StorageLocal.put("Key", true)

        val permissionGranted = StorageLocal.get(PermissionActivity::class.java.name, false)
        val nextActivity = if (permissionGranted) HomeActivityV2::class.java else PermissionActivity::class.java

        openActivity(nextActivity, true)
    }

    override fun initData() {}
    override fun initListener() {}

    override fun initView() {
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                )
        window.statusBarColor = Color.TRANSPARENT
    }

    override fun onBackPressed() {
        super.onBackPressed()
    }
}
