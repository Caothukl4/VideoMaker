package com.slideshow.maker.listener

import android.app.AlertDialog
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.triple.photo.video.maker.R

class RatingDialogListener {

    private lateinit var r1s: ImageView
    private lateinit var r2s: ImageView
    private lateinit var r3s: ImageView
    private lateinit var r4s: ImageView
    private lateinit var r5s: ImageView
    private lateinit var submitBtn: CardView
    private lateinit var cancelBtn: CardView
    private lateinit var dialog: AlertDialog
    private var stars: MutableList<ImageView> = mutableListOf()
    private lateinit var ratingTitle: TextView
    private lateinit var ratingDescription: TextView
    private lateinit var ratingIc: ImageView
    private lateinit var richTextBox: TextView
    private val events: MutableLiveData<Boolean> = MutableLiveData()
    private val isDismiss: MutableLiveData<Boolean> = MutableLiveData()
    fun getEvent(): LiveData<Boolean> = events
    fun getIsDismiss(): LiveData<Boolean> = isDismiss

    fun initData(dialog: AlertDialog){
        this.dialog = dialog
        r1s = dialog.findViewById(R.id.one_star)
        r2s = dialog.findViewById(R.id.two_star)
        r3s = dialog.findViewById(R.id.three_star)
        r4s = dialog.findViewById(R.id.four_star)
        r5s = dialog.findViewById(R.id.five_star)
        submitBtn = dialog.findViewById(R.id.rate_btn)
        cancelBtn = dialog.findViewById(R.id.cancel_rate_btn)
        ratingDescription = dialog.findViewById(R.id.rating_description)
        ratingTitle = dialog.findViewById(R.id.rating_title)
        ratingIc = dialog.findViewById(R.id.rating_ic)
        richTextBox = dialog.findViewById(R.id.rich_textbox)
        r1s.isActivated = false
        r2s.isActivated = false
        r3s.isActivated = false
        r4s.isActivated = false
        r5s.isActivated = false
        submitBtn.isActivated = false
        submitBtn.alpha = 0.2F
        stars.add(r1s)
        stars.add(r2s)
        stars.add(r3s)
        stars.add(r4s)
        stars.add(r5s)

        initListener()
    }

    private fun initListener(){

        var select = 0

        this.cancelBtn.setOnClickListener{
            isDismiss.value = true
            dialog.dismiss()
        }
        this.submitBtn.setOnClickListener{
            if(submitBtn.isActivated){
                if(select == 4){
                    events.value = true
                }

                dialog.dismiss()
            }
        }

        this.r1s.setOnClickListener{
            select = 0
            ratingDescription.setText(R.string.text_1_star)
            ratingTitle.setText(R.string.title_1_star)
            ratingIc.setImageResource(R.drawable.ic_1_star)
            changeStar(select)
        }

        this.r2s.setOnClickListener{
            select = 1
            ratingDescription.setText(R.string.text_2_star)
            ratingTitle.setText(R.string.title_2_star)
            ratingIc.setImageResource(R.drawable.ic_2_star)
            changeStar(select)
        }

        this.r3s.setOnClickListener{
            select = 2
            ratingDescription.setText(R.string.text_3_star)
            ratingTitle.setText(R.string.title_3_star)
            ratingIc.setImageResource(R.drawable.ic_3_star)
            changeStar(select)
        }

        this.r4s.setOnClickListener{
            select = 3
            ratingDescription.setText(R.string.text_4_star)
            ratingTitle.setText(R.string.title_4_star)
            ratingIc.setImageResource(R.drawable.ic_4_star)
            changeStar(select)
        }

        this.r5s.setOnClickListener{
            select = 4
            ratingDescription.setText(R.string.text_5_star)
            ratingTitle.setText(R.string.title_5_star)
            ratingIc.setImageResource(R.drawable.ic_5_star)
            changeStar(select)
        }

    }

    private fun changeStar(select: Int){
        submitBtn.alpha = 1.0F
        submitBtn.isActivated = true
        richTextBox.visibility = View.VISIBLE
        if(stars[select].isActivated){
            submitBtn.isActivated = false
            for(i in select+1..4){
                stars[i].isActivated = false
                stars[i].setImageResource(R.drawable.ic_star)
            }
        }
        else{
            submitBtn.isActivated = true
            for(i in 0..select){
                stars[i].isActivated = true
                stars[i].setImageResource(R.drawable.ic_selected_star)
            }

        }
    }
}