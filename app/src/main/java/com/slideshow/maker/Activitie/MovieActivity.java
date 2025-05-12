package com.slideshow.maker.Activitie;

//import android.animation.Animator;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import java.io.IOException;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.library.ads.code.admanager.AdData;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import androidx.work.Data;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.arthenica.ffmpegkit.ReturnCode;
import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.material.tabs.TabLayout;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdLoad_BannerCallback;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.AdLoad_RewardCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_RewardCallback;
import com.library.ads.code.admanager.BannerAdManager;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager.RewardAdManager;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.VideoMaker_UriUtil;
import com.slideshow.maker.adaper.ViewPagerAdapter;
import com.slideshow.maker.ads.natip.NativeVideoCreationView;
import com.slideshow.maker.base.WorkingManager;
import com.slideshow.maker.dialog.LoadingDialogApp;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.features.reminder.ReminderWorker;
import com.slideshow.maker.features.widget.EditTextApp;
import com.slideshow.maker.features.widget.TextViewApp;
import com.slideshow.maker.fragment.VideoMaker_Movie.DurationFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.FilterFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.FrameFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.MusicFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.RatioFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.TransferFragment;
import com.slideshow.maker.helper.DeviceUtils;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FrameItem;
import com.slideshow.maker.model.VideoMaker_TransferItem;
import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.storage.VideoStoreManager;
import com.slideshow.maker.utils.Contants;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.FileUtils;
import com.slideshow.maker.utils.GlideUtil;
import com.slideshow.maker.utils.ImageUtil;
import com.slideshow.maker.utils.ThreadUtils;
import com.slideshow.maker.utils.VideoUtil;
import com.slideshow.maker.viewsvideo.PlayPauseView;
import com.slideshow.maker.viewsvideo.VideoMaker_radioview.VideoMaker_RatioDatumMode;
import com.slideshow.maker.viewsvideo.VideoMaker_radioview.VideoMaker_RatioFrameLayout;
import com.slideshow.video.PhotoMovie;
import com.slideshow.video.PhotoMovieFactory;
import com.slideshow.video.PhotoMoviePlayer;
import com.slideshow.video.model.PhotoSource;
import com.slideshow.video.model.SimplePhotoData;
import com.slideshow.video.music.MusicPlayer;
import com.slideshow.video.record.GLMovieRecorder;
import com.slideshow.video.render.GLSurfaceMovieRenderer;
import com.slideshow.video.render.GLTextureMovieRender;
import com.slideshow.video.render.GLTextureView;
import com.slideshow.video.timer.IMovieTimer;
import com.slideshow.video.util._MLog;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityMovieBinding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import com.arthenica.ffmpegkit.FFmpegKit;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;

public class MovieActivity extends BaseSplitActivity implements View.OnClickListener, IMovieTimer.MovieListener, FilterFragment.FilterFragmentListener, FrameFragment.FrameFragmentListener, TransferFragment.TransferFragmentListener, MusicFragment.MusicFragmentListener, DurationFragment.DurationFragmentListener, RatioFragment.RatioFragmentListener {
    private static final int REQUEST_MUSIC = 234;
    private GLMovieRecorder gLMovieRecorder;
    private File initVideoFile;
    private ArrayList<String> stringArrayList;
    List<String> rewaAds = new ArrayList<>();
    List<String> interAds = new ArrayList<>();
    public static final String TAG = MovieActivity.class.getSimpleName();
    private String currentScreen="MovieScreen";
    private final Runnable alphaRunnable = new Runnable() {
        public void run() {
            MovieActivity.this.prewedding_controlContainer.animate().alpha(0.0f).setListener(new Animator.AnimatorListener() {
                public void onAnimationCancel(Animator animator) {
                }

                public void onAnimationRepeat(Animator animator) {
                }

                public void onAnimationStart(Animator animator) {
                }

                public void onAnimationEnd(Animator animator) {
                    MovieActivity.this.prewedding_controlContainer.setVisibility(View.GONE);
                }
            }).start();
        }
    };
    String prewedding_audioPath = null;
    ImageView prewedding_btnBack;
    TextView prewedding_btnFinish;
    PlayPauseView prewedding_btnPlayPause;

    public ViewGroup prewedding_controlContainer;
    int prewedding_duration = 2000;
    private final Handler prewedding_handler = new Handler();
    private final boolean prewedding_isSeekBarTracking = false;
    private GLTextureView prewedding_mGLTextureView;
    private GLSurfaceMovieRenderer prewedding_mMovieRenderer;
    private PhotoMovieFactory.PhotoMovieType prewedding_mMovieType = PhotoMovieFactory.PhotoMovieType.RANDOM;
    private Uri prewedding_mMusicUri;
    private PhotoMovie prewedding_mPhotoMovie;

    public PhotoMoviePlayer prewedding_mPhotoMoviePlayer;
    String prewedding_musicPath = null;
    String prewedding_path = null;

    public ProgressDialog prewedding_progressDialog;
    VideoMaker_RatioFrameLayout
            prewedding_ratioFrameLayout;

    public ViewGroup createdNameVideoLayout;
    private SeekBar prewedding_sbControl;
    private TabLayout prewedding_tabLayoutMovie;
    private TextView prewedding_tvControlCurrentTime;
    private TextView prewedding_tvControlTotalTime;
    private TextView textLoiUserNhapTen;
    private RelativeLayout createdNameVideoLayoutpa;

    public ViewGroup DisCardVideoLayout;
    private RelativeLayout DisCardVideoLayoutpa;


    public TextView prewedding_tvSaving;
    private ViewPager prewedding_viewPagerMovie;

    private NativeVideoCreationView nativeProgress;
    private NativeVideoCreationView nativeCreateSuccess;
    List<String> adUnitIdsPre = new ArrayList<>();
    private long adRequestTime = 0;
    private int selectedRatio ;


    public void onMovieEnd() {
    }

    public void onMoviePaused() {
    }

    public void onMovieResumed() {
    }

    private ActivityMovieBinding binding;

    //    public void onCreate(Bundle bundle) {
//        Intent intent = getIntent();
//        if (intent.getExtras() != null) {
//            selectedRatio = intent.getExtras().getInt("SELECTED_RATIO", 11); // Mặc định là 11 nếu không có
//        }
//        super.onCreate(bundle);
//        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen);
//        binding = ActivityMovieBinding.inflate(LayoutInflater.from(this));
//        setContentView(binding.getRoot());
//        hideNavigationBar();
//        showStatusBar();
//        adUnitIdsPre.add(getString(R.string.AM_Popup_Save_native));
//        adUnitIdsPre.add(getString(R.string.AM_Popup_Not_Save_native));
//        rewaAds.add(getString(R.string.save_video_reward));
//
//        preloadNativeAds();
//        ProgressDialog progressDialog2 = new ProgressDialog(this);
//        this.prewedding_progressDialog = progressDialog2;
//        progressDialog2.setMessage("Loading...");
//        this.prewedding_progressDialog.setCanceledOnTouchOutside(false);
//        initView();
//        this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 9.0f, 12.0f);
//        this.prewedding_btnPlayPause.prewedding_setPlayPauseListener(new PlayPauseView.PlayPauseListener() {
//            public void play() {
//                MovieActivity.this.onResumeVideo();
//            }
//
//            public void pause() {
//                MovieActivity.this.onPauseVideo();
//            }
//        });
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();

        // Kiểm tra intent và intent.getExtras() không null
        if (intent != null && intent.getExtras() != null) {
            selectedRatio = intent.getExtras().getInt("SELECTED_RATIO", 11); // Mặc định là 11 nếu không có
        } else {
            selectedRatio = 11; // Mặc định khi intent hoặc extras không có
        }

