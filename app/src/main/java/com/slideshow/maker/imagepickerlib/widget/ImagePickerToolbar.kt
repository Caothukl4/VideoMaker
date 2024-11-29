/*
 * Copyright (C) 2023 Image Picker
 * Author: Nguyen Hoang Lam <hoanglamvn90@gmail.com>
 */

package com.slideshow.maker.imagepickerlib.widget

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.util.AttributeSet
import android.util.Log
import android.view.View
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.slideshow.maker.Activitie.MovieActivity
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.features.home.HomeActivity
import com.slideshow.maker.imagepickerlib.model.ImagePickerConfig
import com.slideshow.maker.imagepickerlib.ui.imagepicker.FolderFragment
import com.slideshow.maker.utils.LanguageUtils
import com.triple.photo.video.maker.R

class ImagePickerToolbar : RelativeLayout {

    private var config: ImagePickerConfig? = null
    private lateinit var titleText: TextView
    private lateinit var doneText: TextView
    private lateinit var backImage: AppCompatImageView
    private lateinit var cameraImage: AppCompatImageView
    private lateinit var selectAllImage: AppCompatImageView
    private lateinit var unselectAllImage: AppCompatImageView
    private lateinit var selec: AppCompatImageView
    private var isAlbumView: Boolean = false



    constructor(context: Context) : super(context) {
        init(context)
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init(context)
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(
        context,
        attrs,
        defStyleAttr
    ) {
        init(context)
    }
    // Thêm các phương thức để cập nhật trạng thái toolbar
    fun updateToolbarForAlbumMode() {
        titleText.text = "All Media" // Cập nhật tiêu đề hoặc các thuộc tính khác của toolbar nếu cần
        // Thực hiện các cập nhật khác cho toolbar ở chế độ album
    }

    fun updateToolbarForNormalMode() {
        titleText.text = "All Media" // Cập nhật tiêu đề hoặc các thuộc tính khác của toolbar nếu cần
        // Thực hiện các cập nhật khác cho toolbar ở chế độ hiển thị tất cả ảnh
    }


    private fun init(context: Context) {
        View.inflate(context, R.layout.imagepicker_toolbar, this)
        if (isInEditMode) {
            return
        }
        titleText = findViewById(R.id.text_toolbar_title)
        doneText = findViewById(R.id.text_toolbar_done)
        backImage = findViewById(R.id.image_toolbar_back)
        cameraImage = findViewById(R.id.image_toolbar_camera)
        selectAllImage = findViewById(R.id.image_toolbar_select_all)
        unselectAllImage = findViewById(R.id.image_toolbar_unselect_all)
        selec = findViewById(R.id.image_eva_arrow_up_fill)

        // Thêm biến trạng thái
        selec.setOnClickListener {
            // Kiểm tra nếu config không phải null
            config?.let {
                val fragmentManager = (context as? FragmentActivity)?.supportFragmentManager
                if (fragmentManager != null) {
                    if (!isAlbumView) {
                        // Nếu chưa ở chế độ album, chuyển sang chế độ album
                        val initialFragment: Fragment = FolderFragment.newInstance(it.folderGridCount)

                        fragmentManager.beginTransaction()
                            .replace(R.id.fragmentContainer, initialFragment)
                            .addToBackStack(null) // Thêm vào back stack để có thể quay lại
                            .commit()


                        isAlbumView = true // Cập nhật trạng thái sang true khi chuyển sang chế độ album

                        // Cập nhật trạng thái toolbar nếu cần
                        updateToolbarForAlbumMode()
                        backImage.setOnClickListener {
                            if (context is Activity) {
                                (context as Activity).finish()
                            }

                        }// Thêm phương thức cập nhật toolbar cho chế độ album
                    } else {
                        // Nếu đã ở chế độ album, trở về chế độ hiển thị tất cả ảnh
                        fragmentManager.popBackStack()
                        // Quay lại Fragment trước đó
                        isAlbumView = false // Cập nhật trạng thái về false khi quay lại hiển thị ảnh

                        // Cập nhật trạng thái toolbar nếu cần
                        updateToolbarForNormalMode()
                        backImage.setOnClickListener {

                            if (context is Activity) {
                                (context as Activity).finish()
                            }
                        }// Thêm phương thức cập nhật toolbar cho chế độ hiển thị ảnh

                    }
                } else {
                    Log.e("ImagePickerToolbar", "Context is not a FragmentActivity")
                }
            }
        }



    }



        fun setConfig(config: ImagePickerConfig) {
        this.config = config

        setBackgroundColor(Color.parseColor(config.customColor!!.toolbar))

        titleText.apply {
            text = if (config.isFolderMode) config.folderTitle else config.imageTitle
            setTextColor(Color.parseColor(config.customColor!!.toolbarTitle))
        }

        doneText.apply {
            text = config.doneButtonTitle
            setTextColor(Color.parseColor(config.customColor!!.doneButtonTitle))
            visibility = if (config.isAlwaysShowDoneButton) View.VISIBLE else View.GONE

        }







        cameraImage.apply {
            setResourceAndColor(
                config.customDrawable!!.cameraIcon,
                R.drawable.imagepicker_ic_camera,
                config.customColor!!.toolbarIcon!!
            )
            visibility = if (config.isShowCamera) View.VISIBLE else View.GONE
        }
    }

    fun setTitle(title: String?) {
        titleText.text = title
    }

    fun showDoneButton(isShow: Boolean) {
        doneText.visibility = if (isShow) View.VISIBLE else View.GONE
//        doneText.visibility = View.GONE
    }

    fun showSelectAllButton() {
        selectAllImage.visibility = View.VISIBLE
    }

    fun hideSelectAllButton() {
        selectAllImage.visibility = View.GONE
    }

    fun showUnselectAllButton() {
        unselectAllImage.visibility = View.VISIBLE
    }

    fun hideUnselectAllButton() {
        unselectAllImage.visibility = View.GONE
    }

    fun hideSelectButtons() {
        selectAllImage.visibility = View.GONE
        unselectAllImage.visibility = View.GONE
    }

    fun setOnBackClickListener(clickListener: OnClickListener) {
        backImage.setOnClickListener(clickListener)
    }

    fun setOnSelectAllClickListener(clickListener: OnClickListener) {
        selectAllImage.setOnClickListener(clickListener)
    }

    fun setOnUnselectAllClickListener(clickListener: OnClickListener) {
        unselectAllImage.setOnClickListener(clickListener)
    }

    fun setOnCameraClickListener(clickListener: OnClickListener) {
        cameraImage.setOnClickListener(clickListener)
    }

    fun setOnDoneClickListener(clickListener: OnClickListener) {
        unselectAllImage.setOnClickListener(clickListener)

    }

}



fun AppCompatImageView.setResourceAndColor(iconResId: Int, defaultIconResId: Int, color: String) {
    this.setImageResource(if (iconResId == 0) defaultIconResId else iconResId)
    if (iconResId != 0) this.clearColorFilter()
    else this.setColorFilter(Color.parseColor(color))

}