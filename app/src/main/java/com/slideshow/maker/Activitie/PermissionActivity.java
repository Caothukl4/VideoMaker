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
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.slideshow.maker.features.home.HomeActivityV2;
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

        binding.switchFileMedia.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Log.d(TAG, "onCreate: Audio switch checked");
                requestAudioPermission();
            } else {
                if (isAudioPermissionGranted(this)) {
                    showSettingsDialog("Audio & Music");
                }
            }
        });

        binding.switchNotification.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                requestNotificationPermission();
            } else {
                if (isNotificationPermissionGranted()) {
                    showSettingsDialog("Notification");
                }
            }
        });

        binding.btnContinue.setOnClickListener(v -> {
            StorageLocal.put(PermissionActivity.class.getName(), true);
            Intent intent = new Intent(this, HomeActivityV2.class);
            startActivity(intent);
        });
        ads.add(getString(R.string.AM_setting_banner));
        if (find_remoteConfig_ad(AdConfig.SETTING_BANNER).isOn()) {
            BannerAdManager_preloadLiveData.INSTANCE.preloadBanner(this, AdSize.MEDIUM_RECTANGLE,ads);

        }
        if (find_remoteConfig_ad(AdConfig.SETTING_BANNER).isOn()) {
            BannerAdManager_preloadLiveData.INSTANCE.showPreload(
                    this,
                    getString(R.string.AM_setting_banner),
                    AdSize.MEDIUM_RECTANGLE,
                    binding.adContainer4,false,true
            );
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
                .setTitle("Thu hồi quyền " + permissionName)
                .setMessage("Bạn cần vào Cài đặt để thu hồi quyền này. Bạn có muốn tiếp tục không?")
                .setPositiveButton("Đi đến Cài đặt", (dialog, which) -> openAppSettings())
                .setNegativeButton("Hủy", (dialog, which) -> {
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
                Toast.makeText(this, "Quyền Audio & Music đã được cấp!", Toast.LENGTH_SHORT).show();
                binding.switchFileMedia.setChecked(true);
            } else {
                binding.switchFileMedia.setChecked(false);
                Toast.makeText(this, "Bạn đã từ chối quyền Audio & Music!", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQUEST_CODE_NOTIFICATION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Quyền Thông báo đã được cấp!", Toast.LENGTH_SHORT).show();
                binding.switchNotification.setChecked(true);
            } else {
                binding.switchNotification.setChecked(false);
                Toast.makeText(this, "Bạn đã từ chối quyền Thông báo!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onBackPressed() {

    }
}