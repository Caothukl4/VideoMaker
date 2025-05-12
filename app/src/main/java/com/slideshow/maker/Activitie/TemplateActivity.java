package com.slideshow.maker.Activitie;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.RawRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.work.WorkManager;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFprobeKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.arthenica.ffmpegkit.Level;
import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.material.tabs.TabLayout;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.AdShow_RewardCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.VideoMaker_UriUtil;
import com.slideshow.maker.adaper.ViewPagerAdapter;
import com.slideshow.maker.ads.natip.NativeVideoCreationView;
import com.slideshow.maker.base.WorkingManager;
import com.slideshow.maker.base.viewmodel.BaseViewModel;
import com.slideshow.maker.dialog.LoadingDialogApp;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.features.widget.EditTextApp;
import com.slideshow.maker.features.widget.TextViewApp;
import com.slideshow.maker.fragment.VideoMaker_Movie.DurationFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.FilterFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.FrameFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.MusicFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.RatioFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.TransferFragment;
import com.slideshow.maker.helper.DeviceUtils;
import com.slideshow.maker.helper.ImagePickerHelper;
import com.slideshow.maker.model.AnimationTemplate;
import com.slideshow.maker.model.TemplateModel;
import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.storage.TemplateManager;
import com.slideshow.maker.storage.VideoStoreManager;
import com.slideshow.maker.utils.Contants;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.FileUtils;
import com.slideshow.maker.utils.GlideUtil;
import com.slideshow.maker.utils.ImageUtil;
import com.slideshow.maker.utils.TemplateUtil;
import com.slideshow.maker.utils.ThreadUtils;
import com.slideshow.maker.utils.VideoUtil;
import com.slideshow.maker.viewsvideo.PlayPauseView;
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
import com.triple.photo.video.maker.databinding.ActivityTemplateBinding;
import com.triple.photo.video.maker.databinding.ActivityTemplatePreviewBinding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;


public class TemplateActivity extends AppCompatActivity implements IMovieTimer.MovieListener,MusicFragment.MusicFragmentListener,View.OnClickListener {
    private ActivityTemplateBinding binding;
    private static final int REQUEST_MUSIC = 234;
    private MediaPlayer mediaPlayer;
    private String prewedding_path; // Đường dẫn đến thư mục chứa nhạc
    private String prewedding_audioPath; // Đường dẫn âm thanh được sử dụng khi render
    private Uri prewedding_mMusicUri; // Uri của file nhạc
    private String prewedding_musicPath;
    private File initVideoFile;
    String overlayGifPath;
    private int templateId;
    private CompositeDisposable compositeDisposable = new CompositeDisposable();

    private String framePath;
    private String musicPath;
    List<String> adUnitIdsPre = new ArrayList<>();
    public ProgressDialog prewedding_progressDialog;
    public PhotoMoviePlayer prewedding_mPhotoMoviePlayer;
    private GLMovieRecorder gLMovieRecorder;
    private final Handler prewedding_handler = new Handler();

    private GLSurfaceMovieRenderer prewedding_mMovieRenderer;
    private PhotoMovieFactory.PhotoMovieType prewedding_mMovieType = PhotoMovieFactory.PhotoMovieType.RANDOM;
    private GLTextureView prewedding_mGLTextureView;
    VideoMaker_RatioFrameLayout prewedding_ratioFrameLayout;
    private PhotoMovie prewedding_mPhotoMovie;
    public ViewGroup prewedding_controlContainer;

    public ViewGroup createdNameVideoLayout;
    private SeekBar prewedding_sbControl;
    private TextView prewedding_tvControlCurrentTime;
    private TextView prewedding_tvControlTotalTime;
    private int prewedding_duration = DurationFragment.DEFAULT_DURATION;
    private ArrayList<String> stringArrayList;
    ImageView prewedding_btnBack;
    private LoadingDialogApp loadingDialogApp;
    TextView prewedding_tittletxt;
    TextView prewedding_btnFinish;
    String videoDurationStr;
    private File outputFile;
    private int durationmusic = 0;

    PlayPauseView prewedding_btnPlayPause;
    private RelativeLayout createdNameVideoLayoutpa;

    public ViewGroup DisCardVideoLayout;
    File tempOutputFile;
    private long adRequestTime = 0;
    private RelativeLayout DisCardVideoLayoutpa;
    private NativeVideoCreationView nativeCreateSuccess;


