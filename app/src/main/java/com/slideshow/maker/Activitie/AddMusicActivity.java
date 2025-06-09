package com.slideshow.maker.Activitie;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.DocumentsContract;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.InterAdManager;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;

import com.slideshow.maker.remotev2.Config_ad;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddMusicActivity extends AppCompatActivity {
    private static final int REQUEST_MUSIC_SYSTEM = 102; // Chọn nhạc từ hệ thống
    private static final int REQUEST_MUSIC_DEFAULT = 101; // Chọn nhạc từ DefaultMusicActivity
    private ImageView btnGeneral;
    private ImageView btnMymusics;
    private ImageView btnRecord;
    private LinearLayout popupCountry;
    private boolean isPopupVisible=false;
    private TextView txtPopupCountry;
    private LinearLayout itemIndia, itemPakistan, itemUnitedStates;
    private String selectedCountry = "general";
    ImageView btnBack;
    private String currentScreen="AddMusicScreen";
    private final Map<String, Map<String, Integer>> countryMusicData = new HashMap<>();
    private TextView  txtSubTitleTrending, txtSubTitleLove, txtSubTitleBirthday, txtSubTitleNewYear, txtSubTitleChills, txtSubTitleCereMony,txtItemGeneral;
    private CardView btnTrending, btnLove, btnBirthday, btnNewYear, btnChills, btnCereMony;
    ArrayList<String> adIds = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_music);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtSubTitleTrending = findViewById(R.id.tvSubTitleTrending);
        txtSubTitleLove = findViewById(R.id.tvSubTitleLove);
        txtSubTitleBirthday = findViewById(R.id.tvSubTitleBirthday);
        txtSubTitleNewYear = findViewById(R.id.tvSubTitleNewYear);
        txtSubTitleChills = findViewById(R.id.tvSubTitleChills);
        txtSubTitleCereMony = findViewById(R.id.tvSubTitleCereMony);
        btnMymusics = findViewById(R.id.btnMyMusic);
        btnBack=findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v->{
            finish();
        });
        btnGeneral = findViewById(R.id.btnGeneral);
        popupCountry = findViewById(R.id.popupCoutry);
        popupCountry.setVisibility(View.GONE);
        btnGeneral.setOnClickListener(v -> {
            if (isPopupVisible) {
                popupCountry.setVisibility(View.GONE);
            } else {
                popupCountry.setVisibility(View.VISIBLE);
            }
            isPopupVisible = !isPopupVisible;
        });
        loadMusicData();
        txtPopupCountry = findViewById(R.id.txtPopupCountry);
        btnMymusics.setOnClickListener(v -> openMusicPicker());
        btnRecord = findViewById(R.id.btnRecord);
        btnRecord.setOnClickListener(v -> openRecordings());
        txtItemGeneral = findViewById(R.id.itemGeneral);
        txtItemGeneral.setOnClickListener(v -> updateSelectedCountry("general"));
        itemIndia = findViewById(R.id.itemIndia);
        itemIndia.setOnClickListener(v -> updateSelectedCountry("india"));
        itemPakistan = findViewById(R.id.itemPakistan);
        itemPakistan.setOnClickListener(v -> updateSelectedCountry("pakistan"));
        itemUnitedStates = findViewById(R.id.itemUnitedStated);
        itemUnitedStates.setOnClickListener(v -> updateSelectedCountry("us"));
        btnTrending = findViewById(R.id.btnTrending);
        btnTrending.setOnClickListener(v -> showInterstitialAd(("trending")));
        btnLove = findViewById(R.id.btnLove);
        btnLove.setOnClickListener(v ->showInterstitialAd(("love") ));
        btnBirthday = findViewById(R.id.btnBirthday);
        btnBirthday.setOnClickListener(v ->showInterstitialAd(("birthday") ));
        btnNewYear = findViewById(R.id.btnNewYear);
        btnNewYear.setOnClickListener(v -> showInterstitialAd(("newyear")));
        btnChills = findViewById(R.id.btnChills);
        btnChills.setOnClickListener(v -> showInterstitialAd(("chills")));
        btnCereMony = findViewById(R.id.btnCereMony);
        btnCereMony.setOnClickListener(v -> showInterstitialAd(("ceremony")));
        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn()) {
            Config_ad adConfig = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.HOME_NATIVE);

            NativeAdManager.NativeAdProperties nativeAdProperties = new NativeAdManager.NativeAdProperties(
                    adConfig.getCtaColor(),
                    adConfig.getBackGroundColor(),
                    adConfig.getTextContentColor(),
                    adConfig.getTextCTAColor()
            );

            List<String> adUnitIdsNative = new ArrayList<>();

            if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.DEFAULT_MUSIC_NATIVE).isOn()) {
                NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                        this,
                        findViewById(R.id.bannerAds),
                        adConfig.getLayoutTemplate(),
                        nativeAdProperties,
                        getString(R.string.AM_default_music_native),
                        new AdLoad_NativeCallback() {
                            @Override
                            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

                            }

                            @Override
                            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                                VideoMakerApp.getRoasManager().addAdImpression("native");

                            }

                            @Override
                            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                                VideoMakerApp.getRoasManager().addAdRevenue("native",logAdRevenue.getRevenue());


                            }

                            @Override
                            public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {


                            }

                            @Override
                            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {


                            }

                            @Override
                            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                                VideoMakerApp.getRoasManager().addAdClick("native");
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");

                            }

                        }
                );
            }
        }
    }
    private void showInterstitialAd(String name) {
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.CATEGORY_MUSIC_INTER).isOn()) {
            InterAdManager_preloadLiveData.INSTANCE.loadAndShow(AddMusicActivity.this, getString(R.string.AM_category_music_inter), new AdShow_InterstitialCallback() {
                @Override
                public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                }

                @Override
                public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {

                    openDefaultMusicActivity(name);

//                onAdDismissed.run();
                }

                @Override
                public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {

                    openDefaultMusicActivity(name);
                    Log.d("AdDebug", "Ad failed to show, running onAdDismissed Runnable");

                }

                @Override
                public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                }

                @Override
                public void onAdShowed(@NonNull String s) {
                    Log.d("log", "onAdShowed");
                }
            });
        }else {
            openDefaultMusicActivity(name);
        }


    }
