package com.slideshow.maker.Activitie;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.adaper.MusicsAdapter;

import com.slideshow.maker.model.MusicFile;
import com.slideshow.maker.remotev2.Config_ad;
import com.triple.photo.video.maker.R;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class DefaultMusicActivity extends AppCompatActivity {

    private RecyclerView rcvDefaultMusic;
    private MusicsAdapter musicsAdapter;
    private List<MusicFile> musicList;
    private TextView txtTypeDefault;
    private TextView btnFinish;
    ImageView btnBack;
    private String selectedCountry = "general"; // Mặc định
    private String category = "trending"; // Mặc định
    private String selectedMusicName = null;
    private String selectedMusicPath = null;
    private String getCurrentScreen="DefaultMusicScreen";
    private String currentScreen="DefaultMusicScreen";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_default_music);
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rcvDefaultMusic = findViewById(R.id.rcvDefaultMusic);
        txtTypeDefault = findViewById(R.id.txtTypeDefault);
        btnFinish = findViewById(R.id.btnFinish);
        btnBack=findViewById(R.id.btnBack);
        selectedCountry = getIntent().getStringExtra("SELECTED_COUNTRY");
        category = getIntent().getStringExtra("CATEGORY");

        txtTypeDefault.setText(category);

        musicList = new ArrayList<>();
        musicsAdapter = new MusicsAdapter(this, musicList, new MusicsAdapter.MusicAdapterListener() {
            @Override
            public void onMusicSelected(String name, String path) {
                saveSelectedMusic(name, path);

            }
        });

        btnFinish.setOnClickListener(v -> {
            if (selectedMusicName != null && selectedMusicPath != null) {
                sendSelectedMusic();
                musicsAdapter.stopMusic();// Gửi nhạc đã chọn về MusicFragment
            }
        });
        btnBack.setOnClickListener(v->{
            musicsAdapter.stopMusic();
            finish();
        });
        rcvDefaultMusic.setLayoutManager(new LinearLayoutManager(this));
        rcvDefaultMusic.setAdapter(musicsAdapter);
        txtTypeDefault.setText(capitalizeWords(category));


        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn()) {
            Config_ad adConfig = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.HOME_NATIVE);

            NativeAdManager.NativeAdProperties nativeAdProperties = new NativeAdManager.NativeAdProperties(
                    adConfig.getCtaColor(),
                    adConfig.getBackGroundColor(),
                    adConfig.getTextContentColor(),
                    adConfig.getTextCTAColor()
            );

            List<String> adUnitIdsNative = new ArrayList<>();

            if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.LIST_MUSIC_NATIVE).isOn()) {
                NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                        this,
                        findViewById(R.id.bannerAds),
                        adConfig.getLayoutTemplate(),
                        nativeAdProperties,
                        getString(R.string.AM_list_music_native),
                        new AdLoad_NativeCallback() {
                            @Override
                            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

                                VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"native",logAdRequested.getAdType(),currentScreen);
                            }

                            @Override
                            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                                VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"native", logAdImpression.getRevenue(), logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);
                                VideoMakerApp.getRoasManager().addAdImpression("native");

                            }

                            @Override
                            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                                VideoMakerApp.getRoasManager().addAdRevenue("native",logAdRevenue.getRevenue());

                                VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"native",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);

                            }

                            @Override
                            public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                                VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"native",logAdLoaded.getAdType(),currentScreen);


                            }

                            @Override
                            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                                VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"native",logAdLoadFailure.getAdType(),currentScreen, logAdLoadFailure.getErrorCode(), logAdLoadFailure.getErrorMessage());


                            }

                            @Override
                            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                                VideoMakerApp.getRoasManager().addAdClick("native");
                                VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"native",logAdClick.getAdType(),currentScreen);

                            }


                        }
                );
            }
        }

        loadMusicFilesFromRaw();
    }

    private void saveSelectedMusic(String musicName, String musicPath) {
        selectedMusicName = musicName;
        selectedMusicPath = musicPath;
    }

    private void sendSelectedMusic() {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("SELECTED_MUSIC_NAME", selectedMusicName);
        resultIntent.putExtra("SELECTED_MUSIC_PATH", selectedMusicPath);
        setResult(Activity.RESULT_OK, resultIntent);
        finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
        VideoMakerApp.getRoasManager().sendSessionReport();
    }

    private void loadMusicFilesFromRaw() {
        musicList.clear();
        Field[] fields = R.raw.class.getFields(); // Lấy danh sách file trong raw

        for (Field field : fields) {
            try {
                String fileName = field.getName(); // Lấy tên file (không có phần mở rộng)

                // Kiểm tra nếu file không theo định dạng `country_category_` thì bỏ qua
                if (!fileName.matches("^[a-zA-Z]+_[a-zA-Z]+_.*$")) {
                    continue;
                }

                // Nếu category = "all", hiển thị tất cả nhạc có format `country_category_`
                if (category.equals("all")) {
                    musicList.add(createMusicFile(fileName));
                    continue;
                }

                // Nếu `selectedCountry = "general"`, hiển thị tất cả các bài hát có category tương ứng
                if (selectedCountry.equals("general")) {
                    if (fileName.contains("_" + category + "_")) {
                        musicList.add(createMusicFile(fileName));
                    }
                }
                // Nếu không, chỉ hiển thị bài hát của quốc gia và category tương ứng
                else if (fileName.startsWith(selectedCountry + "_" + category + "_")) {
                    musicList.add(createMusicFile(fileName));
                }

            } catch (Exception e) {
                Log.e("MusicLoader", "Lỗi khi đọc file nhạc từ raw: " + e.getMessage());
            }
        }

        musicsAdapter.notifyDataSetChanged();
    }

    private MusicFile createMusicFile(String fileName) {
        String displayName = extractDisplayName(fileName);
        Uri musicUri = Uri.parse("android.resource://" + getPackageName() + "/raw/" + fileName);
        return new MusicFile(displayName, musicUri.toString());
    }

    private String extractDisplayName(String fileName) {
        // Nếu `category = "all"` hoặc `selectedCountry = "general"`, loại bỏ cả phần `country_category_`
        if (category.equals("all") || selectedCountry.equals("general")) {
            String[] parts = fileName.split("_", 3);
            if (parts.length > 2) {
                return capitalizeWords(parts[2].replace("_", " "));
            }
            return capitalizeWords(fileName.replace("_", " "));
        }

        // Loại bỏ `country_category_` để lấy tên bài hát
        String namePart = fileName.replace(selectedCountry + "_" + category + "_", "");

        // Chuyển `_` thành dấu cách, trừ `_` trong `nameX`
        String[] parts = namePart.split("_");
        if (parts.length > 1) {
            return capitalizeWords(parts[0] + " " + namePart.substring(parts[0].length() + 1).replace("_", " "));
        }

        return capitalizeWords(namePart.replace("_", " "));
    }

    private String capitalizeWords(String str) {
        String[] words = str.split(" ");
        StringBuilder capitalizedString = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                capitalizedString.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return capitalizedString.toString().trim();
    }

}