    public TextView prewedding_tvSaving;
    public String thumbnail;
    private String currentScreen = "TemplateScreen";
    private ViewPager prewedding_viewPagerMovie;


    private final boolean prewedding_isSeekBarTracking = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        stringArrayList = getIntent().getExtras().getStringArrayList("SELECTED_PHOTOS");
        // Sử dụng ViewBinding
        binding = ActivityTemplateBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Nhận dữ liệu từ intent
        templateId = getIntent().getIntExtra("TEMPLATE_ID", 0);
        framePath = getIntent().getStringExtra("FRAME_PATH");
        musicPath = getIntent().getStringExtra("MUSIC_PATH");
        durationmusic = getIntent().getIntExtra("MUSIC_DURATION", 0);
        Log.d("MUSIC", "MUSIC_DURATION: " + durationmusic);
        Log.d("GIF", "Received framePath: " + framePath);
        Log.d("MUSIC", "Received musicPath: " + musicPath);
        this.prewedding_mMusicUri = Uri.parse(musicPath);

        // Optional: Hiện status bar hoặc ẩn navigation
        showStatusBar();
        hideNavigationBar();
        ProgressDialog progressDialog2 = new ProgressDialog(this);
        this.prewedding_progressDialog = progressDialog2;
        progressDialog2.setMessage("Loading...");
        this.prewedding_progressDialog.setCanceledOnTouchOutside(false);
        initView();
        this.prewedding_btnPlayPause.prewedding_setPlayPauseListener(new PlayPauseView.PlayPauseListener() {
            public void play() {
                TemplateActivity.this.onResumeVideo();
            }

            public void pause() {
                TemplateActivity.this.onPauseVideo();
            }
        });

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