//    private void showInterstitialAd(Runnable onAdDismissed) {
//
//        ArrayList<String> adIds = new ArrayList<>();
//        adIds.add(getString(R.string.AM_category_music_inter));
//        InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this, getString(R.string.AM_category_music_inter), new AdShow_InterstitialCallback() {
//            @Override
//            public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//
//            }
//
//            @Override
//            public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
//
//
////                onAdDismissed.run();
//            }
//
//            @Override
//            public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
//
//                Log.d("AdDebug", "Ad failed to show, running onAdDismissed Runnable");
//
    ////                onAdDismissed.run();
//            }
//
//            @Override
//            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
//
//
//            }
//
//            @Override
//            public void onAdShowed(@NonNull String s) {
//
//            }
//        },true);}


    private void loadMusicData() {
        // Dữ liệu bài hát cho General
        Map<String, Integer> generalMusic = new HashMap<>();
        generalMusic.put("trending", 22);
        generalMusic.put("love", 17);
        generalMusic.put("birthday", 8);
        generalMusic.put("newyear", 3);
        generalMusic.put("chills", 11);
        generalMusic.put("ceremony", 9);
        countryMusicData.put("General", generalMusic);

        // Dữ liệu bài hát cho India
        Map<String, Integer> indiaMusic = new HashMap<>();
        indiaMusic.put("trending", 9);
        indiaMusic.put("love", 8);
        indiaMusic.put("birthday", 4);
        indiaMusic.put("newyear", 2);
        indiaMusic.put("chills", 5);
        indiaMusic.put("ceremony", 3);
        countryMusicData.put("India", indiaMusic);

        // Dữ liệu bài hát cho Pakistan
        Map<String, Integer> pakistanMusic = new HashMap<>();
        pakistanMusic.put("trending", 5);
        pakistanMusic.put("love", 2);
        pakistanMusic.put("birthday", 1);
        pakistanMusic.put("newyear", 0);
        pakistanMusic.put("chills", 1);
        pakistanMusic.put("ceremony", 4);
        countryMusicData.put("Pakistan", pakistanMusic);

        // Dữ liệu bài hát cho United States
        Map<String, Integer> usaMusic = new HashMap<>();
        usaMusic.put("trending", 8);
        usaMusic.put("love", 7);
        usaMusic.put("birthday", 3);
        usaMusic.put("newyear", 1);
        usaMusic.put("chills", 5);
        usaMusic.put("ceremony", 2);
        countryMusicData.put("United States", usaMusic);
    }

    private void updateMusicCounts(String country) {
        Map<String, Integer> musicData = countryMusicData.getOrDefault(country, countryMusicData.get("General"));

        txtSubTitleTrending.setText(musicData.get("trending") + " Tracks");
        txtSubTitleLove.setText(musicData.get("love") + " Tracks");
        txtSubTitleBirthday.setText(musicData.get("birthday") + " Tracks");
        txtSubTitleNewYear.setText(musicData.get("newyear") + " Tracks");
        txtSubTitleChills.setText(musicData.get("chills") + " Tracks");
        txtSubTitleCereMony.setText(musicData.get("ceremony") + " Tracks");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK && data != null) {
            Intent resultIntent = new Intent();

            if (requestCode == REQUEST_MUSIC_DEFAULT) {
                String selectedMusicName = data.getStringExtra("SELECTED_MUSIC_NAME");
                String selectedMusicPath = data.getStringExtra("SELECTED_MUSIC_PATH");

                if (selectedMusicName != null && selectedMusicPath != null) {
                    resultIntent.putExtra("SELECTED_MUSIC_NAME", selectedMusicName);
                    resultIntent.putExtra("SELECTED_MUSIC_PATH", selectedMusicPath);
                    setResult(Activity.RESULT_OK, resultIntent);
                    finish();
                }

            } else if (requestCode == REQUEST_MUSIC_SYSTEM) {
                Uri selectedMusicUri = data.getData();

                if (selectedMusicUri != null) {
                    // Truy cập tạm thời: luôn cần cấp quyền đọc
                    getContentResolver().takePersistableUriPermission(selectedMusicUri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION);

                    // Nếu là từ DocumentProvider -> có thể xin quyền persistable
                    if (canTakePersistablePermission(data) && isFromDocumentProvider(selectedMusicUri)) {
                        int takeFlags = data.getFlags()
                                & (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                        try {
                            getContentResolver().takePersistableUriPermission(selectedMusicUri, takeFlags);
                        } catch (SecurityException e) {
                            Log.w("AddMusic", "Không thể xin quyền persistable cho URI: " + selectedMusicUri, e);
                        }
                    } else {
                        Log.w("AddMusic", "URI không phải từ DocumentProvider hoặc không có quyền persistable.");
                    }

                    resultIntent.putExtra("SELECTED_MUSIC_NAME", "Custom Music");
                    resultIntent.putExtra("SELECTED_MUSIC_PATH", selectedMusicUri.toString());
                    setResult(Activity.RESULT_OK, resultIntent);
                    finish();
                }
            }
        }
    }
    private boolean canTakePersistablePermission(Intent data) {
        if (data == null) return false;

        int flags = data.getFlags();
        boolean hasReadPermission = (flags & Intent.FLAG_GRANT_READ_URI_PERMISSION) != 0;
        boolean hasPersistablePermission = (flags & Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION) != 0;

        return hasReadPermission && hasPersistablePermission;
    }

    private boolean isFromDocumentProvider(Uri uri) {
        return DocumentsContract.isDocumentUri(this, uri);
    }



    private void openRecordings() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT); // <-- Quan trọng
        intent.setType("audio/*");
        intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{
                "audio/amr", "audio/wav", "audio/mp3", "audio/m4a"
        });
        intent.addCategory(Intent.CATEGORY_OPENABLE); // <-- Quan trọng
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        startActivityForResult(intent, REQUEST_MUSIC_SYSTEM);
    }


