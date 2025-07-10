package com.slideshow.maker.Activitie;


import android.animation.Animator;

import com.facebook.appevents.AppEventsLogger;
import com.slideshow.maker.features.reminder.ReminderWorker;
import android.media.MediaScannerConnection;
import com.slideshow.maker.utils.NetworkUtils;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.database.Cursor;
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
import android.provider.OpenableColumns;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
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
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFprobeKit;
import com.arthenica.ffmpegkit.MediaInformation;
import com.arthenica.ffmpegkit.MediaInformationSession;
import com.arthenica.ffmpegkit.ReturnCode;
import com.arthenica.ffmpegkit.Level;
import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.material.tabs.TabLayout;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_BannerCallback;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.AdLoad_RewardCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_RewardCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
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
import com.slideshow.maker.fragment.VideoProcessingFragment;
import com.slideshow.maker.fragment.VideoSuccessFragment;
import com.slideshow.maker.helper.DeviceUtils;
import com.slideshow.maker.helper.ImagePickerHelper;
import com.slideshow.maker.model.AnimationTemplate;
import com.slideshow.maker.model.TemplateModel;
import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.storage.TemplateManager;
import com.slideshow.maker.storage.VideoStoreManager;
import com.slideshow.maker.storage.data.StorageLocal;
import com.slideshow.maker.utils.Contants;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.FileUtils;
import com.slideshow.maker.utils.GlideUtil;
import com.slideshow.maker.utils.ImageUtil;
import com.slideshow.maker.utils.LanguageUtils;
import com.slideshow.maker.utils.StringUtils;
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

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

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

    private List<String> musicUrls;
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
    VideoSuccessFragment fragmentSuccess ;
    VideoProcessingFragment fragmentProcessing ;

    FrameLayout frameLayout;


    List<String> adId = new ArrayList<>();
    private final boolean prewedding_isSeekBarTracking = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        stringArrayList = getIntent().getExtras().getStringArrayList("SELECTED_PHOTOS");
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
        if (musicPath != null) {
            this.prewedding_mMusicUri = Uri.fromFile(new File(musicPath));
        } else {
            Log.e("TemplateActivity", "musicPath is null!");
            this.prewedding_mMusicUri = null;
        }
        showStatusBar();
        hideNavigationBar();
        ProgressDialog progressDialog2 = new ProgressDialog(this);
        this.prewedding_progressDialog = progressDialog2;
        progressDialog2.setMessage("Loading...");
        this.prewedding_progressDialog.setCanceledOnTouchOutside(false);
        initView();
        frameLayout = findViewById(R.id.bannerAds);
        this.prewedding_btnPlayPause.prewedding_setPlayPauseListener(new PlayPauseView.PlayPauseListener() {
            public void play() {
                TemplateActivity.this.onResumeVideo();
            }

            public void pause() {
                TemplateActivity.this.onPauseVideo();
            }
        });

        int[] iArr = {
//                // India Music
//                R.raw.india_birthday_birthday_india, R.raw.india_birthday_happy_birthday, R.raw.india_birthday_happy_birthday1my_dear,
//                R.raw.india_birthday_party, R.raw.india_ceremony_bangla, R.raw.india_ceremony_bollywood_dream, R.raw.india_ceremony_night,
//                R.raw.india_chills_de_usa_da_alefria, R.raw.india_chills_deusa_da_prosperidade, R.raw.india_chills_piano,
//                R.raw.india_chills_summer_a_calm_and_relaxing, R.raw.india_chills_tropa_da_india, R.raw.india_love_funk_na_india,
//                R.raw.india_love_lotus_blossoms, R.raw.india_love_love, R.raw.india_love_remember_us_this_way, R.raw.india_love_sad,
//                R.raw.india_love_sharasvati, R.raw.india_love_spirit, R.raw.india_love_sunlight_over_varanasi, R.raw.india_newyear_beat_boy,
//                R.raw.india_newyear_prom, R.raw.india_trending_abencoada, R.raw.india_trending_city_vibes, R.raw.india_trending_dance,
//                R.raw.india_trending_india, R.raw.india_trending_journey, R.raw.india_trending_kley_kley, R.raw.india_trending_sound,
//                R.raw.india_trending_street_in_india, R.raw.india_trending_the_indian,
//
//                // Pakistan Music
//                R.raw.pakistan_birthday_happy_birthday, R.raw.pakistan_ceremony_asa_da_dil_asa_di_jaan, R.raw.pakistan_ceremony_bright_and_pop,
//                R.raw.pakistan_ceremony_celebrate, R.raw.pakistan_ceremony_shohnran, R.raw.pakistan_chills_ka_matlab_kya,
//                R.raw.pakistan_love_i_love_you, R.raw.pakistan_love_you_are, R.raw.pakistan_treding_mera_eman,
//                R.raw.pakistan_trending_kashmir_banay_ga_pakistan, R.raw.pakistan_trending_pyara_pakistan_zindabad,
//                R.raw.pakistan_trending_sound, R.raw.pakistan_trending_we_love,
//
//                // US Music
//                R.raw.us_birthday_and_we_say, R.raw.us_birthday_birthday, R.raw.us_birthday_happy_birthday_to_you,
//                R.raw.us_ceremony_army, R.raw.us_ceremony_bright_and_pop, R.raw.us_chills_chilllllllllllllll, R.raw.us_chills_every_you_and_me,
//                R.raw.us_chills_go_slow, R.raw.us_chills_lazy_holiday, R.raw.us_love_love, R.raw.us_love_love_story,
//                R.raw.us_love_love_under_frost, R.raw.us_love_remember_us_this_way, R.raw.us_love_the_sound_of_us, R.raw.us_love_us,
//                R.raw.us_love_you_are, R.raw.us_newyear_happy_new_year_2025, R.raw.us_trending_all_you_need_is, R.raw.us_trending_cute_song,
//                R.raw.us_trending_dj_viral, R.raw.us_trending_happy, R.raw.us_trending_united_states_nation, R.raw.us_trending_vibes,
//                R.raw.us_trending_vuk_vuk_trending, R.raw.us_trending_your_new_favorite_song
        };

        int i = 0;

        List<String> musicUrls = Arrays.asList(
                //INDIA
                "http://159.223.66.60:2025/public-pvm/music/india_birthday_birthday_india.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_birthday_happy_birthday.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_birthday_happy_birthday1my_dear.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_birthday_party.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_ceremony_bangla.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_ceremony_bollywood_dream.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_ceremony_night.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_chills_de_usa_da_alefria.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_chills_deusa_da_prosperidade.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_chills_piano.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_chills_summer_a_calm_and_relaxing.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_chills_tropa_da_india.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_funk_na_india.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_lotus_blossoms.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_love.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_remember_us_this_way.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_sad.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_sharasvati.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_spirit.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_love_sunlight_over_varanasi.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_newyear_beat_boy.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_newyear_prom.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_abencoada.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_city_vibes.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_dance.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_india.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_journey.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_kley_kley.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_sound.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_street_in_india.MP3",
                "http://159.223.66.60:2025/public-pvm/music/india_trending_the_indian.MP3",

                //PAKISTAN
                "http://159.223.66.60:2025/public-pvm/music/pakistan_birthday_happy_birthday.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_ceremony_asa_da_dil_asa_di_jaan.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_ceremony_bright_and_pop.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_ceremony_celebrate.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_ceremony_shohnran.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_chills_ka_matlab_kya.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_love_i_love_you.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_love_you_are.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_treding_mera_eman.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_trending_kashmir_banay_ga_pakistan.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_trending_pyara_pakistan_zindabad.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_trending_sound.MP3",
                "http://159.223.66.60:2025/public-pvm/music/pakistan_trending_we_love.MP3",

                //US
                "http://159.223.66.60:2025/public-pvm/music/us_birthday_and_we_say.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_birthday_birthday.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_birthday_happy_birthday_to_you.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_ceremony_army.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_ceremony_bright_and_pop.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_chills_chilllllllllllllll.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_chills_every_you_and_me.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_chills_go_slow.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_chills_lazy_holiday.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_love.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_love_story.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_love_under_frost.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_remember_us_this_way.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_the_sound_of_us.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_us.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_love_you_are.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_newyear_happy_new_year_2025.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_all_you_need_is.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_cute_song.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_dj_viral.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_happy.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_united_states_nation.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_vibes.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_vuk_vuk_trending.MP3",
                "http://159.223.66.60:2025/public-pvm/music/us_trending_your_new_favorite_song.MP3"
                );
        fragmentSuccess =
                (VideoSuccessFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.frVideoSuccess);
        fragmentProcessing=(VideoProcessingFragment)getSupportFragmentManager()
                .findFragmentById(R.id.frVideoProcessing);
        File downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        String outputFolder = new File(downloadDir, "VideoMaker").getAbsolutePath();

        downloadMusicListToStorage(musicUrls, outputFolder);
        getMusicData(i);
        initMoviePlayer();
        onPhotoPick(stringArrayList);
        preload();
        run_Banner(frameLayout);
        ReminderWorker.setVideoEnteredActivity(this);
        scheduleReminderWorker(this);
    }

    private void downloadMusicListToStorage(List<String> musicUrls, String outputFolderPath) {
        new Thread(() -> {
            for (String urlStr : musicUrls) {
                try {
                    String fileName = Uri.parse(urlStr).getLastPathSegment();
                    if (fileName == null || !fileName.endsWith(".MP3")) {
                        Log.e("MusicDownload", "Bỏ qua URL không hợp lệ: " + urlStr);
                        continue;
                    }

                    // Tạo đường dẫn output
                    File outputFile = new File(outputFolderPath, fileName);
                    if (outputFile.exists()) {
                        Log.d("MusicDownload", "Đã tồn tại: " + outputFile.getAbsolutePath());
                        continue;
                    }

                    // Tải file
                    URL url = new URL(urlStr);
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.connect();

                    InputStream input = connection.getInputStream();
                    FileOutputStream output = new FileOutputStream(outputFile);

                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = input.read(buffer)) != -1) {
                        output.write(buffer, 0, bytesRead);
                    }

                    input.close();
                    output.close();

                    Log.d("MusicDownload", "Tải thành công: " + outputFile.getAbsolutePath());

                    // Quét Media để hiện trong thư viện (nếu cần)
                    MediaScannerConnection.scanFile(
                            this,
                            new String[]{outputFile.getAbsolutePath()},
                            new String[]{"audio/mp3"},
                            null
                    );

                } catch (Exception e) {
                    Log.e("MusicDownload", "Lỗi khi tải từ URL: " + urlStr, e);
                }
            }
        }).start();
    }


    @Override
    protected void attachBaseContext(Context newBase) {
        Context context = LanguageUtils.getInstance().setLocale(newBase);
        super.attachBaseContext(context);
    }

    public static void scheduleReminderWorker(Context context) {
        WorkManager workManager = WorkManager.getInstance(context);

        PeriodicWorkRequest workRequest = new PeriodicWorkRequest.Builder(
                ReminderWorker.class,
                1, TimeUnit.HOURS
        ).build();

        workManager.enqueueUniquePeriodicWork(
                "reminder_worker",
                ExistingPeriodicWorkPolicy.KEEP,
                workRequest
        );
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
        ArrayList<SimplePhotoData> arrayList2 = new ArrayList<SimplePhotoData>(arrayList.size());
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
        textView.setText(getString(R.string.template_a));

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
//        String framePath = getIntent().getStringExtra("FRAME_PATH");
        Uri uri = Uri.parse(framePath);
        Log.d("GIF", "Received framePath: " + framePath);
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

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                if (position == 0) {
                    if (prewedding_mPhotoMoviePlayer != null && prewedding_mPhotoMoviePlayer.isPlaying()) {
                        onPauseVideo();
                        if (prewedding_btnPlayPause != null) {
                            prewedding_btnPlayPause.setprewedding_isPlaying(false);
                        }
                    }
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }


    private void startPlay(PhotoSource photoSource) {
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(photoSource, this.prewedding_mMovieType, this.prewedding_duration);
        this.prewedding_mPhotoMovie = generatePhotoMovie;
        if (prewedding_mPhotoMoviePlayer != null) {
            prewedding_mPhotoMoviePlayer.prewedding_setDataSource(generatePhotoMovie);
            prewedding_mPhotoMoviePlayer.prewedding_prepare();
        } else {
            Log.e("TemplateActivity", "PhotoMoviePlayer is null");
            Toast.makeText(this, "Lỗi khi phát video: chưa khởi tạo player", Toast.LENGTH_SHORT).show();
        }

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

            }

            @Override
            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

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
            prewedding_mPhotoMoviePlayer.prewedding_pause();

            if (prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null &&
                    prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.isPlaying()) {
                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.pause();
            }

            if (prewedding_btnPlayPause != null) {
                prewedding_btnPlayPause.setprewedding_isPlaying(false);
            }
        }
    }

    public void onResumeVideo() {
        if (prewedding_mPhotoMoviePlayer != null) {

            prewedding_mPhotoMoviePlayer.prewedding_start();


            if (prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null) {

                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.start();
            }

            if (prewedding_btnPlayPause != null) {
                prewedding_btnPlayPause.setprewedding_isPlaying(true);
            }
        }
    }
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnBack) {
            Bundle back = new Bundle();
            String idBack = getResources().getResourceEntryName(id);
            back.putString("button_id", idBack);
            back.putString("screen_name", Contants.TEMPLATE_PREVIEW);

            onBackPressed();
        } else if (id == R.id.btnFinish) {
            AppEventsLogger facebookLogger = AppEventsLogger.newLogger(this);
            facebookLogger.logEvent(Contants.KEY_VIDEO_PREVIEW_SAVE);
            Bundle finish = new Bundle();
            String idFinish = getResources().getResourceEntryName(id);
            finish.putString("button_id", idFinish);
            finish.putString("screen_name", Contants.TEMPLATE_PREVIEW);
            facebookLogger.logEvent(Contants.KEY_VIDEO_PREVIEW_SAVE);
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

    private void preload()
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


    @SuppressLint("SetTextI18n")
    public void saveVideo() {
        EditTextApp edName = findViewById(R.id.edName);
        TextViewApp textViewApp = findViewById(R.id.textLoiUserNhapTen);
        findViewById(R.id.btnBack).setEnabled(true);
        findViewById(R.id.btnBack).setEnabled(true);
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
                AppEventsLogger facebookLogger = AppEventsLogger.newLogger(this);
                facebookLogger.logEvent(Contants.KEY_NAME_CLICK_SAVE_VIDEO);
                Bundle saveName = new Bundle();
                String idSave = getResources().getResourceEntryName(v.getId());
                saveName.putString("button_id", idSave);
                saveName.putString("screen_name", Contants.SAVE_TEMPLATE);
                textViewApp.setVisibility(View.GONE);
                String nameVideo = Objects.requireNonNull(edName.getText()).toString();
                String nameVideoCon= StringUtils.encodeName(nameVideo);
                if (EmptyUtils.isNotEmpty(nameVideoCon)) {
                    nameVideoCon = TemplateManager.checkNameTemplate(nameVideoCon);
                    TemplateActivity.this.onPauseVideo();
                    showRewaAds(nameVideoCon);
                    findViewById(R.id.btnBack).setEnabled(true);
//
                    binding.bannerAds.setVisibility(View.VISIBLE);
                } else {
                    edName.requestFocus();
                    textViewApp.setVisibility(View.VISIBLE);
//
                }
            });

            binding.createNameVideo.cancelDialogSaveVideoBtn.setOnClickListener(v -> {
                Bundle cancelName = new Bundle();
                String idCancel = getResources().getResourceEntryName(v.getId());
                cancelName.putString("button_id", idCancel);
                cancelName.putString("screen_name", Contants.SAVE_TEMPLATE);
                createdNameVideoLayoutpa.setVisibility(View.GONE);
                binding.createNameVideo.edName.setText("");
                findViewById(R.id.btnBack).setEnabled(true);
//
                PhotoMoviePlayer photoMoviePlayer = this.prewedding_mPhotoMoviePlayer;
                if (photoMoviePlayer != null) {
                    photoMoviePlayer.prewedding_start();
                }
                preloadNativeAds();
            });
            Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SAVE_NATIVE);
            NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(config_ad.getCtaColor(), config_ad.getBackGroundColor(), config_ad.getTextContentColor(), config_ad.getTextCTAColor());
            adRequestTime = SystemClock.elapsedRealtime();

            if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SAVE_NATIVE).isOn()) {
                NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this, binding.createNameVideo.bannerAds, config_ad.getLayoutTemplate(), config, getString(R.string.AM_Popup_Save_native), new AdLoad_NativeCallback() {
                    @Override
                    public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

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
                    }
                    @Override
                    public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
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
                                Toast.makeText(getApplicationContext(), getString(R.string.download_success), Toast.LENGTH_SHORT).show();
                                loadingDialogApp.dismissAllowingStateLoss();
                            });
                        }, error -> {
                            System.err.println("Download video error: " + error.getMessage());
                            runOnUiThread(() -> {
                                Toast.makeText(getApplicationContext(), getString(R.string.download_error), Toast.LENGTH_SHORT).show();
                                loadingDialogApp.dismissAllowingStateLoss();
                            });
                        });

                compositeDisposable.add(disposable);

            } else {
                System.err.println("File is null or does not exist, unable to proceed.");
                runOnUiThread(() -> {
                    Toast.makeText(getApplicationContext(), getString(R.string.file_null), Toast.LENGTH_SHORT).show();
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

    private boolean wasPlayingBeforeLeaving = false;

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (prewedding_mPhotoMoviePlayer != null &&
                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer != null &&
                prewedding_mPhotoMoviePlayer.prewedding_mMusicPlayer.isPlaying()) {
            wasPlayingBeforeLeaving = true;
        } else {
            wasPlayingBeforeLeaving = false;
        }

        onPauseVideo();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (wasPlayingBeforeLeaving) {
            onResumeVideo();
            wasPlayingBeforeLeaving = false;
        }
    }


        void showRewaAds(String name) {
            ArrayList<String> adUnitList = new ArrayList<>();
            boolean isHighEnabled = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD_HIGH).isOn();
            boolean isLowEnabled = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD).isOn();

            if (isHighEnabled) {
                adUnitList.add(getString(R.string.save_video_reward_high));
            }

            if (isLowEnabled) {
                adUnitList.add(getString(R.string.save_video_reward));
            }
            if(!adUnitList.isEmpty()) {
                RewardNormalAdManager_preloadLiveData.INSTANCE.loadAndShowRewardHighLow(
                        this,
                        adUnitList,
                        new AdShow_RewardCallback() {
                            @Override
                            public void onAdClicked(@NonNull String adId, @NonNull AdData.LogAdClick logClick) {
                            }

                            @Override
                            public void onAdDismissed(@NonNull String adId, @NonNull AdData.LogAdClosed logAdClosed) {
                                saveCreateVideo(name);
                            }

                            @Override
                            public void onAdFailedToShow(@NonNull String adId, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                                Log.d("TemplateActivity","onAdFailedToShow");
                                findViewById(R.id.btnBack).setEnabled(true);
                                binding.bannerAds.setVisibility(View.GONE);
                                saveCreateVideo(name);
                            }

                            @Override
                            public void onAdImpression(@NonNull String adId, @NonNull AdData.LogBidderPerformance logBiddingAuction, @NonNull AdData.LogAdImpression logAdImpression) {
                            }

                            @Override
                            public void onAdShowed(@NonNull String adId) {
                            }

                            @Override
                            public void onUserEarnedReward(@NonNull RewardItem rewardItem, @NonNull AdData.LogRewardEarned logUserEarned) {
                            }
                        }
                );
            }
            else {
                saveCreateVideo(name);
            }
    }
    public void saveCreateVideo(String nameVideo) {
        binding.frVideoProcessing.setVisibility(View.GONE);
        prewedding_mPhotoMoviePlayer.prewedding_pause();
        binding.frVideoProcessing.setVisibility(View.VISIBLE);

        File finalOutputFile = new File(getExternalFilesDir(Environment.DIRECTORY_MOVIES),
                nameVideo + "_" + System.currentTimeMillis() + ".mp4");
        File cachedVideoFile = initVideoCacheFile(nameVideo);
        Log.d("TemplateActivity", "Cached output: " + cachedVideoFile.getAbsolutePath());
        Log.d("TemplateActivity", "Final output: " + finalOutputFile.getAbsolutePath());

        GLMovieRecorder gLMovieRecorder = new GLMovieRecorder(this);
        gLMovieRecorder.configOutput(
                prewedding_mGLTextureView.getWidth(),
                prewedding_mGLTextureView.getHeight(),
                4000000, // bitrate
                30,      // framerate
                1,       // speed
                cachedVideoFile.getAbsolutePath()
        );

        PhotoMovie photoMovie = PhotoMovieFactory.generatePhotoMovie(
                prewedding_mPhotoMovie.getPhotoSource(),
                prewedding_mMovieType,
                prewedding_duration
        );
        GLSurfaceMovieRenderer renderer = new GLSurfaceMovieRenderer(prewedding_mMovieRenderer);
        renderer.prewedding_setPhotoMovie(photoMovie);
        gLMovieRecorder.setDataSource(renderer);

        if (prewedding_mMusicUri != null) {
            String scheme = prewedding_mMusicUri.getScheme();
            Log.d("MusicCopy", "URI scheme: " + scheme + ", URI: " + prewedding_mMusicUri);

            if ("content".equals(scheme)) {
                prewedding_audioPath = copyMusicFromUri(prewedding_mMusicUri);
            } else if ("file".equals(scheme) || scheme == null) {
                String path = (scheme == null) ? prewedding_mMusicUri.toString() : prewedding_mMusicUri.getPath();
                if (path != null) {
                    File musicFile = new File(path);
                    if (musicFile.exists() && musicFile.canRead()) {
                        prewedding_audioPath = musicFile.getAbsolutePath();

                    } else {
                    }
                }
            } else if ("android.resource".equals(scheme)) {
                prewedding_audioPath = copyMusicFromUri(prewedding_mMusicUri);
            } else {
                Log.e("MusicCopy", "Scheme không hỗ trợ: " + scheme);
            }
        }

        if (!TextUtils.isEmpty(prewedding_audioPath)) {
            File audioFile = new File(prewedding_audioPath);
            if (!audioFile.exists() || audioFile.length() == 0) {
                Log.e("MusicCopy", "File âm thanh không hợp lệ: " + prewedding_audioPath);
                prewedding_audioPath = null;
            }
        }

        if (!TextUtils.isEmpty(prewedding_audioPath) && Build.VERSION.SDK_INT >= 18) {
            Log.d("MusicCopy", "Thiết lập nhạc cho recorder: " + prewedding_audioPath);
            gLMovieRecorder.setMusic(prewedding_audioPath);
        } else {
            Log.d("MusicCopy", "Không có nhạc hoặc Android version < 18");
        }

        View fragmentRoot = fragmentProcessing.getView();
        gLMovieRecorder.prewedding_startRecord(new GLMovieRecorder.OnRecordListener() {
            @Override
            public void onRecordFinish(boolean success) {
                if (success) {
                    String overlayGifPath = null;
                    try {
                        overlayGifPath = saveGifToTempFile(framePath, "frame_overlay.gif");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    processVideoWithFFmpeg(cachedVideoFile, finalOutputFile, overlayGifPath, () -> {
                        finishRecordVideo(gLMovieRecorder, finalOutputFile, nameVideo, true);
                        ReminderWorker.setVideoSaved(TemplateActivity.this);
                        cleanupTempFiles(prewedding_audioPath);
                    });
                } else {
                    updateProgress(100);
                    runOnUiThread(() -> {
                        Toast.makeText(getApplicationContext(), getString(R.string.record_error), Toast.LENGTH_LONG).show();
                        binding.frVideoProcessing.setVisibility(View.GONE);
                        finishRecordVideo(gLMovieRecorder, cachedVideoFile, nameVideo, false);

                        cleanupTempFiles(prewedding_audioPath);
                    });
                }
            }

            @Override
            public void onRecordProgress(int progress, int total) {
                int adjustedProgress = (int)(((float) progress / total) * 50.0f);
                updateProgress(adjustedProgress);
            }
        });

        deleteVideoCache(cachedVideoFile);
    }

    private void updateProgress(int progress) {
        if (fragmentProcessing != null && fragmentProcessing.getView() != null) {
            View fragmentRoot = fragmentProcessing.getView();
            ProgressBar progressBar = fragmentRoot.findViewById(R.id.progressBar);
            TextView textViewPercentage = fragmentRoot.findViewById(R.id.tvProgress);
            int per = Math.min(progress, 100);

            runOnUiThread(() -> {
                progressBar.setProgress(per);
                textViewPercentage.setText(String.valueOf(per) + "%");

                // Load thumbnail if needed
                ImageView videoThumbnail = fragmentRoot.findViewById(R.id.videoThumbnailProcessing);
                if (stringArrayList != null && !stringArrayList.isEmpty()) {
                    GlideUtil.INSTANCE.loadImage(TemplateActivity.this, videoThumbnail, stringArrayList.get(0));
                }
            });
        }
    }
    private void cleanupTempFiles(String audioPath) {
        if (!TextUtils.isEmpty(audioPath)) {
            File tempMusicFile = new File(audioPath);
            if (tempMusicFile.exists()) {
                boolean deleted = tempMusicFile.delete();
                Log.d("MusicCopy", "Xóa file nhạc tạm: " + deleted + " - " + audioPath);
            }
        }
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
            if (file != null) {
                TemplateActivity.this.sendBroadcast(
                        new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file))
                );
            } else {
                Log.e("TemplateActivity", "initVideoFile is null. Skipping media scan.");
            }

            TemplateActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
            TemplateActivity.this.binding.frVideoSuccess.setVisibility(View.VISIBLE);

            // Load success ad and set click listeners for buttons
            if (TemplateActivity.this.nativeCreateSuccess != null) {
                TemplateActivity.this.nativeCreateSuccess.loadAd();
            }

            thumbnail = TemplateUtil.createThumbnailWithOverlay(TemplateActivity.this, file.getAbsolutePath(), framePath);

            TemplateModel templateModel = new TemplateModel(
                    nameVideo,
                    System.currentTimeMillis(),
                    videoDurationStr,
                    thumbnail,
                    file.getPath()
            );