        super.onCreate(bundle);
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen);

        // Gán layout cho Activity
        binding = ActivityMovieBinding.inflate(LayoutInflater.from(this));
        setContentView(binding.getRoot());

        hideNavigationBar();
        showStatusBar();

        // Thêm ID quảng cáo
        adUnitIdsPre.add(getString(R.string.AM_Popup_Save_native));
        adUnitIdsPre.add(getString(R.string.AM_Popup_Not_Save_native));
        rewaAds.add(getString(R.string.save_video_reward));
        rewaAds.add(getString(R.string.AM_ratio_reward));

        // Tiền tải quảng cáo
        preloadNativeAds();

        // Tiến trình loading
        ProgressDialog progressDialog2 = new ProgressDialog(this);
        this.prewedding_progressDialog = progressDialog2;
        progressDialog2.setMessage("Loading...");
        this.prewedding_progressDialog.setCanceledOnTouchOutside(false);

        // Khởi tạo giao diện người dùng
        initView();

        // Kiểm tra giá trị của selectedRatio và thay đổi tỷ lệ
        if (selectedRatio == 11) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 1.0f, 1.0f);
        } else if (selectedRatio == 34) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 3.0f, 4.0f);
        } else if (selectedRatio == 169) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 16.0f, 9.0f);  // Ví dụ mặc định
        } else if (selectedRatio == 916) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 9.0f, 12.0f);
        }
        else if (selectedRatio == 43) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 4.0f, 3.0f);
        }else {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 1.0f, 1.0f);
        }

        // Lắng nghe sự kiện play/pause của video
        this.prewedding_btnPlayPause.prewedding_setPlayPauseListener(new PlayPauseView.PlayPauseListener() {
            public void play() {
                MovieActivity.this.onResumeVideo();
            }

            public void pause() {
                MovieActivity.this.onPauseVideo();
            }
        });


        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.VIDEO_EDIT_BANNER).isOn()) {

            adRequestTime = SystemClock.elapsedRealtime();
//            analyticsHelper.logAdRequested(getString(R.string.video_edit_banner), "banner");
            new BannerAdManager().loadBannerAds(this, this, binding.bannerAds, getString(R.string.video_edit_banner), new AdLoad_BannerCallback() {
                @Override
                public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                    VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"banner",logAdRequested.getAdType(),currentScreen);

                }

                @Override
                public void onClick(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdClick logAdClick) {
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                    VideoMakerApp.getRoasManager().addAdClick("banner");
                    VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"banner",logAdClick.getAdType(),currentScreen);


                }

                @Override
                public void onImpression(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                    VideoMakerApp.getRoasManager().addAdImpression("banner");
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                    VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"banner",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);

                }

                @Override
                public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                    VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"banner",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);
                    VideoMakerApp.getRoasManager().addAdRevenue("banner",logAdRevenue.getRevenue());

                }

                @Override
                public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                    VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"banner",logAdLoaded.getAdType(),currentScreen);


                }

                @Override
                public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                    VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"banner",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());


                }

            });
        }

        RewardNormalAdManager_preloadLiveData.INSTANCE.preloadAd(
                this,
                rewaAds,
                new AdLoad_RewardCallback() {
                    @Override
                    public void onAdFailedToLoad(@NonNull String adId, @NonNull LoadAdError adError, @NonNull AdData.LogAdLoadFailure logAdClosed) {
                        VideoMakerApp.getAdEventTracker().logAdFailed(logAdClosed.getAdUnitId(),"reward",logAdClosed.getAdType(),currentScreen,logAdClosed.getErrorCode(),logAdClosed.getErrorMessage());

                    }

                    @Override
                    public void onAdLoaded(@NonNull String adId, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logSuccess) {
                        VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.getAdUnitId(),"reward",logSuccess.getAdType(),currentScreen);

                        Log.d("SplashActivity", "RewardId:" + adId);
                    }

                    @Override
                    public void onPaidEvent(@NonNull AdValue adValue, @NonNull String adUnitId, @NonNull RewardedAd ad, @NonNull AdData.LogAdRevenue logPaid, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                        VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.getAdUnitId(),"reward",logPaid.getRevenue(),logPaid.getCurrency(),logPaid.getAdType(),currentScreen);
                        VideoMakerApp.getRoasManager().addAdRevenue("reward",logPaid.getRevenue());

                    }

                    @Override
                    public void onRequest(@NonNull String adUnitId, @NonNull AdData.LogAdRequested logger) {
                        VideoMakerApp.getAdEventTracker().logAdRequested(logger.getAdUnitId(),"reward",logger.getAdType(),currentScreen);

                    }
                }
        );
        interAds.add(getString(R.string.AM_frame_selected_inter));
        interAds.add(getString(R.string.AM_filter_selected_inter));
        interAds.add(getString(R.string.AM_transition_selected_inter));
        interAds.add(getString(R.string.selected_image_inter));

        InterAdManager_preloadLiveData.INSTANCE.preloadAd(
                this,
                interAds,
                new AdLoad_InterstitialCallback() {
                    @Override
                    public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                        VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"interstitial",logAdRequested.getAdType(),currentScreen);
                    }

                    @Override
                    public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull InterstitialAd interstitialAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                        VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"interstitial",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);
                        VideoMakerApp.getRoasManager().addAdRevenue("interstitial",logAdRevenue.getRevenue());
                    }

                    @Override
                    public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                        VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"interstitial",logAdLoaded.getAdType(),currentScreen);

                        Log.d("MovieActivity", "RewardId:" + s);
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                        VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"interstitial",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());
                    }
                }
        );




        stringArrayList = getIntent().getExtras().getStringArrayList("PHOTO");
        int[] iArr = {
                // India Music
                R.raw.india_birthday_birthday_india, R.raw.india_birthday_happy_birthday, R.raw.india_birthday_happy_birthday1my_dear,
                R.raw.india_birthday_party, R.raw.india_ceremony_bangla, R.raw.india_ceremony_bollywood_dream, R.raw.india_ceremony_night,
                R.raw.india_chills_de_usa_da_alefria, R.raw.india_chills_deusa_da_prosperidade, R.raw.india_chills_piano,
                R.raw.india_chills_summer_a_calm_and_relaxing, R.raw.india_chills_tropa_da_india, R.raw.india_love_funk_na_india,
                R.raw.india_love_lotus_blossoms, R.raw.india_love_love, R.raw.india_love_remember_us_this_way, R.raw.india_love_sad,
                R.raw.india_love_sharasvati, R.raw.india_love_spirit, R.raw.india_love_sunlight_over_varanasi, R.raw.india_newyear_beat_boy,
                R.raw.india_newyear_prom, R.raw.india_trending_abencoada, R.raw.india_trending_city_vibes, R.raw.india_trending_dance,
                R.raw.india_trending_india, R.raw.india_trending_journey, R.raw.india_trending_kley_kley, R.raw.india_trending_sound,
                R.raw.india_trending_street_in_india, R.raw.india_trending_the_indian,

                // Pakistan Music
                R.raw.pakistan_birthday_happy_birthday, R.raw.pakistan_ceremony_asa_da_dil_asa_di_jaan, R.raw.pakistan_ceremony_bright_and_pop,
                R.raw.pakistan_ceremony_celebrate, R.raw.pakistan_ceremony_shohnran, R.raw.pakistan_chills_ka_matlab_kya,
                R.raw.pakistan_love_i_love_you, R.raw.pakistan_love_you_are, R.raw.pakistan_treding_mera_eman,
                R.raw.pakistan_trending_kashmir_banay_ga_pakistan, R.raw.pakistan_trending_pyara_pakistan_zindabad,
                R.raw.pakistan_trending_sound, R.raw.pakistan_trending_we_love,

                // US Music
                R.raw.us_birthday_and_we_say, R.raw.us_birthday_birthday, R.raw.us_birthday_happy_birthday_to_you,
                R.raw.us_ceremony_army, R.raw.us_ceremony_bright_and_pop, R.raw.us_chills_chilllllllllllllll, R.raw.us_chills_every_you_and_me,
                R.raw.us_chills_go_slow, R.raw.us_chills_lazy_holiday, R.raw.us_love_love, R.raw.us_love_love_story,
                R.raw.us_love_love_under_frost, R.raw.us_love_remember_us_this_way, R.raw.us_love_the_sound_of_us, R.raw.us_love_us,
                R.raw.us_love_you_are, R.raw.us_newyear_happy_new_year_2025, R.raw.us_trending_all_you_need_is, R.raw.us_trending_cute_song,
                R.raw.us_trending_dj_viral, R.raw.us_trending_happy, R.raw.us_trending_united_states_nation, R.raw.us_trending_vibes,
                R.raw.us_trending_vuk_vuk_trending, R.raw.us_trending_your_new_favorite_song
        };

        for (int i = 0; i < iArr.length; i++) {
            this.prewedding_path = this.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/StoryMaker";
            File file = new File(this.prewedding_path);
            if (file.mkdirs() || file.isDirectory()) {
                String str = getResources().getResourceEntryName(iArr[i]) + ".m4r";
                try {
                    CopyRAWtoSDCard(iArr[i], this.prewedding_path + File.separator + str);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        getMusicData(0);
        initMoviePlayer();
        onPhotoPick(stringArrayList);

        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SELECT_IMAGE_INTER).isOn()) {
            //interads2
            InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this, getString(R.string.selected_image_inter),
                    new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                            VideoMakerApp.getRoasManager().addAdClick("interstitial");
                            VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"interstitial",logAdClick.getAdType(),currentScreen);
                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            VideoMakerApp.getAdEventTracker().logAdShowFailure(logAdShowFailure.getAdUnitId(),"interstitial",logAdShowFailure.getAdType(),currentScreen,logAdShowFailure.getErrorCode(),logAdShowFailure.getErrorMessage());
                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                            VideoMakerApp.getRoasManager().addAdImpression("interstitial");
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                            VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"interstitial",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);

                        }

                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }
                    }, true);
        }
        Data data = new Data.Builder()
                .putString("reminder_type", "edit_video")
                .build();

        initReminder(data);
