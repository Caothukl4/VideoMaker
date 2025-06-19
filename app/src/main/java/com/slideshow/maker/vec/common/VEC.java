package com.slideshow.maker.vec.common;

import android.app.Activity;
import android.content.Intent;

import androidx.annotation.NonNull;

public class VEC {

    public static void startActivity(@NonNull Activity sender, @NonNull Class<? extends Activity> target) {
        Intent intent = new Intent(sender, target);
        sender.startActivity(intent);
    }

}
