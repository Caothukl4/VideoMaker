package com.slideshow.maker.Activitie;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;

import com.slideshow.maker.VideoMaker_UriUtil;
import com.slideshow.maker.adaper.ViewPagerAdapter;
import com.slideshow.maker.ads.AdsAppListener;
import com.slideshow.maker.ads.natip.NativeVideoCreationView;
import com.slideshow.maker.ads.reward.RewardManage;
import com.slideshow.maker.base.WorkingManager;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.eventbus.EventBusData;
import com.slideshow.maker.eventbus.RxBus;
import com.slideshow.maker.features.widget.EditTextApp;
import com.slideshow.maker.fragment.VideoMaker_Movie.DurationFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.FilterFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.MusicFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.RatioFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.TransferFragment;
import com.slideshow.maker.helper.DeviceUtils;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.VideoMaker_TransferItem;
import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.remote.FbRemoteConfig;
import com.slideshow.maker.storage.VideoStoreManager;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.GlideUtil;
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
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.tabs.TabLayout;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityMovieBinding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;


public class MovieActivity extends BaseSplitActivity implements View.OnClickListener, IMovieTimer.MovieListener, FilterFragment.FilterFragmentListener, TransferFragment.TransferFragmentListener, MusicFragment.MusicFragmentListener, DurationFragment.DurationFragmentListener, RatioFragment.RatioFragmentListener {
    private static final int REQUEST_MUSIC = 234;
    private GLMovieRecorder gLMovieRecorder;
    private File initVideoFile;
    private ArrayList<String> stringArrayList;
    public static final String TAG = MovieActivity.class.getSimpleName();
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
    VideoMaker_RatioFrameLayout prewedding_ratioFrameLayout;

    public ViewGroup createdNameVideoLayout;
    private SeekBar prewedding_sbControl;
    private TabLayout prewedding_tabLayoutMovie;
    private TextView prewedding_tvControlCurrentTime;
    private TextView prewedding_tvControlTotalTime;

    public TextView prewedding_tvSaving;
    private ViewPager prewedding_viewPagerMovie;

    private NativeVideoCreationView nativeProgress;
    private NativeVideoCreationView nativeCreateSuccess;


    public void onMovieEnd() {
    }

    public void onMoviePaused() {
    }

    public void onMovieResumed() {
    }

    private ActivityMovieBinding binding;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        binding = ActivityMovieBinding.inflate(LayoutInflater.from(this));
        setContentView(binding.getRoot());
        hideNavigationBar();
        showStatusBar();

//        AdAdmob adAdmob = new AdAdmob(this);
//        adAdmob.FullscreenAd(this);
//        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);


        ProgressDialog progressDialog2 = new ProgressDialog(this);
        this.prewedding_progressDialog = progressDialog2;
        progressDialog2.setMessage("Loading...");
        this.prewedding_progressDialog.setCanceledOnTouchOutside(false);
        initView();
        this.prewedding_btnPlayPause.prewedding_setPlayPauseListener(new PlayPauseView.PlayPauseListener() {
            public void play() {
                MovieActivity.this.onResumeVideo();
            }

            public void pause() {
                MovieActivity.this.onPauseVideo();
            }
        });


