package com.slideshow.maker.Activitie;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.material.tabs.TabLayout;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_BannerCallback;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.BannerAdManager;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;

import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.fragment.VideoMaker_Movie.DurationFragment;
import com.slideshow.maker.helper.DeviceUtils;
import com.slideshow.maker.helper.ImagePickerHelper;
import com.slideshow.maker.helper.JvmContextProvider;
import com.slideshow.maker.helper.JvmImagePickerCallback;
import com.slideshow.maker.imagepickerlib.model.Image;
import com.slideshow.maker.imagepickerlib.model.ImagePickerConfig;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePickerLauncher;
import com.slideshow.maker.viewsvideo.VideoMaker_radioview.VideoMaker_RatioFrameLayout;
import com.slideshow.video.PhotoMovie;
import com.slideshow.video.PhotoMovieFactory;
import com.slideshow.video.PhotoMoviePlayer;
import com.slideshow.video.model.PhotoSource;
import com.slideshow.video.model.SimplePhotoData;
import com.slideshow.video.music.MusicPlayer;
import com.slideshow.video.render.GLSurfaceMovieRenderer;
import com.slideshow.video.render.GLTextureMovieRender;
import com.slideshow.video.render.GLTextureView;
import com.slideshow.video.timer.IMovieTimer;
import com.slideshow.video.util._MLog;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityTemplatePreviewBinding;

import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePicker;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import kotlin.Unit;


public class TemplatePreviewActivity extends BaseSplitActivity implements IMovieTimer.MovieListener {

    private MediaPlayer mediaPlayer;
    private int templateId;
    public static final String TAG = TemplatePreviewActivity.class.getSimpleName();
    private String framePath;
    private String musicPath;
    private String musicPathFinal;
    private int previewImageRes;
    private String templateName;
    public ProgressDialog prewedding_progressDialog;
    VideoMaker_RatioFrameLayout prewedding_ratioFrameLayout;
    private GLTextureView prewedding_mGLTextureView;
    private PhotoMovie prewedding_mPhotoMovie;
    ImageButton prewedding_btnBack;

    // Removed PlayPauseView prewedding_btnPlayPause;
    public PhotoMoviePlayer prewedding_mPhotoMoviePlayer;
    private GLSurfaceMovieRenderer prewedding_mMovieRenderer;
    public ViewGroup prewedding_controlContainer;
    private String currentScreen="DetailTemplate";
    public ViewGroup createdNameVideoLayout;
    private SeekBar prewedding_sbControl;
    private final boolean prewedding_isSeekBarTracking = false;
    private TabLayout prewedding_tabLayoutMovie;
    private ImagePickerConfig imagePickerConfig;

    private TextView prewedding_tvControlCurrentTime;
    private TextView prewedding_tvControlTotalTime;
    private ImageView frameImageView;
    private ImageView[] demoImages;
    private ConstraintLayout previewContainer;
    private Button useButton;
    private ImageButton backButton;
    int duration = 0;
    private TextView templateNameText;
    private ActivityTemplatePreviewBinding binding;
    private int prewedding_duration= DurationFragment.DEFAULT_DURATION;
    private PhotoMovieFactory.PhotoMovieType prewedding_mMovieType = PhotoMovieFactory.PhotoMovieType.RANDOM;
    private ArrayList<String> stringArrayList;
    private ArrayList<String> prewedding_selectedPhotos = new ArrayList<>();


    private final ImagePickerLauncher launcher = ImagePicker.registerImagePicker(
            this,
            new JvmContextProvider(this),
            new JvmImagePickerCallback() {

                @Override
                public void onImagePickerResult(ArrayList<Image> imageList) {
                    handleOnActivityResult(imageList);
                }

                @Override
                public Unit invoke(ArrayList<Image> images) {
                    return JvmImagePickerCallback.super.invoke(images);
                }
            }
    );
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Sử dụng ViewBinding
        binding = ActivityTemplatePreviewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Nhận dữ liệu từ intent
        templateId = getIntent().getIntExtra("TEMPLATE_ID", 0);
        framePath = getIntent().getStringExtra("FRAME_PATH");
        musicPath = getIntent().getStringExtra("MUSIC_PATH");
        previewImageRes = getIntent().getIntExtra("PREVIEW_IMAGE", 0);
        templateName = getIntent().getStringExtra("TEMPLATE_NAME");
        Log.d("GIF", "Received framePath: " + framePath);