//        int selectedRatio = getIntent().getIntExtra("SELECTED_RATIO", 11);
//        onRatio(selectedRatio);
    }


    private void initReminder(Data data) {
        WorkManager.getInstance(this).cancelAllWorkByTag("case1");
//        WorkManager.getInstance(this).cancelUniqueWork("video_edit_remindera");
        Log.d("MovieActivity", WorkManager.getInstance(this).cancelAllWorkByTag("case1").getResult().toString());
        PeriodicWorkRequest reminderWork = new PeriodicWorkRequest.Builder(ReminderWorker.class, 3, TimeUnit.HOURS)
                .setInputData(data)
                .setInitialDelay(15, TimeUnit.MINUTES)
                .build();
        Log.d("MovieActivity", "ReminderWorker has been scheduled!");
        WorkManager.getInstance(this).enqueueUniquePeriodicWork("video_edit_reminder_editing", ExistingPeriodicWorkPolicy.REPLACE, reminderWork);
    }

    private void preloadNativeAds() {
        NativeAdManager_preloadLiveData.INSTANCE.preloadAd(this, adUnitIdsPre, new AdLoad_NativeCallback() {
            @Override
            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"native",logAdRequested.getAdType(),currentScreen);
            }

            @Override
            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                VideoMakerApp.getRoasManager().addAdImpression("native");
                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"native",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);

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

                VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"native",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());

            }

            @Override
            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                VideoMakerApp.getRoasManager().addAdClick("native");
                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"native",logAdClick.getAdType(),currentScreen);
            }


        });
    }

    @SuppressWarnings("deprecation")
    private void hideNavigationBar() {
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
        decorView.setSystemUiVisibility(uiOptions);
    }

    @SuppressWarnings("deprecation")
    private void showStatusBar() {
        Window window = getWindow();
        window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        View view = window.getDecorView();
        view.setSystemUiVisibility(view.getSystemUiVisibility() | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initView() {
        this.prewedding_ratioFrameLayout = (VideoMaker_RatioFrameLayout) findViewById(R.id.videoContainer);
        this.prewedding_mGLTextureView = (GLTextureView) findViewById(R.id.gl_texture);
        this.prewedding_btnPlayPause = (PlayPauseView) findViewById(R.id.btn_play_pause);
        ImageView imageView = (ImageView) findViewById(R.id.btnBack);
        this.prewedding_btnBack = imageView;
        imageView.setOnClickListener(this);
        TextView imageView2 = (TextView) findViewById(R.id.btnFinish);
        this.prewedding_btnFinish = imageView2;
        imageView2.setOnClickListener(this);
        this.prewedding_mGLTextureView.setOnClickListener(this);
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewpagerMovie);
        this.prewedding_viewPagerMovie = viewPager;
        setupViewPager(viewPager);
        TabLayout tabLayout = (TabLayout) findViewById(R.id.tablayoutMovie);
        this.prewedding_tabLayoutMovie = tabLayout;
        tabLayout.setupWithViewPager(this.prewedding_viewPagerMovie);
        setupTabIconMovie();
        this.prewedding_btnPlayPause.setprewedding_isPlaying(true);
        this.prewedding_controlContainer = (ViewGroup) findViewById(R.id.control_container);
        this.prewedding_sbControl = (SeekBar) findViewById(R.id.sb_control);
        this.prewedding_tvControlCurrentTime = (TextView) findViewById(R.id.tv_control_current_time);
        this.prewedding_tvControlTotalTime = (TextView) findViewById(R.id.tv_control_total_time);
        this.prewedding_sbControl.setOnTouchListener((view, motionEvent) -> true);
        createdNameVideoLayout = findViewById(R.id.create_name_video);
        createdNameVideoLayoutpa = findViewById(R.id.create_name_video_parent);

        DisCardVideoLayout = findViewById(R.id.discard_name_video);
        DisCardVideoLayoutpa = findViewById(R.id.discard_video_parent);

        this.prewedding_tvSaving = (TextView) findViewById(R.id.tv_saving);
        hideControl();
    }

    private void setupTabIconMovie() {
        TextView textView6 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView6.setText(getString(R.string.str_frame));
        textView6.setTextColor(Color.parseColor("#FF8008"));
        textView6.setTextSize(14);
        textView6.setTypeface(textView6.getTypeface(), Typeface.BOLD);
        textView6.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_frame, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(0).setCustomView((View) textView6);
        TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView.setText(getString(R.string.str_filter));
        textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_movie_filter, 0, 0);
        textView.setTextSize(14);
        textView.setTypeface(textView6.getTypeface(), Typeface.BOLD);
        this.prewedding_tabLayoutMovie.getTabAt(1).setCustomView((View) textView);
        TextView textView2 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView2.setText(getString(R.string.str_transfer));
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_movie_transfer, 0, 0);
        textView2.setTextSize(14);
        textView2.setTypeface(textView6.getTypeface(), Typeface.BOLD);
        this.prewedding_tabLayoutMovie.getTabAt(2).setCustomView((View) textView2);
        TextView textView3 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView3.setText(getString(R.string.str_music));
        textView3.setTextSize(14);
        textView3.setTypeface(textView6.getTypeface(), Typeface.BOLD);
        textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_movie_music, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(3).setCustomView((View) textView3);
        TextView textView4 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView4.setText(getString(R.string.str_duration));
        textView4.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_duration_movie, 0, 0);
        textView4.setTextSize(14);
        textView4.setTypeface(textView6.getTypeface(), Typeface.BOLD);
        this.prewedding_tabLayoutMovie.getTabAt(4).setCustomView((View) textView4);
        TextView textView5 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView5.setText(getString(R.string.str_ratio));
        textView5.setTextSize(14);
        textView5.setTypeface(textView6.getTypeface(), Typeface.BOLD);
        textView5.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_aspect_ratio, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(5).setCustomView((View) textView5);
        if ((getResources().getConfiguration().screenLayout & 15) == 1) {
            this.prewedding_tabLayoutMovie.setTabMode(TabLayout.MODE_SCROLLABLE);
        }

        this.prewedding_tabLayoutMovie.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab.getCustomView() instanceof TextView) {
                    ((TextView) tab.getCustomView()).setTextColor(Color.parseColor("#000000"));
                }
            }


            @SuppressLint("ResourceType")
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getCustomView() instanceof TextView) {
                    ((TextView) tab.getCustomView()).setTextColor(Color.parseColor("#FF8008"));
                }
            }


            @SuppressLint({"ResourceType", "ShowToast"})
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private void setupViewPager(ViewPager viewPager) {
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());

        // Các fragment khác như cũ
        FrameFragment frameFragment = new FrameFragment();
        viewPagerAdapter.addFrag(frameFragment, getString(R.string.str_frame));
        frameFragment.setFrameFragmentListener(this);

        FilterFragment filterFragment = new FilterFragment();
        viewPagerAdapter.addFrag(filterFragment, getString(R.string.str_filter));
        filterFragment.setFilterFragmentListener(this);

        TransferFragment transferFragment = new TransferFragment();
        viewPagerAdapter.addFrag(transferFragment, getString(R.string.str_transfer));
        transferFragment.setTransferFragmentListener(this);

        MusicFragment musicFragment = new MusicFragment();
        viewPagerAdapter.addFrag(musicFragment, getString(R.string.str_music));
        musicFragment.prewedding_setMusicFragmentListener(this);

        DurationFragment durationFragment = new DurationFragment();
        viewPagerAdapter.addFrag(durationFragment, getString(R.string.str_duration));
        durationFragment.prewedding_setDurationFragmentListener(this);

        // Gửi giá trị ratio cho RatioFragment
        RatioFragment ratioFragment = new RatioFragment();
        Bundle args = new Bundle();
        args.putInt("SELECTED_RATIO", selectedRatio);
        ratioFragment.setArguments(args);
        viewPagerAdapter.addFrag(ratioFragment, getString(R.string.str_ratio));
        ratioFragment.RatioFragmentListener(this);

        viewPager.setAdapter(viewPagerAdapter);
    }

    private void initMoviePlayer() {
        this.prewedding_mMovieRenderer = new GLTextureMovieRender(this.prewedding_mGLTextureView);
        PhotoMoviePlayer photoMoviePlayer = new PhotoMoviePlayer(getApplicationContext());
        this.prewedding_mPhotoMoviePlayer = photoMoviePlayer;
        photoMoviePlayer.prewedding_setMovieRenderer(this.prewedding_mMovieRenderer);
        this.prewedding_mPhotoMoviePlayer.setMovieListener(this);
        this.prewedding_mPhotoMoviePlayer.setLoop(true);
        this.prewedding_mPhotoMoviePlayer.setOnPreparedListener(new PhotoMoviePlayer.OnPreparedListener() {
            public void onPreparing(PhotoMoviePlayer photoMoviePlayer, float f) {
            }

            public void onPrepared(PhotoMoviePlayer photoMoviePlayer, int i, int i2) {
                MovieActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        MovieActivity.this.prewedding_mPhotoMoviePlayer.prewedding_start();
                    }
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {
                _MLog.i("onPrepare", "onPrepare error");
            }
        });
    }

    public void onPhotoPick(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new SimplePhotoData(this, it.next(), 2));
        }
        PhotoSource photoSource = new PhotoSource(arrayList2);
        if (this.prewedding_mPhotoMoviePlayer == null) {
            startPlay(photoSource);
        } else {
            createVideo(photoSource, PhotoMovieFactory.PhotoMovieType.GRADIENT);
        }
    }


    public void startVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_start();
        int duration2 = this.prewedding_mPhotoMovie.prewedding_getDuration() / 1000;
        this.prewedding_tvControlTotalTime.setText(DeviceUtils.getTimeString(duration2));
        this.prewedding_sbControl.setMax(duration2);
    }

    private File initVideoFile(String nameVideo) {
//        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
//        if (!externalStoragePublicDirectory.exists()) {
//            externalStoragePublicDirectory.mkdirs();
//        }
//        if (!externalStoragePublicDirectory.exists()) {
//            externalStoragePublicDirectory = getCacheDir();
//        }
        // String.format("Story_maker_%s.mp4", new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(Long.valueOf(System.currentTimeMillis())
        return new File(getParentFile(this), nameVideo + ".mp4");
    }

    public File getParentFile(@NonNull Context context) {
        final File externalSaveDir = context.getExternalCacheDir();
        if (externalSaveDir == null) {
            return context.getCacheDir();
        } else {
            return externalSaveDir;
        }
    }

    public void onPauseVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_pause();
    }

    public void onResumeVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_start();
    }

    private void startPlay(PhotoSource photoSource) {
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(photoSource, this.prewedding_mMovieType, this.prewedding_duration);
        this.prewedding_mPhotoMovie = generatePhotoMovie;
        this.prewedding_mPhotoMoviePlayer.prewedding_setDataSource(generatePhotoMovie);
        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();
    }

    private void setTabsEnabled(boolean enabled) {
        for (int i = 0; i < prewedding_tabLayoutMovie.getTabCount(); i++) {
            TabLayout.Tab tab = prewedding_tabLayoutMovie.getTabAt(i);
            if (tab != null) {
                View tabView = tab.view;
                if (tabView != null) {
                    tabView.setEnabled(enabled);
                    // tabView.setAlpha(enabled ? 1.0f : 0.5f); // Thay đổi độ mờ nếu cần
                }
            }
        }
    }

    private String generateDefaultVideoName() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
        return "Video_" + sdf.format(new Date());
    }

    void showRewaAds(String name) {
        ArrayList<String> list=new ArrayList<>();
        list.add(getString(R.string.save_video_reward));

        RewardNormalAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                this,
                getString(R.string.save_video_reward_final),
                new AdShow_RewardCallback() {
                    @Override
                    public void onAdClicked(@NonNull String adId, @NonNull AdData.LogAdClick logClick) {
                        VideoMakerApp.getRoasManager().addAdClick("reward");
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                        VideoMakerApp.getAdEventTracker().logAdClick(logClick.getAdUnitId(),"reward",logClick.getAdType(),currentScreen);
                    }

                    @Override
                    public void onAdDismissed(@NonNull String adId, @NonNull AdData.LogAdClosed logAdClosed) {

                        saveCreateVideo(name);
                    }

                    @Override
                    public void onAdFailedToShow(@NonNull String adId, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                        Log.d("MovieActivity","onAdFailedToShow");
                        VideoMakerApp.getAdEventTracker().logAdShowFailure(logAdShowFailure.getAdUnitId(),"reward",logAdShowFailure.getAdType(),currentScreen,logAdShowFailure.getErrorCode(),logAdShowFailure.getErrorMessage());
                        findViewById(R.id.btnBack).setEnabled(true);
                        setTabsEnabled(true);
                        binding.bannerAds.setVisibility(View.GONE);
                        saveCreateVideo(name);
                    }

                    @Override
                    public void onAdImpression(@NonNull String adId, @NonNull AdData.LogBidderPerformance logBiddingAuction, @NonNull AdData.LogAdImpression logAdImpression) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                        VideoMakerApp.getRoasManager().addAdImpression("reward");
                        VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"reward",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);
                    }

                    @Override
                    public void onAdShowed(@NonNull String adId) {
                    }

                    @Override
                    public void onUserEarnedReward(@NonNull RewardItem rewardItem, @NonNull AdData.LogRewardEarned logUserEarned) {

                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("conversion");
                    }
                },
                true
        );


    }

    void fix(EditTextApp edName, TextViewApp textViewApp) {
        if (createdNameVideoLayoutpa.getVisibility() != View.VISIBLE) {
            binding.bannerAds.setVisibility(View.GONE);
            createdNameVideoLayoutpa.setVisibility(View.VISIBLE);
            binding.createNameVideo.exitName.setOnClickListener(v -> {
            });
            //point1
            binding.createNameVideo.saveVideoWithName.setOnClickListener(v -> {
                VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.saveVideoWithName), Contants.KEY_VIDEO_NAME_CLICK_SAVE_VIDEO, Contants.SAVE_VIDEO);

                textViewApp.setVisibility(View.GONE);
                String nameVideo = Objects.requireNonNull(edName.getText()).toString();
                if (EmptyUtils.isNotEmpty(nameVideo)) {
                    nameVideo = VideoStoreManager.checkNameVideo(nameVideo);
                    MovieActivity.this.onPauseVideo();
                    //dat qc o day
//                    saveCreateVideo(nameVideo);
                    showRewaAds(nameVideo);
                    // Kích hoạt lại các tab sau khi lưu xong
                    findViewById(R.id.btnBack).setEnabled(true);
                    setTabsEnabled(true);
                    binding.bannerAds.setVisibility(View.VISIBLE);
                } else {
                    edName.requestFocus();
                    textViewApp.setVisibility(View.VISIBLE);
                    // Kích hoạt lại các tab nếu không có tên video
                    setTabsEnabled(true);
                }
            });

            binding.createNameVideo.cancelDialogSaveVideoBtn.setOnClickListener(v -> {
                VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.cancelDialogSaveVideoBtn), Contants.KEY_VIDEO_NAME_CLICK_DISCARD, Contants.SAVE_VIDEO);
                createdNameVideoLayoutpa.setVisibility(View.GONE);
                binding.createNameVideo.edName.setText("");
                findViewById(R.id.btnBack).setEnabled(true);
                setTabsEnabled(true);
                PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;
                if (photoMoviePlayer != null) {
                    photoMoviePlayer.prewedding_start();
                }
                preloadNativeAds();
            });


            Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SAVE_NATIVE);
            NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(config_ad.getCtaColor(), config_ad.getBackGroundColor(), config_ad.getTextContentColor(), config_ad.getTextCTAColor());
            adRequestTime = SystemClock.elapsedRealtime();