//            initToLoad(templateModel);

            Log.d("TemplateModel", templateModel.toString());
            Log.d("TemplateModel", nameVideo);
            Log.d("TemplateModel", file.getPath());
            Log.d("TemplateModel", videoDurationStr);
            Log.d("TemplateModel", thumbnail);

            if (fragmentSuccess != null && fragmentSuccess.getView() != null) {
                View fragmentRoot = fragmentSuccess.getView();
                ViewGroup adContainer = fragmentRoot.findViewById(R.id.bannerAdsExitSaved);
                load_adNative(getString(R.string.pop_up_hooray), AdConfig.POP_UP_HOORAY, adContainer);

                Button btnGoHome = fragmentRoot.findViewById(R.id.btn_go_to_home);
                btnGoHome.setOnClickListener(v -> {
                    Log.d("TemplateActivity", "Go to home button clicked");
                    Log.d("TemplateActivity", "Saving template...");
                    TemplateManager.saveTemplate(templateModel);
                    Log.d("TemplateActivity", "Template saved");

                    Log.d("TemplateActivity", "Navigating back to home...");
                    Intent intent = new Intent(TemplateActivity.this, HomeActivityV2.class);
                    finish();
                    startActivity(intent);
                });
            } else {
                Toast.makeText(TemplateActivity.this.getApplicationContext(), getString(R.string.record_error), Toast.LENGTH_LONG).show();
            }


            if (gLMovieRecorder2.getAudioRecordException() != null) {
            Log.e("XXXXXXXX", Objects.requireNonNull(gLMovieRecorder2.getAudioRecordException().getMessage()));
            Context applicationContext = TemplateActivity.this.getApplicationContext();
                Toast.makeText(applicationContext, getString(R.string.record_audio_failed) + gLMovieRecorder2.getAudioRecordException().toString(), Toast.LENGTH_LONG).show();        }

        TemplateActivity.this.binding.frVideoProcessing.setVisibility(View.GONE);
    }
    }
