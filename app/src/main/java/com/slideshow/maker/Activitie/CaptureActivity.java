package com.slideshow.maker.Activitie;

import static androidx.databinding.DataBindingUtil.setContentView;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.Size;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.daasuu.mp4compose.filter.GlBrightnessFilter;
import com.daasuu.mp4compose.filter.GlContrastFilter;
import com.daasuu.mp4compose.filter.GlExposureFilter;
import com.daasuu.mp4compose.filter.GlFilter;
import com.daasuu.mp4compose.filter.GlFilterGroup;
import com.daasuu.mp4compose.filter.GlHighlightShadowFilter;
import com.daasuu.mp4compose.filter.GlSaturationFilter;
import com.daasuu.mp4compose.filter.GlSharpenFilter;
import com.daasuu.mp4compose.filter.GlVibranceFilter;
import com.daasuu.mp4compose.filter.GlVignetteFilter;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_RewardCallback;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData;
import com.slideshow.maker.dialog.LoadingDialogAppV2;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.dialog.PhotoDiscardDialogV2;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.CaptureImageAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.AspectRatio;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.Media;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.GlitchGpuFilter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.SquareGlitch;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicList;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Utils;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.DefaultTimeline.DefaultTimelineViewCallbackImplementation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.DefaultTimeline.Default_TimelineView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.DefaultTimeline.Default_TimelineViewCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.playerview.GPUPlayerView;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.fragment.CollageFragment;
import com.slideshow.maker.fragment.VideoSuccessFragment;
import com.slideshow.maker.storage.TemplateManager;
import com.slideshow.maker.vec.common.VECGlFilterItem;
import com.slideshow.videomaker.activity.VideoMaker_PreWedding_EditPhotoActivity;
import com.triple.photo.video.maker.BuildConfig;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityCaptureBinding;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class CaptureActivity extends AppCompatActivity {
    ActivityCaptureBinding binding;
    private Handler mHandler;
    private static final int REQUEST_STORAGE_PERMISSION = 1001;
    List<Media> mediaList = new ArrayList();
    ArrayList<String> tempFilePaths = new ArrayList<>();



    private MediaMetadataRetriever retriever;
    private int maxHeight;
    private int maxWidth;

    CollageFragment collageFragment;
    public boolean createBitmapInBG = true;

    private ScheduledExecutorService mUpdater;

    private String videoPath;
    Context context;
    public ArrayList<Integer> musicPlayingIds = new ArrayList<>();

    long mDuration;
    Bitmap frameAtTime;

    Uri fileProvider;
    private int theight = 1920;
    private int twidth = 1080;
    private double outRatio;

    TextView btnFinish;
    ImageView btnBack;

    TextView tittletxt;


    private int heightSrc;
    private int widthSrc;
    Media media;

    private int selectedImagePosition = -1;

    private SimpleExoPlayer mPlayer;

    private List<VECGlFilterItem> vecAdjustmentGlFilterItemList;
    private float vecAdjustmentValueDefault = 0.5f;


    private List<Bitmap> capturedImages;

    private UpdateTask updateTask;
    private GlitchGpuFilter glitchGpuFilter;
    private TextView textViewImageCount;


    boolean isVideoMute = false;
    private float videoVolume = 1.0f;

    private float scaleX;
    private float scaleY;

    DefaultTimelineViewCallbackImplementation defaultTimelineViewCallbackImplementation;
    private CaptureImageAdapter captureImageAdapter;
    private boolean vecExportMode;
    public static int ratio_selected = 0;

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);

        mediaList = new ArrayList<>();
        capturedImages = new ArrayList<>();
        musicPlayingIds = new ArrayList<>();
        vecAdjustmentGlFilterItemList = new ArrayList<>();

        CaptureActivity.FileUtils fileUtils = new CaptureActivity.FileUtils();
        videoPath = fileUtils.getMyVideoFilePath(this);

        this.context = this;
        this.binding = ActivityCaptureBinding.inflate(getLayoutInflater());
        setContentView(this.binding.getRoot());

        captureImageAdapter = new CaptureImageAdapter(this, capturedImages);
        textViewImageCount = findViewById(R.id.number);
        updateImageCountText();
        ImageView imageView = (ImageView) findViewById(R.id.btnBack);
        this.btnBack = imageView;
        TextView imageView2 = (TextView) findViewById(R.id.btnFinish);
        this.btnFinish = imageView2;
        imageView2.setText(R.string.export);
        TextView textView = (TextView) findViewById(R.id.selected_album);
        this.tittletxt = textView;
        textView.setText(getString(R.string.capture));
        collageFragment = (CollageFragment) getSupportFragmentManager()
                .findFragmentById(R.id.collageFragment);

        RecyclerView recyclerCapture = findViewById(R.id.recyclerCapture);
        if (recyclerCapture != null) {
            recyclerCapture.setAdapter(captureImageAdapter);
            recyclerCapture.setLayoutManager(new GridLayoutManager(this, 1, RecyclerView.HORIZONTAL, false));
        } else {
            Log.e("CaptureActivity", "recyclerCapture is null - check your layout XML");
        }

        if (captureImageAdapter != null) {
            captureImageAdapter.setOnItemClickListener(new CaptureImageAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(int position, Bitmap bitmap) {
                    showEditInter(position, bitmap);
                }

                @Override
                public void onDeleteClick(int position) {
                    if (position >= 0 && position < capturedImages.size()) {
                        capturedImages.remove(position);
                        captureImageAdapter.onItemRemoved(position);
                        updateImageCountText();
                    }

                }
            });
        }

        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            String string = extras.getString("uri");
            Log.d("CaptureActivityActivity", "Received video URI: " + string);

            if (string == null || string.isEmpty()) {
                Toast.makeText(this, "No video URI received!", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            setupUIListeners();
            _updateDuration();
            _captureImage();
            preloadAds();

            _loadVideoFromPath(string);
            Log.d("VideoEdit", "Setting up delayed handler for layout measurements");
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Log.d("VideoEdit", "Handler delayed execution started");
                    CaptureActivity editorActivity = CaptureActivity.this;
                    editorActivity.maxWidth = editorActivity.binding.wholeLayout.getMeasuredWidth();
                    CaptureActivity editorActivity2 = CaptureActivity.this;
                    editorActivity2.maxHeight = editorActivity2.binding.wholeLayout.getMeasuredHeight();
                    Log.d("VideoEdit", "Max width: " + editorActivity.maxWidth + ", Max height: " + editorActivity2.maxHeight);
                    CaptureActivity.this.chooseAspect(AspectRatio.RatioChoice.r_ori);
                    CaptureActivity.ratio_selected = 1;
                    Log.d("VideoEdit", "Handler delayed execution completed");
                }
            }, 500);
        } else {
            Log.w("CaptureActivity", "No extras found in intent");
            Toast.makeText(this, "Không có dữ liệu video!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void updateImageCountText() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (textViewImageCount != null) {
                    String text = "Number frame: " + capturedImages.size() + "/9";
                    textViewImageCount.setText(text);
                    Log.d("CaptureActivity", "updateImageCountText: " + text);
                } else {
                    Log.w("CaptureActivity", "updateImageCountText: textViewImageCount is null!");
                }
            }
        });
    }



    private void gotoPhotoEditor(int position, Bitmap selectedBitmap) {
        Log.d("CaptureActivity", "Starting gotoPhotoEditor...");
        Log.d("CaptureActivity", "Selected image position: " + position);

        selectedImagePosition = position;

        File tempFile = saveBitmapToTempFile(selectedBitmap);
        if (tempFile == null) {
            Log.e("CaptureActivity", "Failed to save bitmap to temp file");
            return;
        }

        ArrayList<String> tempFilePaths = new ArrayList<>();
        tempFilePaths.add(tempFile.getAbsolutePath());

        Intent intent = new Intent(CaptureActivity.this, VideoMaker_PreWedding_EditPhotoActivity.class);
        intent.putStringArrayListExtra("PHOTO", tempFilePaths);
        intent.putExtra("POSITION", 0);
        intent.putExtra("ORIGINAL_POSITION", position);
        startActivityForResult(intent, 113);
    }


    void showEditInter(int position,Bitmap bitmap ){
        if(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FRAME_CAPTURE_IMAGE_EDIT_INTER).isOn()){
            InterAdManager_preloadLiveData.INSTANCE.loadAndShow(
                    this,
                    getString(R.string.AM_frame_capture_edit_inter),
                    new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {

                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            gotoPhotoEditor(position, bitmap);
                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                            gotoPhotoEditor(position, bitmap);
                        }

                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }

                    }
            );
        }else{
            gotoPhotoEditor(position, bitmap);
        }
    }


    private File saveBitmapToTempFile(Bitmap bitmap) {
        try {
            File tempDir = new File(getCacheDir(), "temp_images");
            if (!tempDir.exists()) {
                tempDir.mkdirs();
            }

            File tempFile = new File(tempDir, "temp_image_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream out = new FileOutputStream(tempFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out);
            out.flush();
            out.close();

            return tempFile;
        } catch (IOException e) {
            Log.e("CaptureActivity", "Error saving bitmap to temp file", e);
            return null;
        }
    }

    @SuppressLint("RestrictedApi")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 113 && resultCode == 115 && data != null) {
            ArrayList<String> afterPhotoPaths = data.getStringArrayListExtra("AFTER");

            if (afterPhotoPaths != null && !afterPhotoPaths.isEmpty()) {
                int editedPosition = selectedImagePosition;
                String editedFilePath = afterPhotoPaths.get(0);

                Bitmap editedBitmap = BitmapFactory.decodeFile(editedFilePath);
                if (editedBitmap != null) {
                    if (editedPosition >= 0 && editedPosition < capturedImages.size()) {
                        capturedImages.set(editedPosition, editedBitmap);
                        Log.d("CaptureActivity", "Updated capturedImages at position: " + editedPosition);
                        captureImageAdapter.notifyItemChanged(editedPosition);
                    } else {
                        Log.e("CaptureActivity", "editedPosition invalid: " + editedPosition);
                    }
                } else {
                    Log.e("CaptureActivity", "Failed to decode edited image from path: " + editedFilePath);
                }
                selectedImagePosition = -1;
            }

        }
    }


    public void chooseAspect(AspectRatio.RatioChoice ratioChoice) {
        if (ratioChoice.equals(AspectRatio.RatioChoice.r_ori)) {
            calculateTargetWidthOri(this.widthSrc, this.heightSrc);
        } else {
            Size resolution = AspectRatio.getResolution(ratioChoice);
            this.twidth = resolution.getWidth();
            int height = resolution.getHeight();
            this.theight = height;
            this.outRatio = ((double) this.twidth) / ((double) height);
        }
        calculateScale(new Size(this.widthSrc, this.heightSrc), new Size(this.twidth, this.theight));
        this.glitchGpuFilter.setScaleX(this.scaleX);
        this.glitchGpuFilter.setScaleY(this.scaleY);
        _getCurrentVideoPreview().setSize(new Size(this.widthSrc, this.heightSrc), new Size(this.twidth, this.theight));
        int i = this.maxWidth;
        if (i >= 0) {
            setVideoPreviewSize(Integer.valueOf(i), this.maxHeight);
        }
        _getNewMainStickerView().setLayoutParams(_getCurrentVideoPreview().getLayoutParams());
    }

    void _captureImage() {
        binding.btnCapture.setOnClickListener(v -> {
            if (capturedImages.size() >= 9) {
                Toast.makeText(this, "Maximum 9 images allowed!", Toast.LENGTH_SHORT).show();
                return;
            }
            captureFrameAtCurrentPosition();

        });
    }

    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();

    private void captureFrameAtCurrentPosition() {
        mediaMetadataRetriever.setDataSource(videoPath);
        try {
            if (mPlayer == null || mediaMetadataRetriever == null) {
                Log.d("CaptureFrame", "Player hoặc MediaMetadataRetriever chưa khởi tạo!");
                return;
            }
            long currentPositionMs = mPlayer.getCurrentPosition();
            long currentPositionUs = currentPositionMs * 1000;

            Log.d("CaptureFrame", "currentPositionMs=" + currentPositionMs + "ms, currentPositionUs=" + currentPositionUs + "us");

            Bitmap frame = mediaMetadataRetriever.getFrameAtTime(
                    currentPositionUs,
                    MediaMetadataRetriever.OPTION_CLOSEST
            );

            if (frame == null) {
                Log.d("CaptureFrame", "Không lấy được frame tại " + currentPositionMs + "ms");
                return;
            }

            capturedImages.add(frame);
            captureImageAdapter.notifyItemInserted(capturedImages.size() - 1);
            updateImageCountText();

            binding.recyclerCapture.scrollToPosition(capturedImages.size() - 1);

            if (capturedImages.size() == 6) {
                loadInter();
            }

        } catch (Exception e) {
            Log.d("CaptureFrame", "Exception khi capture: " + e.getMessage());
            e.printStackTrace();
        }
    }

    void loadInter(){
        if(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FRAME_CAPTURE_IMAGE_4_INTER).isOn()){
            InterAdManager_preloadLiveData.INSTANCE.loadAndShow(
                    this,
                    getString(R.string.AM_frame_capture_image4_inter),
                    new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {

                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {

                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {

                        }

                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }

                    }
            );
        }
    }

    private void transferToCollageActivity() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    ArrayList<String> savedImagePaths = new ArrayList<>();
                    for (int i = 0; i < capturedImages.size(); i++) {
                        Bitmap bitmap = capturedImages.get(i);
                        String savedPath = saveBitmapToFile(bitmap, i);
                        if (savedPath != null) {
                            savedImagePaths.add(savedPath);
                        }
                    }

                    runOnUiThread(() -> {
                        if (!savedImagePaths.isEmpty()) {
                            Intent intent = new Intent(CaptureActivity.this, CollageActivity.class);
                            intent.putExtra("image_count", savedImagePaths.size());

                            for (int i = 0; i < savedImagePaths.size(); i++) {
                                intent.putExtra("image_path_" + i, savedImagePaths.get(i));
                            }

                            startActivity(intent);
                        } else {
                            Toast.makeText(CaptureActivity.this, "Error saving images", Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (Exception e) {
                    Log.e("CaptureFrame", "Error preparing data: " + e.getMessage());
                    runOnUiThread(() -> Toast.makeText(CaptureActivity.this, "Error preparing data", Toast.LENGTH_SHORT).show());
                }
            }
        }).start();
    }

    private String saveBitmapToFile(Bitmap bitmap, int index) {
        try {
            File picturesDir = new File(Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_PICTURES), "MyCollageApp");
            if (!picturesDir.exists()) {
                picturesDir.mkdirs();
            }

            File imageFile = new File(picturesDir, "collage_img_" + System.currentTimeMillis() + "_" + index + ".jpg");

            FileOutputStream fos = new FileOutputStream(imageFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fos);
            fos.close();

            Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
            mediaScanIntent.setData(Uri.fromFile(imageFile));
            sendBroadcast(mediaScanIntent);

            return imageFile.getAbsolutePath();
        } catch (Exception e) {
            return null;
        }
    }

    void _updateDuration() {
        TextView textView6 = this.binding.currentTime;
        textView6.setText(Utils.formatTimeUnit(0));
        TextView textView5 = this.binding.startTime;
        textView5.setText(Utils.formatTimeUnit(0));
        TextView textView = this.binding.endTime;
        textView.setText("" + Utils.formatTimeUnit(this.mDuration));


        this.binding.defaultTimeline.setDurationTime(this.mDuration);
    }

    private void setVideoPreviewSize(Integer num, int i) {
        GPUPlayerView gPUPlayerView = _getCurrentVideoPreview();
        ViewGroup.LayoutParams layoutParams = gPUPlayerView.getLayoutParams();
        if (this.twidth < this.theight) {
            layoutParams.width = (int) (this.outRatio * ((double) num.intValue()));
            layoutParams.height = num.intValue();
        } else {
            layoutParams.height = (int) (((double) num.intValue()) / this.outRatio);
            layoutParams.width = num.intValue();
        }
        gPUPlayerView.setLayoutParams(layoutParams);
        _getNewMainStickerView().setLayoutParams(layoutParams);
    }

    public void calculateTargetWidthOri(int i, int i2) {
        double figmaHeight = 720;
        this.theight = (int) figmaHeight;
        double d = ((double) i) / ((double) i2);
        this.outRatio = d;
        this.twidth = (int) (d * figmaHeight);
    }

    public void calculateScale(Size size, Size size2) {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        double width = ((double) size2.getWidth()) / ((double) size2.getHeight());
        double width2 = ((double) size.getWidth()) / ((double) size.getHeight());
        if (width2 > width) {
            this.scaleX = 1.0f;
            this.scaleY = (float) (width / width2);
        }
        if (width > width2) {
            this.scaleY = 1.0f;
            this.scaleX = (float) (width2 / width);
        }
    }


    private void setupUIListeners() {
        if (binding == null) {
            Log.e("CaptureActivity", "Binding is null in setupUIListeners");
            return;
        }

        Log.d("CaptureActivity", "Setting up media control buttons");
        if (binding.playPauseMain != null) {
            binding.playPauseMain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("CaptureActivity", "Play/Pause main button clicked");
                    if (mPlayer != null && mPlayer.isPlaying()) {
                        pauseAll();
                    } else {
                        playAll();
                    }
                }
            });
        }

        if (binding.playNextMain != null) {
            binding.playNextMain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("CaptureActivity", "Play next main button clicked");
                    playNext();
                }
            });
        }

        if (binding.playPrevMain != null) {
            binding.playPrevMain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("CaptureActivity", "Play prev main button clicked");
                    playPrev();
                }
            });
        }

        Log.d("CaptureActivity", "Setting up back button");
        if (btnBack != null) {
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("CaptureActivity", "Back main button clicked");
                    goBack();
                }
            });
        }

        Log.d("CaptureActivity", "Setting up done button");
        btnFinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pauseAll();
                if (_checkimage()) {
                    showReward();
                }
                Log.d("CaptureActivity", "Done main button clicked");

            }
        });
        Log.d("CaptureActivity", "UI listeners setup completed");
    }

    boolean _checkimage() {
        if (capturedImages == null || capturedImages.isEmpty()) {
            Log.d("CaptureFrame", "No images to transfer");
            Toast.makeText(this, "No images to transfer", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    void preloadAds(){
        if(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FRAME_CAPTURE_SAVE_REWARD).isOn()){
            RewardNormalAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                    this,
                    getString(R.string.AM_frame_capture_save_reward),
                    true,
                    new AdShow_RewardCallback() {
                        @Override
                        public void onUserEarnedReward(@NonNull RewardItem rewardItem, @NonNull AdData.LogRewardEarned logRewardEarned) {

                        }

                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogBidderPerformance logBidderPerformance, @NonNull AdData.LogAdImpression logAdImpression) {

                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {

                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {

                        }

                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }
                    }
            );
        }
    }

    void showReward() {
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FRAME_CAPTURE_SAVE_REWARD).isOn()) {
            RewardNormalAdManager_preloadLiveData.INSTANCE.showAd(
                    this,
                    getString(R.string.AM_frame_capture_save_reward),
                    new AdShow_RewardCallback() {
                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                            _showFragment();
                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            _showFragment();
                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogBidderPerformance logBidderPerformance, @NonNull AdData.LogAdImpression logAdImpression) {

                        }

                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }

                        @Override
                        public void onUserEarnedReward(@NonNull RewardItem rewardItem, @NonNull AdData.LogRewardEarned logRewardEarned) {

                        }
                    }
            );
        } else{
            _showFragment();
        }
    }

    void _showFragment() {
        FrameLayout container = findViewById(R.id.collageFragment);
        container.setVisibility(View.VISIBLE);

        if (collageFragment != null && collageFragment.getView() != null) {
            View fragmentRoot = collageFragment.getView();
            AppCompatButton btnGoHome = fragmentRoot.findViewById(R.id.btn_go_to_home);
            AppCompatButton btnGoCollage = fragmentRoot.findViewById(R.id.btn_go_to_collage);
            ImageView thumbnail = fragmentRoot.findViewById(R.id.videoThumbnail);
            if (capturedImages != null && !capturedImages.isEmpty()) {
                Glide.with(this)
                        .load(capturedImages.get(0))
                        .into(thumbnail);
            }

            btnGoHome.setOnClickListener(v -> {
                Intent intent = new Intent(CaptureActivity.this, HomeActivityV2.class);
                finish();
                startActivity(intent);
            });
            btnGoCollage.setOnClickListener(v -> {
                container.setVisibility(View.GONE);
                transferToCollageActivity();
            });
        } else {
            Toast.makeText(CaptureActivity.this.getApplicationContext(), getString(R.string.record_error), Toast.LENGTH_LONG).show();
        }}

    void _loadVideoFromPath(String path) {
        Log.d("CaptureActivityActivity", "_loadVideoFromPath() called with path: " + path);
        releasePlayer();
        _resetMedia();
        this.updateTask = null;

        this.videoPath = path;

        if (this.mediaList == null) {
            this.mediaList = new ArrayList<>();
            Log.w("CaptureActivityActivity", "mediaList was null, initialized new ArrayList.");
        } else {
            this.mediaList.clear();
        }

        boolean hasAudio = isVideoHaveAudioTrack(path);
        Log.d("CaptureActivityActivity", "Video has audio track: " + hasAudio);

        if (!hasAudio) {
            setVideoisMute();
            Log.d("CaptureActivityActivity", "Video is muted because it has no audio track.");
        }

        MediaMetadataRetriever mediaMetadataRetriever = _getCurrentMediaMetadataRetriever();
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
        this.frameAtTime = frameAtTime;

        // Extract video dimensions first
        try {
            String widthStr = mediaMetadataRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH);
            String heightStr = mediaMetadataRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT);
            String rotationStr = mediaMetadataRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);

            this.widthSrc = widthStr != null ? Integer.parseInt(widthStr) : frameAtTime.getWidth();
            this.heightSrc = heightStr != null ? Integer.parseInt(heightStr) : frameAtTime.getHeight();
            int rotation = rotationStr != null ? Integer.parseInt(rotationStr) : 0;

            // Handle rotation - swap dimensions if rotated 90 or 270 degrees
            if (rotation == 90 || rotation == 270) {
                int temp = this.widthSrc;
                this.widthSrc = this.heightSrc;
                this.heightSrc = temp;
            }

            Log.d("CaptureActivityActivity", "Video dimensions: " + widthSrc + "x" + heightSrc + ", rotation: " + rotation);
        } catch (Exception e) {
            Log.e("CaptureActivityActivity", "Failed to extract video metadata: " + e.getMessage(), e);
            this.widthSrc = frameAtTime != null ? frameAtTime.getWidth() : 1920;
            this.heightSrc = frameAtTime != null ? frameAtTime.getHeight() : 1080;
        }

        this.glitchGpuFilter = new GlitchGpuFilter(this);
        SimpleExoPlayer build = new SimpleExoPlayer.Builder(this).build();
        this.mPlayer = build;
        Context context = this.context;
        this.mPlayer.prepare(new ProgressiveMediaSource.Factory(new DefaultDataSourceFactory(context, Util.getUserAgent(context, BuildConfig.APPLICATION_ID))).createMediaSource(this.fileProvider));
        this.glitchGpuFilter.setWave(SquareGlitch.generate());
        this.glitchGpuFilter.setType(0);
        this.glitchGpuFilter.setFilterType(0);

        // Setup video preview with proper scaling
        GPUPlayerView gpuPlayerView = _getCurrentVideoPreview();
        gpuPlayerView.setSimpleExoPlayer(this.mPlayer);
        gpuPlayerView.setGlFilter(_convertFinalFilter(this.glitchGpuFilter));

        // Configure video scaling and aspect ratio
        configureGPUPlayerViewScaling(gpuPlayerView);

        Log.d("CaptureActivityActivity", "Starting media initialization...");

        this.mDuration = Long.parseLong(mediaMetadataRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION));
        Log.d("CaptureActivityActivity", "Video duration(ms): " + mDuration);

        this.media = new Media(this.context, UUID.randomUUID().toString())
                .setFilePath(this.fileProvider)
                .setStartTimeLine(0)
                .setStartTrim(0)
                .setEndTrim(this.mDuration)
                .setFileDurationMs(this.mDuration)
                .init();

        if (this.media != null) {
            Log.d("CaptureActivityActivity", "Media initialization successful: " + this.media.toString());
            // Add media to list immediately
            this.mediaList.add(this.media);
        } else {
            Log.e("CaptureActivityActivity", "Media initialization failed! media is null.");
        }

        // Clean up bitmap
        if (this.frameAtTime != null) {
            this.frameAtTime.recycle();
        }

        this.binding.textViewDurationEdit.setText(Utils.formatTimeUnit(mDuration));

        setHandler();
        startThread();
        Log.d("CaptureActivityActivity", "Video processing thread started.");

        // Setup timeline - now mediaList is guaranteed to be initialized
        this.binding.defaultTimeline.setmediaList(this.mediaList);
        DefaultTimelineViewCallbackImplementation defaultTimelineViewCallbackImplementation = new DefaultTimelineViewCallbackImplementation(this.mPlayer, null);
        this.defaultTimelineViewCallbackImplementation = defaultTimelineViewCallbackImplementation;
        defaultTimelineViewCallbackImplementation.SetEndTimeTextView(this.binding.endTime);
        this.binding.defaultTimeline.setCallback(this.defaultTimelineViewCallbackImplementation);
        this.binding.defaultTimeline.setMode(Default_TimelineView.ViewMode.MUSIC);

        this.binding.defaultTimeline.setCallback(new Default_TimelineViewCallback() {
            @Override
            public void setTiming(long j, long j2) {}

            @Override
            public void onSeekEnd(long j) {
                Log.d("CaptureActivityActivity", "Timeline seek ended at: " + j + " ms");
                CaptureActivity.this.seekAll(j);
            }

            @Override
            public void onSeekStart(long j) {
                Log.d("CaptureActivityActivity", "Timeline seek started at: " + j + " ms");
                CaptureActivity.this.pauseAll();
            }
        });
    }

    private void configureGPUPlayerViewScaling(GPUPlayerView gpuPlayerView) {
        // Calculate aspect ratio
        float videoAspectRatio = (float) this.widthSrc / this.heightSrc;

        // Get the FrameLayout container from layout
        FrameLayout container = gpuPlayerView.getParent() instanceof FrameLayout ?
                (FrameLayout) gpuPlayerView.getParent() : null;

        if (container != null) {
            container.post(() -> {
                int containerWidth = container.getWidth();
                int containerHeight = container.getHeight();

                if (containerWidth <= 0 || containerHeight <= 0) {
                    Log.w("CaptureActivityActivity", "Container dimensions not available yet");
                    return;
                }

                float containerAspectRatio = (float) containerWidth / containerHeight;

                // Calculate scaled dimensions to fit container while maintaining aspect ratio
                int scaledWidth, scaledHeight;

                if (videoAspectRatio > containerAspectRatio) {
                    // Video is wider than container - fit width
                    scaledWidth = containerWidth;
                    scaledHeight = (int) (containerWidth / videoAspectRatio);
                } else {
                    // Video is taller than container - fit height
                    scaledHeight = containerHeight;
                    scaledWidth = (int) (containerHeight * videoAspectRatio);
                }

                // Create new LayoutParams with calculated dimensions
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(scaledWidth, scaledHeight);
                layoutParams.gravity = Gravity.CENTER; // Center the video in container
                gpuPlayerView.setLayoutParams(layoutParams);

                Log.d("CaptureActivityActivity",
                        "GPUPlayerView scaled to: " + scaledWidth + "x" + scaledHeight +
                                " (original: " + widthSrc + "x" + heightSrc + ")" +
                                " container: " + containerWidth + "x" + containerHeight);
            });
        }

        // Configure GPU transformation matrix for proper video rendering
        configureGPUTransformation(gpuPlayerView, videoAspectRatio);
    }

    private void configureGPUTransformation(GPUPlayerView gpuPlayerView, float aspectRatio) {
        try {
            // Set aspect ratio for GPU rendering if the method exists
            if (hasMethod(gpuPlayerView, "setAspectRatio", float.class)) {
                gpuPlayerView.getClass().getMethod("setAspectRatio", float.class)
                        .invoke(gpuPlayerView, aspectRatio);
            }

            // Configure video size if the method exists
            if (hasMethod(gpuPlayerView, "setVideoSize", int.class, int.class)) {
                gpuPlayerView.getClass().getMethod("setVideoSize", int.class, int.class)
                        .invoke(gpuPlayerView, this.widthSrc, this.heightSrc);
            }

            // Force GPU view to refresh/redraw
            gpuPlayerView.requestRender();

        } catch (Exception e) {
            Log.e("CaptureActivityActivity", "Failed to configure GPU transformation: " + e.getMessage(), e);
        }
    }

    private boolean hasMethod(Object obj, String methodName, Class<?>... paramTypes) {
        try {
            obj.getClass().getMethod(methodName, paramTypes);
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }


    public void goBack() {
        pauseAll();
        PhotoDiscardDialogV2 photoDiscardDialog = new PhotoDiscardDialogV2(CaptureActivity.this);
        Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
        photoDiscardDialog.setCancelable(false);
        photoDiscardDialog.show();
    }

    ViewGroup _getNewMainStickerView() {
        return CaptureActivity.this.binding.newMainStickerView;
    }

    GPUPlayerView _getCurrentVideoPreview() {
        return CaptureActivity.this.binding.videoPreview;
    }


    public class FileUtils {
        private static final String TAG = "FileUtils";

        public String getMyVideoFilePath(Context context) {
            File directory = context.getExternalFilesDir(null);
            if (directory == null) {
                Log.e(TAG, "❌ Không thể lấy thư mục lưu trữ!");
                return null;
            }

            File file = new File(directory, "my_video.mp4");

            // Tạo file nếu chưa tồn tại
            if (!file.exists()) {
                try {
                    boolean created = file.createNewFile();
                    if (created) {
                        Log.d(TAG, "✅ Tệp đã được tạo thành công.");
                    } else {
                        Log.e(TAG, "❌ Không thể tạo tệp.");
                    }
                } catch (IOException e) {
                    Log.e(TAG, "❌ Lỗi khi tạo tệp: " + e.getMessage());
                }
            } else {
                Log.d(TAG, "✅ Tệp đã tồn tại.");
            }

            Log.d(TAG, "📂 Đường dẫn file: " + file.getAbsolutePath());
            return file.getAbsolutePath();
        }
    }

    public void releasePlayer() {
        Log.d("CaptureActivityActivity", "releasePlayer() called.");
        SimpleExoPlayer simpleExoPlayer = this.mPlayer;
        if (simpleExoPlayer != null) {
            Log.d("CaptureActivityActivity", "Stopping and releasing player.");
            simpleExoPlayer.stop();
            this.mPlayer.release();
            this.mPlayer = null;
            Log.d("CaptureActivityActivity", "Player released successfully.");
        } else {
            Log.d("CaptureActivityActivity", "releasePlayer() called, but player is already null.");
        }
    }

    GlFilter _convertFinalFilter(GlFilter filter) {
        List<GlFilter> glFilterList = new ArrayList<>();
        for (VECGlFilterItem item : vecAdjustmentGlFilterItemList) {
            float valueItem = item.getValue();
            float valueItem2 = item.getValue2();
            if (valueItem > 0) {
                if (valueItem2 == -1) {
                    valueItem2 = vecAdjustmentValueDefault;
                }
                GlFilter filterItem = item.getFilter();
                if (filterItem != null) {
                    if (filterItem instanceof GlBrightnessFilter) {
                        ((GlBrightnessFilter) filterItem).setBrightness(valueItem);
                    } else if (filterItem instanceof GlContrastFilter) {
                        ((GlContrastFilter) filterItem).setContrast(valueItem);
                    } else if (filterItem instanceof GlExposureFilter) {
                        ((GlExposureFilter) filterItem).setExposure(valueItem);
                    } else if (filterItem instanceof GlSaturationFilter) {
                        ((GlSaturationFilter) filterItem).setSaturation(valueItem);
                    } else if (filterItem instanceof GlVignetteFilter) {
                        ((GlVignetteFilter) filterItem).setVignetteStart(valueItem);
                        ((GlVignetteFilter) filterItem).setVignetteEnd(valueItem2);
                    } else if (filterItem instanceof GlVibranceFilter) {
                        ((GlVibranceFilter) filterItem).setVibrance(valueItem);
                    } else if (filterItem instanceof GlHighlightShadowFilter) {
                        ((GlHighlightShadowFilter) filterItem).setHighlights(valueItem);
                        ((GlHighlightShadowFilter) filterItem).setShadows(valueItem2);
                    } else if (filterItem instanceof GlSharpenFilter) {
                        ((GlSharpenFilter) filterItem).setSharpness(valueItem);
                    }
                    glFilterList.add(filterItem);
                }
            }
        }
        if (!glFilterList.isEmpty()) {
            glFilterList.add(filter);
            GlFilter[] glFilterArray = glFilterList.toArray(new GlFilter[0]);
            return new GlFilterGroup(glFilterArray);
//            return glFilterArray[0];
        }
        return filter;
    }


    void _resetMedia() {
        Media media = this.media;
        if (media != null) {
            media.destroyTimelineDraw();
        }
    }

    public boolean isVideoHaveAudioTrack(String str) {
        try {
            Log.d("AudioCheck", "Checking audio track for: " + str);

            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);

            String extractMetadata = mediaMetadataRetriever.extractMetadata(16);
            Log.d("AudioCheck", "extractMetadata(16): " + extractMetadata);

            if (extractMetadata == null) {
                Log.d("AudioCheck", "No metadata found -> no audio track.");
                return false;
            }

            if (extractMetadata.equals("yes")) {
                Log.d("AudioCheck", "Video HAS audio track.");
                return true;
            } else {
                Log.d("AudioCheck", "Video has NO audio track (value: " + extractMetadata + ")");
                return false;
            }

        } catch (Exception e) {
            Log.e("AudioCheck", "Error while checking audio track", e);
            return false;
        }
    }

    public void setVideoisMute() {
        this.videoVolume = 0.0f;
        this.isVideoMute = true;
    }

    MediaMetadataRetriever _getCurrentMediaMetadataRetriever() {
        if (this.videoPath == null) {
            Log.d("CaptureActivity", "videoPath is null in _getCurrentMediaMetadataRetriever");
            return null;
        }

        File videoFile = new File(this.videoPath);
        if (!videoFile.exists()) {
            Log.d("CaptureActivity", "Video file does not exist: " + videoPath);
            return null;
        }

        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();

        Uri uriForFile = FileProvider.getUriForFile(
                this.context,
                getPackageName() + ".fileprovider",
                videoFile
        );
        grantUriPermission(getPackageName(), uriForFile, Intent.FLAG_GRANT_READ_URI_PERMISSION);

        this.fileProvider = uriForFile;

        try {
            mediaMetadataRetriever.setDataSource(this, uriForFile);
        } catch (IllegalArgumentException e) {
            Log.d("CaptureActivity", "Không thể setDataSource với Uri: " + uriForFile, e);
            return null;
        }

        return mediaMetadataRetriever;
    }



    public class UpdateTask implements Runnable {
        int what;

        UpdateTask(int i) {
            this.what = 1;
            this.what = i;
        }

        public void setWhat(int i) {
            this.what = i;
        }

        @Override
        public void run() {
            CaptureActivity.this.mHandler.sendEmptyMessage(this.what);
        }
    }
    public void pauseAll() {
        this.binding.playPauseMain.setImageResource(R.drawable.play_thumb);
        SimpleExoPlayer simpleExoPlayer = this.mPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlayWhenReady(false);
        }
        this.musicPlayingIds.clear();
        for (int i = 0; i < MusicList.musicFinal.size(); i++) {
            MusicList.musicFinal.get(i).getMediaPlayer().pause();
        }
    }

    public void playAll() {
        SimpleExoPlayer simpleExoPlayer = this.mPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlayWhenReady(true);
        }
        this.binding.playPauseMain.setImageResource(R.drawable.ic_pause_vide);
    }

    public void playNext() {
        long current = mPlayer.getCurrentPosition() + 5000;
        long hasNextDuration = Math.min(current, mDuration);
        if (hasNextDuration == mDuration) {
            hasNextDuration = mDuration - 1;
        }
        seekAll(hasNextDuration);
        TextView textView5 = this.binding.currentTime;
        textView5.setText("" + Utils.formatTimeUnit(hasNextDuration - this.media.getStartTrim() + 1));
    }

    public void playPrev() {
        long current = mPlayer.getCurrentPosition() - 5000;
        long hasPrevDuration = Math.max(current, 0);
        seekAll(hasPrevDuration);
//        TextView textView5 = this.binding.currentTime;
//        textView5.setText("" + Utils.formatTimeUnit(hasPrevDuration - this.media.getStartTrim() + 1));
    }

    public void seekAll(long j) {
        TextView textView = this.binding.endTime;
        textView.setText("" + Utils.formatTimeUnit(this.media.getEndTrim() - this.media.getStartTrim()));
        this.mPlayer.seekTo(j);
        this.mPlayer.setPlayWhenReady(false);
        TextView textView5 = this.binding.currentTime;
        textView5.setText("" + Utils.formatTimeUnit(j - this.media.getStartTrim()));
        this.binding.playPauseMain.setImageResource(R.drawable.play_thumb);
        Log.e("ViewTouchedCheck", "SeekingTimelineCheck");
    }

    public void setHandler() {
        this.mHandler = new CaptureActivity.VideoPlayHandler();
    }
    public class VideoPlayHandler extends Handler {
        @Override
        public void handleMessage(Message message) {
            super.handleMessage(message);

            if (CaptureActivity.this.mPlayer != null && message.what == 1 && CaptureActivity.this.mPlayer.isPlaying()) {
                long currentPosition = CaptureActivity.this.mPlayer.getCurrentPosition();
                if (currentPosition < CaptureActivity.this.media.getStartTrim()) {
                    CaptureActivity.this.mPlayer.seekTo(CaptureActivity.this.media.getStartTrim());
                }
                if (currentPosition > CaptureActivity.this.media.getEndTrim()) {
                    CaptureActivity.this.pauseAll();
                }

                CaptureActivity.this.binding.defaultTimeline.setCurrentTime(currentPosition);

                CaptureActivity.this.binding.endTime.setText(Utils.formatTimeUnit(CaptureActivity.this.media.getEndTrim() - CaptureActivity.this.media.getStartTrim()));
                CaptureActivity.this.binding.currentTime.setText(Utils.formatTimeUnit(currentPosition - CaptureActivity.this.media.getStartTrim()));

            }
            if (CaptureActivity.this.mPlayer != null &&
                    (CaptureActivity.this.mPlayer.getPlaybackState() == Player.STATE_ENDED ||
                            CaptureActivity.this.mPlayer.getContentPosition() > CaptureActivity.this.media.getEndTrim())) {
                CaptureActivity.this.mPlayer.seekTo(CaptureActivity.this.media.getStartTrim());
                CaptureActivity.this.pauseAll();
            }
        }

    }

    private void startThread() {
        if (this.mUpdater != null) {
            Log.e(getClass().getSimpleName(), "Another executor is still active");
            return;
        }
        this.mUpdater = Executors.newSingleThreadScheduledExecutor();
        if (this.updateTask == null) {
            this.updateTask = new CaptureActivity.UpdateTask(1);
        }
        this.mUpdater.scheduleAtFixedRate(this.updateTask, 10, 10, TimeUnit.MILLISECONDS);
    }

    @Override
    protected void onPause() {
        super.onPause();
        pauseAll();
    }

}