        // Xử lý nút back
        binding.backButton.setOnClickListener(v -> finish());

        // Optional: Hiện status bar hoặc ẩn navigation
        showStatusBar();
        hideNavigationBar();
        ProgressDialog progressDialog2 = new ProgressDialog(this);
        this.prewedding_progressDialog = progressDialog2;
        progressDialog2.setMessage("Loading...");
        this.prewedding_progressDialog.setCanceledOnTouchOutside(false);
        initView();

        // Removed PlayPauseView listener setup

        initMoviePlayer();
        onPhotoPick(stringArrayList);
        setupSynchronizedMusic();

    }


    private void setupSynchronizedMusic() {
        if (this.musicPath != null) {
            // Show progress dialog while setting up music
            if (this.prewedding_progressDialog != null) {
                this.prewedding_progressDialog.show();
            }

            // Update music URI from the intent
            String prewedding_mMusicUri = musicPath;
            // Set the music to the photo movie player
            this.prewedding_mPhotoMoviePlayer.prewedding_setMusic(this, Uri.parse(prewedding_mMusicUri),
                    new MusicPlayer.OnMusicOKListener() {
                        public void onMusicOK() {
                            new Handler().postDelayed(() -> {
                                prewedding_mPhotoMoviePlayer.seekTo(0);
                                prewedding_mPhotoMoviePlayer.onMovieStarted();

                                // Close progress dialog if showing
                                if (TemplatePreviewActivity.this.prewedding_progressDialog.isShowing()) {
                                    TemplatePreviewActivity.this.prewedding_progressDialog.dismiss();
                                }
                            }, 1000);
                            Log.d("onPrepare", "Music OK");
                        }
                    });
        } else {
            // If no music is provided, pause the music player
            this.prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initView() {
        this.prewedding_ratioFrameLayout = (VideoMaker_RatioFrameLayout) findViewById(R.id.videoContainer);
        this.prewedding_mGLTextureView = (GLTextureView) findViewById(R.id.gl_texture);

        // Removed play/pause button initialization

        ImageButton imageButton = (ImageButton) findViewById(R.id.back_button);
        this.prewedding_btnBack = imageButton;
        imageButton.setOnClickListener(v -> finish());
        Button button = (Button) findViewById(R.id.use_button);
        this.useButton = button;
        run_Banner();
        run_preLoad();
        button.setOnClickListener(v -> {
            if (prewedding_mPhotoMoviePlayer != null && prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null) {
                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
            }

            // Dừng photo movie player nếu đang chạy
            if (prewedding_mPhotoMoviePlayer != null) {
                prewedding_mPhotoMoviePlayer.prewedding_stop();
            }
            duration = getMusicDurationInSeconds(musicPathFinal);
            showInterstitialAd(() -> {
                this.imagePickerConfig = ImagePickerHelper.pickTp(
                        TemplatePreviewActivity.this,
                        launcher,
                        duration
                );
            });
            // Lưu config được trả về từ pickT
        });

        this.prewedding_controlContainer = (ViewGroup) findViewById(R.id.control_container);
        this.prewedding_sbControl = (SeekBar) findViewById(R.id.sb_control);
        this.prewedding_tvControlCurrentTime = (TextView) findViewById(R.id.tv_control_current_time);
        this.prewedding_tvControlTotalTime = (TextView) findViewById(R.id.tv_control_total_time);
        this.prewedding_sbControl.setOnTouchListener((view, motionEvent) -> true);
        String framePath = getIntent().getStringExtra("FRAME_PATH");
        Uri uri = Uri.parse(framePath);
        binding.gifOverlay.setScaleType(ImageView.ScaleType.FIT_XY);
        Glide.with(this).load(uri).into(binding.gifOverlay);

        binding.gifOverlay.setVisibility(View.VISIBLE);
        ViewGroup.LayoutParams layoutParams = binding.gifOverlay.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams params = (ConstraintLayout.LayoutParams) layoutParams;
            // Match the video container's dimensions
            params.width = ConstraintLayout.LayoutParams.MATCH_PARENT;
            params.height = ConstraintLayout.LayoutParams.MATCH_PARENT;
            binding.gifOverlay.setLayoutParams(params);
        }
    }

    private void run_Banner() {
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.BANNER_DETAIL).isOn()) {
            BannerAdManager a=new BannerAdManager();
            a.loadCollapsibleBanner(this, binding.bannerAds, this, getString(R.string.am_detail_template_banner), new AdLoad_BannerCallback() {
                @Override
                public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                    VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(), "banner", logAdLoadFailure.getAdType(), currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage() );

                }

                @Override
                public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                    VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"banner",logAdLoaded.getAdType(),currentScreen);

                }

                @Override
                public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                    VideoMakerApp.getRoasManager().addAdRevenue("banner",logAdRevenue.getRevenue());
                    VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"banner",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);


                }

                @Override
                public void onImpression(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                    VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"banner",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);
                    VideoMakerApp.getRoasManager().addAdImpression("banner");
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");

                }

                @Override
                public void onClick(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdClick logAdClick) {
                    VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"banner",logAdClick.getAdType(),currentScreen);
                    VideoMakerApp.getRoasManager().addAdClick("banner");
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");

                }

                @Override
                public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                    VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"banner",logAdRequested.getAdType(),currentScreen);

                }
            });

        }
    }
    ArrayList<String> adIds = new ArrayList<>();
    void run_preLoad()
    {
        adIds.add(getString(R.string.am_detail_template_inter));
        InterAdManager_preloadLiveData.INSTANCE.preloadAd(
                this,
                adIds,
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


                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                        VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"interstitial",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());
                    }
                }
        );
    }

    @SuppressWarnings("deprecation")
    private void showStatusBar() {
        Window window = getWindow();
        window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        View view = window.getDecorView();
        view.setSystemUiVisibility(view.getSystemUiVisibility() | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
    }
    private void showInterstitialAd(Runnable onAdDismissed) {
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.INTER_DETAIL).isOn()) {
            InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(TemplatePreviewActivity.this, getString(R.string.am_detail_template_inter), new AdShow_InterstitialCallback() {
                @Override
                public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                    VideoMakerApp.getRoasManager().addAdClick("interstitial");
                    VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"interstitial",logAdClick.getAdType(),currentScreen);

                }

                @Override
                public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                onAdDismissed.run();
                }

                @Override
                public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                    VideoMakerApp.getAdEventTracker().logAdShowFailure(logAdShowFailure.getAdUnitId(),"interstitial",logAdShowFailure.getAdType(),currentScreen, logAdShowFailure.getErrorCode(), logAdShowFailure.getErrorMessage());
                    Log.d("AdDebug", "Ad failed to show, running onAdDismissed Runnable");
                onAdDismissed.run();
                }

                @Override
                public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                    VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"interstitial", logAdImpression.getRevenue(), logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);
                    VideoMakerApp.getRoasManager().addAdImpression("interstitial");


                }

                @Override
                public void onAdShowed(@NonNull String s) {
                    Log.d("log", "onAdShowed");
                }
            }, true);
        }else {
          onAdDismissed.run();
        }


    }

    private void hideNavigationBar() {
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
        decorView.setSystemUiVisibility(uiOptions);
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
                TemplatePreviewActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        TemplatePreviewActivity.this.prewedding_mPhotoMoviePlayer.prewedding_start();
                    }
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {
                _MLog.i("onPrepare", "onPrepare error");
            }
        });
    }

    @Override
    public void onMovieEnd() {
        // Video will automatically loop as we set it in initMoviePlayer
    }

    @Override
    public void onMoviePaused() {
        // Not used now as we removed pause functionality
    }

    @Override
    public void onMovieResumed() {
        // Not used now as we removed pause functionality
    }

    @Override
    public void onMovieStarted() {
        _MLog.d(TAG, "onTemplateStarted");
    }

    @Override
    public void onMovieUpdate(int i) {
        if (!this.prewedding_isSeekBarTracking) {
            int round = Math.round(((float) i) / 1000.0f);
            this.prewedding_sbControl.setProgress(round);
            this.prewedding_tvControlCurrentTime.setText(DeviceUtils.getTimeString(round));
        }
    }

    public void onPhotoPick(ArrayList<String> arrayList) {
        this.stringArrayList = arrayList;
        // Tạo danh sách ảnh mẫu
        ArrayList<String> samplePhotos = new ArrayList<>();
        samplePhotos.add(Uri.parse("android.resource://" + getPackageName() + "/" + previewImageRes).toString());
        samplePhotos.add(Uri.parse("android.resource://" + getPackageName() + "/" + R.drawable.love1ex).toString());
        samplePhotos.add(Uri.parse("android.resource://" + getPackageName() + "/" + R.drawable.mc3ex).toString());

        // Tạo danh sách SimplePhotoData
        ArrayList<SimplePhotoData> arrayList2 = new ArrayList<>(samplePhotos.size());
        for (String photoPath : samplePhotos) {
            arrayList2.add(new SimplePhotoData(this, photoPath, 2));
        }

        PhotoSource photoSource = new PhotoSource(arrayList2);
        if (this.prewedding_mPhotoMoviePlayer == null) {
            startPlay(photoSource); // Xem trước video
        } else {
            createVideo(photoSource, PhotoMovieFactory.PhotoMovieType.GRADIENT); // Tạo video
        }
    }

    private void startPlay(PhotoSource photoSource) {
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(photoSource, this.prewedding_mMovieType, this.prewedding_duration);
        this.prewedding_mPhotoMovie = generatePhotoMovie;
        this.prewedding_mPhotoMoviePlayer.prewedding_setDataSource(generatePhotoMovie);
        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();
    }

    public void createVideo(PhotoSource photoSource, PhotoMovieFactory.PhotoMovieType photoMovieType) {
        PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;

        // No need to check for pause anymore - we just start fresh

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
                TemplatePreviewActivity.this.runOnUiThread(() -> {
                    TemplatePreviewActivity.this.startVideo();
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Đóng progress dialog nếu đang hiển thị
                            if (TemplatePreviewActivity.this.prewedding_progressDialog.isShowing()) {
                                TemplatePreviewActivity.this.prewedding_progressDialog.dismiss();
                            }
                        }
                    }, 1000);
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {
                if (TemplatePreviewActivity.this.prewedding_progressDialog != null) {
                    TemplatePreviewActivity.this.prewedding_progressDialog.dismiss();
                }
                Log.d("onPrepare", "onPrepare onError");
            }
        });

        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();

    }

    public void startVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_start();
        int duration2 = this.prewedding_mPhotoMovie.prewedding_getDuration() / 1000;
        this.prewedding_tvControlTotalTime.setText(DeviceUtils.getTimeString(duration2));
        this.prewedding_sbControl.setMax(duration2);
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Dừng và giải phóng PhotoMoviePlayer nếu có
        if (prewedding_mPhotoMoviePlayer != null) {
            try {
                prewedding_mPhotoMoviePlayer.prewedding_stop();
                prewedding_mPhotoMoviePlayer = null; // nếu không dùng lại nữa
            } catch (Exception e) {
                Log.e("TemplatePreviewActivity", "Error stopping PhotoMoviePlayer", e);
            }
        }
        // Dừng và giải phóng mediaPlayer nếu có
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
            } catch (IllegalStateException e) {
                Log.w("TemplatePreviewActivity", "MediaPlayer was in invalid state", e);
            } finally {
                mediaPlayer.release();
                mediaPlayer = null;
            }
        }
        binding = null;
        Log.d("TemplatePreviewActivity", "onDestroy: cleaned up resources");
    }


    private void handleOnActivityResult(ArrayList<Image> imageList) {
        musicPathFinal = saveMusicToLocalStorage(Uri.parse(musicPath));
        // Kiểm tra imagePickerConfig có null hay không trước khi sử dụng
        if (imagePickerConfig == null) {
            Log.e("TemplatePreview", "imagePickerConfig is null");
            Toast.makeText(this, "Vui lòng thử lại.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Dừng nhạc trước khi chuyển tiếp
        if (prewedding_mPhotoMoviePlayer != null && prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null) {
            prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
        }

        // Dừng photo movie player nếu đang chạy
        if (prewedding_mPhotoMoviePlayer != null) {
            prewedding_mPhotoMoviePlayer.prewedding_stop();
        }

        // Lấy số lượng ảnh tối đa từ imagePickerConfig
        int maxImages = imagePickerConfig.getRequiredImageCount();

        // Kiểm tra nếu người dùng chọn quá nhiều ảnh
        if (imageList != null && imageList.size() > maxImages) {
            Toast.makeText(this, "Bạn chỉ có thể chọn tối đa " + maxImages + " ảnh", Toast.LENGTH_SHORT).show();
            return;
        }

        // Kiểm tra nếu người dùng không chọn ảnh nào
        if (imageList == null || imageList.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ít nhất một ảnh", Toast.LENGTH_SHORT).show();
            return;
        }

        // Lấy đường dẫn của các ảnh đã chọn
        ArrayList<String> selectedPaths = new ArrayList<>();
        for (Image img : imageList) {
            if (img != null && img.getUri() != null) {
                selectedPaths.add(String.valueOf(img.getUri()));
            }
        }

        // Chuyển sang TemplateActivity để tạo video
        Intent intent = new Intent(TemplatePreviewActivity.this, TemplateActivity.class);
        intent.putExtra("TEMPLATE_ID", templateId);
        intent.putExtra("FRAME_PATH", framePath);
        Log.d("GIF", "Received framePath: " + framePath);
        intent.putExtra("MUSIC_PATH", musicPathFinal);
        intent.putStringArrayListExtra("SELECTED_PHOTOS", selectedPaths);
        intent.putExtra("MUSIC_DURATION", duration);
        startActivity(intent);
    }


    private int getMusicDurationInSeconds(String musicPath) {
        int musicDurationInSeconds = 0;

        if (musicPath != null) {
            try {
                MediaMetadataRetriever retriever = new MediaMetadataRetriever();
                retriever.setDataSource(musicPath);
                String durationStr = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
                if (durationStr != null) {
                    long durationMs = Long.parseLong(durationStr);
                    musicDurationInSeconds = Math.round(durationMs / 1000.0f); // Làm tròn thay vì cắt
                    Log.d("MusicDuration", "Calculated duration: " + musicDurationInSeconds + " seconds");
                    return musicDurationInSeconds;
                }
            } catch (Exception e) {
                Log.e("MusicDuration", "Error getting music duration", e);
            }
        }

        // Default duration nếu không tính được
        return 10;
    }
    private String saveMusicToLocalStorage(Uri musicUri) {
        try {
            // Sử dụng thư mục Download công cộng
            File downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            File musicDir = new File(downloadDir, "VideoMaker");
            if (!musicDir.exists()) {
                musicDir.mkdirs();
            }

            // Tạo file đích
            String fileName = "template_music_" + System.currentTimeMillis() + ".mp3";
            File destFile = new File(musicDir, fileName);

            // Mở InputStream từ URI và OutputStream đến file đích
            InputStream inputStream = getContentResolver().openInputStream(musicUri);
            FileOutputStream outputStream = new FileOutputStream(destFile);

            // Sao chép dữ liệu
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            // Đóng streams
            inputStream.close();
            outputStream.close();

            // Thêm file vào Media Scanner để hiển thị trong ứng dụng Gallery
            MediaScannerConnection.scanFile(this,
                    new String[]{destFile.getAbsolutePath()},
                    new String[]{"audio/mp3"},
                    null);

            // Trả về đường dẫn đầy đủ đến file nhạc đã lưu
            return destFile.getAbsolutePath();

        } catch (IOException e) {
            Log.e("TemplateActivity", "Failed to save music file", e);
            return null;
        }
    }
}