        this.prewedding_path = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/StoryMaker";
        File folder = new File(prewedding_path);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        int i = 0;
        for (int resId : iArr) {
            String name = "unknown";
            try {
                name = getResources().getResourceEntryName(resId);
            } catch (Exception e) {
                Log.e("TAG", "Invalid resId: " + resId);
                continue; // skip if invalid
            }

            String filePath = prewedding_path + File.separator + name + ".mp3"; // hoặc .m4r nếu đúng
            File outputFile = new File(filePath);
            if (outputFile.exists()) {
                Log.d("TAG", "File already exists: " + filePath);
                continue;
            }

            try {
                CopyRAWtoSDCard(resId, filePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        getMusicData(i);
        initMoviePlayer();
        onPhotoPick(stringArrayList);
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
    private final Runnable alphaRunnable = new Runnable() {
        public void run() {
            TemplateActivity.this.prewedding_controlContainer.animate().alpha(0.0f).setListener(new Animator.AnimatorListener() {
                public void onAnimationCancel(Animator animator) {
                }

                public void onAnimationRepeat(Animator animator) {
                }

                public void onAnimationStart(Animator animator) {
                }

                public void onAnimationEnd(Animator animator) {
                    TemplateActivity.this.prewedding_controlContainer.setVisibility(View.GONE);
                }
            }).start();
        }
    };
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
                TemplateActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        TemplateActivity.this.prewedding_mPhotoMoviePlayer.prewedding_start();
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
    @SuppressLint("ClickableViewAccessibility")
    private void initView() {
        this.prewedding_ratioFrameLayout = (VideoMaker_RatioFrameLayout) findViewById(R.id.videoContainer);
        this.prewedding_mGLTextureView = (GLTextureView) findViewById(R.id.gl_texture);
        this.prewedding_btnPlayPause = (PlayPauseView) findViewById(R.id.btn_play_pause);

        // Removed play/pause button initialization

        ImageView imageView = (ImageView) findViewById(R.id.btnBack);
        this.prewedding_btnBack = imageView;
        imageView.setOnClickListener(this);
        TextView imageView2 = (TextView) findViewById(R.id.btnFinish);
        this.prewedding_btnFinish = imageView2;
        imageView2.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.selected_album);
        this.prewedding_tittletxt = textView;
        textView.setText("Template View");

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
        String framePath = getIntent().getStringExtra("FRAME_PATH");
        Uri uri = Uri.parse(framePath);
        binding.gifOverlay.setScaleType(ImageView.ScaleType.FIT_XY);
        Glide.with(this).load(uri).into(binding.gifOverlay);
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewpagerMovie);
        this.prewedding_viewPagerMovie = viewPager;
        setupViewPager(viewPager);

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

    private void setupViewPager(ViewPager viewPager) {
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());

        MusicFragment musicFragment = new MusicFragment();
        viewPagerAdapter.addFrag(musicFragment, getString(R.string.str_music));
        musicFragment.prewedding_setMusicFragmentListener(this);
        viewPager.setAdapter(viewPagerAdapter);

        // Thêm listener để xử lý sự kiện chuyển tab
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                // Không cần xử lý
            }

            @Override
            public void onPageSelected(int position) {
                // Khi tab được chọn (position 0 là Music tab)
                if (position == 0) {
                    // Tạm dừng phát nhạc khi chuyển đến tab Music
                    if (prewedding_mPhotoMoviePlayer != null && prewedding_mPhotoMoviePlayer.isPlaying()) {
                        onPauseVideo();
                        // Cập nhật trạng thái của nút play/pause
                        if (prewedding_btnPlayPause != null) {
                            prewedding_btnPlayPause.setprewedding_isPlaying(false);
                        }
                    }
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                // Không cần xử lý
            }
        });
    }


    private void startPlay(PhotoSource photoSource) {
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(photoSource, this.prewedding_mMovieType, this.prewedding_duration);
        this.prewedding_mPhotoMovie = generatePhotoMovie;
        this.prewedding_mPhotoMoviePlayer.prewedding_setDataSource(generatePhotoMovie);
        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();
    }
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
                TemplateActivity.this.runOnUiThread(() -> {
                    TemplateActivity.this.startVideo();
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Đóng progress dialog nếu đang hiển thị
                            if (TemplateActivity.this.prewedding_progressDialog.isShowing()) {
                                TemplateActivity.this.prewedding_progressDialog.dismiss();
                            }
                        }
                    }, 1000);
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {
                if (TemplateActivity.this.prewedding_progressDialog != null) {
                    TemplateActivity.this.prewedding_progressDialog.dismiss();
                }
                Log.d("onPrepare", "onPrepare onError");
            }
        });

        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();

        if (this.prewedding_mMusicUri != null) {
            if (this.prewedding_progressDialog != null) {
                this.prewedding_progressDialog.show();
            }

            this.prewedding_mPhotoMoviePlayer.prewedding_setMusic(this, this.prewedding_mMusicUri, () -> {
                new Handler().postDelayed(() -> {
                    prewedding_mPhotoMoviePlayer.seekTo(0);
                    prewedding_mPhotoMoviePlayer.onMovieStarted();
                    // Đóng progress dialog nếu đang hiển thị
                    if (TemplateActivity.this.prewedding_progressDialog.isShowing()) {
                        TemplateActivity.this.prewedding_progressDialog.dismiss();
                    }
                }, 1000);
                Log.d("onPrepare", "Music OK");
            });
        } else {
            this.prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
        }
    }
    public void startVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_start();
        int duration2 = this.prewedding_mPhotoMovie.prewedding_getDuration() / 1000;
        this.prewedding_tvControlTotalTime.setText(DeviceUtils.getTimeString(duration2));
        this.prewedding_sbControl.setMax(duration2);
    }

    @Override
    public void onMovieEnd() {

    }

    @Override
    public void onMoviePaused() {

    }

    @Override
    public void onMovieResumed() {

    }

    @Override
    public void onMovieStarted() {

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

    @Override
    public void onMovieUpdate(int i) {
        if (!this.prewedding_isSeekBarTracking) {
            int round = Math.round(((float) i) / 1000.0f);
            this.prewedding_sbControl.setProgress(round);
            this.prewedding_tvControlCurrentTime.setText(DeviceUtils.getTimeString(round));
        }
    }
    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (binding.frVideoSuccess.getVisibility() != View.VISIBLE) {
            PhotoDiscardDialog photoDiscardDialog = new PhotoDiscardDialog(TemplateActivity.this);
            Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
            photoDiscardDialog.setCancelable(false);
            TemplateActivity.this.onPauseVideo();
            photoDiscardDialog.show();
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        compositeDisposable.clear(); // Clean up Rx subscriptions
    }
    public void onPauseVideo() {
        if (prewedding_mPhotoMoviePlayer != null) {
            // Tạm dừng video
            prewedding_mPhotoMoviePlayer.prewedding_pause();

            // Đảm bảo âm thanh cũng tạm dừng
            if (prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null &&
                    prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.isPlaying()) {
                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
            }

            // Cập nhật trạng thái UI
            if (prewedding_btnPlayPause != null) {
                prewedding_btnPlayPause.setprewedding_isPlaying(false);
            }
        }
    }

    public void onResumeVideo() {
        if (prewedding_mPhotoMoviePlayer != null) {
            // Tiếp tục phát video
            prewedding_mPhotoMoviePlayer.prewedding_start();

            // Đảm bảo âm thanh cũng được phát lại
            if (prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null) {
                // Tiếp tục phát nhạc từ vị trí hiện tại của video
                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.start();
            }

            // Cập nhật trạng thái UI
            if (prewedding_btnPlayPause != null) {
                prewedding_btnPlayPause.setprewedding_isPlaying(true);
            }
        }
    }
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnBack) {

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


    @SuppressLint("SetTextI18n")
    public void saveVideo() {
        EditTextApp edName = findViewById(R.id.edName);
        TextViewApp textViewApp = findViewById(R.id.textLoiUserNhapTen);
        findViewById(R.id.btnBack).setEnabled(true);
        // Vô hiệu hóa tất cả các tab
//        setTabsEnabled(false);
        findViewById(R.id.btnBack).setEnabled(true);
//        setTabsEnabled(true);
        binding.bannerAds.setVisibility(View.VISIBLE);
        fix(edName, textViewApp);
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
                    nameVideo = TemplateManager.checkNameTemplate(nameVideo);
                    TemplateActivity.this.onPauseVideo();
                    //dat qc o day
//                    saveCreateVideo(nameVideo);
                    showRewaAds(nameVideo);
                    // Kích hoạt lại các tab sau khi lưu xong
                    findViewById(R.id.btnBack).setEnabled(true);
//                    setTabsEnabled(true);
                    binding.bannerAds.setVisibility(View.VISIBLE);
                } else {
                    edName.requestFocus();
                    textViewApp.setVisibility(View.VISIBLE);
                    // Kích hoạt lại các tab nếu không có tên video
//                    setTabsEnabled(true);
                }
            });

            binding.createNameVideo.cancelDialogSaveVideoBtn.setOnClickListener(v -> {
                VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.cancelDialogSaveVideoBtn), Contants.KEY_VIDEO_NAME_CLICK_DISCARD, Contants.SAVE_VIDEO);
                createdNameVideoLayoutpa.setVisibility(View.GONE);
                binding.createNameVideo.edName.setText("");
                findViewById(R.id.btnBack).setEnabled(true);
