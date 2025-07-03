package com.slideshow.maker.Activitie;

import static com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.ads.mediationtestsuite.activities.HomeActivity;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.storage.data.StorageLocal;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityPermissionBinding;

import java.util.ArrayList;
import java.util.List;

public class PermissionActivity extends AppCompatActivity {
    private static final String TAG = "PermissionActivity: ";
    private static final int REQUEST_CODE_STORAGE = 1001;
    private static final int REQUEST_CODE_NOTIFICATION = 1002;
    ActivityPermissionBinding binding;
    List<String> ads;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityPermissionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ads=new ArrayList<>();
        updateSwitchState();

        binding.switchFileMedia.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                binding.switchFileMedia.setOnCheckedChangeListener(null);

                if (isChecked) {
                    if (!isAudioPermissionGranted(PermissionActivity.this)) {
                        requestAudioPermission();
                        binding.switchFileMedia.setChecked(false);
                    } else {
                        binding.switchFileMedia.setChecked(true);
                    }
                } else {
                    if (isAudioPermissionGranted(PermissionActivity.this)) {
                        showSettingsDialog("Audio & Music");
                        binding.switchFileMedia.setChecked(true);
                    } else {
                        binding.switchFileMedia.setChecked(false);
                    }
                }
                binding.switchFileMedia.setOnCheckedChangeListener(this);
            }
        });


        binding.switchNotification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                binding.switchNotification.setOnCheckedChangeListener(null);

                if (isChecked) {
                    if (!isNotificationPermissionGranted()) {
                        requestNotificationPermission();
                        binding.switchNotification.setChecked(false);
                    } else {
                        binding.switchNotification.setChecked(true);
                    }
                } else {
                    if (isNotificationPermissionGranted()) {
                        showSettingsDialog("Notification");
                        binding.switchNotification.setChecked(true);
                    } else {
                        binding.switchNotification.setChecked(false);
                    }
                }

                binding.switchNotification.setOnCheckedChangeListener(this);
            }
        });


        binding.btnContinue.setOnClickListener(v -> {
            StorageLocal.put(PermissionActivity.class.getName(), true);
            Intent intent = new Intent(this, HomeActivityV2.class);
            startActivity(intent);
        });

        if (find_remoteConfig_ad(AdConfig.SETTING_BANNER).isOn()) {
            NativeAdManager_preloadLiveData.INSTANCE.showAdsHighNomal(
                    this,
                    findViewById(R.id.adContainer4),
                    NativeAdManager.NativeAdType.NORMAL,
                    Config_ad.nativeAdPropertiesDefault,
                    getString(R.string.permission_native_high),
                    getString(R.string.permission_native), new AdLoad_NativeCallback()  {
                        @Override
                        public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

                        }

                        @Override
                        public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {

                        }

                        @Override
                        public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {

                        }

                        @Override
                        public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {

                        }

                        @Override
                        public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {

                        }});
        }
        hideUI();
    }
    private void updateSwitchState() {
        binding.switchFileMedia.setChecked(isAudioPermissionGranted(this));
        binding.switchNotification.setChecked(isNotificationPermissionGranted());
    }


    public static boolean isAudioPermissionGranted(Context context) {
        Log.d(TAG, "isAudioPermissionGranted: ");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_AUDIO)
                    == PackageManager.PERMISSION_GRANTED;
        } else {
            return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED&&ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED;
        }
    }

    public static boolean areMediaPermissionsGranted(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return true;
        } else {
            return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
        }
    }



    private boolean isNotificationPermissionGranted() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Log.d(TAG, "isNotificationPermissionGranted: ");
            return ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    == PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    private void requestAudioPermission() {
        if (!isAudioPermissionGranted(this)) {
            Log.d(TAG, "requestAudioPermission: ");
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_MEDIA_AUDIO}, REQUEST_CODE_STORAGE);
            } else {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,Manifest.permission.WRITE_EXTERNAL_STORAGE
                        }, REQUEST_CODE_STORAGE);
            }
        }
    }

    private void requestNotificationPermission() {
        Log.d(TAG, "requestNotificationPermission: ");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !isNotificationPermissionGranted()) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQUEST_CODE_NOTIFICATION);
        }
    }


    private void showSettingsDialog(String permissionName) {
        new AlertDialog.Builder(this)
                .setTitle(getString(R.string.dialog_permission_title, permissionName))
                .setMessage(getString(R.string.dialog_permission_message))
                .setPositiveButton(getString(R.string.dialog_go_to_settings), (dialog, which) -> openAppSettings())
                .setNegativeButton(getString(R.string.dialog_cancel), (dialog, which) -> {
                    if (permissionName.equals("Audio & Music")) {
                        binding.switchFileMedia.setChecked(true);
                    } else {
                        binding.switchNotification.setChecked(true);
                    }
                })
                .show();
    }

    private void openAppSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivity(intent);
    }

    void hideUI()
    {
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CODE_STORAGE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, getString(R.string.permission_granted_audio), Toast.LENGTH_SHORT).show();
                binding.switchFileMedia.setChecked(true);
            } else {
                binding.switchFileMedia.setChecked(false);
                Toast.makeText(this, getString(R.string.permission_denied_audio), Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQUEST_CODE_NOTIFICATION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, getString(R.string.permission_granted_notification), Toast.LENGTH_SHORT).show();
                binding.switchNotification.setChecked(true);
            } else {
                binding.switchNotification.setChecked(false);
                Toast.makeText(this, getString(R.string.permission_granted_audio), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onBackPressed() {

    }
}