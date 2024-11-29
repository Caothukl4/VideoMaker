package com.slideshow.maker.dialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.triple.photo.video.maker.R

class LoadingDialogApp : DialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        isCancelable = false
        return inflater.inflate(R.layout.layout_loading_dialog_app, container, false)
    }

    override fun getTheme(): Int {
        return R.style.DialogThemeLoading
    }

    override fun onStart() {
        super.onStart()
        hideNavigationBar(dialog?.window)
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