        stringArrayList = getIntent().getExtras().getStringArrayList("PHOTO");
        int[] iArr = {R.raw.song1, R.raw.song2, R.raw.song3, R.raw.song4, R.raw.song5, R.raw.song6, R.raw.song7, R.raw.song8, R.raw.song9, R.raw.song10, R.raw.song11, R.raw.song12, R.raw.song6};
        for (int i = 0; i < 13; i++) {
            this.prewedding_path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/StoryMaker";
            File file = new File(this.prewedding_path);
            if (file.mkdirs() || file.isDirectory()) {
                String str = i + ".m4r";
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

        if (FbRemoteConfig.getRemoteConfig().isNativeProgress()) {
            nativeProgress = new NativeVideoCreationView(this);
//            nativeProgress.setKeyAds(getString(R.string.key_ads_native_progress));
            nativeProgress.setAdListener(new AdsAppListener() {
                @Override
                public void onLoaded(boolean isLoaded) {
                    ViewGroup parent = (ViewGroup) nativeProgress.getParent();
                    if (parent != null) {
                        parent.removeView(nativeProgress);
                    }
                    findViewById(R.id.nativeProgressingLoading).setVisibility(View.GONE);
                    ((FrameLayout) findViewById(R.id.nativeProgressing)).addView(nativeProgress);
                }

                @Override
                public void onClick() {
                }
            });
        }
        if (FbRemoteConfig.getRemoteConfig().isNativeVideoCreation()) {
            nativeCreateSuccess = new NativeVideoCreationView(this);
//            nativeCreateSuccess.setKeyAds(getString(R.string.key_ads_native_create_success));
            nativeCreateSuccess.setAdListener(new AdsAppListener() {
                @Override
                public void onLoaded(boolean isLoaded) {
                    ViewGroup parent = (ViewGroup) nativeCreateSuccess.getParent();
                    if (parent != null) {
                        parent.removeView(nativeCreateSuccess);
                    }
                    findViewById(R.id.nativeSuccessLoading).setVisibility(View.GONE);
                    FrameLayout nativeSuccess = findViewById(R.id.nativeSuccess);
                    nativeSuccess.removeAllViews();
                    nativeSuccess.addView(nativeCreateSuccess);
                }

                @Override
                public void onClick() {
                }
            });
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
        this.prewedding_tvSaving = (TextView) findViewById(R.id.tv_saving);
        hideControl();
    }

    private void setupTabIconMovie() {
        TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView.setText(getString(R.string.str_filter));
        textView.setTextColor(Color.parseColor("#7529F0"));
        textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_movie_filter, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(0).setCustomView((View) textView);
        TextView textView2 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView2.setText(getString(R.string.str_transfer));
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_movie_transfer, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(1).setCustomView((View) textView2);
        TextView textView3 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView3.setText(getString(R.string.str_music));
        textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_movie_music, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(2).setCustomView((View) textView3);
        TextView textView4 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView4.setText(getString(R.string.str_duration));
        textView4.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_duration_movie, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(3).setCustomView((View) textView4);
        TextView textView5 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView5.setText(getString(R.string.str_ratio));
        textView5.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_aspect_ratio, 0, 0);
        this.prewedding_tabLayoutMovie.getTabAt(4).setCustomView((View) textView5);
        if ((getResources().getConfiguration().screenLayout & 15) == 1) {
            this.prewedding_tabLayoutMovie.setTabMode(TabLayout.MODE_SCROLLABLE);
        }

        this.prewedding_tabLayoutMovie.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab.getCustomView() instanceof TextView) {
                    ((TextView) tab.getCustomView()).setTextColor(Color.parseColor("#ffffff"));
                }
            }


