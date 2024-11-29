package com.slideshow.maker.ads


import android.content.Context
import android.view.LayoutInflater
import android.view.Window
import androidx.appcompat.app.AlertDialog
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.DialogAdsLoadingBinding

class LoadingAdsDialog(val context: Context) {

    private val binding by lazy {
        DialogAdsLoadingBinding.inflate(LayoutInflater.from(context))
    }

    private val dialog: AlertDialog by lazy {
        AlertDialog.Builder(context, R.style.dialog_loading_ads).setView(binding.root).create()
    }

    init {
        dialog.window?.requestFeature(Window.FEATURE_NO_TITLE)
    }

    private fun setCancelOutside(isCancel: Boolean? = true) {
        isCancel?.let { dialog.setCancelable(it) }
        isCancel?.let { dialog.setCanceledOnTouchOutside(it) }
    }

    private fun isShowing(): Boolean {
        return dialog.isShowing
    }

    fun hide() {
        try {
            if (isShowing()) dialog.dismiss()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun show() {
        try {
            if (!dialog.isShowing) {
                setCancelOutside(false)
                dialog.dismiss()
                dialog.show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