//            analyticsHelper.logAdRequested(getString(R.string.AM_Popup_Save_native), "native");

            if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SAVE_NATIVE).isOn()) {
                NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(getApplicationContext(), binding.createNameVideo.bannerAds, config_ad.getLayoutTemplate(), config, getString(R.string.AM_Popup_Save_native), new AdLoad_NativeCallback() {
                    @Override
                    public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

                        VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"native",logAdRequested.getAdType(),currentScreen);
                    }

                    @Override
                    public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                        VideoMakerApp.getRoasManager().addAdImpression("native");
                        VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"native",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);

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
                        VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"native",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());


                    }

                    @Override
                    public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                        VideoMakerApp.getRoasManager().addAdClick("native");
                        VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"native",logAdClick.getAdType(),currentScreen);

                    }


                });
            }
        }
    }


    @SuppressLint("SetTextI18n")
    public void saveVideo() {
        EditTextApp edName = findViewById(R.id.edName);
        TextViewApp textViewApp = findViewById(R.id.textLoiUserNhapTen);
        findViewById(R.id.btnBack).setEnabled(true);
        // Vô hiệu hóa tất cả các tab
        setTabsEnabled(false);
        findViewById(R.id.btnBack).setEnabled(true);
        setTabsEnabled(true);
        binding.bannerAds.setVisibility(View.VISIBLE);
        fix(edName, textViewApp);

    }


    @SuppressLint("SetTextI18n")
    public void saveCreateVideo(String nameVideo) {
        // Hide soft keyboard if focused
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }

        // Hide name video layout and show processing UI
        createdNameVideoLayoutpa.setVisibility(View.GONE);
        this.prewedding_mPhotoMoviePlayer.prewedding_pause();
        binding.frVideoProcessing.setVisibility(View.VISIBLE);

        try {
            // Release the old video recorder if any
            if (gLMovieRecorder != null) {
                gLMovieRecorder.releaseEncoder();
                gLMovieRecorder = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initialize new video recorder
        gLMovieRecorder = new GLMovieRecorder(this);
        initVideoFile = initVideoFile(nameVideo);

        // Configure video recorder with width, height, bitrate, and frame rate
        gLMovieRecorder.configOutput(this.prewedding_mGLTextureView.getWidth(), this.prewedding_mGLTextureView.getHeight(),
                this.prewedding_mGLTextureView.getWidth() * this.prewedding_mGLTextureView.getHeight() > 1500000 ? GmsVersion.VERSION_SAGA : 4000000, 30, 1, initVideoFile.getAbsolutePath());

        // Create and configure PhotoMovie
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType, this.prewedding_duration);
        GLSurfaceMovieRenderer gLSurfaceMovieRenderer = new GLSurfaceMovieRenderer(this.prewedding_mMovieRenderer);
        gLSurfaceMovieRenderer.prewedding_setPhotoMovie(generatePhotoMovie);

        // Set audio if available
        if (this.prewedding_mMusicUri != null) {
            this.prewedding_audioPath = this.prewedding_musicPath;
        }
        if (!TextUtils.isEmpty(this.prewedding_audioPath)) {
            if (Build.VERSION.SDK_INT < 18) {
                Toast.makeText(getApplicationContext(), "Mix audio needs api18!", Toast.LENGTH_LONG).show();
            } else {
                gLMovieRecorder.setMusic(this.prewedding_audioPath);
            }
        }

        // Set data source and start recording
        gLMovieRecorder.setDataSource(gLSurfaceMovieRenderer);
        _MLog.i(TAG, "saveVideo setDataSource");

        final GLMovieRecorder gLMovieRecorder2 = gLMovieRecorder;
        gLMovieRecorder.prewedding_startRecord(new GLMovieRecorder.OnRecordListener() {
            public void onRecordFinish(boolean z) {
                if (currentFrameId == -1) {
                    Log.d("MovieActivity","OnFinishRecord");
                    finishRecordVideo(gLMovieRecorder2, initVideoFile, nameVideo, z);
                    return;
                }
                VideoUtil.addOverlayImage(MovieActivity.this, initVideoFile, currentFrameId, prewedding_mGLTextureView.getWidth(), prewedding_mGLTextureView.getHeight(), new VideoUtil.VideoProcessorListener() {
                    @Override
                    public void onVideoProcessed(File outputVideo) {
                        Log.d("MovieActivity","OnFinishRecord OnVideoProcessed");
                        ThreadUtils.runOnMainThread(() -> finishRecordVideo(gLMovieRecorder2, outputVideo, nameVideo, z));

                    }

                    @Override
                    public void onVideoProcessingFailed() {
                        Log.d("MovieActivity","OnFinishRecord onVideoProcessingFailed");
                        ThreadUtils.runOnMainThread(() -> finishRecordVideo(gLMovieRecorder2, initVideoFile, nameVideo, false));
                    }
                });
            }

            public void onRecordProgress(final int i, final int i2) {
                ProgressBar progressBar = findViewById(R.id.progressBar);
                TextView textViewPercentage = findViewById(R.id.tvProgress);
                MovieActivity.this.runOnUiThread(() -> {
                    int per = ((int) ((((float) i) / ((float) i2)) * 100.0f));
                    if (per > 100) {
                        per = 100;
                    }
                    ImageView videoThumbnail = findViewById(R.id.videoThumbnailProcessing);
                    progressBar.setProgress(per);
                    textViewPercentage.setText(String.valueOf(per) + "%");
                    GlideUtil.INSTANCE.loadImage(MovieActivity.this, videoThumbnail, stringArrayList.get(0));
                    // Update progress (Optional: can add progress bar and percentage display)
                });
            }
        });

    }
    @SuppressLint("CheckResult")
    private void initToLoad(VideoModel video) {
        LoadingDialogApp loadingDialogApp = new LoadingDialogApp();
        loadingDialogApp.show(getSupportFragmentManager(), LoadingDialogApp.class.getName());

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        File file = (video != null && video.getPathVideo() != null) ? new File(video.getPathVideo()) : null;

        if (file != null) {
            moveFile(file)
                    .subscribe(success -> {
                        System.out.println("Download video successfully");
                        runOnUiThread(() -> {
                            Toast.makeText(getApplicationContext(), "Download video successfully", Toast.LENGTH_SHORT).show();
                            loadingDialogApp.dismissAllowingStateLoss();
                        });
                    }, error -> {
                        System.err.println("Download video error: " + error.getMessage());
                        runOnUiThread(() -> {
                            Toast.makeText(getApplicationContext(), "Download video error", Toast.LENGTH_SHORT).show();
                            loadingDialogApp.dismissAllowingStateLoss();
                        });
                    });
        } else {
            System.err.println("File is null, unable to proceed.");
            runOnUiThread(() -> {
                Toast.makeText(getApplicationContext(), "File is null", Toast.LENGTH_SHORT).show();
                loadingDialogApp.dismissAllowingStateLoss();
            });
        }
    }

    private Observable<Boolean> moveFile(File sourceFile){
        return Observable.create(new ObservableOnSubscribe<Boolean>() {
            @Override
            public void subscribe(ObservableEmitter<Boolean> emitter) throws Exception {
                FileUtils.moveFileNew(sourceFile);
                emitter.onNext(true); // Emit true if move was successful
                emitter.onComplete();
            }
        });
    }
    private void load_adNative(String AdsId, AdConfig adConfig, ViewGroup adContainerf) {
        // Load quảng cáo
        Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(adConfig);
        NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(
                config_ad.getCtaColor(),
                config_ad.getBackGroundColor(),
                config_ad.getTextContentColor(),
                config_ad.getTextCTAColor()
        );
        adRequestTime = SystemClock.elapsedRealtime();
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.POP_UP_HOORAY).isOn()) {
            NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this, adContainerf,
                    config_ad.getLayoutTemplate(), config, AdsId, new AdLoad_NativeCallback() {
                        @Override
                        public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

                            VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"native",logAdRequested.getAdType(),currentScreen);
                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                            VideoMakerApp.getRoasManager().addAdImpression("native");
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                            VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"native",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);
                        }

                        @Override
                        public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"native",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);
                            VideoMakerApp.getRoasManager().addAdRevenue("native",logAdRevenue.getRevenue());

                        }

                        @Override
                        public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {

                            VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"native",logAdLoaded.getAdType(),currentScreen);
                        }

                        @Override
                        public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {

                            VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"native",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());
                        }

                        @Override
                        public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                            VideoMakerApp.getRoasManager().addAdClick("native");
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                            VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"native",logAdClick.getAdType(),currentScreen);

                        }


                    });
        }
    }

    private void finishRecordVideo(GLMovieRecorder gLMovieRecorder2, File file, String nameVideo, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        String access$100 = MovieActivity.TAG;
        _MLog.i(access$100, "onRecordFinish:" + (0L));

        if (z) {
//            moveFile(file).subscribe(aBoolean -> {
////                Toast.makeText(MovieActivity.this, "Download video successfully", Toast.LENGTH_SHORT)
////                        .show();
//            }, error -> {
////                Toast.makeText(MovieActivity.this, "Download video error", Toast.LENGTH_SHORT).show();
//
//            });
            MovieActivity.this.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(initVideoFile)));
            MovieActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
            MovieActivity.this.binding.frVideoSuccess.setVisibility(View.VISIBLE);

            // Load success ad and set click listeners for buttons
            if (MovieActivity.this.nativeCreateSuccess != null) {
                MovieActivity.this.nativeCreateSuccess.loadAd();
            }

