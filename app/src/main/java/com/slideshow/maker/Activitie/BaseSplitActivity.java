package com.slideshow.maker.Activitie;

import android.content.Context;

import com.slideshow.maker.base.MakerActivity;
import com.slideshow.maker.utils.LanguageUtils;

public class BaseSplitActivity extends MakerActivity {

    public void attachBaseContext(Context context) {
//        super.attachBaseContext(context);
        super.attachBaseContext(LanguageUtils.getInstance().setLocale(context));

    }

}