//                setTabsEnabled(true);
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


    private void initToLoad(TemplateModel templateModel) {
        loadingDialogApp = new LoadingDialogApp();
        loadingDialogApp.show(getSupportFragmentManager(), LoadingDialogApp.class.getName());

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            File file = (templateModel != null && templateModel.getTemplatePath() != null) ? new File(String.valueOf(templateModel.getTemplatePath())) : null;

            if (file != null) {
                Disposable disposable = moveFile(file)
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

                compositeDisposable.add(disposable); // Nếu bạn đang dùng RxJava lifecycle management

            } else {
                System.err.println("File is null or does not exist, unable to proceed.");
                runOnUiThread(() -> {
                    Toast.makeText(getApplicationContext(), "File is null or does not exist", Toast.LENGTH_SHORT).show();
                    loadingDialogApp.dismissAllowingStateLoss();
                });
            }
        }, 300);
    }

    private Observable<Boolean> moveFile(File sourceFile) {
        return Observable.create(emitter -> {
            try {
                FileUtils.moveFileNew(sourceFile);
                emitter.onNext(true);
                emitter.onComplete();
            } catch (Exception e) {
                emitter.onError(e);
            }
        });
    }
    public void onPause() {
        super.onPause();
        VideoMakerApp.getRoasManager().sendSessionReport();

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
//                        setTabsEnabled(true);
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
    public void saveCreateVideo(String nameVideo) {
        // First, pause the player
        this.prewedding_mPhotoMoviePlayer.prewedding_pause();

        // Show a processing UI
        binding.frVideoProcessing.setVisibility(View.VISIBLE);

        // Initialize video recording with current implementation
        GLMovieRecorder gLMovieRecorder = new GLMovieRecorder(this);
//        tempOutputFile = new File(getExternalCacheDir(),
//                "temp_" + nameVideo + "_" + System.currentTimeMillis() + ".mp4");
//        Log.d("TemplateActivity", "Initial output file path: " + tempOutputFile.getAbsolutePath());

        // Step 3: Final output file path (what users see)
        outputFile = new File(getExternalFilesDir(Environment.DIRECTORY_MOVIES),
                nameVideo + "_" + System.currentTimeMillis() + ".mp4");
        Log.d("TemplateActivity", "Final output file path: " + outputFile.getAbsolutePath());

        // Store output file path for later use
        initVideoFile = initVideoCacheFile(nameVideo); // Make sure this is the FINAL file we'll use

        // Configure video recorder
        gLMovieRecorder.configOutput(
                this.prewedding_mGLTextureView.getWidth(),
                this.prewedding_mGLTextureView.getHeight(),
                4000000, // Bitrate
                30,      // Framerate
                1,       // Speed
                initVideoFile.getAbsolutePath());

        // Create and configure PhotoMovie
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(
                this.prewedding_mPhotoMovie.getPhotoSource(),
                this.prewedding_mMovieType,
                this.prewedding_duration);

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

        // Start recording
        gLMovieRecorder.prewedding_startRecord(new GLMovieRecorder.OnRecordListener() {
            @Override
            public void onRecordFinish(boolean success) {
                if (success) {
                    try {
                        // Lưu .gif vào file tạm thời
                        overlayGifPath = saveGifToTempFile(framePath, "frame_overlay.gif");
                        Log.d("overlay", overlayGifPath);
                    } catch (IOException e) {
                        // Lỗi khi lưu .gif
                        Log.e("FFmpeg", "Error saving .gif to temp file: " + e.getMessage());
                        e.printStackTrace();
                        overlayGifPath = null; // fallback nếu muốn FFmpeg vẫn chạy không overlay
                    }

                    // IMPORTANT: Process the temporary output file to create the FINAL output file
                    processVideoWithFFmpeg(initVideoFile, outputFile, overlayGifPath, () -> {
                        finishRecordVideo(gLMovieRecorder, outputFile, nameVideo, true);
                    });

                } else {
                    // Handle recording failure
                    runOnUiThread(() -> {
                        Toast.makeText(TemplateActivity.this,
                                "Failed to record video", Toast.LENGTH_LONG).show();
                        binding.frVideoProcessing.setVisibility(View.GONE);
                        finishRecordVideo(gLMovieRecorder, initVideoFile, nameVideo, false);
                    });
                }

            }

            public void onRecordProgress(final int progress, final int total) {
                ProgressBar progressBar = findViewById(R.id.progressBar);
                TextView textViewPercentage = findViewById(R.id.tvProgress);
                TemplateActivity.this.runOnUiThread(() -> {
                    int per = ((int) ((((float) progress) / ((float) total)) * 100.0f));
                    if (per > 100) {
                        per = 100;
                    }
                    ImageView videoThumbnail = findViewById(R.id.videoThumbnailProcessing);
                    progressBar.setProgress(per);
                    textViewPercentage.setText(String.valueOf(per) + "%");
                    GlideUtil.INSTANCE.loadImage(TemplateActivity.this, videoThumbnail, stringArrayList.get(0));
                });
            }
        });
        deleteVideoCache(initVideoFile);
    }
    private String formatDuration(float seconds) {
        int hours = (int) (seconds / 3600);
        int minutes = (int) ((seconds % 3600) / 60);
        int secs = (int) (seconds % 60);
        return String.format("%02d:%02d:%02d", hours, minutes, secs);
    }



    private void finishRecordVideo(GLMovieRecorder gLMovieRecorder2, File file, String nameVideo, boolean z) {
        videoDurationStr = formatDuration(durationmusic);
        long currentTimeMillis = System.currentTimeMillis();
        String access$100 = MovieActivity.TAG;
        _MLog.i(access$100, "onRecordFinish:" + (0L));

        if (z) {
            TemplateActivity.this.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(initVideoFile)));
            TemplateActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
            TemplateActivity.this.binding.frVideoSuccess.setVisibility(View.VISIBLE);

            // Load success ad and set click listeners for buttons
            if (TemplateActivity.this.nativeCreateSuccess != null) {
                TemplateActivity.this.nativeCreateSuccess.loadAd();
            }

            thumbnail = TemplateUtil.createThumbnailWithOverlay(TemplateActivity.this, outputFile.getAbsolutePath(), framePath);

            //load ad native refix
            ViewGroup adContainer = findViewById(R.id.bannerAdsExitSaved);
            load_adNative(getString(R.string.pop_up_hooray), AdConfig.POP_UP_HOORAY, adContainer);
            TemplateModel templateModel = new TemplateModel(
                    nameVideo,
                    System.currentTimeMillis(),
                    videoDurationStr,
                    thumbnail,
                    outputFile.getPath()
            );

            Log.d("TemplateModel", templateModel.toString());
            Log.d("TemplateModel",nameVideo);
            Log.d("TemplateModel",outputFile.getPath());
            Log.d("TemplateModel",videoDurationStr);
            Log.d("TemplateModel",thumbnail);

//            initToLoad(templateModel);
            Log.d("TemplateActivity", templateModel.toString());  // Log thông tin template model

            findViewById(R.id.btn_go_to_home).setOnClickListener(view -> {
                Log.d("TemplateActivity", "Go to home button clicked");

                // VideoModel videoModel = new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), thumbnailPath, ratioVideo);

                Log.d("TemplateActivity", "Saving template...");
                TemplateManager.saveTemplate(templateModel);
                Log.d("TemplateActivity", "Template saved");

                Log.d("TemplateActivity", "Navigating back to home...");
                Intent intent = new Intent(TemplateActivity.this, HomeActivityV2.class);
                startActivity(intent);
            });


        } else {
            Toast.makeText(TemplateActivity.this.getApplicationContext(), "Record error!", Toast.LENGTH_LONG).show();
        }

        if (gLMovieRecorder2.getAudioRecordException() != null) {
            Log.e("XXXXXXXX", Objects.requireNonNull(gLMovieRecorder2.getAudioRecordException().getMessage()));
            Context applicationContext = TemplateActivity.this.getApplicationContext();
            Toast.makeText(applicationContext, "record audio failed:" + gLMovieRecorder2.getAudioRecordException().toString(), Toast.LENGTH_LONG).show();
        }

        TemplateActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
    }
    private void processVideoWithFFmpeg(File inputVideo, File outputVideo, String overlayPath,OnFFmpegComplete callback) {
        try {
            // Kiểm tra overlay
            if (overlayPath != null && !overlayPath.isEmpty()) {
                File overlayFile = new File(overlayPath);
                if (!overlayFile.exists()) {
                    Log.e("FFmpeg", "Overlay file does not exist: " + overlayPath);
                    runOnUiThread(() -> Toast.makeText(TemplateActivity.this, "Overlay file not found", Toast.LENGTH_LONG).show());
                    return;
                }
            }

            // Kiểm tra nếu có nhạc
            boolean hasMusicToAdd = prewedding_audioPath != null && !prewedding_audioPath.isEmpty();

            if (hasMusicToAdd) {
                // Trước tiên, lấy thời lượng của file âm nhạc
                FFprobeKit.executeAsync("-v error -show_entries format=duration -of default=noprint_wrappers=1:nokey=1 " + prewedding_audioPath,
                        session -> {
                            if (ReturnCode.isSuccess(session.getReturnCode())) {
                                String durationStr = session.getOutput().trim();
                                float musicDuration = Float.parseFloat(durationStr);
                                Log.d("FFmpeg", "Music duration: " + musicDuration + " seconds");

                                // Bây giờ xử lý video với thời lượng âm nhạc đã biết
                                String ffmpegCommand;

                                if (overlayPath != null && !overlayPath.isEmpty()) {
                                    // Thêm cả overlay và nhạc
//                                    ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
//                                            " -stream_loop -1 -i " + overlayPath +
//                                            " -i " + prewedding_audioPath +
//                                            " -filter_complex " +
//                                            "\"[0:v]scale=270:420[scaled];" +
//                                            " [1:v]scale=270:420[ol];" +
//                                            " [scaled][ol]overlay=0:0:format=auto,format=yuv420p[outv]\"" +
//                                            " -map \"[outv]\" -map 2:a" +
//                                            " -c:v mpeg4 -c:a aac -b:a 192k" +
//                                            " -t " + musicDuration + " " +
//                                            outputVideo.getAbsolutePath();
                                    ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                                            " -stream_loop -1 -i " + overlayPath +
                                            " -i " + prewedding_audioPath +
                                            " -filter_complex " +
                                            "\"[0:v]scale=1080x1920[scaled];" +
                                            " [1:v]scale=1080x1920[ol];" +
                                            " [scaled][ol]overlay=0:0:format=auto,format=yuv420p,setsar=1[outv]\"" +
                                            " -map \"[outv]\" -map 2:a" +
                                            " -c:v mpeg4 -c:a aac -b:a 192k" +
                                            " -t " + musicDuration + " " +
                                            outputVideo.getAbsolutePath();

                                } else {
                                    // Không overlay, chỉ thêm nhạc
                                    ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                                            " -i " + prewedding_audioPath +
                                            " -filter_complex " +
                                            "\"[0:v]loop=loop=-1:size=1:start=0[loopedvid]\"" +
                                            " -map \"[loopedvid]\" -map 1:a " +
                                            " -c:v mpeg4 -preset medium -crf 23" +
                                            " -c:a aac -b:a 192k " +
                                            " -t " + musicDuration + " " +  // Đặt thời lượng video bằng thời lượng âm nhạc
                                            outputVideo.getAbsolutePath();
                                }

                                executeFFmpegCommand(ffmpegCommand, inputVideo, outputVideo, callback);
                            } else {
                                Log.e("FFmpeg", "Failed to get music duration");
                                processVideoWithoutMusic(inputVideo, outputVideo, overlayPath,callback);
                            }
                        });
            } else {
                // Xử lý video không có nhạc
                processVideoWithoutMusic(inputVideo, outputVideo, overlayPath,callback);
            }
        } catch (Exception e) {
            Log.e("FFmpeg", "Error executing FFmpeg", e);
            runOnUiThread(() -> {
                Toast.makeText(TemplateActivity.this,
                        "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                binding.frVideoProcessing.setVisibility(View.GONE);
            });
        }
    }

    private void processVideoWithoutMusic(File inputVideo, File outputVideo, String overlayPath,OnFFmpegComplete callback) {
        String ffmpegCommand;

        if (overlayPath != null && !overlayPath.isEmpty()) {
            // Chỉ có overlay, không có nhạc
            ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                    " -stream_loop -1 -i " + overlayPath +
                    " -filter_complex " +
                    "[1:v]format=rgba[gif];" +
                    "[0:v][gif]overlay=0:0:shortest=1:eof_action=pass,format=yuv420p[v]" +
                    " -map [v] -map 0:a? -c:v mpeg4 -c:a copy " +
                    outputVideo.getAbsolutePath();
        } else {
            // Không overlay và không nhạc
            ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                    " -c:v mpeg4 -preset medium -crf 23" +
                    " -c:a aac -b:a 128k " +
                    outputVideo.getAbsolutePath();
        }

        executeFFmpegCommand(ffmpegCommand, inputVideo, outputVideo, callback);
    }

    private void executeFFmpegCommand(String ffmpegCommand, File inputVideo, File outputVideo, OnFFmpegComplete callback) {
        Log.d("FFmpeg", "Running command: " + ffmpegCommand);

        FFmpegKit.executeAsync(ffmpegCommand, session -> {
            ReturnCode returnCode = session.getReturnCode();

            if (ReturnCode.isSuccess(returnCode)) {
                Log.d("FFmpeg", "Command execution completed successfully");

                inputVideo.delete();
                saveToMediaStore(outputVideo);

                runOnUiThread(() -> {
                    callback.onComplete(); // Gọi khi xong
                });
            } else {
                Log.e("FFmpeg", "Command execution failed with rc=" + returnCode);
                Log.e("FFmpeg", "Error logs: " + session.getAllLogsAsString());

                runOnUiThread(() -> {
                    Toast.makeText(TemplateActivity.this,
                            "Failed to process video with FFmpeg", Toast.LENGTH_LONG).show();
                    binding.frVideoProcessing.setVisibility(View.GONE);
                });
            }
        });
    }

    @Override
    public void onMyMusic() {
        Intent intent = new Intent();
        intent.setType("audio/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        startActivityForResult(intent, REQUEST_MUSIC);
    }

    @Override
    public void onMusicSelected(String name, String path) {
        prewedding_musicPath = path;
        setMusicFromAssets(prewedding_musicPath);
    }

    @Override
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




    private final int[] musicResIds = {
            0, // placeholder cho case 0 (vì case 0 là lấy từ musicPath)
            R.raw.song1, R.raw.song2, R.raw.song3, R.raw.song4, R.raw.song5, R.raw.song6, R.raw.song7, R.raw.song8, R.raw.song9, R.raw.song10, R.raw.song11, R.raw.song12,
            R.raw.cere8, R.raw.cere1, R.raw.cere2, R.raw.cere3, R.raw.cere4, R.raw.cere5, R.raw.cere6, R.raw.cere7,
            R.raw.birth1, R.raw.birth2, R.raw.birth3, R.raw.birth4, R.raw.birth5, R.raw.birth6,
            R.raw.trend1, R.raw.trend2, R.raw.trend3, R.raw.trend4, R.raw.trend5, R.raw.trend6, R.raw.trend7, R.raw.trend8, R.raw.trend9, R.raw.trend10, R.raw.trend11, R.raw.trend12,
            R.raw.new1, R.raw.new2, R.raw.new3, R.raw.new4,
            R.raw.chill1, R.raw.chill2, R.raw.chill3, R.raw.chill4, R.raw.chill5, R.raw.chill6, R.raw.chill7, R.raw.chill8,
            R.raw.love1, R.raw.love2, R.raw.love3, R.raw.love4, R.raw.love5, R.raw.love6
    };
    private void getMusicData(int i) {
        String packageName = getPackageName();
        if (i == 0) {
            this.prewedding_mMusicUri = Uri.parse(musicPath);
            this.prewedding_musicPath = musicPath;
        } else if (i > 0 && i < musicResIds.length) {
            int resId = musicResIds[i];
            this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + resId);
            this.prewedding_musicPath = this.prewedding_path + File.separator + i + ".mp3";
        } else {
            Log.e("getMusicData", "Invalid index: " + i);
        }
    }




    interface OnFFmpegComplete {
        void onComplete();
    }

    private File initVideoCacheFile(String nameVideo) {
        // Tạo tệp trong thư mục cache của ứng dụng
        return new File(getCacheDir(this), nameVideo + ".mp4");
    }

    public File getCacheDir(@NonNull Context context) {
        // Trả về thư mục cache của ứng dụng
        return context.getCacheDir();
    }

    private void deleteVideoCache(File videoFile) {
        // Xóa tệp video sau khi xử lý xong
        if (videoFile.exists()) {
            boolean deleted = videoFile.delete();
            if (deleted) {
                Log.d("VideoCache", "Video file deleted successfully.");
            } else {
                Log.e("VideoCache", "Failed to delete video file.");
            }
        }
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
    private void saveToMediaStore(File videoFile) {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Video.Media.TITLE, videoFile.getName());
        values.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES);
            values.put(MediaStore.Video.Media.IS_PENDING, 1);
        } else {
            values.put(MediaStore.Video.Media.DATA, videoFile.getAbsolutePath());
        }

        ContentResolver contentResolver = getContentResolver();
        Uri collection = MediaStore.Video.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY);
        Uri itemUri = contentResolver.insert(collection, values);

        if (itemUri != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                // Copy file content to media store
                try (OutputStream os = contentResolver.openOutputStream(itemUri)) {
                    Files.copy(videoFile.toPath(), os);
                }

                // Update is_pending flag
                values.clear();
                values.put(MediaStore.Video.Media.IS_PENDING, 0);
                contentResolver.update(itemUri, values, null, null);
            } catch (IOException e) {
                Log.e("MediaStore", "Failed to save video to MediaStore", e);
            }
        }
    }
    private String saveGifToTempFile(String uriString, String fileName) throws IOException {
        Uri uri = Uri.parse(uriString);

        // Lấy resourceId từ cuối URI
        int resId = Integer.parseInt(uri.getLastPathSegment());

        // Tạo file tạm thời để lưu .gif
        File outFile = new File(getCacheDir(), fileName);
        InputStream inputStream = getResources().openRawResource(resId);
        FileOutputStream outputStream = new FileOutputStream(outFile);

        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, bytesRead);
        }

        inputStream.close();
        outputStream.close();

        return outFile.getAbsolutePath(); // Dùng được với FFmpeg
    }
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == REQUEST_MUSIC) {
            setMusic(intent.getData());
            this.prewedding_musicPath = VideoMaker_UriUtil.getPath(this, this.prewedding_mMusicUri);
        }
    }
}