//    private void simulateFakeProgressFrom80To100(Runnable onComplete) {
//        final Handler handler = new Handler(Looper.getMainLooper());
//        final int[] fakeProgress = {80};
//
//        handler.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                fakeProgress[0]++;
//                updateProgress(fakeProgress[0]);
//
//                if (fakeProgress[0] < 100) {
//                    handler.postDelayed(this, 50); // tốc độ tăng
//                } else {
//                    onComplete.run();
//                }
//            }
//        }, 50);
//    }
    private void processVideoWithFFmpeg(File inputVideo, File outputVideo, String overlayPath, OnFFmpegComplete callback) {
        try {
            // Kiểm tra overlay file
            if (overlayPath != null && !overlayPath.isEmpty()) {
                File overlayFile = new File(overlayPath);
                if (!overlayFile.exists()) {
                    Log.e("FFmpeg", "Overlay file does not exist: " + overlayPath);
                    runOnUiThread(() ->
                            Toast.makeText(this, getString(R.string.overlay_image_error), Toast.LENGTH_SHORT).show());
                    return;
                }
            }

            processVideoWithoutMusic(inputVideo, outputVideo, overlayPath, callback);

        } catch (Exception e) {
            Log.e("FFmpeg", "Error executing FFmpeg", e);
            runOnUiThread(() -> {
                Toast.makeText(TemplateActivity.this, getString(R.string.record_error) + e.getMessage(), Toast.LENGTH_LONG).show();
                binding.frVideoProcessing.setVisibility(View.GONE);
            });
        }
    }
    private void processVideoWithoutMusic(File inputVideo, File outputVideo, String overlayPath, OnFFmpegComplete callback) {
        String ffmpegCommand;

        if (overlayPath != null && !overlayPath.isEmpty()) {
            boolean isGif = overlayPath.toLowerCase().endsWith(".gif");
            Log.d("FFmpeg", "isGif: " + isGif);

            if (isGif) {
                ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                        " -stream_loop -1 -i " + overlayPath +
                        " -filter_complex \"[1:v][0:v]scale2ref=w=iw:h=ih[ol][base];[base][ol]overlay=0:0:shortest=1\" " +
                        "-c:v libx264 -crf 23 -preset veryfast -c:a copy " +
                        outputVideo.getAbsolutePath();
            } else {
                ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                        " -i " + overlayPath +
                        " -filter_complex \"[1:v][0:v]scale2ref=w=iw:h=ih[ol][base];[base][ol]overlay=0:0\" " +
                        "-c:v libx264 -crf 23 -preset veryfast -c:a copy " +
                        outputVideo.getAbsolutePath();
            }

        } else {
            // Không có overlay
            ffmpegCommand = "-y -i " + inputVideo.getAbsolutePath() +
                    " -c:v libx264 -crf 23 -preset veryfast -c:a copy " +
                    outputVideo.getAbsolutePath();
        }

        executeFFmpegCommand(ffmpegCommand, inputVideo, outputVideo, callback);
    }


    long encodeStartWallTime = 0;
    private void executeFFmpegCommand(String ffmpegCommand, File inputVideo, File outputVideo, OnFFmpegComplete callback) {
        Log.d("FFmpeg", "Running command: " + ffmpegCommand);

        long totalDurationMS=getVideoDuration(inputVideo.getPath());
        View fragmentRoot = fragmentProcessing.getView();
        ProgressBar progressBar = fragmentRoot.findViewById(R.id.progressBar);
//        progressBar.setProgress(0);
        TextView textViewPercentage = fragmentRoot.findViewById(R.id.tvProgress);
        FFmpegKit.executeAsync(ffmpegCommand, session -> {
            ReturnCode returnCode = session.getReturnCode();
            encodeStartWallTime = System.currentTimeMillis();
            if (ReturnCode.isSuccess(returnCode)) {
                Log.d("FFmpeg", "Command execution completed successfully");

                // Cập nhật tiến trình khi xử lý FFmpeg hoàn tất

                inputVideo.delete();
                saveToMediaStore(outputVideo);

                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    callback.onComplete();
                }, 300);
            } else {
                Log.e("FFmpeg", "Command execution failed with rc=" + returnCode);
                Log.e("FFmpeg", "Error logs: " + session.getAllLogsAsString());

                runOnUiThread(() -> {
                    Toast.makeText(TemplateActivity.this,
                            getString(R.string.video_process_failed), Toast.LENGTH_LONG).show();
                    binding.frVideoProcessing.setVisibility(View.GONE);
                });
            }
        },log -> {},statistics -> {
            double timeMii=statistics.getTime();
            if(totalDurationMS>0)
            {  runOnUiThread(() -> {
                int progress = 51 + (int)((timeMii * 49) / totalDurationMS);
                if (progress > 100) progress = 100;
                updateProgress(progress);
            });
            }
        });
    }
    public long getVideoDuration(String videoPath)
    {
        MediaInformationSession informationSession=FFprobeKit.getMediaInformation(videoPath);
        MediaInformation information=informationSession.getMediaInformation();
        if(information!=null&&information.getDuration()!=null)
        {
            float duratioSeconds=Float.parseFloat(information.getDuration());
            return (long) duratioSeconds*1000;
        }
        return 0;
    }

    interface OnFFmpegComplete {
        void onComplete();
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
//        setMusicFromAssets(prewedding_musicPath);
        setMusic(Uri.parse(path)); // play bằng URL
    }

    @Override
    public void onTypeMusic(int i) {
        getMusicData(i);
        setMusic(this.prewedding_mMusicUri);
    }

    public void onMusicFragmentInteraction() {

        if (prewedding_mPhotoMoviePlayer != null && prewedding_mPhotoMoviePlayer.isPlaying()) {
            onPauseVideo();
            if (prewedding_btnPlayPause != null) {
                prewedding_btnPlayPause.setprewedding_isPlaying(false);
            }
        }
    }

