package com.slideshow.maker.ads

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.triple.photo.video.maker.R

class FullScreenDialogAds : DialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        isCancelable = false
        return inflater.inflate(R.layout.layout_full_screen_dialog_ads, container, false)
    }

    override fun getTheme(): Int {
        return R.style.DialogThemeAds
    }

    private var isResumed: Boolean = true
    private var adFailedToShow: Boolean = false

    override fun onStart() {
        super.onStart()
        hideNavigationBar(dialog?.window)
    }

    override fun onResume() {
        super.onResume()
        isResumed = true
        if (adFailedToShow) {
            handleShowAd()
        }
    }

    override fun onPause() {
        super.onPause()
        isResumed = false
    }

    fun handleShowAd() {
        Handler(Looper.getMainLooper()).postDelayed({
            if (isResumed) {
                FullScreenDialogManager.getInstance().showAd()
            } else {
                adFailedToShow = true
            }
        }, 1000)
    }

    @Suppress("DEPRECATION")
    private fun hideNavigationBar(window: Window?) {
        window?.let {
            val decorView: View = it.decorView
            val uiOptions =
                (View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY)
            decorView.systemUiVisibility = uiOptions
        }
    }


}