package com.slideshow.maker.features.intro

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.gms.ads.AdSize
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.analyticsManager.AdEventTracker.logButtonClick
import com.library.ads.code.admanager_v1_9.analyticsManager.AdEventTracker.logCustomEvent
import com.slideshow.maker.Activitie.PermissionActivity
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.splash.SplashActivity
import com.slideshow.maker.model.SliderItem
import com.slideshow.maker.storage.data.StorageLocal
import com.triple.photo.video.maker.BuildConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityOnboardingBinding

class OnboardingActivity : BaseActivity<ActivityOnboardingBinding, NoneViewModel>() {
    private lateinit var nextButton: TextView
    private lateinit var viewPager: ViewPager2
    private var countdownTime: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        countdownTime = SplashActivity.AppConfig.countdownTime
        initUI()
    }

        private fun initUI() {
            // Danh sách hình ảnh, có thể sử dụng drawable resources hoặc URL
            val list = listOf(
                R.drawable.cici,
                R.drawable.onb2,
                R.drawable.onb3,
                R.drawable.onb4
            )

            nextButton = binding.nextbtn
            viewPager = binding.viewPager
            val tabLayout = binding.tabLayout


            val adsViewAdapter = ViewPagerCustomAdapter(list, this)
            viewPager.adapter = adsViewAdapter
            // Liên kết TabLayout với ViewPager2
            TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            }.attach()
            tabLayout.isEnabled = false
            TabLayoutMediator(
                tabLayout, viewPager
            ) { tab: TabLayout.Tab, position: Int ->
                tab.view.isClickable = false
            }.attach()

            tabLayout.setOnTouchListener { _, _ -> true }
            viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageScrolled(
                    position: Int,
                    positionOffset: Float,
                    positionOffsetPixels: Int
                ) {
                    // Gọi khi người dùng đang vuốt giữa các trang
                }

                override fun onPageSelected(position: Int) {

                    val titleArray = resources.getStringArray(R.array.title_intro)
                    val contentArray = resources.getStringArray(R.array.content_intro)

                    if (position < titleArray.size && position < contentArray.size) {
                        binding.titleIntro.text = titleArray[position]
                        binding.contentIntro.text = contentArray[position]
                    }

                    viewPager.setUserInputEnabled(false)

                    nextButton.visibility = View.VISIBLE
                    tabLayout.visibility = View.VISIBLE
                    findViewById<FrameLayout>(R.id.adContainer).visibility = View.VISIBLE
                    findViewById<LinearLayout>(R.id.adContainer_item).visibility = View.GONE
                    findViewById<ImageView>(R.id.imageView).visibility = View.VISIBLE
                    nextButton.text = getString(R.string.next)


                    nextButton.setOnClickListener {
                        logButtonClick(
                            nextButton.toString(),
                            "nextButton",
                            OnboardingActivity::class.java.simpleName
                        )

                        val currentItem = viewPager.currentItem
                        if (currentItem < adsViewAdapter.itemCount - 1) {
                            viewPager.setCurrentItem(
                                currentItem + 1,
                                true
                            ) // Chuyển sang trang tiếp theo
                        }
                        logCustomEvent("onboarding_click_next", null)
                    }
                    // Gọi khi một trang mới đã được chọn
                    when (position) {
                        0 -> {
                            binding.contentIntro.setTextColor(Color.parseColor("#F5EAA9"))
                            binding.contentIntro.setTextSize(15F)
                            binding.contentIntro.setTypeface(null, Typeface.BOLD)
                            CountDown(nextButton, getString(R.string.next))
                            Log.d("call_ob", "ob goij 1")
                        }

                        1 -> {
                            binding.contentIntro.setTextColor(Color.WHITE)
                            binding.contentIntro.setTextSize(12F)
                            binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                            CountDown(nextButton, getString(R.string.next))
                            showAd(getString(R.string.key_ads_banner_onboard_2))
                            Log.d("call_ob", "ob goij 2")

                        }

                        2 -> {
                            binding.contentIntro.setTextColor(Color.WHITE)
                            binding.contentIntro.setTextSize(12F)
                            binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                            CountDown(nextButton, getString(R.string.next))
                            showAd(getString(R.string.key_ads_banner_onboard_3))
                            Log.d("call_ob", "ob goij 2")

                        }


                        3 -> {
                            Log.d("call_ob", "ob goij 3")

                            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn) {
                                nextButton.visibility = View.GONE
                                tabLayout.visibility = View.GONE
                                findViewById<FrameLayout>(R.id.adContainer).visibility = View.GONE
                                findViewById<ImageView>(R.id.imageView).visibility = View.GONE
                                findViewById<LinearLayout>(R.id.adContainer_item).visibility = View.VISIBLE
                                Handler(Looper.getMainLooper()).postDelayed({
                                    if (viewPager.currentItem < (viewPager.adapter?.itemCount ?: 0) - 1) {
                                        viewPager.currentItem++
                                    }
                                }, ((countdownTime?.coerceAtLeast(3)) ?: 3) * 1000L)
                            } else {
                                binding.contentIntro.setTextColor(Color.WHITE)
                                binding.contentIntro.setTextSize(12F)
                                binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                                Log.d("call_ob", "ob goij 4")
                                showAd(getString(R.string.key_ads_banner_onboard_4))
                                nextButton.text = getString(R.string.label_get_started)
                                CountDown(nextButton, getString(R.string.label_get_started))


                                nextButton.setOnClickListener(null)
                                nextButton.setOnClickListener {

                                    logButtonClick(
                                        nextButton.toString(),
                                        "nextButton",
                                        OnboardingActivity::class.java.simpleName
                                    )
                                    gonextActivity()
                                }
                            }
                        }

                        4 -> {
                            binding.contentIntro.setTextColor(Color.WHITE)
                            binding.contentIntro.setTextSize(12F)
                            binding.contentIntro.setTypeface(null, Typeface.NORMAL)
                            Log.d("call_ob", "ob goij 4")
                            showAd(getString(R.string.key_ads_banner_onboard_4))
                            nextButton.text = getString(R.string.label_get_started)
                            CountDown(nextButton, getString(R.string.label_get_started))


                            nextButton.setOnClickListener(null)
                            nextButton.setOnClickListener {

                                logButtonClick(
                                    nextButton.toString(),
                                    "nextButton",
                                    OnboardingActivity::class.java.simpleName
                                )
                                gonextActivity()
                            }
                        }

                        else -> {
                            findViewById<FrameLayout>(R.id.adContainer).visibility = View.GONE
                        }
                    }
                }
            })
            showAd(getString(R.string.key_ads_banner_onboard_1))
        }


    override fun initData() {
    }

    override fun initListener() {

    }




    override fun initView() {
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                )
        window.statusBarColor = Color.TRANSPARENT
    }

    fun gonextActivity() {
            StorageLocal.put(OnboardingActivity::class.java.simpleName, true)
            StorageLocal.put("Key", true)
            val locate = StorageLocal.get<String>("countryLocate")
            val per =StorageLocal.get(PermissionActivity::class.java.name, false)
            if(per){
                openActivity(
                    HomeActivityV2::class.java, true
                )
            }else{
                openActivity(
                    PermissionActivity::class.java, true
                )
            }
    }

    fun showAd(adId: String) {
        var adconfig = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1)
        when (adId) {
            getString(R.string.key_ads_banner_onboard_1) -> {
                adconfig =
                    FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1)

            }

            getString(R.string.key_ads_banner_onboard_2) -> {

                adconfig =
                    FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2)


            }

            getString(R.string.key_ads_banner_onboard_3) -> {

                adconfig =
                    FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3)
            }

            getString(R.string.key_ads_banner_onboard_4) -> {

                adconfig =
                    FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4)
            }
        }
        if (!adconfig.isOn) return;
        BannerAdManager_preloadLiveData.showPreload(
            this,
            adId,
            AdSize.MEDIUM_RECTANGLE,
            findViewById(R.id.adContainer),false, reload = true
        )
    }

    private fun CountDown(textUpdate: TextView, text: String) {
        textUpdate.isEnabled = false
        textUpdate.setTextColor(ContextCompat.getColor(applicationContext, R.color.text_inactive))
        textUpdate.background = getDrawable(R.drawable.background_btn_intro)
        object : CountDownTimer((countdownTime ?: 3) * 1000L, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                // Tính số giây còn lại
                val secondsLeft = (millisUntilFinished / 1000).toInt()
                textUpdate.text = text + " (" + (secondsLeft + 1).toString() + ")"
                // Cập nhật UI hoặc log
            }

            override fun onFinish() {
                textUpdate.background = getDrawable(R.drawable.background_btn_intro_active)
                textUpdate.setTextColor(ContextCompat.getColor(applicationContext, R.color.colorPrimary))
                textUpdate.text = text
                textUpdate.isEnabled = true
                if (countdownTime != null) {
                    Log.d(
                        "DEBUG",
                        "About to performClick on nextButton in ${this@OnboardingActivity::class.java.simpleName}"
                    )
                    viewPager.setUserInputEnabled(true)

//                    nextButton.performClick()

                }
            }
        }.start()
    }

    override fun onBackPressed() {

    }
}