//    @Override
//    public void onMusicInteractionCompleted() {
//        if (prewedding_mPhotoMoviePlayer != null && !prewedding_mPhotoMoviePlayer.isPlaying()) {
//            onResumeVideo();
//            if (prewedding_btnPlayPause != null) {
//                prewedding_btnPlayPause.setprewedding_isPlaying(true);
//            }
//        }
//    }

    private void setMusicFromAssets(String assetPath) {
        prewedding_mMusicUri = Uri.parse(assetPath);

        if (!assetPath.startsWith("content://") && !assetPath.startsWith("file://") && !assetPath.startsWith("/storage")) {
            String fileName = assetPath.substring(assetPath.lastIndexOf("/") + 1).replace(".mp3", "");
            String newFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    .getAbsolutePath() + "/StoryMaker/" + fileName + ".mp3";

            prewedding_musicPath = newFilePath;

            try {
                int resId = getResources().getIdentifier(fileName, "raw", getPackageName());
                if (resId == 0) {
                    Log.e("MusicError", "Không tìm thấy resource: " + assetPath);
                    return;
                }

                InputStream in = getResources().openRawResource(resId);
                File outFile = new File(newFilePath);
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

                Log.d("MusicCopy", "Copy thành công từ raw ra: " + newFilePath);
                createVideo(prewedding_mPhotoMovie.getPhotoSource(), prewedding_mMovieType);
            } catch (IOException e) {
                e.printStackTrace();
                Log.e("MusicError", "Lỗi khi sao chép file nhạc từ raw: " + e.getMessage());
            }
        } else {
            Log.d("MusicCopy", "Dùng nhạc từ bên ngoài: " + assetPath);
            prewedding_musicPath = assetPath; // Không cần copy, dùng luôn

            createVideo(prewedding_mPhotoMovie.getPhotoSource(), prewedding_mMovieType);
        }
    }

    private final int[] musicResIds = {
            0, // placeholder cho case 0 (vì case 0 là lấy từ musicPath)
//            R.raw.song1, R.raw.song2, R.raw.song3, R.raw.song4, R.raw.song5, R.raw.song6, R.raw.song7, R.raw.song8, R.raw.song9, R.raw.song10, R.raw.song11, R.raw.song12,
//            R.raw.cere8, R.raw.cere1, R.raw.cere2, R.raw.cere3, R.raw.cere4, R.raw.cere5, R.raw.cere6, R.raw.cere7,
//            R.raw.birth1, R.raw.birth2, R.raw.birth3, R.raw.birth4, R.raw.birth5, R.raw.birth6,
//            R.raw.trend1, R.raw.trend2, R.raw.trend3, R.raw.trend4, R.raw.trend5, R.raw.trend6, R.raw.trend7, R.raw.trend8, R.raw.trend9, R.raw.trend10, R.raw.trend11, R.raw.trend12,
//            R.raw.new1, R.raw.new2, R.raw.new3, R.raw.new4,
//            R.raw.chill1, R.raw.chill2, R.raw.chill3, R.raw.chill4, R.raw.chill5, R.raw.chill6, R.raw.chill7, R.raw.chill8,
//            R.raw.love1, R.raw.love2, R.raw.love3, R.raw.love4, R.raw.love5, R.raw.love6
    };
    private void getMusicData(int i) {
        if (musicUrls == null || i < 0 || i >= musicUrls.size()) {
            Log.e("getMusicData", "Invalid index or musicUrls not initialized");
            return;
        }

        String musicUrl = musicUrls.get(i);

        String fileName = musicUrl.substring(musicUrl.lastIndexOf('/') + 1);

        File downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File musicFile = new File(downloadDir, "VideoMaker/" + fileName);

        if (musicFile.exists()) {
            this.prewedding_mMusicUri = Uri.fromFile(musicFile);
            this.prewedding_musicPath = musicFile.getAbsolutePath();
            Log.d("getMusicData", "Dùng file local: " + prewedding_musicPath);
        } else {
            this.prewedding_mMusicUri = Uri.parse(musicUrl);
            this.prewedding_musicPath = musicUrl;
            Log.w("getMusicData", "Chưa tải xong, dùng URL trực tiếp: " + musicUrl);
        }
    }

    private File initVideoCacheFile(String nameVideo) {
        return new File(getCacheDir(this), nameVideo + ".mp4");
    }

    public File getCacheDir(@NonNull Context context) {
        return context.getCacheDir();
    }

    private void deleteVideoCache(File videoFile) {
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
        Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(adConfig);
        NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(
                config_ad.getCtaColor(),
                config_ad.getBackGroundColor(),
                config_ad.getTextContentColor(),
                config_ad.getTextCTAColor()
        );
        adRequestTime = SystemClock.elapsedRealtime();
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.POP_UP_HOORAY).isOn()) {
            adContainerf.removeAllViews();
            NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this, adContainerf,
                    config_ad.getLayoutTemplate(), config, AdsId, new AdLoad_NativeCallback() {
                        @Override
                        public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {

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

                        }

                        @Override
                        public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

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
    private String copyMusicFromUri(Uri musicUri) {
        if (musicUri == null) {
            Log.e("MusicCopy", "Uri âm thanh là null");
            return null;
        }

        Log.d("MusicCopy", "URI scheme: " + musicUri.getScheme() + ", URI: " + musicUri.toString());

        String fileName = "temp_music";
        String fileExtension = ".mp3"; // default
        File outFile = new File(getExternalFilesDir(null), fileName + fileExtension);
        InputStream in = null;

        try {
            if ("android.resource".equals(musicUri.getScheme())) {
                List<String> segments = musicUri.getPathSegments(); // ["raw", "file_name"]
                if (segments.size() >= 2) {
                    String type = segments.get(0); // "raw"
                    String name = segments.get(1); // "us_chills_go_slow"

                    int resId = getResources().getIdentifier(name, type, getPackageName());
                    if (resId == 0) {
                        Log.e("MusicCopy", "Không tìm thấy resource ID từ URI: " + musicUri);
                        return null;
                    }

                    in = getResources().openRawResource(resId);
                } else {
                    Log.e("MusicCopy", "URI không hợp lệ: " + musicUri);
                    return null;
                }
            } else {
                in = getContentResolver().openInputStream(musicUri);
            }

            if (in == null) {
                Log.e("MusicCopy", "Không thể mở InputStream từ URI: " + musicUri);
                return null;
            }

            try (OutputStream out = new FileOutputStream(outFile)) {
                byte[] buffer = new byte[8192];
                int len;
                while ((len = in.read(buffer)) > 0) {
                    out.write(buffer, 0, len);
                }
                out.flush();
            }

            Log.d("MusicCopy", "Copy thành công từ URI ra: " + outFile.getAbsolutePath());
            return outFile.getAbsolutePath();

        } catch (IOException e) {
            Log.e("MusicCopy", "Lỗi sao chép nhạc: " + e.getMessage(), e);
            if (outFile.exists()) outFile.delete();
            return null;
        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException ignored) {}
        }
    }

    private String saveGifToTempFile(String urlString, String fileName) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.connect();

        if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
            throw new IOException("Server returned HTTP " + connection.getResponseCode()
                    + " " + connection.getResponseMessage());
        }
        InputStream inputStream = connection.getInputStream();
        File outFile = new File(getCacheDir(), fileName);
        FileOutputStream outputStream = new FileOutputStream(outFile);

        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, bytesRead);
        }

        inputStream.close();
        outputStream.close();
        connection.disconnect();
        return outFile.getAbsolutePath();
    }
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == REQUEST_MUSIC) {
            setMusic(intent.getData());
            this.prewedding_musicPath = VideoMaker_UriUtil.getPath(this, this.prewedding_mMusicUri);
        }
    }
}