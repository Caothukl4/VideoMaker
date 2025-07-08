package com.slideshow.maker.Activitie;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaScannerConnection;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker._ads.AdAdmob;
import com.slideshow.maker.model.FrameItem;
import com.slideshow.maker.model.MySharedPreferences;
import com.triple.photo.video.maker.R;

import com.slideshow.maker.helper.Config;

import java.io.File;


public class FinalActivity extends BaseSplitActivity implements View.OnClickListener {


    private Boolean prewedding_firstTime = null;
    Uri prewedding_uri = null;
    private ImageView prewedding_videoThumbnail;


    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_final);
        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.FullscreenAd(this);
        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);


        addControls();
        getDataShowVideo();
        if (getprewedding_firstTime() || !MySharedPreferences.getInstance(this).getBoolean("rated", false)) {
            showDialog();
        }


    }

    private boolean getprewedding_firstTime() {
        if (this.prewedding_firstTime == null) {
            Boolean valueOf = Boolean.valueOf(MySharedPreferences.getInstance(this).getBoolean("firstTime", true));
            this.prewedding_firstTime = valueOf;
            if (valueOf.booleanValue()) {
                MySharedPreferences.getInstance(this).putBoolean("firstTime", false);
            }
        }
        return this.prewedding_firstTime.booleanValue();
    }

    private void getDataShowVideo() {
        Uri uri2 = (Uri) getIntent().getParcelableExtra("VIDEO");
        this.prewedding_uri = uri2;
        this.prewedding_videoThumbnail.setImageBitmap(ThumbnailUtils.createVideoThumbnail(uri2.getPath(), 1));
    }

    private void addControls() {
        ImageView imageView = (ImageView) findViewById(R.id.videoView_thumbnail);
        this.prewedding_videoThumbnail = imageView;
        imageView.setOnClickListener(this);
        findViewById(R.id.btnShareMore).setOnClickListener(this);
        findViewById(R.id.btnInstagram).setOnClickListener(this);
        findViewById(R.id.btnFacebook).setOnClickListener(this);
        findViewById(R.id.btnMessenger).setOnClickListener(this);
        findViewById(R.id.btnYoutube).setOnClickListener(this);
        findViewById(R.id.btnGmail).setOnClickListener(this);
        findViewById(R.id.btnWhatsApp).setOnClickListener(this);
        findViewById(R.id.btnTwitter).setOnClickListener(this);
        findViewById(R.id.btnRate).setOnClickListener(this);
        findViewById(R.id.btn_new).setOnClickListener(this);
        findViewById(R.id.btnBackFinal).setOnClickListener(this);
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnBackFinal:
                onBackPressed();
                return;
            case R.id.btnFacebook:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.FACE);
                return;
            case R.id.btnGmail:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.GMAIL);
                return;
            case R.id.btnInstagram:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.INSTA);
                return;
            case R.id.btnMessenger:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.MESSEGER);
                return;
            case R.id.btnRate:
                showDialog();
                return;
            case R.id.btnShareMore:
                shareMore(getString(R.string.app_name_string), this.prewedding_uri.getPath());
                return;
            case R.id.btnTwitter:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.TWITTER);
                return;
            case R.id.btnWhatsApp:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.WHATSAPP);
                return;
            case R.id.btnYoutube:
                prewedding_shareVideo(getString(R.string.app_name_string), this.prewedding_uri.getPath(), Config.YOUTU);
                return;
            case R.id.btn_new:
                Intent intent = new Intent(this, VideoMakerApp.class).putExtra("my_boolean_key", true);
                startActivity(intent);
                finish();
                return;
            case R.id.videoView_thumbnail:
                Intent intent2 = new Intent(this, PlayVideoActivity.class);
                intent2.putExtra("VIDEO", this.prewedding_uri);
                startActivity(intent2);
                return;
            default:
        }
    }

    public void shareMore(final String str, String str2) {
        MediaScannerConnection.scanFile(this, new String[]{str2}, (String[]) null, new MediaScannerConnection.OnScanCompletedListener() {
            public void onScanCompleted(String str, Uri uri) {

                File file = new File(String.valueOf(uri));

                if (file.exists()) {
                    // Get a secure URI from FileProvider
                    Uri url = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".fileprovider", file);

                Log.d("share",uri + str);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("video/*");
                intent.putExtra("android.intent.extra.SUBJECT", str);
                intent.putExtra("android.intent.extra.TITLE", str);
                intent.putExtra("android.intent.extra.STREAM", url);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_DOCUMENT);
                FinalActivity finalActivity = FinalActivity.this;
                finalActivity.startActivity(Intent.createChooser(intent, finalActivity.getString(R.string.share_this)));
            }
            }
        });
    }

    public void prewedding_shareVideo(final String str, String str2, final String str3) {

        if (isPackageInstalled(this, str3)) {
            MediaScannerConnection.scanFile(this, new String[]{str2}, (String[]) null, new MediaScannerConnection.OnScanCompletedListener() {
                public void onScanCompleted(String str, Uri uri) {

                    File file = new File(String.valueOf(uri));

                    if (file.exists()) {
                        // Get a secure URI from FileProvider
                        Uri url = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".fileprovider", file);

                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("video/*");
                    intent.putExtra("android.intent.extra.SUBJECT", str);
                    intent.putExtra("android.intent.extra.TITLE", str);
                    intent.putExtra("android.intent.extra.STREAM", url);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_DOCUMENT);
                    intent.setPackage(str3);
                    FinalActivity.this.startActivity(intent);
                }
                }
            });
            return;
        }
        Toast.makeText(this, getString(R.string.app_not_install), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=" + str3));
        startActivity(intent);
    }

    @SuppressLint("WrongConstant")
    public static boolean isPackageInstalled(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 128);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private void showDialog() {

    }


    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }


}