//            ImageView videoThumbnail = findViewById(R.id.videoThumbnail);
            String thumbnailPath = currentFrameId != -1 ? ImageUtil.addOverlayImage(MovieActivity.this, stringArrayList.get(0), currentFrameId) : stringArrayList.get(0);
//            GlideUtil.INSTANCE.loadImage(MovieActivity.this, videoThumbnail, thumbnailPath);


            //load ad native refix
            ViewGroup adContainer = findViewById(R.id.bannerAdsExitSaved);
            load_adNative(getString(R.string.pop_up_hooray), AdConfig.POP_UP_HOORAY, adContainer);
            VideoModel videoModel=new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), thumbnailPath, ratioVideo);

            initToLoad(videoModel);
            findViewById(R.id.btn_go_to_home).setOnClickListener(view -> {
//                VideoModel videoModel=new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), thumbnailPath, ratioVideo);
                VideoStoreManager.saveVideo(videoModel);
                WorkingManager.goToBackHome();
            });

            // Go to project screen
//            findViewById(R.id.btn_go_to_project).setOnClickListener(v -> {
//                  WorkingManager.goToBackHome();
//                VideoStoreManager.saveVideo(new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), thumbnailPath, ratioVideo));
//                RxBus.getDefault().postSticky(new EventBusData("NEW_PROJECT"));
//            });
//
//            // Create a new project button
//            findViewById(R.id.btn_create_new_project).setOnClickListener(v -> {
//                WorkingManager.goToBackHome();
//                VideoStoreManager.saveVideo(new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), thumbnailPath, ratioVideo));
//                RxBus.getDefault().postSticky(new EventBusData("MY_PROJECT"));
//            });

        } else {
            Toast.makeText(MovieActivity.this.getApplicationContext(), "Record error!", Toast.LENGTH_LONG).show();
        }

        if (gLMovieRecorder2.getAudioRecordException() != null) {
            Log.e("XXXXXXXX", Objects.requireNonNull(gLMovieRecorder2.getAudioRecordException().getMessage()));
            Context applicationContext = MovieActivity.this.getApplicationContext();
            Toast.makeText(applicationContext, "record audio failed:" + gLMovieRecorder2.getAudioRecordException().toString(), Toast.LENGTH_LONG).show();
        }

        MovieActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
    }

    private void addOverlayImageToVideo(File inputVideo, int resourceId) {
        // Create temporary image file from resources
        String inputImagePath = createTempImageFile(this, resourceId);

        if (inputImagePath == null) {
            Toast.makeText(this, "Error creating overlay image", Toast.LENGTH_SHORT).show();
            return;
        }

        // Output video path after overlay
        File outputVideo = new File(getExternalFilesDir(Environment.DIRECTORY_MOVIES), "output_video_" + System.currentTimeMillis() + ".mp4");
        String inputVideoPath = inputVideo.getAbsolutePath();
        String outputVideoPath = outputVideo.getAbsolutePath();

        // Log to check if paths are correct
        Log.d("VideoProcessor", "Input Video Path: " + inputVideoPath);
        Log.d("VideoProcessor", "Output Video Path: " + outputVideoPath);
        Log.d("VideoProcessor", "Overlay Image Path: " + inputImagePath);

        // FFmpeg command to overlay the image
        String ffmpegCommand = "-i " + inputVideoPath + " -i " + inputImagePath +
                " -filter_complex \"overlay=(W-w)/2:(H-h)/2\" " + outputVideoPath; // Overlay image at center

        // Log the FFmpeg command for debugging
        Log.d("FFmpegCommand", ffmpegCommand);

        // Execute FFmpeg command asynchronously
        FFmpegKit.executeAsync(ffmpegCommand, session -> {
            if (ReturnCode.isSuccess(session.getReturnCode())) {
                // Successfully processed video with overlay
                Log.d("VideoProcessor", "Video processed successfully with overlay!");
                runOnUiThread(() -> {
                    binding.frVideoProcessing.setVisibility(View.GONE);
                    binding.frVideoSuccess.setVisibility(View.VISIBLE);
                    // Update media scanner for the new video
                    sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(outputVideo)));
                });
            } else {
                // Error in video processing
                Log.e("VideoProcessor", "Error processing video: " + session.getFailStackTrace());
                runOnUiThread(() -> Toast.makeText(MovieActivity.this, "Failed to process video", Toast.LENGTH_SHORT).show());
            }
        });
    }

    // Method to create a temporary image file from a resource
    private String createTempImageFile(Context context, int resourceId) {
        try {
            // Load resource image into bitmap
            Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), resourceId);

            // Create temporary file to store image
            File tempFile = new File(context.getCacheDir(), "overlay_image.png");
            FileOutputStream out = new FileOutputStream(tempFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
            out.close();

            return tempFile.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    //index6
    public void setMusic(Uri uri) {
        this.prewedding_mMusicUri = uri;
        createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
    }

    public void createVideo(PhotoSource photoSource, PhotoMovieFactory.PhotoMovieType photoMovieType) {
        PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;

        if (photoMoviePlayer != null) {
            photoMoviePlayer.prewedding_pause();
        }
        // Hiển thị dialog và vô hiệu hóa các thao tác hủy
        this.prewedding_progressDialog.show();

        this.prewedding_mPhotoMoviePlayer.prewedding_stop();
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(photoSource, photoMovieType, this.prewedding_duration);
        this.prewedding_mPhotoMovie = generatePhotoMovie;
        this.prewedding_mPhotoMoviePlayer.prewedding_setDataSource(generatePhotoMovie);

        this.prewedding_mPhotoMoviePlayer.setOnPreparedListener(new PhotoMoviePlayer.OnPreparedListener() {
            public void onPreparing(PhotoMoviePlayer photoMoviePlayer, float f) {
                Log.d("onPrepare", "onPreparing " + f);
            }

            public void onPrepared(PhotoMoviePlayer photoMoviePlayer, int i, int i2) {
                Log.d("onPrepare", "onPrepared " + i2);
                MovieActivity.this.runOnUiThread(() -> {
                    MovieActivity.this.startVideo();
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Đóng progress dialog nếu đang hiển thị
                            if (MovieActivity.this.prewedding_progressDialog.isShowing()) {
                                MovieActivity.this.prewedding_progressDialog.dismiss();
                            }
                        }
                    }, 1000);
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {
                if (MovieActivity.this.prewedding_progressDialog != null) {
                    MovieActivity.this.prewedding_progressDialog.dismiss();
                }
                Log.d("onPrepare", "onPrepare onError");
            }
        });

        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();

        if (this.prewedding_mMusicUri != null) {
            if (this.prewedding_progressDialog != null) {
                this.prewedding_progressDialog.show();
            }

            this.prewedding_mPhotoMoviePlayer.prewedding_setMusic(this, this.prewedding_mMusicUri, new MusicPlayer.OnMusicOKListener() {
                public void onMusicOK() {
                    new Handler().postDelayed(() -> {
                        prewedding_mPhotoMoviePlayer.seekTo(0);
                        prewedding_mPhotoMoviePlayer.onMovieStarted();
                        // Đóng progress dialog nếu đang hiển thị
                        if (MovieActivity.this.prewedding_progressDialog.isShowing()) {
                            MovieActivity.this.prewedding_progressDialog.dismiss();
                        }
                    }, 1000);
                    Log.d("onPrepare", "Music OK");
                }
            });
        } else {
            this.prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
        }
    }


    private void CopyRAWtoSDCard(int id, String path) throws IOException {
        InputStream in = getResources().openRawResource(id);
        FileOutputStream out = new FileOutputStream(path);
        byte[] buff = new byte[1024];
        int read = 0;
        try {
            while ((read = in.read(buff)) > 0) {
                out.write(buff, 0, read);
            }
        } finally {
            in.close();
            out.close();
        }
    }

//    private void gotoResuiltActivity() {
//        Intent intent = new Intent(MovieActivity.this, MovieResuilt_Activity.class);
//        Bundle bundle = new Bundle();
//        bundle.putStringArrayList("PHOTO", stringArrayList);
//        intent.putExtras(bundle);
//        startActivity(intent);
//        //finish();
//    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnBack) {
//
            VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.btnBack), Contants.KEY_VIDEO_PREVIEW_BACK, Contants.VIDEO_PREVIEW);
            onBackPressed();
        } else if (id == R.id.btnFinish) {
//            openActivity(MovieResuilt_Activity.class);
//            gotoResuiltActivity();
            VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.btnFinish), Contants.KEY_VIDEO_PREVIEW_SAVE, Contants.VIDEO_PREVIEW);
            PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;
            if (photoMoviePlayer != null) {
                photoMoviePlayer.prewedding_pause();
            }
            saveVideo();
