package com.slideshow.maker.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;

import com.slideshow.maker.Activitie.MainActivity;
import com.slideshow.maker.model.MySharedPreferences;
import com.triple.photo.video.maker.R;

public class RateDialog extends Dialog implements View.OnClickListener {
    private final Activity prewedding_context;
    private final boolean prewedding_exit;
    private final ImageView[] prewedding_imageViewStars = new ImageView[5];
    private ImageView prewedding_iv_star_1;
    private ImageView prewedding_iv_star_2;
    private ImageView prewedding_iv_star_3;
    private ImageView prewedding_iv_star_4;
    private ImageView prewedding_iv_star_5;
    private LottieAnimationView prewedding_lottieAnimationView;
    private ViewGroup prewedding_ratingBar;
    private int prewedding_star_number = 0;
    private TextView prewedding_tvLater;
    private TextView prewedding_tvSubmit;

    public RateDialog(Activity activity, boolean z) {
        super(activity);
        this.prewedding_context = activity;
        this.prewedding_exit = z;
        setContentView(R.layout.smart_rate);
        prewedding_initView();
    }

    private void prewedding_initView() {
        this.prewedding_tvSubmit = (TextView) findViewById(R.id.tv_submit);
        this.prewedding_tvLater = (TextView) findViewById(R.id.tv_later);
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) findViewById(R.id.lottie);
        this.prewedding_lottieAnimationView = lottieAnimationView2;
        lottieAnimationView2.setProgress(1.0f);
        this.prewedding_ratingBar = (ViewGroup) findViewById(R.id.scaleRatingBar);
        this.prewedding_tvSubmit.setOnClickListener(this);
        this.prewedding_tvLater.setOnClickListener(this);
        this.prewedding_iv_star_1 = (ImageView) findViewById(R.id.star_1);
        this.prewedding_iv_star_2 = (ImageView) findViewById(R.id.star_2);
        this.prewedding_iv_star_3 = (ImageView) findViewById(R.id.star_3);
        this.prewedding_iv_star_4 = (ImageView) findViewById(R.id.star_4);
        this.prewedding_iv_star_5 = (ImageView) findViewById(R.id.star_5);
        this.prewedding_iv_star_1.setOnClickListener(this);
        this.prewedding_iv_star_2.setOnClickListener(this);
        this.prewedding_iv_star_3.setOnClickListener(this);
        this.prewedding_iv_star_4.setOnClickListener(this);
        this.prewedding_iv_star_5.setOnClickListener(this);
        ImageView[] prewedding_imageViewArr = this.prewedding_imageViewStars;
        prewedding_imageViewArr[0] = this.prewedding_iv_star_1;
        prewedding_imageViewArr[1] = this.prewedding_iv_star_2;
        prewedding_imageViewArr[2] = this.prewedding_iv_star_3;
        prewedding_imageViewArr[3] = this.prewedding_iv_star_4;
        prewedding_imageViewArr[4] = this.prewedding_iv_star_5;
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.tv_later) {
            if (id != R.id.tv_submit) {
                switch (id) {
                    case R.id.star_1:
                        this.prewedding_star_number = 1;
                        prewedding_setStarBar();
                        return;
                    case R.id.star_2:
                        this.prewedding_star_number = 2;
                        prewedding_setStarBar();
                        return;
                    case R.id.star_3:
                        this.prewedding_star_number = 3;
                        prewedding_setStarBar();
                        return;
                    case R.id.star_4:
                        this.prewedding_star_number = 4;
                        prewedding_setStarBar();
                        return;
                    case R.id.star_5:
                        this.prewedding_star_number = 5;
                        prewedding_setStarBar();
                        return;
                    default:
                }
            } else {
                int i = this.prewedding_star_number;
                if (i >= 4) {
                    this.prewedding_context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + this.prewedding_context.getPackageName())));
                    MySharedPreferences.getInstance(this.prewedding_context).putBoolean("rated", true);
                } else if (i > 0) {

                    this.prewedding_context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + this.prewedding_context.getPackageName())));
                    MySharedPreferences.getInstance(this.prewedding_context).putBoolean("rated", true);


                } else {
                    this.prewedding_ratingBar.startAnimation(AnimationUtils.loadAnimation(this.prewedding_context, R.anim.shake));
                }
            }
        } else if (this.prewedding_exit) {
            Activity activity = this.prewedding_context;
            if (activity instanceof MainActivity) {
                ((MainActivity) activity).prewedding_showGoodBye();
            } else {
                activity.finish();
            }
        } else {
            dismiss();
        }
    }

    private void prewedding_setStarBar() {
        int i = 0;
        while (true) {
            ImageView[] imageViewArr = this.prewedding_imageViewStars;
            if (i >= imageViewArr.length) {
                break;
            }
            if (i < this.prewedding_star_number) {
                imageViewArr[i].setImageResource(R.drawable.vb_ic_star);
            } else {
                imageViewArr[i].setImageResource(R.drawable.vb_ic_star_blur);
            }
            i++;
        }
        if (this.prewedding_star_number < 4) {
            this.prewedding_tvSubmit.setText(R.string.rating_dialog_feedback_title);
        } else {
            this.prewedding_tvSubmit.setText(R.string.rating_dialog_submit);
        }
        this.prewedding_lottieAnimationView.setProgress(((float) this.prewedding_star_number) / 5.0f);
    }
}
