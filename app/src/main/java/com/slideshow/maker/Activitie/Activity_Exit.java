package com.slideshow.maker.Activitie;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;

import com.slideshow.maker._ads.AdAdmob;
import com.triple.photo.video.maker.R;


public class Activity_Exit extends Activity {
    Button prewedding_cancelbtn, prewedding_exitbtn;
    Dialog prewedding_goBackDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.calculator_exit);
        prewedding_cancelbtn = findViewById(R.id.cancelbtn);
        prewedding_exitbtn = findViewById(R.id.exitbtn);

        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.FullscreenAd(this);
        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);
        prewedding_cancelbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(Activity_Exit.this, MainActivity.class));

            }
        });
        prewedding_exitbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                prewedding_ratedialog();
            }
        });
    }

    public void prewedding_ratedialog() {
        prewedding_goBackDialog = new Dialog(Activity_Exit.this);
        prewedding_goBackDialog.requestWindowFeature(1);
        prewedding_goBackDialog.setContentView(R.layout.dialog_rate);
        prewedding_goBackDialog.setCancelable(false);
        prewedding_goBackDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        (prewedding_goBackDialog.findViewById(R.id.nothanks)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                prewedding_goBackDialog.dismiss();
                finishAffinity();
            }
        });
        ((Button) prewedding_goBackDialog.findViewById(R.id.ratebtn)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + getPackageName())));

                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
                }
            }
        });
        prewedding_goBackDialog.show();
    }

    @Override
    public void onBackPressed() {
        prewedding_ratedialog();
    }
}