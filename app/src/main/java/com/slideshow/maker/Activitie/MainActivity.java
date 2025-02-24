package com.slideshow.maker.Activitie;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.cardview.widget.CardView;

import com.google.ads.mediation.inmobi.InMobiConsent;
import com.google.android.ump.UserMessagingPlatform;
import com.inmobi.sdk.InMobiSdk;
import com.slideshow.maker._ads.AdAdmob;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.dialog.SettingDialog;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.unity3d.ads.metadata.MetaData;
import com.vungle.ads.VunglePrivacySettings;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;
import com.vungle.ads.VunglePrivacySettings;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.ads.metadata.MetaData;
import com.inmobi.sdk.InMobiSdk;
import com.google.ads.mediation.inmobi.InMobiConsent;

public class MainActivity extends BaseSplitActivity implements View.OnClickListener {
    private long prewedding_mLastClickTime = 0;
    CardView share, rate, moreApps, ll;
    private Button btnPrivacyPolicy;
    private static final String ADS_TAG = "adsTestingTAG";
    private final String[] permission = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @Override
    protected void onPause() {
        super.onPause();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_main);

        /* Open - Mediation Networks Setting Section */
        // Vungle(Liff-Off) setting
        VunglePrivacySettings.setGDPRStatus(true, "v1.0.0");
        VunglePrivacySettings.setCCPAStatus(true);

        // IronSource Consent Setting
        IronSource.setConsent(true);
        IronSource.setMetaData("do_not_sell", "true");

        // Unity Ads Consent Setting
        MetaData gdprMetaData = new MetaData(this);
        gdprMetaData.set("gdpr.consent", true);
        gdprMetaData.commit();

        MetaData ccpaMetaData = new MetaData(this);
        ccpaMetaData.set("privacy.consent", true);
        ccpaMetaData.commit();

        // Mintegral privacy setting
        // MBridgeSDK sdk = MBridgeSDKFactory.getMBridgeSDK();
        // sdk.setConsentStatus(context, MBridgeConstans.IS_SWITCH_ON);

        // MBridgeSDK mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        // mBridgeSDK.setDoNotTrackStatus(false);

        // Inmobi
        JSONObject consentObject;
        consentObject = new JSONObject();
        try {
            consentObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, true);
            consentObject.put("gdpr", "1");
        } catch (JSONException exception) {
            exception.printStackTrace();
        }

        InMobiConsent.updateGDPRConsent(consentObject);
        /* End - Mediation Networks Setting Section */

        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.FullscreenAd(this);
        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);

        this.share = (CardView) findViewById(R.id.Img_share);
        this.rate = (CardView) findViewById(R.id.Img_rate);
        this.moreApps = (CardView) findViewById(R.id.policy);

        this.share.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                shareApp();
            }
        });
        this.rate.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                rateApp();

            }
        });
        this.moreApps.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                PrivacyP();
            }
        });
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            public void uncaughtException(Thread thread, Throwable th) {
                Log.e("EXCEPTION_IN_THREAD", thread.getName() + " : " + th.getMessage());
            }
        });
        addControls();

    }

    private void addControls() {
        findViewById(R.id.ll).setOnClickListener(this);

    }

    public void onClick(View view) {
        if (view.getId() == R.id.ll) {
            if (SystemClock.elapsedRealtime() - this.prewedding_mLastClickTime >= 1000) {
                this.prewedding_mLastClickTime = SystemClock.elapsedRealtime();
                Dexter.withContext(this).withPermissions(permission).withListener(new MultiplePermissionsListener() {
                    public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {
                        if (multiplePermissionsReport.areAllPermissionsGranted()) {

                            startActivity(new Intent(MainActivity.this, SelectedPhotoActivity.class));
                        }
                        if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
                            SettingDialog.prewedding_showSettingDialog(MainActivity.this);
                        }
                    }

                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
                        permissionToken.continuePermissionRequest();
                    }
                }).withErrorListener(new PermissionRequestErrorListener() {
                    public void onError(DexterError dexterError) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), "Error occurred! ", Toast.LENGTH_SHORT).show();
                    }
                }).onSameThread().check();
            }


        }
    }

    public void rateApp() {
        String packageName = getApplicationContext().getPackageName();
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
    }

    public void shareApp() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", getResources().getString(R.string.share_app_text) + " " + getResources().getString(R.string.app_name) + getApplicationContext().getPackageName());
        startActivity(Intent.createChooser(intent, getString(R.string.share_firends)));
    }


    public void PrivacyP() {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(getResources().getString(R.string.privacy))));
    }

    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }


    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(MainActivity.this, Activity_Exit.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
        startActivity(intent);
        finish();


    }

    public void prewedding_showGoodBye() {
        MainActivity.this.startActivity(new Intent(MainActivity.this, Activity_Exit.class));
        MainActivity.this.finish();


    }


}