//    private void openRecordings() {
//        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
//        intent.setType("audio/*");
//        intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"audio/amr", "audio/wav", "audio/mp3", "audio/m4a"});
//        intent.addCategory(Intent.CATEGORY_OPENABLE);
//        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
//        startActivityForResult(intent, REQUEST_MUSIC_SYSTEM);
//    }


    private void openMusicPicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("audio/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(Intent.createChooser(intent, "Select a music file"), REQUEST_MUSIC_SYSTEM);
        } else {
            Toast.makeText(this, "No app found that can pick audio files", Toast.LENGTH_SHORT).show();
        }
    }

    private void openDefaultMusicActivity(String category) {
        Intent intent = new Intent(AddMusicActivity.this, DefaultMusicActivity.class);
        intent.putExtra("SELECTED_COUNTRY", selectedCountry);
        intent.putExtra("CATEGORY", category);
        startActivityForResult(intent, 101);
    }
    private void updateSelectedCountry(String country) {
        selectedCountry = country;

        // Chuyển đổi thành tên đầy đủ để hiển thị trong txtPopupCountry
        String displayCountry;
        switch (country.toLowerCase()) {
            case "us":
                displayCountry = "United States";
                break;
            case "india":
                displayCountry = "India";
                break;
            case "pakistan":
                displayCountry = "Pakistan";
                break;
            case "general":
                displayCountry = "General";
                break;
            default:
                displayCountry = "General";
                break;
        }

        txtPopupCountry.setText(displayCountry);  // Hiển thị tên đầy đủ
        popupCountry.setVisibility(View.GONE);
        isPopupVisible = false;

        updateMusicCounts(country);
    }

    @Override
    protected void onPause() {
        super.onPause();
        VideoMakerApp.getRoasManager().sendSessionReport();

    }
}