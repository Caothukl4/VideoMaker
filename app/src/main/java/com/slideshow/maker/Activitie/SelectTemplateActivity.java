package com.slideshow.maker.Activitie;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_BannerCallback;
import com.library.ads.code.admanager.BannerAdManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.dialog.PhotoDiscardDialogV2;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.fragment.VideoMaker_Movie.TemplateFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.MyProjectFragment;
import com.slideshow.maker.imagepickerlib.listener.OnDeleteMode;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class SelectTemplateActivity extends AppCompatActivity {

    ImageView buttonDelete;
    FrameLayout frameLayoutAds;
    private boolean isDeleteMode = false;
    private OnDeleteMode listener = null;
    FrameLayout frameLayoutAds;
    List<String> adId = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_template);
        
        findViewById(R.id.btn_back).setOnClickListener(v -> {
            onBackPressed();
        });
        ImageView iconTrash = findViewById(R.id.btn_delete);

        iconTrash.setOnClickListener(v -> {
            // Cập nhật trạng thái delete mode
            isDeleteMode = !isDeleteMode;

            // Gọi callback để update adapter
            if (listener != null) {
                listener.toogleDeleteMode(isDeleteMode);
            }

            // Cập nhật icon dựa vào trạng thái mới
            if (isDeleteMode) {
                iconTrash.setImageResource(R.drawable.deletestudio2); // Icon khi đang ở chế độ xóa
            } else {
                iconTrash.setImageResource(R.drawable.trashe); // Icon mặc định
            }
        });
        buttonDelete = findViewById(R.id.btn_delete);
        frameLayoutAds=findViewById(R.id.bannerAds);
        buttonDelete.setVisibility(View.GONE);

        if (savedInstanceState == null) {
            loadFragment(new TemplateFragment());
        }

        setupBottomNavigation();
        run_Banner(frameLayoutAds);
        }
    private void prelad()
    {
        adId.add(getString(R.string.am_template_view_banner));
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.BANNER_TEMPLATE).isOn()) {
            BannerAdManager_preloadLiveData.INSTANCE.preloadBannerAdaptive(this, adId, true, new AdLoad_BannerCallback() {
                @Override
                public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {

                }

                @Override
                public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {

                }

                @Override
                public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {

                }

                @Override
                public void onImpression(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {

                }

                @Override
                public void onClick(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdClick logAdClick) {

                }

                @Override
                public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

                }
            });
        }
    }
    private void run_Banner(FrameLayout ads) {
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.BANNER_TEMPLATE).isOn()) {
            BannerAdManager_preloadLiveData.INSTANCE.showPreload(this,getString(R.string.am_template_view_banner), AdSize.FULL_BANNER,ads,true,true);
        }
    }
    private void setupBottomNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int itemId = item.getItemId();
            if (itemId == R.id.menu_template) {
                selectedFragment = new TemplateFragment();
                buttonDelete.setVisibility(View.GONE);
            } else if (itemId == R.id.menu_my_project) {
                selectedFragment = new MyProjectFragment();
                buttonDelete.setVisibility(View.VISIBLE);
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();

        // Gán listener nếu fragment implements OnDeleteMode
        if (fragment instanceof OnDeleteMode) {
            listener = (OnDeleteMode) fragment;
        } else {
            listener = null;
        }
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
            PhotoDiscardDialogV2 photoDiscardDialog = new PhotoDiscardDialogV2(SelectTemplateActivity.this);
            Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
            photoDiscardDialog.setCancelable(false);
            photoDiscardDialog.show();
    }
}