            @SuppressLint("ResourceType")
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getCustomView() instanceof TextView) {
                    ((TextView) tab.getCustomView()).setTextColor(Color.parseColor("#7529F0"));
                }
            }


            @SuppressLint({"ResourceType", "ShowToast"})
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private void setupViewPager(ViewPager viewPager) {
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());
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
        RatioFragment ratioFragment = new RatioFragment();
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

    @SuppressLint("SetTextI18n")
    public void saveVideo() {
        EditTextApp edName = findViewById(R.id.edName);
        if (createdNameVideoLayout.getVisibility() != View.VISIBLE) {
            createdNameVideoLayout.setVisibility(View.VISIBLE);

            binding.createNameVideo.saveVideoWithName.setOnClickListener(v -> {
                String nameVideo = Objects.requireNonNull(edName.getText()).toString();
                if (EmptyUtils.isNotEmpty(nameVideo)) {
                    nameVideo = VideoStoreManager.checkNameVideo(nameVideo);
                    String finalNameVideo = nameVideo;
                    MovieActivity.this.onPauseVideo();

                    // Retrieve the save count from SharedPreferences
                    SharedPreferences prefs = getSharedPreferences("SavePrefs", MODE_PRIVATE);
                    int saveCount = prefs.getInt("saveCount", 0);

                    // Check if save count is less than 15
                    if (saveCount < 15) {
                        RewardManage.getInstance().showVideoAdsRewarded(this, () -> {
                            saveCreateVideo(finalNameVideo);

                            // Increment the save count and store it in SharedPreferences
                            prefs.edit().putInt("saveCount", saveCount + 1).apply();
                        });
                    } else {
                        // Directly save the video without showing ads
                        saveCreateVideo(finalNameVideo);
                    }
                } else {
                    Toast.makeText(this, "Bạn cần nhập tên video cần lưu.", Toast.LENGTH_SHORT).show();
                }
            });


            binding.createNameVideo.cancelDialogSaveVideoBtn.setOnClickListener(v -> {
                createdNameVideoLayout.setVisibility(View.GONE);
                binding.createNameVideo.edName.setText("");
            });
        }
    }

    @SuppressLint("SetTextI18n")
    public void saveCreateVideo(String nameVideo) {
        // Check if no view has focus:
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        createdNameVideoLayout.setVisibility(View.GONE);
        this.prewedding_mPhotoMoviePlayer.prewedding_pause();
        binding.frVideoProcessing.setVisibility(View.VISIBLE);
        if (nativeProgress != null) {
            nativeProgress.loadAd();
        }
        try {
            if (gLMovieRecorder != null) {
                gLMovieRecorder.releaseEncoder();
                gLMovieRecorder = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        gLMovieRecorder = new GLMovieRecorder(this);
        initVideoFile = initVideoFile(nameVideo);
        _MLog.i(TAG, "saveVideo initVideoFile");
        gLMovieRecorder.configOutput(this.prewedding_mGLTextureView.getWidth(), this.prewedding_mGLTextureView.getHeight(), this.prewedding_mGLTextureView.getWidth() * this.prewedding_mGLTextureView.getHeight() > 1500000 ? GmsVersion.VERSION_SAGA : 4000000, 30, 1, initVideoFile.getAbsolutePath());
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType, this.prewedding_duration);
        GLSurfaceMovieRenderer gLSurfaceMovieRenderer = new GLSurfaceMovieRenderer(this.prewedding_mMovieRenderer);
        gLSurfaceMovieRenderer.prewedding_setPhotoMovie(generatePhotoMovie);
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

        gLMovieRecorder.setDataSource(gLSurfaceMovieRenderer);
        _MLog.i(TAG, "saveVideo setDataSource");
        final GLMovieRecorder gLMovieRecorder2 = gLMovieRecorder;
        gLMovieRecorder.prewedding_startRecord(new GLMovieRecorder.OnRecordListener() {
            public void onRecordFinish(boolean z) {
                File file = initVideoFile;
                long currentTimeMillis = System.currentTimeMillis();
                String access$100 = MovieActivity.TAG;
                _MLog.i(access$100, "onRecordFinish:" + (0L));
                if (z) {
                    MovieActivity.this.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(initVideoFile)));
                    MovieActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
                    MovieActivity.this.binding.frVideoSuccess.setVisibility(View.VISIBLE);
                    if (MovieActivity.this.nativeCreateSuccess != null) {
                        MovieActivity.this.nativeCreateSuccess.loadAd();
                    }
                    ImageView videoThumbnail = findViewById(R.id.videoThumbnail);
                    GlideUtil.INSTANCE.loadImage(MovieActivity.this, videoThumbnail, stringArrayList.get(0));
                    findViewById(R.id.btn_create_new_project).setOnClickListener(v -> {
                        WorkingManager.goToBackHome();
                        VideoStoreManager.saveVideo(new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), stringArrayList.get(0), ratioVideo));
                        RxBus.getDefault().postSticky(new EventBusData("NEW_PROJECT"));
                    });
                    findViewById(R.id.btn_go_to_project).setOnClickListener(v -> {
                        WorkingManager.goToBackHome();
                        VideoStoreManager.saveVideo(new VideoModel(nameVideo, System.currentTimeMillis(), file.getPath(), prewedding_tvControlTotalTime.getText().toString(), stringArrayList.get(0), ratioVideo));
                        RxBus.getDefault().postSticky(new EventBusData("MY_PROJECT"));
                    });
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

            public void onRecordProgress(final int i, final int i2) {
                MovieActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        int per = ((int) ((((float) i) / ((float) i2)) * 100.0f));
                        if (per > 100) {
                            per = 100;
                        }
                        LinearProgressIndicator progress = findViewById(R.id.progress);
                        TextView tvProcessing = findViewById(R.id.tvProcessing);
                        progress.setProgressCompat(per, true);
                        tvProcessing.setText(MovieActivity.this.getString(R.string.label_creating_video_percent) + " " + per + "%");
                    }
                });
            }
        });
    }

    public void setMusic(Uri uri) {
        this.prewedding_mMusicUri = uri;
        createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
    }

    public void createVideo(PhotoSource photoSource, PhotoMovieFactory.PhotoMovieType photoMovieType) {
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
                MovieActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        MovieActivity.this.startVideo();
                        /*if (MovieActivity.this.prewedding_progressDialog != null) {
                            MovieActivity.this.prewedding_progressDialog.dismiss();
                        }*/
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Dismiss the progress dialog
                                if (MovieActivity.this.prewedding_progressDialog.isShowing()) {
                                    MovieActivity.this.prewedding_progressDialog.dismiss();
                                }
                            }
                        }, 1000);
                    }
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {
                if (MovieActivity.this.prewedding_progressDialog != null) {
                    MovieActivity.this.prewedding_progressDialog.dismiss();
                }
                Log.d("onPrepare", "onPrepare onError");
            }
        });
        if (this.prewedding_mMusicUri != null) {
            ProgressDialog progressDialog2 = this.prewedding_progressDialog;
            if (progressDialog2 != null) {
                progressDialog2.show();
            }
            this.prewedding_mPhotoMoviePlayer.prewedding_setMusic(this, this.prewedding_mMusicUri, new MusicPlayer.OnMusicOKListener() {
                public void onMusicOK() {
                    MovieActivity.this.prewedding_mPhotoMoviePlayer.prewedding_prepare();
                }
            });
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

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnBack) {
            onBackPressed();
        } else if (id == R.id.btnFinish) {
            saveVideo();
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

    public void onFilter(FilterItem filterItem) {
        this.prewedding_mMovieRenderer.prewedding_setMovieFilter(filterItem.initFilter());
    }

    public void onMyMusic() {
        Intent intent = new Intent();
        intent.setType("audio/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        startActivityForResult(intent, REQUEST_MUSIC);
    }

    public void onTypeMusic(int i) {
        getMusicData(i);
        setMusic(this.prewedding_mMusicUri);
    }


    private void getMusicData(int i) {
        switch (i) {
            case 0:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "0.m4r";
                return;
            case 1:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "1.m4r";
                return;
            case 2:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "2.m4r";
                return;
            case 3:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "3.m4r";
                return;
            case 4:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "4.m4r";
                return;
            case 5:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "5.m4r";
                return;
            case 6:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song7);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "6.m4r";
                return;
            case 7:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song8);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "7.m4r";
                return;
            case 8:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song9);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "8.m4r";
                return;
            case 9:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song10);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "9.m4r";
                return;
            case 10:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song11);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "10.m4r";
                return;
            case 11:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song12);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "11.m4r";
                return;
            case 12:
                this.prewedding_mMusicUri = Uri.parse("android.resource://com.triple.photo.video.maker/" + R.raw.song6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "12.m4r";
                return;

            default:
        }
    }

    public void onTransfer(VideoMaker_TransferItem transferItem) {
        this.prewedding_mMovieType = transferItem.type;
        createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
    }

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

    private int ratioVideo = 11;

    public void onRatio(int i) {
        ratioVideo = i;
        if (i == 11) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 1.0f, 1.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 34) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 3.0f, 4.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 43) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 4.0f, 3.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 169) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 16.0f, 9.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        } else if (i == 916) {
            this.prewedding_ratioFrameLayout.setRatio(VideoMaker_RatioDatumMode.valueOf(1), 9.0f, 16.0f);
            createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
        }
    }


    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!FbRemoteConfig.getRemoteConfig().isBanner()) {
            binding.itemAds.removeAllViews();
        }
        if (FbRemoteConfig.getRemoteConfig().isRewardSaveVideo()) {
            RewardManage.getInstance().onReset();
            RewardManage.getInstance().loadVideoAds(this, getString(R.string.key_ads_reward_save_video));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (FbRemoteConfig.getRemoteConfig().isBanner()) {
            binding.bannerAds.loadAd();
        }
        if (nativeProgress != null && binding.frVideoProcessing.getVisibility() == View.VISIBLE) {
            nativeProgress.loadAd();
        }
        if (nativeCreateSuccess != null && binding.frVideoSuccess.getVisibility() == View.VISIBLE) {
            nativeCreateSuccess.loadAd();
        }

    }

}