//            WorkManager.getInstance(this).cancelAllWork();
            WorkManager.getInstance(this).cancelUniqueWork("video_edit_reminder");
            WorkManager.getInstance(this).cancelUniqueWork("video_edit_reminder_editing");

        } else if (id == R.id.gl_texture) {
            this.prewedding_handler.removeCallbacks(this.alphaRunnable);
            this.prewedding_controlContainer.setAlpha(1.0f);
            this.prewedding_controlContainer.setVisibility(View.VISIBLE);
            hideControl();
        }
    }

    private void hideControl() {
        this.prewedding_handler.removeCallbacks(this.alphaRunnable);
        this.prewedding_handler.postDelayed(this.alphaRunnable, 3500);
    }

    private int currentFrameId = -1;


    //index5
    @Override
    public void onFrame(FrameItem frameItem, int position) {

        ImageView overlayFrame = findViewById(R.id.overlayFrame);
        if (position == 0) {
            currentFrameId = -1;
            overlayFrame.setVisibility(View.GONE);
            return;
        }
        if (frameItem != null) {
            currentFrameId = frameItem.getImgRes();//get curentFramID cho Frame


            Glide.with(this)
                    .load(frameItem.getImgRes())
                    .into(overlayFrame);
            overlayFrame.setVisibility(View.VISIBLE);
        } else {
            currentFrameId = -1;
            overlayFrame.setVisibility(View.GONE);
        }
    }

    //index1
    public void onFilter(FilterItem filterItem) {

        this.prewedding_mMovieRenderer.prewedding_setMovieFilter(filterItem.initFilter());//get filterItem
    }

    public void onMyMusic() {
        Intent intent = new Intent();
        intent.setType("audio/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        startActivityForResult(intent, REQUEST_MUSIC);
    }

    public void onMusicSelected(String name, String path) {
        Log.d("pathms", path);
        prewedding_musicPath = path;  // Lưu đường dẫn assets
        setMusicFromAssets(prewedding_musicPath);
    }

    //    private void setMusicFromAssets(String assetPath) {
//        String fileName = assetPath.substring(assetPath.lastIndexOf("/") + 1) + ".m4r";
//
//        // Tạo đường dẫn mới trong thư mục Download/StoryMaker
//        String newFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
//                .getAbsolutePath() + "/StoryMaker/" + fileName;
//
//        // Gán lại đường dẫn mới cho prewedding_musicPath
//        prewedding_musicPath = newFilePath;
//        String packageName = getPackageName();
//        prewedding_mMusicUri = Uri.parse(assetPath);
//
//
//        if (prewedding_musicPath != null) {
//            // Gọi createVideo để cập nhật video với nhạc mới
//            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
//        } else {
//            Log.e("MusicError", "Không thể sao chép file nhạc từ assets");
//        }
//    }
    private void setMusicFromAssets(String assetPath) {
        String fileName = assetPath.substring(assetPath.lastIndexOf("/") + 1) + ".mp3";
        String newFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .getAbsolutePath() + "/StoryMaker/" + fileName;
        prewedding_musicPath = newFilePath;
        prewedding_mMusicUri = Uri.parse(assetPath);

        // Copy file từ raw ra newFilePath
        try {
            // Xác định resource ID từ assetPath
            Uri uri = Uri.parse(assetPath);
            int resId = getResources().getIdentifier(
                    uri.getLastPathSegment(), "raw", getPackageName()
            );

            if (resId == 0) {
                Log.e("MusicError", "Không tìm thấy resource: " + assetPath);
                return;
            }

            InputStream in = getResources().openRawResource(resId);
            File outFile = new File(newFilePath);

            // Đảm bảo thư mục tồn tại
            outFile.getParentFile().mkdirs();

            OutputStream out = new FileOutputStream(outFile);

            byte[] buffer = new byte[1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            in.close();
            out.flush();
            out.close();

            Log.d("MusicCopy", "Copy thành công ra: " + newFilePath);

            if (prewedding_musicPath != null) {
                createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
            } else {
                Log.e("MusicError", "Không thể sao chép file nhạc từ raw");
            }
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("MusicError", "Lỗi khi sao chép file nhạc từ raw: " + e.getMessage());
        }
    }

    public void onTypeMusic(int i) {
        getMusicData(i);
        setMusic(this.prewedding_mMusicUri);
    }

    public void onMusicFragmentInteraction() {
        // Tạm dừng phát video khi người dùng tương tác với Music Fragment
        if (prewedding_mPhotoMoviePlayer != null && prewedding_mPhotoMoviePlayer.isPlaying()) {
            onPauseVideo();
            // Cập nhật trạng thái của nút play/pause
            if (prewedding_btnPlayPause != null) {
                prewedding_btnPlayPause.setprewedding_isPlaying(false);
            }
        }
    }


    private void getMusicData(int i) {
        Log.d("PackageName", getPackageName());
        String packageName = getPackageName();
        switch (i) {
            case 0:
                this.prewedding_mMusicUri = null;
                this.prewedding_musicPath = null;
                return;
            case 1:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "1.m4r";
                return;
            case 2:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "2.m4r";
                return;
            case 3:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "3.m4r";
                return;
            case 4:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "4.m4r";
                return;
            case 5:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "5.m4r";
                return;
            case 6:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "6.m4r";
                return;
            case 7:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song7);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "7.m4r";
                return;
            case 8:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song8);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "8.m4r";
                return;
            case 9:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song9);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "9.m4r";
                return;
            case 10:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song10);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "10.m4r";
                return;
            case 11:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song11);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "11.m4r";
                return;
            case 12:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song12);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "12.m4r";
                return;

            case 13:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere8);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "13.m4r";
                return;
            case 14:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "14.m4r";
                return;
            case 15:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "15.m4r";
                return;
            case 16:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "16.m4r";
                return;
            case 17:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "17.m4r";
                return;
            case 18:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "18.m4r";
                return;
            case 19:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "19.m4r";
                return;
            case 20:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.cere7);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "20.m4r";
                return;
            case 21:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.birth1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "21.m4r";
                return;
            case 22:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.birth2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "22.m4r";
                return;
            case 23:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.birth3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "23.m4r";
                return;
            case 24:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.birth4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "24.m4r";
                return;
            case 25:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.birth5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "25.m4r";
                return;
            case 26:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.birth6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "26.m4r";
                return;
            case 27:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "27.m4r";
                return;
            case 28:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "28.m4r";
                return;
            case 29:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "29.m4r";
                return;
            case 30:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "30.m4r";
                return;
            case 31:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "31.m4r";
                return;
            case 32:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "32.m4r";
                return;
            case 33:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend7);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "33.m4r";
                return;
            case 34:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend8);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "34.m4r";
                return;
            case 35:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend9);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "35.m4r";
                return;
            case 36:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend10);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "36.m4r";
                return;
            case 37:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend11);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "37.m4r";
                return;
            case 38:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.trend12);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "38.m4r";
                return;
            case 39:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.new1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "39.m4r";
                return;
            case 40:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.new2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "40.m4r";
                return;
            case 41:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.new3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "41.m4r";
                return;
            case 42:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.new4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "42.m4r";
                return;
            case 43:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "43.m4r";
                return;
            case 44:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "44.m4r";
                return;
            case 45:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "45.m4r";
                return;
            case 46:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "46.m4r";
                return;
            case 47:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "47.m4r";
                return;
            case 48:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "48.m4r";
                return;
            case 49:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill7);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "49.m4r";
                return;
            case 50:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.chill8);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "50.m4r";
                return;
            case 51:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.love1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "51.m4r";
                return;
            case 52:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.love2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "52.m4r";
                return;
            case 53:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.love3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "53.m4r";
                return;
            case 54:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.love4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "54.m4r";
                return;
            case 55:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.love5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "55.m4r";
                return;
            case 56:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.love6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "56.m4r";
                return;

            default:
        }
    }

    //index2
    public void onTransfer(VideoMaker_TransferItem transferItem) {
        this.prewedding_mMovieType = transferItem.type;
        createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
    }

    //index7
    public void onDurationSelect(int i) {
        this.prewedding_duration = i;
        createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
    }

    public void onMovieUpdate(int i) {
        if (!this.prewedding_isSeekBarTracking) {
            int round = Math.round(((float) i) / 1000.0f);
            this.prewedding_sbControl.setProgress(round);
            this.prewedding_tvControlCurrentTime.setText(DeviceUtils.getTimeString(round));
        }
    }

    public void onMovieStarted() {
        //startVideo();
        _MLog.d(TAG, "onMovieStarted");
    }


    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == REQUEST_MUSIC) {
            setMusic(intent.getData());
            this.prewedding_musicPath = VideoMaker_UriUtil.getPath(this, this.prewedding_mMusicUri);
        }
    }


    public void onPostResume() {
        super.onPostResume();
    }


    public void onPause() {
        super.onPause();
        VideoMakerApp.getRoasManager().sendSessionReport();

    }


    public void onStop() {
        super.onStop();
        PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;
        if (photoMoviePlayer != null) {
            photoMoviePlayer.prewedding_pause();
        }
    }


    public void onStart() {
        super.onStart();
        PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;
        if (photoMoviePlayer != null) {
            photoMoviePlayer.prewedding_start();
        }
    }


    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (binding.frVideoSuccess.getVisibility() != View.VISIBLE) {
            PhotoDiscardDialog photoDiscardDialog = new PhotoDiscardDialog(MovieActivity.this);
            Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
            photoDiscardDialog.setCancelable(false);
            photoDiscardDialog.show();
        }
    }

    public void prewedding_destroyMovie() {
        PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;
        if (photoMoviePlayer != null) {
            photoMoviePlayer.prewedding_pause();
            this.prewedding_mPhotoMoviePlayer.destroy();
        }
        try {
            if (gLMovieRecorder != null) {
                gLMovieRecorder.releaseEncoder();
                gLMovieRecorder = null;
            }
            VideoStoreManager.delete(initVideoFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int ratioVideo;

    //index4
    public void onRatio(int i) {
        ratioVideo = i;
        if (i == 11) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 1.0f, 1.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 34) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 3.0f, 4.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 43) {
            Log.d("Key", String.valueOf(i));
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 4.0f, 3.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 169) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 16.0f, 9.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 916) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 9.0f, 12.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);

        }
    }


    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }

    private RewardAdManager rewardAdManager;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.VIDEO_EDIT_BANNER).isOn()) {
            binding.itemAds.removeAllViews();
        }
