package com.slideshow.maker.Activitie;

import static com.slideshow.maker.Activitie.MovieActivity.TAG;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.material.tabs.TabLayout;
import com.slideshow.maker.ads.natip.NativeVideoCreationView;
import com.slideshow.maker.ads.reward.RewardManage;
import com.slideshow.maker.features.widget.EditTextApp;
import com.slideshow.maker.helper.DeviceUtils;
import com.slideshow.maker.storage.VideoStoreManager;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.GlideUtil;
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
import com.triple.photo.video.maker.databinding.ActivityResultBinding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

public class ResultActivity extends BaseSplitActivity implements View.OnClickListener, IMovieTimer.MovieListener {
    private GLMovieRecorder gLMovieRecorder;
    private File initVideoFile;
    private ArrayList<String> stringArrayList;

    String prewedding_audioPath = null;
    private ActivityResultBinding binding;
    public ViewGroup prewedding_controlContainer;
    int prewedding_duration = 2000;
    private GLSurfaceMovieRenderer prewedding_mMovieRenderer;
    private PhotoMovieFactory.PhotoMovieType prewedding_mMovieType = PhotoMovieFactory.PhotoMovieType.RANDOM;
    private Uri prewedding_mMusicUri;
    private PhotoMovie prewedding_mPhotoMovie;
    private   RelativeLayout createdNameVideoLayoutpa;
    public PhotoMoviePlayer prewedding_mPhotoMoviePlayer;
    String prewedding_musicPath = null;
    private GLTextureView prewedding_mGLTextureView;
    public ProgressDialog prewedding_progressDialog;
    private SeekBar prewedding_sbControl;
    private TabLayout prewedding_tabLayoutMovie;
    private TextView prewedding_tvControlCurrentTime;
    private TextView prewedding_tvControlTotalTime;
    VideoMaker_RatioFrameLayout prewedding_ratioFrameLayout;
//    String prewedding_audioPath = null;
    FrameLayout prewedding_btnBack;
    FrameLayout prewedding_btnFinish;
    public ViewGroup createdNameVideoLayout;
    private final Handler prewedding_handler = new Handler();
    PlayPauseView prewedding_btnPlayPause;
    private final boolean prewedding_isSeekBarTracking = false;
    public static final String TAG = MovieActivity.class.getSimpleName();
    private Movie movie;
    private final Runnable alphaRunnable = new Runnable() {
        public void run() {
            ResultActivity.this.prewedding_controlContainer.animate().alpha(0.0f).setListener(new Animator.AnimatorListener() {
                public void onAnimationCancel(Animator animator) {
                }

                public void onAnimationRepeat(Animator animator) {
                }

                public void onAnimationStart(Animator animator) {
                }

                public void onAnimationEnd(Animator animator) {
                    ResultActivity.this.prewedding_controlContainer.setVisibility(View.GONE);
                }
            }).start();
        }
    };
    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        binding = ActivityResultBinding.inflate(LayoutInflater.from(this));
        setContentView(binding.getRoot());
        GLTextureView glTextureView = binding.glTexture2;
        initView();
        // Retrieve video path
        String key = getIntent().getStringExtra("video");
        if (key != null) {
            SharedPreferences sharedPreferences = getSharedPreferences("VideoPrefs", MODE_PRIVATE);
            String videoPath = sharedPreferences.getString(key, null);
            if (videoPath != null) {
                Log.d("VideoPath", "Video path retrieved: " + videoPath);
                initMoviePlayer();
            } else {
                Log.e("VideoError", "No video path found for key: " + key);
            }
        } else {
            Log.e("IntentError", "No video key received.");
        }