//        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD).isOn()) {
//            List<String> rewardAds = new ArrayList<>();
//            rewardAds.add(getString(R.string.save_video_reward));
//            RewardNormalManager_preloadLiveData.INSTANCE.showPreloadedAd(this, getString(R.string.save_video_reward), new AdShow_RewardCallback() {
//                @Override
//                public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//                            analyticsHelper.logAdClick(logAdClick);
//                }
//
//                @Override
//                public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
//                    analyticsHelper.logAdClosed(logAdClosed);
//                }
//
//                @Override
//                public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
//                    Log.d("Reward2","onAdFailedToShow");
//                    analyticsHelper.logAdShowFailure(logAdShowFailure);
//                }
//
//                @Override
//                public void onAdImpression(@NonNull String s, @NonNull AdData.LogBidderPerformance logBidderPerformance, @NonNull AdData.LogAdImpression logAdImpression) {
//                        analyticsHelper.logAdImpression(logAdImpression);
//                }
//
//                @Override
//                public void onAdShowed(@NonNull String s) {
//
//                }
//
//                @Override
//                public void onUserEarnedReward(@NonNull RewardItem rewardItem, @NonNull AdData.LogRewardEarned logRewardEarned) {
//                        analyticsHelper.logRewardEarned(logRewardEarned);
//                }
//            },true,3);




//        }
    }

    @Override
    protected void onResume() {
        super.onResume();

    }


}