        // Retrieve photos
        if (getIntent().getExtras() != null) {
            stringArrayList = getIntent().getStringArrayListExtra("PHOTO");
            if (stringArrayList != null) {
                onPhotoPick(stringArrayList);
            } else {
                Log.e("IntentError", "No photo data received.");
        }
            String videoPath = getIntent().getStringExtra("video");
            if (videoPath != null) {
                initMoviePlayer();
            } else {
                Log.e("IntentError", "No photo data received.");
            }
        }
        startMovie();
    }

    private void startMovie() {
        if(movie.getFilter()!=null){
            this.prewedding_mMovieRenderer.prewedding_setMovieFilter(movie.getFilter().initFilter());
        }if(movie.getFilter()!=null){

        }if(movie.getFilter()!=null){

        }if(movie.getFilter()!=null){

        }if(movie.getFilter()!=null){

        }if(movie.getFilter()!=null){

        }
    }


    @SuppressLint("ClickableViewAccessibility")
    private void initView() {
        this.prewedding_ratioFrameLayout = (VideoMaker_RatioFrameLayout) findViewById(R.id.videoContainer2);
        this.prewedding_mGLTextureView = (GLTextureView) findViewById(R.id.gl_texture2);
//
//        this.prewedding_btnPlayPause = (PlayPauseView) findViewById(R.id.btn_play_pause);
        FrameLayout fr = (FrameLayout) findViewById(R.id.btnnBack);
        this.prewedding_btnBack = fr;
        fr.setOnClickListener(this);
        FrameLayout fr2 = (FrameLayout) findViewById(R.id.btnnFinish);
        this.prewedding_btnFinish = fr2;
        fr2.setOnClickListener(this);
        this.prewedding_mGLTextureView.setOnClickListener(this);
//        ViewPager viewPager = (ViewPager) findViewById(R.id.viewpagerMovie);
//        TabLayout tabLayout = (TabLayout) findViewById(R.id.tablayoutMovie);
//        this.prewedding_tabLayoutMovie = tabLayout;
//
//        this.prewedding_btnPlayPause.setprewedding_isPlaying(true);
//        this.prewedding_controlContainer = (ViewGroup) findViewById(R.id.control_container);
//        this.prewedding_sbControl = (SeekBar) findViewById(R.id.sb_control);
//        this.prewedding_tvControlCurrentTime = (TextView) findViewById(R.id.tv_control_current_time);
//        this.prewedding_tvControlTotalTime = (TextView) findViewById(R.id.tv_control_total_time);
//        this.prewedding_sbControl.setOnTouchListener((view, motionEvent) -> true);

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
                ResultActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        ResultActivity.this.prewedding_mPhotoMoviePlayer.prewedding_start();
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
    private void startPlay(PhotoSource photoSource) {
        PhotoMovie generatePhotoMovie = PhotoMovieFactory.generatePhotoMovie(photoSource, this.prewedding_mMovieType, this.prewedding_duration);
        this.prewedding_mPhotoMovie = generatePhotoMovie;
        this.prewedding_mPhotoMoviePlayer.prewedding_setDataSource(generatePhotoMovie);
        this.prewedding_mPhotoMoviePlayer.prewedding_prepare();
    }


    public void startVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_start();
//        int duration2 = this.prewedding_mPhotoMovie.prewedding_getDuration() / 1000;
//        this.prewedding_tvControlTotalTime.setText(DeviceUtils.getTimeString(duration2));
//        this.prewedding_sbControl.setMax(duration2);
    }
    @SuppressLint("SetTextI18n")
    public void saveVideo() {
        EditTextApp edName = findViewById(R.id.edName);
        findViewById(R.id.btnBack).setEnabled(true);
        // Vô hiệu hóa tất cả các tab
        setTabsEnabled(false);
        if (createdNameVideoLayoutpa.getVisibility() != View.VISIBLE) {
            createdNameVideoLayoutpa.setVisibility(View.VISIBLE);

            binding.createNameVideo.saveVideoWithName.setOnClickListener(v -> {
                String nameVideo = Objects.requireNonNull(edName.getText()).toString();
                if (EmptyUtils.isNotEmpty(nameVideo)) {
                    nameVideo = VideoStoreManager.checkNameVideo(nameVideo);
                    String finalNameVideo = nameVideo;
                    ResultActivity.this.onPauseVideo();

                    // Gọi phương thức lưu video
                    RewardManage.getInstance().showVideoAdsRewarded(this, () -> {
//                        saveCreateVideo(finalNameVideo);
                        findViewById(R.id.btnBack).setEnabled(true);
                        // Kích hoạt lại các tab sau khi lưu xong
                        setTabsEnabled(true);
                    });

                } else {
                    Toast.makeText(this, getString(R.string.move_activity), Toast.LENGTH_SHORT).show();
                    // Kích hoạt lại các tab nếu không có tên video
                    setTabsEnabled(true);
                }
            });

            binding.createNameVideo.cancelDialogSaveVideoBtn.setOnClickListener(v -> {
                createdNameVideoLayoutpa.setVisibility(View.GONE);
                binding.createNameVideo.edName.setText("");
                findViewById(R.id.btnBack).setEnabled(true);
                // Kích hoạt lại các tab nếu người dùng hủy
                setTabsEnabled(true);
            });
        }
    }
    @SuppressLint("SetTextI18n")
    public void saveCreateVideo(String nameVideo) {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);

        }
        createdNameVideoLayoutpa.setVisibility(View.GONE);
        this.prewedding_mPhotoMoviePlayer.prewedding_pause();
        binding.frVideoProcessing.setVisibility(View.VISIBLE);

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
                if(currentFrameId == -1){
                    finishRecordVideo(gLMovieRecorder2, initVideoFile, nameVideo, z);
                    return;
                }
                VideoUtil.addOverlayImage(ResultActivity.this, initVideoFile, currentFrameId ,prewedding_mGLTextureView.getWidth(),prewedding_mGLTextureView.getHeight(), new VideoUtil.VideoProcessorListener(){
                    @Override
                    public void onVideoProcessed(File outputVideo) {
                        ThreadUtils.runOnMainThread(() -> finishRecordVideo(gLMovieRecorder2, outputVideo, nameVideo, z));
                    }

                    @Override
                    public void onVideoProcessingFailed() {
                        ThreadUtils.runOnMainThread(() -> finishRecordVideo(gLMovieRecorder2, initVideoFile, nameVideo, false));
                    }
                },null);
            }

            public void onRecordProgress(final int i, final int i2) {
                ResultActivity.this.runOnUiThread(() -> {
                    int per = ((int) ((((float) i) / ((float) i2)) * 100.0f));
                    if (per > 100) {
                        per = 100;
                    }
                    ImageView videoThumbnail = findViewById(R.id.videoThumbnailProcessing);
                    GlideUtil.INSTANCE.loadImage(ResultActivity.this, videoThumbnail, stringArrayList.get(0));
                    // Update progress (Optional: can add progress bar and percentage display)
                });
            }
        });
    }private int currentFrameId = -1;

    private void finishRecordVideo(GLMovieRecorder gLMovieRecorder, File file, String nameVideo, boolean isSuccess) {
        if (isSuccess && file != null && file.exists()) {
            // Lưu tệp vào bộ nhớ
            sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(file)));

            // Hiển thị giao diện thông báo thành công
            binding.frVideoProcessing.setVisibility(View.GONE);
            binding.frVideoSuccess.setVisibility(View.VISIBLE);

            // Lưu video vào bộ nhớ
            String videoPath = file.getAbsolutePath();
            Log.d("VideoPath", "Video saved at: " + videoPath);

        } else {
            Toast.makeText(this, "Failed to record video!", Toast.LENGTH_SHORT).show();
        }

        if (gLMovieRecorder.getAudioRecordException() != null) {
            Log.e("AudioError", Objects.requireNonNull(gLMovieRecorder.getAudioRecordException().getMessage()));
        }

        binding.frVideoProcessing.setVisibility(View.GONE);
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
                runOnUiThread(() -> Toast.makeText(ResultActivity.this, "Failed to process video", Toast.LENGTH_SHORT).show());
            }
        });
    }
    public void onPauseVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_pause();
    }

    public void onResumeVideo() {
        this.prewedding_mPhotoMoviePlayer.prewedding_start();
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
    String prewedding_path = null;
    private void getMusicData(int i) {
        Log.d("PackageName", getPackageName());
        String packageName = getPackageName();
        switch (i) {
            case 0:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song1);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "0.m4r";
                return;
            case 1:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song2);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "1.m4r";
                return;
            case 2:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song3);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "2.m4r";
                return;
            case 3:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song4);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "3.m4r";
                return;
            case 4:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song5);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "4.m4r";
                return;
            case 5:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "5.m4r";
                return;
            case 6:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song7);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "6.m4r";
                return;
            case 7:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song8);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "7.m4r";
                return;
            case 8:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song9);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "8.m4r";
                return;
            case 9:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song10);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "9.m4r";
                return;
            case 10:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song11);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "10.m4r";
                return;
            case 11:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song12);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "11.m4r";
                return;
            case 12:
                this.prewedding_mMusicUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.song6);
                this.prewedding_musicPath = this.prewedding_path + File.separator + "12.m4r";
                return;

            default:
        }
    }

    public void onTypeMusic(int i) {
        movie.getMusicType();
        getMusicData(i);
        setMusic(this.prewedding_mMusicUri);
    }

    public void setMusic(Uri uri) {
        this.prewedding_mMusicUri = uri;
        createVideo(this.prewedding_mPhotoMovie.getPhotoSource(), this.prewedding_mMovieType);
    }
    public void createVideo(PhotoSource photoSource, PhotoMovieFactory.PhotoMovieType photoMovieType) {
        // Hiển thị dialog và vô hiệu hóa các thao tác hủy
//        this.prewedding_progressDialog.show();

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
                ResultActivity.this.runOnUiThread(() -> {
                    ResultActivity.this.startVideo();
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Đóng progress dialog nếu đang hiển thị
                        }
                    }, 1000);
                });
            }

            public void onError(PhotoMoviePlayer photoMoviePlayer) {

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
                    }, 1000);
                    Log.d("onPrepare", "Music OK");
                }
            });
        }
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

    @Override
    public void onClick(View v) {
        int id = v.getId();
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
        _MLog.d(TAG, "onMovieStarted");
    }



    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }

    @Override
    public void onMovieUpdate(int i) {
//        if (!this.prewedding_isSeekBarTracking) {
//            int round = Math.round(((float) i) / 1000.0f);
//            this.prewedding_sbControl.setProgress(round);
//            this.prewedding_tvControlCurrentTime.setText(DeviceUtils.getTimeString(round));
//        }
    }
}
