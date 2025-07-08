package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


//import com.arthenica.ffmpegkit.ExecuteCallback;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback;
import com.arthenica.ffmpegkit.LogCallback;
import com.arthenica.ffmpegkit.ReturnCode;
import com.arthenica.ffmpegkit.Statistics;
import com.arthenica.ffmpegkit.StatisticsCallback;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.daasuu.mp4compose.FillMode;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.composer.Mp4Composer;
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
import com.daasuu.mp4compose.logger.Logger;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_RewardCallback;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData;
import com.slideshow.maker.Activitie.AddMusicActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view.BubbleInputDialog;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view.BubbleTextView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view.StickerViewNew;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.CaptureImageAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.FilterAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.FonstyleAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.GlitchEffectsAdaptr;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.RatioAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.StickerCategoryAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.StickerImgAdapter;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.features.widget.EditTextApp;
import com.slideshow.maker.features.widget.TextViewApp;
import com.slideshow.maker.fragment.VideoProcessingFragment;
import com.slideshow.maker.fragment.VideoSuccessFragment;
import com.slideshow.maker.model.StickerData;
import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.storage.VideoStoreManager;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.GlideUtil;
import com.slideshow.maker.utils.LanguageUtils;
import com.slideshow.maker.utils.StringUtils;
import com.slideshow.maker.vec.common.adapter.VECAdjustmentAdapter;
import com.slideshow.maker.vec.common.VECGlFilterItem;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.OnColorSelectedListener;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.Util;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicTime;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.AspectRatio;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.FilterUsed;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.Media;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.CurveGlitch;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.CurveGlitch2;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.FilterTypes;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.FilterTypesName;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.GlitchGpuFilter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.LineGlitch;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.LineMoveGlitch;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.SquareGlitch;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.SquareGlitch2;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicList;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Sticker.StickerFinal;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.StorageUtils;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Utils;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.DefaultTimeline.DefaultTimelineViewCallbackImplementation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.DefaultTimeline.Default_TimelineView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.DefaultTimeline.Default_TimelineViewCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.EffectTimeline.EffectTimelineViewCallbackImplementation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.EffectTimeline.Effect_TimelineView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.EffectTimeline.Effect_TimelineViewCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.MusicTimeline.MusicTimelineViewCallbackImplementation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.MusicTimeline.Music_TimelineView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.MusicTimeline.Music_TimelineViewCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.StickerTimeline.StickerTimelineViewCallbackImplementation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.StickerTimeline.Sticker_TimelineView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.StickerTimeline.Sticker_TimelineViewCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.TrimTimeline.TrimTimelineViewCallbackImplementation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.TrimTimeline.Trim_TimelineView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.TrimTimeline.Trim_TimelineViewCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.playerview.GPUPlayerView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.FilterButtonCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.RatioButtonCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.VfxButtonCallback;
import com.google.android.gms.ads.AdSize;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.slider.LabelFormatter;
import com.triple.photo.video.maker.BuildConfig;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityVideoEditBinding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class VideoEditActivity extends AppCompatActivity implements VfxButtonCallback {
    ActivityVideoEditBinding binding;
    public static int previousFilterType;
    private String TAG = "VideoEditActivity";
    public static int MUSIC_SELECT = 234;
    public static boolean effectTimelineScrolling = false;
    public static int filterType = 0;
    public static View mCurrentView = null;
    public static boolean musicTimelineScrolling = false;
    public static int ratio_selected = 0;
    public static AspectRatio.RatioChoice selectedRatio = AspectRatio.RatioChoice.r_ori;
    public static MusicTime selectedmusicFinal = null;
    public static boolean stickerTimelineScrolling = false;
    public static boolean trimmerTimelineScrolling = false;
    AppCompatButton cancel_btn;
    Context context;
    String finalMusicPath;
    String convertedAudio;
    DefaultTimelineViewCallbackImplementation defaultTimelineViewCallbackImplementation;
    EffectTimelineViewCallbackImplementation effectTimelineViewCallbackImplementation;
    Dialog exitDailog;
    AppCompatButton exit_btn;
    Dialog export_dialog;
    Uri fileProvider;
    private String fileSavePath;
    private String fileToDeletePath;
    private List<FilterUsed> filterUsedList;
    private FilterUsed filterUsedTemp;
    ImageView videoThumbnail;

    FonstyleAdapter fonstyleAdapter;
    public static ArrayList<String> fontlistes;
    Bitmap frameAtTime;
    private GlitchGpuFilter glitchGpuFilter;
    private int heightSrc;

    private long adRequestTime = 0;
    private boolean isExit;
    private BubbleInputDialog mBubbleInputDialog;
    private BubbleTextView mCurrentEditTextView;
    long mDuration;
    private Handler mHandler;
    private SimpleExoPlayer mPlayer;
    private ScheduledExecutorService mUpdater;
    private int maxHeight;
    private int maxWidth;
    Media media;
    Mp4Composer mp4Composer;
    MusicTimelineViewCallbackImplementation musicTimelineViewCallbackImplementation;
    MediaPlayer myMediaPlayer;
    private double outRatio;
    TextView progressPercent;
    SeekBar progressSeekbar;
    TextView progressTxt;
    private float scaleX;
    private UpdateTask updateTask;
    private float scaleY;
    StickerCategoryAdapter stickerCategoryAdapter;
    StickerImgAdapter stickerImgAdapter;
    StickerTimelineViewCallbackImplementation stickerTimelineViewCallbackImplementation;
    TrimTimelineViewCallbackImplementation trimTimelineViewCallbackImplementation;
    private String videoPath;
    private int widthSrc;
    public ArrayList<Integer> musicPlayingIds = new ArrayList<>();
    public int stickerStartTimeValue = 0;
    public int stickerEndTimeValue = 0;

    private int selectedImagePosition = -1;
    boolean isVideoMute = false;
    List<Media> mediaList = new ArrayList();
    boolean isCreated = true;
    //    int posForCreateSticker = 0;
    ArrayList<ArrayList<Integer>> listOfSticker = new ArrayList<>();
    ArrayList<Integer> sticker_cat_icon = new ArrayList<>();
    ArrayList<String> arrayListCatNames = new ArrayList<>();
    private final int[] christmasList = {R.drawable.vb_christmas0, R.drawable.vb_christmas1, R.drawable.vb_christmas2, R.drawable.vb_christmas3, R.drawable.vb_christmas4, R.drawable.vb_christmas5, R.drawable.vb_christmas6, R.drawable.vb_christmas7, R.drawable.vb_christmas8, R.drawable.vb_christmas9, R.drawable.vb_christmas10, R.drawable.vb_christmas11, R.drawable.vb_christmas12, R.drawable.vb_christmas13, R.drawable.vb_christmas14, R.drawable.vb_christmas15, R.drawable.vb_christmas16, R.drawable.vb_christmas17, R.drawable.vb_christmas18, R.drawable.vb_christmas19, R.drawable.vb_christmas20, R.drawable.vb_christmas21, R.drawable.vb_christmas22, R.drawable.vb_christmas23, R.drawable.vb_christmas24, R.drawable.vb_christmas25, R.drawable.vb_christmas26, R.drawable.vb_christmas27, R.drawable.vb_christmas28, R.drawable.vb_christmas29, R.drawable.vb_christmas30};
    private final int[] prewedding_phrasesList = {R.drawable.vb_phrase, R.drawable.vb_phrase0, R.drawable.vb_phrase1, R.drawable.vb_phrase2, R.drawable.vb_phrase3, R.drawable.vb_phrase4, R.drawable.vb_phrase5, R.drawable.vb_phrase6, R.drawable.vb_phrase7, R.drawable.vb_phrase8, R.drawable.vb_phrase9, R.drawable.vb_phrase10, R.drawable.vb_phrase11, R.drawable.vb_phrase12, R.drawable.vb_phrase13, R.drawable.vb_phrase14, R.drawable.vb_phrase15, R.drawable.vb_phrase16, R.drawable.vb_phrase17, R.drawable.vb_phrase18, R.drawable.vb_phrase19, R.drawable.vb_phrase20, R.drawable.vb_phrase21, R.drawable.vb_phrase22, R.drawable.vb_phrase23, R.drawable.vb_phrase24, R.drawable.vb_phrase25, R.drawable.vb_phrase26, R.drawable.vb_phrase27, R.drawable.vb_phrase28, R.drawable.vb_phrase29, R.drawable.vb_phrase30, R.drawable.vphrase31, R.drawable.vb_phrase32, R.drawable.vb_phrase33, R.drawable.vb_phrase34, R.drawable.vb_phrase35, R.drawable.vb_phrase36, R.drawable.vb_phrase37, R.drawable.vb_phrase38, R.drawable.vb_phrase39};
    private final int[] prewedding_loveList = {R.drawable.vb_love_photo, R.drawable.vb_love0, R.drawable.vb_love1, R.drawable.vb_love2, R.drawable.vb_love3, R.drawable.vb_love4, R.drawable.vb_love5, R.drawable.vb_love6, R.drawable.vb_love7, R.drawable.vb_love8, R.drawable.vb_love9, R.drawable.vb_love10, R.drawable.vb_love11, R.drawable.vb_love12, R.drawable.vb_love13, R.drawable.vb_love14, R.drawable.vb_love15, R.drawable.vb_love16, R.drawable.vb_love17, R.drawable.vb_love18, R.drawable.vb_love19, R.drawable.vb_love20, R.drawable.vb_love21, R.drawable.vb_love22, R.drawable.vb_love23, R.drawable.vb_love24, R.drawable.vb_love25, R.drawable.vb_love26, R.drawable.vb_love27, R.drawable.vb_love28, R.drawable.vb_love29, R.drawable.vb_love30, R.drawable.vb_love31, R.drawable.vb_love32, R.drawable.vb_love33, R.drawable.vb_love34, R.drawable.vb_love35, R.drawable.vb_love36, R.drawable.vb_love37, R.drawable.vb_love38, R.drawable.vb_love39, R.drawable.vb_love40, R.drawable.vb_love41, R.drawable.vb_love42};
    private final int[] prewedding_foodList = {R.drawable.vb_food, R.drawable.vb_food0, R.drawable.vb_food1, R.drawable.vb_food2, R.drawable.vb_food3, R.drawable.vb_food4, R.drawable.vb_food5, R.drawable.vb_food6, R.drawable.vb_food7, R.drawable.vb_food8, R.drawable.vb_food9, R.drawable.vb_food10, R.drawable.vb_food11, R.drawable.vb_food12, R.drawable.vb_food13, R.drawable.vb_food14, R.drawable.vb_food15};
    private final int[] prewedding_sayList = {R.drawable.vb_saying, R.drawable.vb_saying0, R.drawable.vb_saying1, R.drawable.vb_saying2, R.drawable.vb_saying3, R.drawable.vb_saying4, R.drawable.vb_saying5, R.drawable.vb_saying6, R.drawable.vb_saying7, R.drawable.vb_saying8, R.drawable.vb_saying9, R.drawable.vb_saying10, R.drawable.vb_saying11, R.drawable.vb_saying12, R.drawable.vb_saying13, R.drawable.vb_saying14, R.drawable.vb_saying15, R.drawable.vb_saying16, R.drawable.vb_saying17, R.drawable.vb_saying18, R.drawable.vb_saying19, R.drawable.vb_saying20, R.drawable.vb_saying21, R.drawable.vb_saying22, R.drawable.vb_saying23, R.drawable.vb_saying24, R.drawable.vb_saying25, R.drawable.vb_saying26, R.drawable.vb_saying27, R.drawable.vb_saying28, R.drawable.vb_saying29, R.drawable.vb_saying30, R.drawable.vb_saying31, R.drawable.vb_saying32, R.drawable.vb_saying33, R.drawable.vb_saying34, R.drawable.vb_saying35, R.drawable.vb_saying36, R.drawable.vb_saying37, R.drawable.vb_saying38};
    private final int[] prewedding_summerList = {R.drawable.vb_summer_photo, R.drawable.vb_summer0, R.drawable.vb_summer1, R.drawable.vb_summer2, R.drawable.vb_summer3, R.drawable.vb_summer4, R.drawable.vb_summer5, R.drawable.vb_summer6, R.drawable.vb_summer7, R.drawable.vb_summer8, R.drawable.vb_summer9, R.drawable.vb_summer10, R.drawable.vb_summer11, R.drawable.vb_summer12, R.drawable.vb_summer13, R.drawable.vb_summer14, R.drawable.vb_summer15, R.drawable.vb_summer16, R.drawable.vb_summer17, R.drawable.vb_summer18, R.drawable.vb_summer19, R.drawable.vb_summer20, R.drawable.vb_summer21};
    private final int[] prewedding_winterList = {R.drawable.vb_winter, R.drawable.vb_winter0, R.drawable.vb_winter1, R.drawable.vb_winter2, R.drawable.vb_winter3, R.drawable.vb_winter4, R.drawable.vb_winter5, R.drawable.vb_winter6, R.drawable.vb_winter7, R.drawable.vb_winter8, R.drawable.vb_winter9, R.drawable.vb_winter10};
    private final int[] prewedding_travelList = {R.drawable.vb_travel_photo, R.drawable.vb_travel0, R.drawable.vb_travel1, R.drawable.vb_travel2, R.drawable.vb_travel3, R.drawable.vb_travel4, R.drawable.vb_travel5, R.drawable.vb_travel6, R.drawable.vb_travel7, R.drawable.vb_travel8, R.drawable.vb_travel9, R.drawable.vb_travel10, R.drawable.vb_travel11, R.drawable.vb_travel12, R.drawable.vb_travel13, R.drawable.vb_travel14, R.drawable.vb_travel15, R.drawable.vb_travel16, R.drawable.vb_travel17, R.drawable.vb_travel18, R.drawable.vb_travel19, R.drawable.vb_travel20, R.drawable.vb_travel21, R.drawable.vb_travel22, R.drawable.vb_travel23, R.drawable.vb_travel24, R.drawable.vb_travel25, R.drawable.vb_travel26, R.drawable.vb_travel27};
    private final int[] prewedding_motivationList = {R.drawable.vb_motivation, R.drawable.vb_motivation0, R.drawable.vb_motivation1, R.drawable.vb_motivation2, R.drawable.vb_motivation3, R.drawable.vb_motivation4, R.drawable.vb_motivation5, R.drawable.vb_motivation6, R.drawable.vb_motivation7, R.drawable.vb_motivation8, R.drawable.vb_motivation9, R.drawable.vb_motivation10, R.drawable.vb_motivation11, R.drawable.vb_motivation12, R.drawable.vb_motivation13, R.drawable.vb_motivation14, R.drawable.vb_motivation15, R.drawable.vb_motivation16, R.drawable.vb_motivation17, R.drawable.vb_motivation18, R.drawable.vb_motivation19, R.drawable.vb_motivation20, R.drawable.vb_motivation21, R.drawable.vb_motivation22, R.drawable.vb_motivation23, R.drawable.vb_motivation24, R.drawable.vb_motivation25, R.drawable.vb_motivation26, R.drawable.vb_motivation27, R.drawable.vb_motivation28, R.drawable.vb_motivation29, R.drawable.vb_motivation30, R.drawable.vb_motivation31, R.drawable.vb_motivation32, R.drawable.vb_motivation33, R.drawable.vb_motivation34, R.drawable.vb_motivation35, R.drawable.vb_motivation36, R.drawable.vb_motivation37};
    int videoAudioIndex = 0;
    private boolean isSaving = false;
    private float videoVolume = 1.0f;
    private float oldVolumeData = 1.0f;
    private float musicVolume = 1.0f;
    VideoSuccessFragment fragmentSuccess ;

    VideoProcessingFragment fragmentProcess ;
    private boolean audio_manipulation_after_video_created = false;
    private long startEffectTime = 0;
    private long endEffectTime = 0;
    private int theight = 1920;
    private int twidth = 1080;
    private int typeEffectPressed = 1;
    private boolean isEffectPressed = false;
    private boolean isEffectPressedWhenPaused = false;
    private int progressSave = 0;
    private int processCount = 1;

    TextView btnFinish;
    ImageView btnBack;

    TextView tittletxt;

    private VECAdjustmentAdapter vecAdjustmentAdapter;
    private VECGlFilterItem vecAdjustmentGlFilterItemFocused;
    private List<VECGlFilterItem> vecAdjustmentGlFilterItemList;
    private float vecAdjustmentValueDefault = 0.5f;

    private float vecCurrentVideoConvertingProgress = 0.0f;

    private Dialog vecDialogConfirm;
    private Dialog vecDialogProgress;
    private TextView vecDialogProgressText;
    private RelativeLayout createdNameVideoLayoutpa;

    private boolean vecExportMode;

    private float vecQualitySeekValue = 1;

    private float vecVideoSpeed = 1.0f;
    private float vecVideoSpeedDefault = 1.0f;
    private float vecVideoSpeedValue = 0.0f;
    private float vecVideoSpeedValueDefault = 0.0f;

    private File vecTemporaryFile;
    private String vecTemporarySavePath;

    private FilterAdapter vecFilterAdapter;
    String nameVideoCon;

    public static boolean vecTypefaceBold = false;
    public static boolean vecTypefaceItalic = false;
    public static boolean vecTypefaceMedium = true;
    private int posForCreateSticker;
    String format = "";

    static void access$908(VideoEditActivity editorActivity) {
        int i = editorActivity.processCount;
        editorActivity.processCount = i + 1;
    }

    public String generateFileName(boolean random) {
        if (!random) {
                format = nameVideoCon;
        }
        if (format.isEmpty()) {
            format = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        }
        return "" + format + ".mp4";
    }

    private void storeImage(Bitmap bitmap, File file) {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            Log.e("ImageSave", "Image saved: " + file.getAbsolutePath());
        } catch (IOException e) {
            Log.e("FileError", "Failed to save image: " + e.getMessage());
        }
    }
    private List<StickerData> convertToStickerList(int[] resArray) {
        List<StickerData> list = new ArrayList<>();
        for (int resId : resArray) {
            list.add(new StickerData(resId));
        }
        return list;
    }

    private void getAllStickers() {
        // Initialize lists first
        this.listOfSticker = new ArrayList<>();
        this.sticker_cat_icon = new ArrayList<>();
        this.arrayListCatNames = new ArrayList<>();

        List<StickerData> allStickers = new ArrayList<>();

        int[][] allStickerArrays = {
                christmasList,
                prewedding_phrasesList,
                prewedding_loveList,
                prewedding_foodList,
                prewedding_sayList,
                prewedding_summerList,
                prewedding_winterList,
                prewedding_travelList,
                prewedding_motivationList
        };

        // Category names corresponding to each array
        String[] categoryNames = {
                "Christmas",
                "Phrases",
                "Love",
                "Food",
                "Sayings",
                "Summer",
                "Winter",
                "Travel",
                "Motivation"
        };

        // Populate all stickers list
        for (int[] array : allStickerArrays) {
            for (int resId : array) {
                allStickers.add(new StickerData(resId));
            }
        }

        // Populate category-wise sticker lists
        for (int i = 0; i < allStickerArrays.length; i++) {
            ArrayList<Integer> stickerList = new ArrayList<>();
            for (int resId : allStickerArrays[i]) {
                stickerList.add(resId);
            }
            this.listOfSticker.add(stickerList);

            // Add category names and use first sticker as icon
            this.arrayListCatNames.add(categoryNames[i]);
            this.sticker_cat_icon.add(allStickerArrays[i][0]); // Use first sticker as category icon
        }

        Log.d("VideoEdit", "Total categories: " + this.listOfSticker.size());
        Log.d("VideoEdit", "First category stickers: " + (this.listOfSticker.isEmpty() ? 0 : this.listOfSticker.get(0).size()));
    }



    public void addNewImageSticker(int resId) {
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), resId);
        if (bitmap == null) {
            Log.d("VideoEdit", "Không thể decode bitmap từ resId: " + resId);
            return;
        }
        addStickerView(bitmap);
    }



    public void addBubble(String str) {
        final boolean[] zArr = {false};
        final BubbleTextView bubbleTextView = new BubbleTextView(this, -1, 0);
//        bubbleTextView.setBackgroundColor(getColor(R.color.vec_accentColor));
        bubbleTextView.setImageResource(R.mipmap.bubble_7_rb);
        bubbleTextView.setText(str);
        if (((long) (((int) this.mPlayer.getCurrentPosition()) + 4000)) < this.mediaList.get(0).getEndTrim()) {
            this.stickerStartTimeValue = (int) this.mPlayer.getCurrentPosition();
            this.stickerEndTimeValue = ((int) this.mPlayer.getCurrentPosition()) + 4000;
        } else if (this.mPlayer.getCurrentPosition() > this.mediaList.get(0).getEndTrim() - 1000) {
            this.stickerStartTimeValue = ((int) this.mediaList.get(0).getEndTrim()) - 1000;
            this.stickerEndTimeValue = (int) this.mediaList.get(0).getEndTrim();
        } else {
            this.stickerStartTimeValue = (int) this.mPlayer.getCurrentPosition();
            this.stickerEndTimeValue = (int) this.mediaList.get(0).getEndTrim();
        }
        bubbleTextView.setmStartDuration((long) this.stickerStartTimeValue);
        bubbleTextView.setmEndDuration((long) this.stickerEndTimeValue);
        bubbleTextView.setOperationListener(new BubbleTextView.OperationListener() {
            @Override
            public void onTop(BubbleTextView bubbleTextView2) {

            }

            @Override
            public void onDeleteClick() {
                zArr[0] = true;
                VideoEditActivity.mCurrentView = null;
                VideoEditActivity.this.binding.textFontOptions.setVisibility(View.GONE);
                StickerFinal.mViewsFinalList.remove(bubbleTextView);
                _getNewMainStickerView().removeView(bubbleTextView);
            }

            @Override
            public void onEdit(BubbleTextView bubbleTextView2) {
                boolean[] zArr2 = zArr;
                if (!zArr2[0]) {
                    zArr2[0] = false;
                    if (!(VideoEditActivity.mCurrentView == null || VideoEditActivity.this.mCurrentEditTextView == null)) {
                        if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                            ((StickerViewNew) VideoEditActivity.mCurrentView).setInEdit(false);
                        } else {
                            ((BubbleTextView) VideoEditActivity.mCurrentView).setInEdit(false);
                        }
                        VideoEditActivity.this.mCurrentEditTextView.setInEdit(false);
                    }
                    VideoEditActivity.this.mCurrentEditTextView = bubbleTextView2;
                    VideoEditActivity.mCurrentView = bubbleTextView2;
                    VideoEditActivity.this.mCurrentEditTextView.setInEdit(true);
                    VideoEditActivity.this.binding.textFontOptions.setVisibility(View.VISIBLE);
                    VideoEditActivity.this.fonstyleAdapter.notifyDataSetChanged();
                    _updateVECButtonTypeface();
                }
            }

            @Override
            public void onDoubleClick(BubbleTextView bubbleTextView2) {
                boolean[] zArr2 = zArr;
                if (!zArr2[0]) {
                    zArr2[0] = false;
                    VideoEditActivity.mCurrentView = bubbleTextView2;
                    VideoEditActivity.this.mBubbleInputDialog.setBubbleTextView(bubbleTextView2);
                    VideoEditActivity.this.mBubbleInputDialog.show();
                }
            }
        });
        _getNewMainStickerView().addView(bubbleTextView, new RelativeLayout.LayoutParams(-1, -1));
//        _getNewMainStickerView().setBackgroundColor(getColor(R.color.vec_primaryColor));
        StickerFinal.mViewsFinalList.add(bubbleTextView);
        setCurrentEdit(bubbleTextView);
        mCurrentView = bubbleTextView;
//        this.binding.stickerOptions.setVisibility(View.VISIBLE);
        this.binding.textFontOptions.setVisibility(View.VISIBLE);
        this.fonstyleAdapter.notifyDataSetChanged();
        _updateVECButtonTypeface();
    }

    public void addStickerView(Bitmap bitmap) {
        final boolean[] zArr = {false};
        final StickerViewNew stickerViewNew = new StickerViewNew(this);
        stickerViewNew.setBitmap(bitmap);
        stickerViewNew.setStickerBitmap(bitmap);
        stickerViewNew.setOperationListener(new StickerViewNew.OperationListener() {
            @Override
            public void onDeleteClick() {
                Log.e(TAG, "onDeleteClick: 1212121" );
                zArr[0] = true;
                VideoEditActivity.mCurrentView = null;
                StickerFinal.mViewsFinalList.remove(stickerViewNew);
                _getNewMainStickerView().removeView(stickerViewNew);
            }

            @Override
            public void onEdit(StickerViewNew stickerViewNew2) {
                VideoEditActivity.this.binding.textFontOptions.setVisibility(View.GONE);
                Log.e(TAG, "onEdit: 1212121" +stickerViewNew2);
                boolean[] zArr2 = zArr;
                if (!zArr2[0]) {
                    zArr2[0] = false;
                    if (VideoEditActivity.this.mCurrentEditTextView != null) {
                        VideoEditActivity.this.mCurrentEditTextView.setInEdit(false);
                        if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                            ((StickerViewNew) VideoEditActivity.mCurrentView).setInEdit(false);
                        } else {
                            if(mCurrentView!=null){
                                ((BubbleTextView) VideoEditActivity.mCurrentView).setInEdit(false);
                            }
                        }
                    }
                    VideoEditActivity.mCurrentView = stickerViewNew2;
                    if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                        ((StickerViewNew) VideoEditActivity.mCurrentView).setInEdit(true);
                    } else {
                        ((BubbleTextView) VideoEditActivity.mCurrentView).setInEdit(true);
                    }
                }
            }

            @Override
            public void onTop(StickerViewNew stickerViewNew2) {
                Log.e(TAG, "onTop: 1212121" +stickerViewNew2);
                int indexOf = StickerFinal.mViewsFinalList.indexOf(stickerViewNew2);
                if (indexOf != StickerFinal.mViewsFinalList.size() - 1) {
                    StickerFinal.mViewsFinalList.add(StickerFinal.mViewsFinalList.size(), (StickerViewNew) StickerFinal.mViewsFinalList.remove(indexOf));
                }
            }
        });
        _getNewMainStickerView().addView(stickerViewNew, new RelativeLayout.LayoutParams(-1, -1));
        if (((long) (((int) this.mPlayer.getCurrentPosition()) + 4000)) < this.mediaList.get(0).getEndTrim()) {
            this.stickerStartTimeValue = (int) this.mPlayer.getCurrentPosition();
            this.stickerEndTimeValue = ((int) this.mPlayer.getCurrentPosition()) + 4000;
        } else if (this.mPlayer.getCurrentPosition() > this.mediaList.get(0).getEndTrim() - 1000) {
            this.stickerStartTimeValue = ((int) this.mediaList.get(0).getEndTrim()) - 1000;
            this.stickerEndTimeValue = (int) this.mediaList.get(0).getEndTrim();
        } else {
            this.stickerStartTimeValue = (int) this.mPlayer.getCurrentPosition();
            this.stickerEndTimeValue = (int) this.mediaList.get(0).getEndTrim();
        }
        stickerViewNew.setmStartDuration((long) this.stickerStartTimeValue);
        stickerViewNew.setmEndDuration((long) this.stickerEndTimeValue);
        StickerFinal.mViewsFinalList.add(stickerViewNew);
        setCurrentEdit(stickerViewNew);
    }

    private void setCurrentEdit(StickerViewNew stickerViewNew) {
        View view = mCurrentView;
        if (view != null) {
            if (view instanceof StickerViewNew) {
                ((StickerViewNew) view).setInEdit(false);
            } else {
                ((BubbleTextView) view).setInEdit(false);
            }
        }
        BubbleTextView bubbleTextView = this.mCurrentEditTextView;
        if (bubbleTextView != null) {
            bubbleTextView.setInEdit(false);
        }
        mCurrentView = stickerViewNew;
        stickerViewNew.setInEdit(true);
    }

    private void setCurrentEdit(BubbleTextView bubbleTextView) {
        View view = mCurrentView;
        if (view != null) {
            if (view instanceof StickerViewNew) {
                ((StickerViewNew) view).setInEdit(false);
            } else {
                ((BubbleTextView) view).setInEdit(false);
            }
        }
        BubbleTextView bubbleTextView2 = this.mCurrentEditTextView;
        if (bubbleTextView2 != null) {
            bubbleTextView2.setInEdit(false);
        }
        this.mCurrentEditTextView = bubbleTextView;
        mCurrentView = bubbleTextView;
        bubbleTextView.setInEdit(true);
    }

    public ArrayList<String> findItemFromDownloaded() {
        ArrayList<String> arrayList = new ArrayList<>();
        File fontFolder = new File(getFilesDir(), "resources/fonts");

        if (!fontFolder.exists()) {
            boolean created = fontFolder.mkdirs();
            return arrayList;
        }

        File[] listFiles = fontFolder.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file : listFiles) {
                Log.e("CheckFontlistCheck", "" + file);
                arrayList.add(file.getAbsolutePath());
            }
        }

        return arrayList;
    }
    public void copyFontsFromAssets(Context context) {
        File targetDir = new File(context.getFilesDir(), "resources/fonts");
        if (!targetDir.exists()) targetDir.mkdirs();

        AssetManager assetManager = context.getAssets();

        try {
            String[] fontFiles = assetManager.list("fonts");
            for (String filename : fontFiles) {
                File outFile = new File(targetDir, filename);
                if (!outFile.exists()) {
                    InputStream in = assetManager.open("fonts/" + filename);
                    FileOutputStream out = new FileOutputStream(outFile);

                    byte[] buffer = new byte[1024];
                    int read;
                    while ((read = in.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }

                    in.close();
                    out.flush();
                    out.close();

                    Log.d("FontCopy", "Copied: " + filename);
                } else {
                    Log.d("FontCopy", "Skipped (already exists): " + filename);
                }
            }
        } catch (IOException e) {
            Log.e("FontCopy", "Error copying fonts from assets", e);
        }
    }





    public void hideAllStickersNew() {
        Iterator<View> it2 = StickerFinal.mViewsFinalList.iterator();
        while (it2.hasNext()) {
            final View next = it2.next();
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    next.setVisibility(View.GONE);
                }
            });
            if (next instanceof StickerViewNew) {
                ((StickerViewNew) next).setInEdit(false);
            } else {
                ((BubbleTextView) next).setInEdit(false);
            }
        }
    }
    public void loadBitmapFromView(View view, View view2) {
        // Đảm bảo View không bị GONE hoặc INVISIBLE
        if (view.getVisibility() != View.VISIBLE) {
            Log.e("BitmapError", "View is not visible. Setting to VISIBLE");
            view.setVisibility(View.VISIBLE);
        }

        // Đo kích thước thủ công nếu cần
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            Log.e("BitmapError", "View has invalid dimensions. Forcing measure...");
            view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        // Kiểm tra lại sau khi đo
        view.post(() -> {
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                Log.e("BitmapError", "View dimensions still invalid after manual measure. Skipping bitmap creation.");
                // Đặt isCreated = true ngay cả khi không tạo được bitmap để tránh vòng lặp vô hạn
                isCreated = true;
                return;
            }

            // Tiến hành tạo bitmap
            createBitmapFromView(view, view2);

            // Đặt isCreated = true ở đây, sau khi đã tạo bitmap
            isCreated = true;
        });
    }


    private void createBitmapFromView(View view, View view2) {
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }

        File file = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/stickers");
        if (!file.exists() && !file.mkdirs()) {
            return;
        }

        File file2 = new File(file, System.currentTimeMillis() + ".png");
        try {
            file2.createNewFile();
        } catch (IOException e) {
            return;
        }

        if (view2 instanceof StickerViewNew) {
            ((StickerViewNew) view2).setStickerPath(file2.getAbsolutePath());
        } else if (view2 instanceof BubbleTextView) {
            ((BubbleTextView) view2).setStickerPath(file2.getAbsolutePath());
        }

        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        if (createBitmap == null) {
            return;
        }

        Canvas canvas = new Canvas(createBitmap);
        view.draw(canvas);
        storeImage(createBitmap, file2);
    }

    @Override
    public void onBackPressed() {
        if (this.isExit) {
            super.onBackPressed();
        } else if (!this.isSaving) {
            goBack();
        } else {
            _hidemusictab();
            _handleHideAllTab(
                    new VECConfirmDialogListener() {
                        @Override
                        public void onCancel() {

                        }

                        @Override
                        public void onConfirm() {
                            _handleUpdateUI();
                        }
                    },
                    false
            );
        }
    }

    public void goBack() {
        pauseAll();
        if (!isFinishing()) {
            this.exitDailog.show();
        }
    }

    public void releasePlayer() {
        SimpleExoPlayer simpleExoPlayer = this.mPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
            this.mPlayer.release();
            this.mPlayer = null;
        }
    }


    @Override
    public void onCreate(Bundle bundle) {
        VideoEditActivity.FileUtils fileUtils = new VideoEditActivity.FileUtils();
        videoPath = fileUtils.getMyVideoFilePath(this);
        super.onCreate(bundle);
        this.context = this;
        this.binding = ActivityVideoEditBinding.inflate(getLayoutInflater());
        setContentView(this.binding.getRoot());

        _initFirstValue();

        Dialog dialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        this.export_dialog = dialog;
        dialog.setContentView(R.layout.export_layout);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        this.export_dialog.setCancelable(false);
        createdNameVideoLayoutpa = findViewById(R.id.create_name_video_parent);
        this.videoThumbnail = (ImageView) this.export_dialog.findViewById(R.id.videoThumbnailProcessing);
        this.progressTxt = (TextView) this.export_dialog.findViewById(R.id.progress_txt);
        this.progressSeekbar = (SeekBar) this.export_dialog.findViewById(R.id.progress_seekbar);
        this.progressPercent = (TextView) this.export_dialog.findViewById(R.id.progress_percent);

        Bundle extras = getIntent().getExtras();
        StickerFinal.mViewsFinalList.clear();
        MusicList.musicFinal.clear();

        if (extras != null) {
            this.filterUsedList = new ArrayList();
            String string = extras.getString("uri");

            if (string == null || string.isEmpty()) {
                Toast.makeText(this, "Không có đường dẫn video!", Toast.LENGTH_SHORT).show();
                finish(); // tránh lỗi crash
                return;
            }
            preloadAds();
            _loadVideoFromPath(string);
            showAdInter();
            ImageView imageView = (ImageView) findViewById(R.id.btnBack);
            this.btnBack = imageView;
            TextView imageView2 = (TextView) findViewById(R.id.btnFinish);
            this.btnFinish = imageView2;

            TextView textView = (TextView) findViewById(R.id.selected_album);
            this.tittletxt = textView;
            textView.setText(getString(R.string.editvideo));
            fragmentSuccess =
                    (VideoSuccessFragment) getSupportFragmentManager()
                            .findFragmentById(R.id.frVideoSuccess);
//            fragmentProcess=(VideoProcessingFragment)getSupportFragmentManager()
//                    .findFragmentById(R.id.frVideoProcessing);
            Dialog dialog2 = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
            this.exitDailog = dialog2;
            dialog2.setContentView(R.layout.exit_dailog);
            dialog2.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            this.cancel_btn = (AppCompatButton) this.exitDailog.findViewById(R.id.cancel_btn);
            this.exit_btn = (AppCompatButton) this.exitDailog.findViewById(R.id.exit_btn);
            this.cancel_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    VideoEditActivity.this.exitDailog.dismiss();
                }
            });
            this.exit_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    VideoEditActivity.this.isExit = true;
                    VideoEditActivity.this.releasePlayer();
                    VideoEditActivity.this.onBackPressed();
                }
            });

            Log.d("VideoEdit", "Setting up bubble input dialog");
            BubbleInputDialog bubbleInputDialog = new BubbleInputDialog(this);
            this.mBubbleInputDialog = bubbleInputDialog;
            bubbleInputDialog.setCompleteCallBack(new BubbleInputDialog.CompleteCallBack() {
                @Override
                public void onComplete(View view, String str) {
                    Log.d("VideoEdit", "Bubble input completed: " + str);
                    if (view != null) {
                        ((BubbleTextView) view).setText(str);
                    } else {
                        VideoEditActivity.this.addBubble(str);
                    }
                    _handleUpdateUI();
                }
            });

            Log.d("VideoEdit", "Setting up font styles");
            copyFontsFromAssets(getApplicationContext());
            fontlistes = findItemFromDownloaded();
            this.binding.fontStyleRv.setLayoutManager(new GridLayoutManager(this.context, 1, RecyclerView.HORIZONTAL, false));
            this.fonstyleAdapter = new FonstyleAdapter(getApplicationContext(), fontlistes);
            this.binding.fontStyleRv.setAdapter(this.fonstyleAdapter);

            Log.d("VideoEdit", "Getting all stickers");
            getAllStickers();

            Log.d("VideoEdit", "Setting up sticker adapters");

            if (this.listOfSticker.isEmpty() || this.sticker_cat_icon.isEmpty() || this.arrayListCatNames.isEmpty()) {
                Log.e("VideoEdit", "Sticker data is empty!");
                return;
            }
            this.stickerCategoryAdapter = new StickerCategoryAdapter(this, this.sticker_cat_icon, this.arrayListCatNames, this.listOfSticker, this.binding.stcikerListRv);
            this.stickerImgAdapter = new StickerImgAdapter(this.listOfSticker.get(0));
            this.binding.categoryStickerRv.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.HORIZONTAL, false));
            this.binding.categoryStickerRv.setAdapter(this.stickerCategoryAdapter);
            this.binding.stcikerListRv.setLayoutManager(new GridLayoutManager(this, 4));
            this.binding.stcikerListRv.setAdapter(this.stickerImgAdapter);

//            this.stickerCategoryAdapter.notifyDataSetChanged();
//            this.stickerImgAdapter.notifyDataSetChanged();
            Log.d("VideoEdit", "Adapters set up successfully");

            Log.d("VideoEdit", "Setting up sticker click listener");
            this.stickerImgAdapter.setOnImageStickeClickListner(new StickerImgAdapter.onImageStickerClick() {
                @Override
                public void stickerClick(int resId) {
                    Log.d("VideoEdit", "Sticker clicked: " + resId);
                    VideoEditActivity.this.addNewImageSticker(resId);
                }
            });

            Log.d("VideoEdit", "Initializing filter settings");
            filterType = 0;
            this.filterUsedTemp = new FilterUsed(0, 0, 0);

            Log.d("VideoEdit", "Setting up media control buttons");
            this.binding.playPauseMain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Play/Pause main button clicked");
                    if (VideoEditActivity.this.mPlayer.isPlaying()) {
                        VideoEditActivity.this.pauseAll();
                    } else {
                        VideoEditActivity.this.playAll();
                    }
                }
            });
            this.binding.playNextMain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Play next main button clicked");
                    playNext();
                }
            });
            this.binding.playNextMain2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Play next main2 button clicked");
                    playNext();
                }
            });
            this.binding.playPrevMain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Play prev main button clicked");
                    playPrev();
                }
            });
            this.binding.playPrevMain2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Play prev main2 button clicked");
                    playPrev();
                }
            });
            this.binding.playPauseMain2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Play/Pause main2 button clicked");
                    if (VideoEditActivity.this.mPlayer.isPlaying()) {
                        VideoEditActivity.this.pauseAll();
                    } else {
                        VideoEditActivity.this.playAll();
                    }
                }
            });

            Log.d("VideoEdit", "Calling _updateDuration()");
            _updateDuration();

            Log.d("VideoEdit", "Setting up filter background click listener");
            this.binding.filterBg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Filter background clicked");
                    _hidemusictab();
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Filter dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Filter dialog confirmed");
                                    VideoEditActivity.this.binding.filterOptions.setVisibility(View.VISIBLE);
                                    _handleUpdateUI();
                                }
                            },
                            false
                    );
                }
            });

            this.binding.speedBg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Filter background clicked");
                    _updatePlayerSpeed();
                    _hidemusictab();
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Filter dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Filter dialog confirmed");
                                    VideoEditActivity.this.binding.speedOpt.setVisibility(View.VISIBLE);
                                    _handleUpdateUI();
                                }
                            },
                            false
                    );
                }
            });

            this.binding.resolutionBg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Filter background clicked");
                    _hidemusictab();
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Filter dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Filter dialog confirmed");
                                    VideoEditActivity.this.binding.qualityOption.setVisibility(View.VISIBLE);
                                    _handleUpdateUI();
                                }
                            },
                            false
                    );
                }
            });

            Log.d("VideoEdit", "Setting up filter RecyclerView");
            this.binding.filterRecyclerview.setLayoutManager(new GridLayoutManager(getApplicationContext(), 1, RecyclerView.HORIZONTAL, false));
            vecFilterAdapter = new FilterAdapter(this, FilterTypesName.filter_name_list, new FilterButtonCallback() {
                @Override
                public void changeFilter(int i) {
                    Log.d("VideoEdit", "Filter changed to: " + i);
                    _handleUpdateFilter(i);
                }
            });

            this.binding.filterRecyclerview.setAdapter(vecFilterAdapter);

            Log.d("VideoEdit", "Setting up effects RecyclerView");
            this.binding.effectRv.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.HORIZONTAL, false));
            this.binding.effectRv.setAdapter(new GlitchEffectsAdaptr(getApplicationContext(), FilterTypesName.names, this));


            Log.d("VideoEdit", "Setting up back button");
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Back main button clicked");
                    VideoEditActivity.this.goBack();
                }
            });

            Log.d("VideoEdit", "Setting up progress seekbar touch listener");
            this.progressSeekbar.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Log.d("VideoEdit", "Progress seekbar touched");
                    return true;
                }
            });

            Log.d("VideoEdit", "Setting up done button");
            btnFinish.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Done main button clicked");
                    saveName();
                }
            });

            Log.d("VideoEdit", "Setting up video volume slider");
            this.binding.videoVolumeSeek.addOnChangeListener((slider, value, fromUser) -> {
                if (fromUser) {
                    Log.d("VideoEdit", "Video volume changed to: " + value);
                    _updateVideoVolume(value);
                }
            });

            Log.d("VideoEdit", "Setting up music volume controls");
            this.binding.musicVolumeOptionDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    _hidemusictab();
                    Log.d("VideoEdit", "Music volume option done clicked");
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Music volume dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Music volume dialog confirmed");
                                    _handleUpdateUI();
                                }
                            },
                            false
                    );
                }
            });

            this.binding.musicVolumeSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {
                    Log.d("VideoEdit", "Music volume seek start tracking");
                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {
                    Log.d("VideoEdit", "Music volume seek stop tracking");
                }

                @Override
                public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    if (z && VideoEditActivity.selectedmusicFinal != null) {
                        Log.d("VideoEdit", "Music volume changed to: " + i);
                        VideoEditActivity.selectedmusicFinal.setVolume(seekBar.getProgress());
                        VideoEditActivity.selectedmusicFinal.getMediaPlayer().setVolume((float) seekBar.getProgress(), (float) seekBar.getProgress());
                        TextView textView5 = VideoEditActivity.this.binding.musicVolumeTextview;
                        textView5.setText(i + " %");
                    }
                }
            });

            Log.d("VideoEdit", "Setting up music volume button");
//            this.binding.musicVolume.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    Log.d("VideoEdit", "Music volume button clicked");
//                    if (VideoEditActivity.selectedmusicFinal != null) {
//                        _handleHideAllTab(
//                                new VECConfirmDialogListener() {
//                                    @Override
//                                    public void onCancel() {
//                                        Log.d("VideoEdit", "Music volume tab cancelled");
//                                    }
//
//                                    @Override
//                                    public void onConfirm() {
//                                        Log.d("VideoEdit", "Music volume tab confirmed");
//                                        VideoEditActivity.this.binding.musicVolumeOptions.setVisibility(View.VISIBLE);
//                                        _handleUpdateUI();
//                                    }
//                                },
//                                false
//                        );
//                    } else {
//                        Log.w("VideoEdit", "No music selected for volume adjustment");
//                        Toast.makeText(VideoEditActivity.this.context, "Select/Add music first", Toast.LENGTH_SHORT).show();
//                    }
//                }
//            });

            Log.d("VideoEdit", "Setting up text color option");
            this.binding.textColorOption.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Text color option clicked");
                    ColorPickerDialogBuilder.with(VideoEditActivity.this.context).setTitle("Choose color").initialColor(-16777216).wheelType(ColorPickerView.WHEEL_TYPE.FLOWER).density(12).setOnColorSelectedListener(new OnColorSelectedListener() {
                        @Override
                        public void onColorSelected(int i) {
                            Log.d("VideoEdit", "Color selected: " + i);
                        }
                    }).setPositiveButton("OK", new ColorPickerClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i, Integer[] numArr) {
                            Log.d("VideoEdit", "Color picker OK clicked with color: " + i);
                            if (VideoEditActivity.mCurrentView instanceof BubbleTextView) {
                                ((BubbleTextView) VideoEditActivity.mCurrentView).setFontColor(i);
                            }
                        }
                    }).setNegativeButton("CANCEL", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            Log.d("VideoEdit", "Color picker cancelled");
                        }
                    }).build().show();
                }
            });

            Log.d("VideoEdit", "Setting up video volume options touch listener");
            this.binding.videoVolumeOptions.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Log.d("VideoEdit", "Video volume options touched");
                    return true;
                }
            });

            Log.d("VideoEdit", "Setting up ratio adapter");
            int[] iArr = {
                    R.drawable.vec_ic_ratio_origin,
                    R.drawable.vec_ic_ratio_1_1,
                    R.drawable.vec_ic_ratio_16_9,
                    R.drawable.vec_ic_ratio_9_16,
                    R.drawable.vec_ic_ratio_4_3,
                    R.drawable.vec_ic_ratio_3_4,
                    R.drawable.vec_ic_ratio_4_5
            };
            AspectRatio.RatioChoice[] ratioChoiceArr = {AspectRatio.RatioChoice.r_ori, AspectRatio.RatioChoice.r_1_1, AspectRatio.RatioChoice.r_16_9, AspectRatio.RatioChoice.r_9_16, AspectRatio.RatioChoice.r_4_3, AspectRatio.RatioChoice.r_3_4, AspectRatio.RatioChoice.r_4_5};
            this.binding.ratioRecyclerview.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.HORIZONTAL, false));
            this.binding.ratioRecyclerview.setAdapter(new RatioAdapter(getBaseContext(), new String[]{"ORIGINAL", "1:1", "16:9", "9:16", "4:3", "3:4", "4:5"}, iArr, ratioChoiceArr, new RatioButtonCallback() {
                @Override
                public void chooseRatio(AspectRatio.RatioChoice ratioChoice) {
                    Log.d("VideoEdit", "Ratio chosen: " + ratioChoice);
                    VideoEditActivity.selectedRatio = ratioChoice;
                    VideoEditActivity.this.chooseAspect(ratioChoice);
                }
            }));

            Log.d("VideoEdit", "Setting up adjustment RecyclerView");
            this.binding.adjustmentRecyclerview.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.HORIZONTAL, false));
            this.vecAdjustmentAdapter = new VECAdjustmentAdapter(getBaseContext(), new VECAdjustmentAdapter.VECAdjustmentAdapterListener() {
                @Override
                public void onClickAdjustment(@NonNull VECGlFilterItem filter) {
                    Log.d("VideoEdit", "Adjustment clicked: " + filter.toString());
                    _handleClickAdjustment(filter);
                }
            }, vecAdjustmentGlFilterItemList);
            this.binding.adjustmentRecyclerview.setAdapter(this.vecAdjustmentAdapter);

            Log.d("VideoEdit", "Setting up adjustment sliders");
            this.binding.adjustmentSeek.addOnChangeListener((slider, value, fromUser) -> {
                Log.d("VideoEdit", "Adjustment seek 1 changed to: " + value);
                _updateVideoAdjustment(false, value);
            });
            this.binding.adjustmentSeek.setLabelFormatter(new LabelFormatter() {
                @NonNull
                @Override
                public String getFormattedValue(float value) {
                    return String.format(Locale.US, "%.0f", (value * 100)) + "%";
                }
            });
            this.binding.adjustmentSeek2.addOnChangeListener((slider, value, fromUser) -> {
                Log.d("VideoEdit", "Adjustment seek 2 changed to: " + value);
                _updateVideoAdjustment(true, value);
            });
            this.binding.adjustmentSeek2.setLabelFormatter(new LabelFormatter() {
                @NonNull
                @Override
                public String getFormattedValue(float value) {
                    return String.format(Locale.US, "%.0f", (value * 100)) + "%";
                }
            });

            Log.d("VideoEdit", "Setting up effect undo button");
            this.binding.effectUndo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Effect undo clicked");
                    VideoEditActivity.this.undoEffects();
                }
            });

            Log.d("VideoEdit", "Setting up adjustment background button");
            this.binding.adjustmentBg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    _hidemusictab();
                    Log.d("VideoEdit", "Adjustment background clicked");
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Adjustment dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Adjustment dialog confirmed");
                                    VideoEditActivity.this.binding.adjustmentOptions.setVisibility(View.VISIBLE);
                                    _handleUpdateUI();
                                }
                            },
                            false
                    );
                }
            });

            Log.d("VideoEdit", "Setting up music option done button");
            this.binding.musicOptionDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    _hidemusictab();
                    Log.d("VideoEdit", "Music option done clicked");
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Music option dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Music option dialog confirmed");
                                    _handleUpdateUI();
                                }
                            },
                            false
                    );
                }
            });

            Log.d("VideoEdit", "Setting up add new music button");
//            this.binding.addNewMusic.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    Log.d("VideoEdit", "Add new music clicked");
//                    _handleClickAddMusic();
//                }
//            });

            Log.d("VideoEdit", "Setting up music delete button");
            this.binding.musicDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Music delete clicked");
                    MusicList.musicFinal.remove(VideoEditActivity.selectedmusicFinal);
                    VideoEditActivity.selectedmusicFinal = null;
                    VideoEditActivity.this.binding.musicTimeline.invalidate();
                }
            });


            Log.d("VideoEdit", "Setting up text background button");
            this.binding.textBg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    _hidemusictab();
                    Log.d("VideoEdit", "Text background clicked");
                    _handleHideAllTab(
                            new VECConfirmDialogListener() {
                                @Override
                                public void onCancel() {
                                    Log.d("VideoEdit", "Text dialog cancelled");
                                }

                                @Override
                                public void onConfirm() {
                                    Log.d("VideoEdit", "Text dialog confirmed");
                                    if (StickerFinal.mViewsFinalList.isEmpty()) {
                                        VideoEditActivity.this.mBubbleInputDialog.clear();
                                        VideoEditActivity.this.mBubbleInputDialog.show();
                                        return;
                                    }
                                    VideoEditActivity.this.binding.textFontOptions.setVisibility(View.VISIBLE);
                                    _handleUpdateUI();
                                    _updateVECTypefaceMedium();
                                }
                            },
                            false
                    );
                }
            });

            Log.d("VideoEdit", "Setting up music background button");
            this.binding.musicBg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.d("VideoEdit", "Music background clicked");
                    if (_checkMusicEmpty()) {
                        _handleClickAddMusic();
                    } else {
                        VideoEditActivity.this.showMusicTimeline();
                    }
                }
            });

            Log.d("VideoEdit", "Setting up delayed handler for layout measurements");
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Log.d("VideoEdit", "Handler delayed execution started");
                    VideoEditActivity editorActivity = VideoEditActivity.this;
                    editorActivity.maxWidth = editorActivity.binding.wholeLayout.getMeasuredWidth();
                    VideoEditActivity editorActivity2 = VideoEditActivity.this;
                    editorActivity2.maxHeight = editorActivity2.binding.wholeLayout.getMeasuredHeight();
                    Log.d("VideoEdit", "Max width: " + editorActivity.maxWidth + ", Max height: " + editorActivity2.maxHeight);
                    VideoEditActivity.this.chooseAspect(AspectRatio.RatioChoice.r_ori);
                    VideoEditActivity.ratio_selected = 1;
                    Log.d("VideoEdit", "Handler delayed execution completed");
                }
            }, 500);
        } else {
            Log.w("VideoEdit", "Intent extras is null!");
        }

        Log.d("VideoEdit", "Setting up edit background button");
        this.binding.editBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                Log.d("VideoEdit", "Edit background clicked");
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                Log.d("VideoEdit", "Edit dialog cancelled");
                            }

                            @Override
                            public void onConfirm() {
                                Log.d("VideoEdit", "Edit dialog confirmed");
                                VideoEditActivity.this.binding.layoutEditSubmenuEdit.setVisibility(View.VISIBLE);
                                _handleUpdateUI();
                            }
                        },
                        false
                );
            }
        });

        Log.d("VideoEdit", "Setting up trim submenu button");
        this.binding.btnTrimSubmenuEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                Log.d("VideoEdit", "Trim submenu edit clicked");
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                Log.d("VideoEdit", "Trim submenu cancelled");
                            }

                            @Override
                            public void onConfirm() {
                                Log.d("VideoEdit", "Trim submenu confirmed");
                                _handleShowTimeline(
                                        false,
                                        false,
                                        false,
                                        false,
                                        true
                                );
                                _handleUpdateUI();
                            }
                        },
                        true
                );
            }
        });

        Log.d("VideoEdit", "Setting up volume submenu button");
        this.binding.btnVolumeSubmenuEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                Log.d("VideoEdit", "Volume submenu edit clicked");
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                Log.d("VideoEdit", "Volume submenu cancelled");
                            }

                            @Override
                            public void onConfirm() {
                                Log.d("VideoEdit", "Volume submenu confirmed");
                                VideoEditActivity.this.binding.videoVolumeSeek.setValue(VideoEditActivity.this.videoVolume * 100);
                                VideoEditActivity.this.binding.videoVolumeOptions.setVisibility(View.VISIBLE);
                                _handleUpdateUI();
                            }
                        },
                        true
                );
            }
        });

        Log.d("VideoEdit", "Setting up reset submenu button");
        this.binding.btnResetSubmenuEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                Log.d("VideoEdit", "Reset submenu edit clicked");
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                Log.d("VideoEdit", "Reset submenu cancelled");
                            }

                            @Override
                            public void onConfirm() {
                                Log.d("VideoEdit", "Reset submenu confirmed");
                                _resetEditMenu();
                                _handleUpdateUI();
                            }
                        },
                        true
                );
            }
        });

        Log.d("VideoEdit", "Setting up scale submenu transform button");
        this.binding.btnScaleSubmenuTransform.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                Log.d("VideoEdit", "Scale submenu transform clicked");
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                Log.d("VideoEdit", "Scale submenu cancelled");
                            }

                            @Override
                            public void onConfirm() {
                                Log.d("VideoEdit", "Scale submenu confirmed");
                                VideoEditActivity.this.binding.ratioOptions.setVisibility(View.VISIBLE);
                                _handleUpdateUI();
                            }
                        },
                        true
                );
            }
        });

        Log.d("VideoEdit", "Setting up export buttons");
        this.binding.buttonBackExport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("VideoEdit", "Back export button clicked");
                _handleClickToggleExportMode();
            }
        });
        this.binding.buttonExportVideoExport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("VideoEdit", "Export video button clicked");
                _handleClickExportVideo();
            }
        });
        this.binding.qualitySeek.addOnChangeListener((slider, value, fromUser) -> {
            if (fromUser) {
                _updateVideoQualityForExport(value);
            }
        });
        this.binding.effectBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("EffectClick", "effectBg clicked"); // Log 1: Khi nhấn vào nút effect
                _hidemusictab();
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                Log.d("EffectClick", "User canceled effect panel");
                            }

                            @Override
                            public void onConfirm() {
                                Log.d("EffectClick", "User confirmed opening glitch panel");
                                VideoEditActivity.this.binding.glitchCons.setVisibility(View.VISIBLE);
                                _handleUpdateUI();
                            }
                        },
                        false
                );
            }
        });
//        this.binding.speedBg.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                _handleHideAllTab(
//                        new VECConfirmDialogListener() {
//                            @Override
//                            public void onCancel() {
//
//                            }
//
//                            @Override
//                            public void onConfirm() {
//                                _updatePlayerSpeed();
//                                VideoEditActivity.this.binding.speedOptions.setVisibility(View.VISIBLE);
//                                _handleUpdateUI();
//                            }
//                        },
//                        false
//                );
//            }
//        });
        this.binding.speedSeek.addOnChangeListener((slider, value, fromUser) -> {
            if (fromUser) {
                _updateVideoSpeed(value);
            }
        });
        this.binding.speedSeek.setLabelFormatter(new LabelFormatter() {
            @NonNull
            @Override
            public String getFormattedValue(float value) {
                return String.format(Locale.US, "%.0fx", value);
            }
        });
//        this.binding.textViewSpeedApplyEdit.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (_checkVideoSpeedChanged()) {
//                    _showConfirmDialog(new VECConfirmDialogListener() {
//                        @Override
//                        public void onCancel() {
//
//                        }
//
//                        @Override
//                        public void onConfirm() {
//                            _handleClickApplySpeed();
//                        }
//                    });
//                }
//            }
//        });
//        this.binding.textViewSpeedUndoEdit.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                _resetSpeed();
//                _updatePlayerSpeed();
//            }
//        });
        this.binding.transformBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {

                            }

                            @Override
                            public void onConfirm() {
                                VideoEditActivity.this.binding.ratioOptions.setVisibility(View.VISIBLE);
                                _handleUpdateUI();
                            }
                        },
                        false
                );
            }
        });
        this.binding.stickerBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _hidemusictab();
                _handleHideAllTab(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {

                            }

                            @Override
                            public void onConfirm() {
                                VideoEditActivity.this.binding.stickerOptions.setVisibility(View.VISIBLE);
                                _handleUpdateUI();
                            }
                        },
                        false
                );
            }
        });
        _handleUpdateUI();
        // Since we're loading the banner based on the adContainerView size, we need
        // to wait until this view is laid out before we can get the width.
//        ViewGroup adContainerView = findViewById(R.id.banner);
//        adContainerView.getViewTreeObserver().addOnGlobalLayoutListener(
//                new ViewTreeObserver.OnGlobalLayoutListener() {
//                    @Override
//                    public void onGlobalLayout() {
//                        if (!initialLayoutComplete) {
//                            initialLayoutComplete = true;
//                            AdAdmob adAdmob = new AdAdmob( VideoEditActivity.this);
//                            adAdmob.BannerAd(adContainerView, VideoEditActivity.this, AdConfigId.bannerEdit, getAdSize(adContainerView));
//                        }
//                    }
//                });
        this.binding.buttonTypefaceBold.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _updateVECTypefaceBold();
            }
        });
        this.binding.buttonTypefaceItalic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _updateVECTypefaceItalic();
            }
        });
        this.binding.buttonTypefaceMedium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _updateVECTypefaceMedium();
            }
        });
    }

    private boolean initialLayoutComplete = false;

    // Determine the screen width (less decorations) to use for the ad width.
    private AdSize getAdSize(@NonNull ViewGroup viewGroup) {
        float adWidthPixels = viewGroup.getWidth();

        // If the ad hasn't been laid out, default to the full screen width.
        if (adWidthPixels == 0f) {
            WindowMetrics windowMetrics = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
                windowMetrics = getWindowManager().getCurrentWindowMetrics();
                Rect bounds = windowMetrics.getBounds();
                adWidthPixels = bounds.width();
            } else {
                adWidthPixels = 320;
            }
        }

        float density = getResources().getDisplayMetrics().density;
        int adWidth = (int) (adWidthPixels / density);

        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, adWidth);
    }

    public void showMusicTimeline() {
//        _hidemusictab();
        _handleHideAllTab(
                new VECConfirmDialogListener() {
                    @Override
                    public void onCancel() {

                    }

                    @Override
                    public void onConfirm() {
                        VideoEditActivity.this.binding.musicOptions.setVisibility(View.VISIBLE);
                        _handleShowTimeline(
                                true,
                                false,
                                true,
                                false,
                                false
                        );
                        _handleUpdateUI();
                    }
                },
                false
        );
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        cleanupTempFiles();
        _resetMedia();
        _resetUpdateTask();
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);

        Log.d("MusicDebug", "onActivityResult called with requestCode=" + requestCode + ", resultCode=" + resultCode);

        if (resultCode == RESULT_OK && requestCode == MUSIC_SELECT) {
            Log.d("MusicDebug", "Music selected successfully.");

            if (intent == null) {
                Log.e("MusicDebug", "Intent is null.");
                return;
            }

            String musicPath = intent.getStringExtra("SELECTED_MUSIC_PATH");
            Uri musicUri = intent.getData();

            Log.d("MusicDebug", "musicPath: " + musicPath);
            Log.d("MusicDebug", "musicUri: " + musicUri);

            if (musicPath == null && musicUri == null) {
                Log.e("MusicDebug", "Both musicPath and musicUri are null. Aborting.");
                return;
            }

            try {
                Uri uri;

                // Handle content URI - convert to file path for FFmpeg
                if (musicPath != null && musicPath.startsWith("content://")) {
                    finalMusicPath = copyContentToTempFile(musicPath);
                    if (finalMusicPath == null) {
                        Log.e("MusicDebug", "Failed to copy content URI to temp file");
                        return;
                    }
                    uri = Uri.fromFile(new File(finalMusicPath));
                } else if (musicUri != null && musicUri.toString().startsWith("content://")) {
                    finalMusicPath = copyContentToTempFile(musicUri.toString());
                    if (finalMusicPath == null) {
                        Log.e("MusicDebug", "Failed to copy content URI to temp file");
                        return;
                    }
                    uri = Uri.fromFile(new File(finalMusicPath));
                } else {
                    // Handle regular file paths
                    finalMusicPath = musicPath;
                    uri = resolveUriFromPath(this, musicPath);
                }

                if (uri == null) {
                    Log.e("MusicDebug", "Cannot resolve URI from musicPath: " + finalMusicPath);
                    return;
                }

                MediaPlayer tempPlayer = MediaPlayer.create(this, uri);
                if (tempPlayer == null) {
                    Log.e("MusicDebug", "Failed to create MediaPlayer from URI: " + uri);
                    return;
                }

                int videoStartTime = (int) (mediaList.get(0).getStartTrim() + mPlayer.getCurrentPosition());
                int musicDuration = tempPlayer.getDuration();

                MusicTime musicTime = new MusicTime();
                musicTime.setMusic_path(copyMusicFromUri(finalMusicPath)); // Use the final path (either original or temp file)
                musicTime.setMusicURI(uri);
                musicTime.setStartTime((float) videoStartTime);
                musicTime.setEndTime((float) musicDuration);
                musicTime.setMediaPlayer(new MediaPlayer());
                musicTime.setMusic_Title("Audio");

                MusicList.musicFinal.add(musicTime);

                Log.d("MusicDebug", "Music added. Duration: " + musicDuration);
                Log.d("MusicDebug", "Final music path for FFmpeg: " + finalMusicPath);
                tempPlayer.release();

                showMusicTimeline();
                _handleUpdateUI();

            } catch (Exception e) {
                Log.e("MusicDebug", "Error while processing selected music", e);
            }
        }
    }

    private String copyMusicFromUri(String musicUriString) {
        if (musicUriString == null) {
            Log.e("MusicCopy", "Chuỗi URI âm thanh là null");
            return null;
        }

        Uri musicUri = Uri.parse(musicUriString);
        Log.d("MusicCopy", "URI scheme: " + musicUri.getScheme() + ", URI: " + musicUri.toString());

        String fileName = "music_";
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

    private String copyContentToTempFile(String contentUri) {
        try {
            Uri uri = Uri.parse(contentUri);
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) {
                Log.e("MusicDebug", "Cannot open input stream for URI: " + contentUri);
                return null;
            }

            File tempDir = new File(getCacheDir(), "temp_music");
            if (!tempDir.exists()) {
                tempDir.mkdirs();
            }

            String extension = getFileExtension(uri);
            File tempFile = new File(tempDir, "temp_music_" + System.currentTimeMillis() + extension);

            FileOutputStream outputStream = new FileOutputStream(tempFile);
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            inputStream.close();
            outputStream.close();

            Log.d("MusicDebug", "Content URI copied to temp file: " + tempFile.getAbsolutePath());
            return tempFile.getAbsolutePath();

        } catch (Exception e) {
            Log.e("MusicDebug", "Error copying content URI to temp file", e);
            return null;
        }
    }

    private String getFileExtension(Uri uri) {
        try {
            String mimeType = getContentResolver().getType(uri);
            if (mimeType != null) {
                if (mimeType.contains("mp3") || mimeType.contains("mpeg")) return ".mp3";
                if (mimeType.contains("mp4")) return ".mp4";
                if (mimeType.contains("wav")) return ".wav";
                if (mimeType.contains("aac")) return ".aac";
                if (mimeType.contains("ogg")) return ".ogg";
            }

            // Fallback to parsing the URI path
            String path = uri.getPath();
            if (path != null && path.contains(".")) {
                return path.substring(path.lastIndexOf("."));
            }

            return ".mp3"; // Default extension
        } catch (Exception e) {
            Log.e("MusicDebug", "Error getting file extension", e);
            return ".mp3";
        }
    }

    public static Uri resolveUriFromPath(Context context, String musicPath) {
        if (musicPath == null) return null;

        if (musicPath.startsWith("content://") || musicPath.startsWith("android.resource://")) {
            return Uri.parse(musicPath);
        } else if (musicPath.startsWith("file://") || musicPath.startsWith("/")) {
            return Uri.fromFile(new File(musicPath));
        } else {
            return null;
        }
    }

    private void cleanupTempFiles() {
        try {
            File tempDir = new File(getCacheDir(), "temp_music");
            if (tempDir.exists()) {
                File[] files = tempDir.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.delete()) {
                            Log.d("MusicDebug", "Deleted temp file: " + file.getName());
                        }
                    }
                }
            }
        } catch (Exception e) {
            Log.e("MusicDebug", "Error cleaning up temp files", e);
        }
    }

    public void seekAll(long j) {
        TextView textView = this.binding.endTime;
        textView.setText("" + Utils.formatTimeUnit(this.media.getEndTrim() - this.media.getStartTrim()));
//        TextView textView2 = this.binding.effectEndTime;
//        textView2.setText("" + Utils.formatTimeUnit(this.media.getEndTrim() - this.media.getStartTrim()));
        TextView textView3 = this.binding.musicDurationTv;
        textView3.setText("" + Utils.formatTimeUnit(this.media.getEndTrim() - this.media.getStartTrim()));
//        TextView textView4 = this.binding.stickerDurationTv;
//        textView4.setText("" + Utils.formatTimeUnit(this.media.getEndTrim() - this.media.getStartTrim()));
        this.mPlayer.seekTo(j);
        this.mPlayer.setPlayWhenReady(false);
        TextView textView5 = this.binding.currentTime;
        textView5.setText("" + Utils.formatTimeUnit(j - this.media.getStartTrim()));
//        TextView textView6 = this.binding.effectCurrentTime;
//        textView6.setText("" + Utils.formatTimeUnit(j - this.media.getStartTrim()));
        TextView textView7 = this.binding.musicCurrentTimeTv;
        textView7.setText("" + Utils.formatTimeUnit(j - this.media.getStartTrim()));
//        TextView textView8 = this.binding.stickerCurrentimeTv;
//        textView8.setText("" + Utils.formatTimeUnit(j - this.media.getStartTrim()));
        this.binding.playPauseMain.setImageResource(R.drawable.play_thumb);
        this.binding.playPauseMain2.setImageResource(R.drawable.play_thumb);
        Log.e("ViewTouchedCheck", "SeekingTimelineCheck");
        this.binding.defaultTimeline.setCurrentTime(j);
        this.binding.musicTimeline.setCurrentTime(j);
        this.binding.stickerTimeline.setCurrentTime(j);
        this.binding.trimTimeline.setCurrentTime(j);
        this.binding.effectTimeline.setCurrentTime(j);
    }

    @Override
    public void startAddEffect(int i) {
        if (!effectTimelineScrolling) {
            if (this.mPlayer.isPlaying()) {
                this.isEffectPressedWhenPaused = false;
            } else {
                if (this.mPlayer.getPlaybackState() == Player.STATE_ENDED || this.mPlayer.getContentPosition() > this.mediaList.get(0).getEndTrim()) {
                    this.mPlayer.seekTo(this.mediaList.get(0).getStartTrim());
                }
                playAll();
                this.isEffectPressedWhenPaused = true;
            }
            this.startEffectTime = this.mPlayer.getContentPosition();
            this.typeEffectPressed = i;
            this.isEffectPressed = true;
            this.filterUsedTemp.setFilterType(i);
            this.filterUsedTemp.setTimeStart(this.startEffectTime);
            this.filterUsedTemp.setTimeEnd(this.startEffectTime);
        }
    }

    @Override
    public void undoEffects() {
        if (this.filterUsedList.size() != 0) {
            SimpleExoPlayer simpleExoPlayer = this.mPlayer;
            List<FilterUsed> list = this.filterUsedList;
            simpleExoPlayer.seekTo(list.get(list.size() - 1).getTimeStart());
            List<FilterUsed> list2 = this.filterUsedList;
            list2.remove(list2.size() - 1);
            this.binding.effectTimeline.setCurrentTime(this.mPlayer.getCurrentPosition());
            return;
        }
        Toast.makeText(this.context, "undo list empty", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void endAddEffect(int i, float f) {
        if (!effectTimelineScrolling) {
            _handleUpdateEffect(i);
        }
    }

    public void addEffectToList() {
        this.filterUsedList.add(new FilterUsed(this.typeEffectPressed, this.startEffectTime, this.endEffectTime));
    }

    public Size getVideoResolution(String path) {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        retriever.setDataSource(path);
        int width = Integer.valueOf(
                retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)
        );
        int height = Integer.valueOf(
                retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
        );
        try {
            retriever.release();
        } catch (IOException e) {
            Log.e(TAG, "getVideoResolution: " + e);
        }
        int rotation = getVideoRotation(path);
        if (rotation == 90 || rotation == 270) {
            return new Size(height, width);
        }
        return new Size(width, height);
    }


    public int getVideoRotation(String videoFilePath) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(videoFilePath);
        String orientation = mediaMetadataRetriever.extractMetadata(
                MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION
        );
        return Integer.valueOf(orientation);
    }

//    public void saveVideo() {
//        try {
//            pauseAll();
//            this.isSaving = true;
//            this.updateTask.setWhat(3);
//
//            // Create storage directory
//            final File packageStorageDir = new StorageUtils(getApplicationContext()).getPackageStorageDir(getResources().getString(R.string.file));
//            packageStorageDir.mkdirs();
//            File file = new File(packageStorageDir, generateFileName(true));
//            this.fileSavePath = file.getAbsolutePath();
//
//            // Configure GPU filter
//            final GlitchGpuFilter glitchGpuFilter = new GlitchGpuFilter(this);
//            glitchGpuFilter.setScaleX(this.scaleX);
//            glitchGpuFilter.setScaleY(this.scaleY);
//            glitchGpuFilter.setType(1);
//            glitchGpuFilter.setFilterType(filterType);
//            setFilterByTime(glitchGpuFilter, 0L);
//
//            // Ensure width and height are even (required for video encoding)
//            ensureEvenDimensions();
//
//            Log.i("VideoExport", "Starting export process");
//            Log.i("VideoExport", "scaleX: " + this.scaleX + ", scaleY: " + this.scaleY);
//            Log.i("VideoExport", "filterType: " + filterType);
//            Log.i("VideoExport", "Video trim: " + this.mediaList.get(0).getStartTrim() + " to " + this.mediaList.get(0).getEndTrim());
//
//            // Get file URI using FileProvider
//            Uri uri = FileProvider.getUriForFile(this.context, getPackageName() + ".provider", new File(this.videoPath));
//
//            // Configure and start Mp4Composer
//            Mp4Composer listener = new Mp4Composer(uri, file.getAbsolutePath(), getApplicationContext(), null)
//                    .size(this.twidth, this.theight)
//                    .fillMode(FillMode.NOSCALE)
//                    .rotation(Rotation.NORMAL)
//                    .videoBitrate(_convertQualityToVideoBitrate(this.theight, this.vecQualitySeekValue, this.twidth))
//                    .filter(_convertFinalFilter(glitchGpuFilter))
//                    .trim(this.mediaList.get(0).getStartTrim(), this.mediaList.get(0).getEndTrim())
//                    .listener(new Mp4Composer.Listener() {
//                        @Override
//                        public void onCanceled() {
//                            Log.w("VideoExport", "Export canceled");
//                            _handleExportProgressDialog("Export canceled", false, "Mp4Composer");
//                        }
//
//                        @Override
//                        public void onFailed(Exception exc) {
//                            Log.e("VideoExport", "Export failed: " + exc);
//                            if (exc != null && exc instanceof MediaCodec.CodecException) {
//                                _handleExportProgressDialog(((MediaCodec.CodecException) exc).getDiagnosticInfo(), false, "Mp4Composer");
//                            } else {
//                                _handleExportProgressDialog("ExceptionVideoFailed", false, "Mp4Composer");
//                            }
//                        }
//
//                        @Override
//                        public void onProgress(double d) {
//                            VideoEditActivity.this.progressSave = (int) (d * 100.0d);
//                        }
//
//                        @Override
//                        public void onCurrentWrittenVideoTime(long timeUs) {
//                            VideoEditActivity.this.setFilterByTime(glitchGpuFilter, (timeUs / 1000));
//                        }
//
//                        @Override
//                        public void onCompleted() {
//                            try {
//                                // Create MediaPlayer to get video dimensions
//                                VideoEditActivity.this.myMediaPlayer = new MediaPlayer();
//                                try {
//                                    VideoEditActivity.this.myMediaPlayer.setDataSource(VideoEditActivity.this.context, Uri.parse(VideoEditActivity.this.fileSavePath));
//                                    VideoEditActivity.this.myMediaPlayer.prepare();
//                                } catch (IOException e) {
//                                    Log.e("VideoExport", "MediaPlayer preparation failed: " + e.getMessage());
//                                    _handleExportProgressDialog("Failed to prepare video", false, "MediaPlayer");
//                                    return;
//                                }
//
//                                int videoWidth = VideoEditActivity.this.myMediaPlayer.getVideoWidth();
//                                int videoHeight = VideoEditActivity.this.myMediaPlayer.getVideoHeight();
//                                Log.i("VideoExport", "Video dimensions: " + videoWidth + "x" + videoHeight);
//
//                                VideoEditActivity.this.audio_manipulation_after_video_created = true;
//                                String finalOutputPath = new File(packageStorageDir, VideoEditActivity.this.generateFileName(false)).getAbsolutePath();
//
//                                // Build FFmpeg command
//                                ArrayList<String> ffmpegCommand = buildFFmpegCommand(videoWidth, videoHeight, finalOutputPath);
//
//                                // Log full command for debugging
//                                String[] commandArray = ffmpegCommand.toArray(new String[0]);
//                                Log.i("VideoExport", "FFmpeg command: " + Arrays.toString(commandArray));
//
//                                // Store paths for cleanup
//                                VideoEditActivity.this.fileToDeletePath = VideoEditActivity.this.fileSavePath;
//                                VideoEditActivity.this.fileSavePath = finalOutputPath;
//                                VideoEditActivity.access$908(VideoEditActivity.this);
//
//                                // Execute FFmpeg command
//                                VideoEditActivity.this.ExecuteFFmpeg(commandArray);
//                            } catch (Exception e) {
//                                Log.e("VideoExport", "Final video creation failed: " + e.getMessage(), e);
//                                _handleExportProgressDialog("Failed to create final video", false, "FFmpeg");
//                            }
//                        }
//                    });
//            this.mp4Composer = listener;
//            listener.start();
//        } catch (Exception e) {
//            Log.e("VideoExport", "saveVideo failed: " + e.getMessage(), e);
//            _handleExportProgressDialog("Failed to start video export", false, "General");
//        }
//    }
//
//        /**
//         * Ensures width and height are even numbers as required by video encoders
//         */
//        private void ensureEvenDimensions () {
//            if (this.twidth % 2 != 0) {
//                this.twidth += 1;
//            }
//            if (this.theight % 2 != 0) {
//                this.theight += 1;
//            }
//        }
//
//        /**
//         * Builds the FFmpeg command for final video processing
//         */
//        private ArrayList<String> buildFFmpegCommand (int videoWidth, int videoHeight, String outputPath){
//            ArrayList<String> command = new ArrayList<>();
//
//            // Input video file
//            command.add("-i");
//            command.add(this.fileSavePath);
//
//            // Handle audio track
//            if (isVideoHaveAudioTrack(this.videoPath)) {
//                this.videoAudioIndex = 0;
//            } else {
//                this.videoAudioIndex = 1;
//                command.add("-f");
//                command.add("lavfi");
//                command.add("-i");
//                command.add("anullsrc");
//            }
//
//            // Add stickers as inputs
//            for (int i = 0; i < StickerFinal.mViewsFinalList.size(); i++) {
//                command.add("-i");
//                if (StickerFinal.mViewsFinalList.get(i) instanceof StickerViewNew) {
//                    command.add(((StickerViewNew) StickerFinal.mViewsFinalList.get(i)).getStickerPath());
//                } else {
//                    command.add(((BubbleTextView) StickerFinal.mViewsFinalList.get(i)).getStickerPath());
//                }
//            }
//
//            // Add music tracks as inputs
//            for (int i = 0; i < MusicList.musicFinal.size(); i++) {
//                command.add("-i");
//                command.add(MusicList.musicFinal.get(i).getMusic_path());
//            }
//
//            // Build filter complex
//            command.add("-filter_complex");
//            String filterComplex = buildFilterComplex(videoWidth, videoHeight);
//            command.add(filterComplex);
//
//            // Map outputs
//            if (StickerFinal.mViewsFinalList.size() != 0) {
//                command.add("-map");
//                command.add("[finalout]");
//            } else {
//                command.add("-map");
//                command.add("[temp]");
//            }
//
//            if (MusicList.musicFinal.size() != 0) {
//                command.add("-map");
//                command.add("[fin]");
//            } else {
//                command.add("-map");
//                command.add("[sa]");
//            }
//
//            // Set encoding parameters
//            command.add("-vcodec");
//            command.add("mpeg4");
//            command.add("-r");
//            command.add("30");
//            command.add("-b:v");
//            command.add("5M");
//            command.add("-b:a");
//            command.add("192k");
//            command.add("-preset");
//            command.add("medium");
//            command.add("-shortest");
//
//            // Set duration limit
//            command.add("-t");
//            command.add(String.valueOf(this.mDuration / 1000));
//
//            // Add overwrite flag
    ////            command.add("-y");
//
//            // Add output path
//            command.add(outputPath);
//
//            return command;
//        }
//
//        private String buildFilterComplex ( int videoWidth, int videoHeight){
//            StringBuilder filter = new StringBuilder();
//
//            // Điều chỉnh âm lượng của âm thanh
//            filter.append("[0:a]volume=").append(this.videoVolume).append("[sa];");
//
//            // Scale video chính
//            filter.append("[0:v]scale=").append(videoWidth).append(":").append(videoHeight).append("[scaled_video];");
//
//            String currentInput = "[scaled_video]";
//
//            // Xử lý overlay stickers
//            if (!StickerFinal.mViewsFinalList.isEmpty()) {
//                for (int i = 0; i < StickerFinal.mViewsFinalList.size(); i++) {
//                    // Giả sử ảnh PNG thứ i nằm ở input (i+1), vì input 0 là video
//                    String stickerInput = "[" + (i + 1) + ":v]";
//
//                    // Scale sticker về kích thước phù hợp
//                    filter.append(stickerInput).append("scale=").append(videoWidth).append(":").append(videoHeight)
//                            .append("[scaled_sticker").append(i).append("];");
//
//                    // Output label cho mỗi lần overlay
//                    String outputLabel = (i == StickerFinal.mViewsFinalList.size() - 1) ? "[video_out]" : "[v_out" + i + "]";
//
//                    // Overlay sticker lên video
//                    filter.append(currentInput)
//                            .append("[scaled_sticker").append(i).append("]overlay=0:0");
//
//                    // Thêm điều kiện enable nếu có
//                    if (StickerFinal.mViewsFinalList.get(i) instanceof BubbleTextView) {
//                        BubbleTextView bubbleText = (BubbleTextView) StickerFinal.mViewsFinalList.get(i);
//                        filter.append(":enable='between(t,")
//                                .append(bubbleText.getmStartDuration() / 1000).append(",")
//                                .append(bubbleText.getmEndDuration() / 1000).append(")'");
//                    } else {
//                        StickerViewNew sticker = (StickerViewNew) StickerFinal.mViewsFinalList.get(i);
//                        filter.append(":enable='between(t,")
//                                .append(sticker.getmStartDuration() / 1000).append(",")
//                                .append(sticker.getmEndDuration() / 1000).append(")'");
//                    }
//
//                    filter.append(outputLabel).append(";");
//
//                    // Cập nhật input cho lần lặp tiếp theo
//                    currentInput = outputLabel;
//                }
//            }
//
//
//            // Process music tracks
//            String audioMixInput = "[sa]";
//            if (MusicList.musicFinal.size() > 0) {
//                for (int i = 0; i < MusicList.musicFinal.size(); i++) {
//                    int inputIndex = StickerFinal.mViewsFinalList.size() + i + 1 + this.videoAudioIndex;
//
//                    // Add delay and volume adjustment
//                    filter.append("[").append(inputIndex).append("]adelay=")
//                            .append(MusicList.musicFinal.get(i).getStartTime()).append("|")
//                            .append(MusicList.musicFinal.get(i).getStartTime())
//                            .append("[adl").append(i).append("];");
//
//                    filter.append("[adl").append(i).append("]volume=")
//                            .append(((float) MusicList.musicFinal.get(i).getVolume()) / 100.0f)
//                            .append("[au").append(i + 1).append("];");
//                }
//
//                // Mix audio tracks together
//                if (MusicList.musicFinal.size() == 1) {
//                    filter.append(audioMixInput).append("[au1]amix[fin]");
//                } else {
//                    // Mix multiple audio tracks
//                    for (int i = 0; i < MusicList.musicFinal.size() - 1; i++) {
//                        if (i == 0) {
//                            filter.append("[au1][au2]amix[fin0];");
//                        } else {
//                            filter.append("[au").append(i + 2).append("][fin").append(i - 1).append("]amix[fin").append(i).append("];");
//                        }
//                    }
//
//                    // Mix video audio with music
//                    filter.append(audioMixInput).append("[fin").append(MusicList.musicFinal.size() - 2).append("]amix[fin]");
//                }
//            }
//
//            return filter.toString();
//        }


    public void saveVideo() {
        pauseAll();
        this.isSaving = true;
        this.updateTask.setWhat(3);
        final File packageStorageDir = new StorageUtils(getApplicationContext()).getPackageStorageDir(getResources().getString(R.string.file));
        packageStorageDir.mkdirs();
        File file = new File(packageStorageDir, generateFileName(true));
        this.fileSavePath = file.getAbsolutePath();
        Log.d("filesave", fileSavePath);

        final GlitchGpuFilter glitchGpuFilter = new GlitchGpuFilter(this);
        glitchGpuFilter.setScaleX(this.scaleX);
        glitchGpuFilter.setScaleY(this.scaleY);
        glitchGpuFilter.setType(1);
        glitchGpuFilter.setFilterType(filterType);
        setFilterByTime(glitchGpuFilter, 0L);


        int i = this.twidth;
        if (i % 2 != 0) {
            this.twidth = i + 1;
            Log.d("GlitchGpuFilter", "twidth: "+ twidth);
        }
        int i2 = this.theight;
        if (i2 % 2 != 0) {
            this.theight = i2 + 1;
            Log.d("GlitchGpuFilter", "theight: "+theight);

        }

//        this.twidth = 1080;
//        this.theight = 1920;
        Log.d("VideoEdit", "saveVideo scaleX : " + this.scaleX);
        Log.d("VideoEdit", "saveVideo scaleY : " + this.scaleY);
        Log.d("VideoEdit", "saveVideo filterType : " + filterType);
        Log.d("VideoEdit", "saveVideo glitchGpuFilter : " + glitchGpuFilter);
        Log.d("VideoEdit", "saveVideo glitchGpuFilter : " + glitchGpuFilter);
        Log.d("VideoEdit", "saveVideo getStartTrim : " + this.mediaList.get(0).getStartTrim());
        Log.d("VideoEdit", "saveVideo getEndTrim : " + this.mediaList.get(0).getEndTrim());
        Log.d("VideoEdit", "saveVideo getEndTrim : " + this.mediaList.get(0).getEndTrim());


        Uri uri = FileProvider.getUriForFile(this.context, getPackageName() + ".fileprovider", new File(this.videoPath));
        int bitrate = _convertQualityToVideoBitrate(this.theight, this.vecQualitySeekValue, this.twidth);
        int bitrateInKbps = bitrate / 1000;
        Mp4Composer listener = new Mp4Composer(uri, file.getAbsolutePath(), getApplicationContext(), (Logger) null)
                .size(this.twidth, this.theight)
                .fillMode(FillMode.NOSCALE)
                .rotation(Rotation.NORMAL)
                .videoBitrate(bitrate)
                .filter(_convertFinalFilter(glitchGpuFilter))
                .trim(this.mediaList.get(0).getStartTrim(), this.mediaList.get(0).getEndTrim())
                .listener(new Mp4Composer.Listener() {
                    @Override
                    public void onCanceled() {
                    }

                    @Override
                    public void onFailed(Exception exc) {
                        Log.e("TAG", "onFailed: " + exc);
                        if (exc != null && exc instanceof MediaCodec.CodecException) {
                            _handleExportProgressDialog(((MediaCodec.CodecException) exc).getDiagnosticInfo(), false, "Mp4Composer");
                        } else {
                            _handleExportProgressDialog("ExceptionVideoFailed", false, "Mp4Composer");
                        }
                    }

                    @Override
                    public void onProgress(double d) {
                        VideoEditActivity.this.progressSave = (int) (d * 100.0d);
                    }

                    @Override
                    public void onCurrentWrittenVideoTime(long timeUs) {
                        VideoEditActivity.this.setFilterByTime(glitchGpuFilter, (timeUs / 1000));
                    }

                    @Override
                    public void onCompleted() {
                        try {
                            VideoEditActivity.this.myMediaPlayer = new MediaPlayer();
                            try {
                                VideoEditActivity.this.myMediaPlayer.setDataSource(VideoEditActivity.this.context, Uri.parse(VideoEditActivity.this.fileSavePath));
                                VideoEditActivity.this.myMediaPlayer.prepare();
                            } catch (IOException e) {
                                Log.e("TAG", "onCompleted: " + e.getMessage());
                            }

                            int videoWidth = VideoEditActivity.this.myMediaPlayer.getVideoWidth();
                            int videoHeight = VideoEditActivity.this.myMediaPlayer.getVideoHeight();
                            Log.e("VideoPlayerDuration", "videoWidth: " + videoWidth + ", videoHeight: " + videoHeight);

                            VideoEditActivity.this.audio_manipulation_after_video_created = true;
                            String absolutePath = new File(packageStorageDir, VideoEditActivity.this.generateFileName(false)).getAbsolutePath();

                            ArrayList<String> arrayList = new ArrayList<>();

                            // Input video
                            arrayList.add("-i");
                            arrayList.add(VideoEditActivity.this.fileSavePath);

                            // Check and add silent audio if needed
                            VideoEditActivity editorActivity = VideoEditActivity.this;
                            if (!editorActivity.isVideoHaveAudioTrack(editorActivity.videoPath)) {
                                Log.d("AudioCheck", "No audio track found. Using anullsrc.");
                                VideoEditActivity.this.videoAudioIndex = 1;
                                arrayList.add("-f");
                                arrayList.add("lavfi");
                                arrayList.add("-i");
                                arrayList.add("anullsrc");
                            } else {
                                Log.d("AudioCheck", "Audio track exists in input.");
                                VideoEditActivity.this.videoAudioIndex = 0;
                            }


                            // Add sticker inputs
                            for (int i = 0; i < StickerFinal.mViewsFinalList.size(); i++) {
                                arrayList.add("-i");
                                if (StickerFinal.mViewsFinalList.get(i) instanceof StickerViewNew) {
                                    arrayList.add(((StickerViewNew) StickerFinal.mViewsFinalList.get(i)).getStickerPath());
                                } else {
                                    arrayList.add(((BubbleTextView) StickerFinal.mViewsFinalList.get(i)).getStickerPath());
                                }
                            }

                            // Add music inputs
                            for (int i = 0; i < MusicList.musicFinal.size(); i++) {
                                arrayList.add("-i");
                                arrayList.add(MusicList.musicFinal.get(i).getMusic_path());
                            }

                            // Build filter_complex
                            arrayList.add("-filter_complex");
                            String filterComplex = buildFilterComplex(videoWidth, videoHeight);
                            arrayList.add(filterComplex);

                            // Map outputs
                            addOutputMappings(arrayList);

                            // Encoding parameters
                            arrayList.add("-vcodec");
                            arrayList.add("libx264"); // Changed from mpeg4 to libx264 for better quality
                            arrayList.add("-preset");
                            arrayList.add("medium");
                            arrayList.add("-b:v");
                            arrayList.add(String.valueOf(bitrateInKbps) + "k");
                            arrayList.add("-acodec");
                            arrayList.add("aac");
                            arrayList.add("-b:a");
                            arrayList.add("192k");
                            arrayList.add("-r");
                            arrayList.add("30");
                            arrayList.add("-shortest");
                            arrayList.add("-t");
                            arrayList.add(String.valueOf(VideoEditActivity.this.mDuration / 1000));
                            arrayList.add("-y"); // Overwrite output file
                            arrayList.add(absolutePath);

                            VideoEditActivity.this.fileToDeletePath = VideoEditActivity.this.fileSavePath;
                            VideoEditActivity.this.fileSavePath = absolutePath;
                            VideoEditActivity.access$908(VideoEditActivity.this);

                            String[] strArr = arrayList.toArray(new String[0]);
                            Log.d("TestFileLogCheckFFMPEG", "FFmpeg command: " + Arrays.toString(strArr));
                            VideoEditActivity.this.ExecuteFFmpeg(strArr);

                        } catch (Exception e) {
                            Log.e("TestFileLogCheckFFMPEG", "Error in onCompleted: " + e.getMessage(), e);
                        }
                    }

                    private String buildFilterComplex(int videoWidth, int videoHeight) {
                        StringBuilder filterBuilder = new StringBuilder();

                        // Audio processing
                        String audioVolume = "[" + VideoEditActivity.this.videoAudioIndex + ":a]volume=" + VideoEditActivity.this.videoVolume + "[main_audio]";
                        filterBuilder.append(audioVolume);

                        // Video processing with stickers
                        String videoOutput = buildVideoFilter(videoWidth, videoHeight);
                        if (!videoOutput.isEmpty()) {
                            filterBuilder.append(";").append(videoOutput);
                        }

                        // Music processing
                        String musicFilter = buildMusicFilter();
                        if (!musicFilter.isEmpty()) {
                            filterBuilder.append(";").append(musicFilter);
                        }

                        // Final audio mix
                        String finalAudioMix = buildFinalAudioMix();
                        if (!finalAudioMix.isEmpty()) {
                            filterBuilder.append(";").append(finalAudioMix);
                        }

                        return filterBuilder.toString();
                    }

                    private String buildVideoFilter(int videoWidth, int videoHeight) {
                        if (StickerFinal.mViewsFinalList.size() == 0) {
                            String result = "[0:v]scale=" + videoWidth + ":" + videoHeight + "[video_out]";
                            Log.d("VideoEdit", "buildVideoFilter: " + result);
                            return result;
                        }

                        StringBuilder videoFilter = new StringBuilder();
                        String currentInput = "[0:v]";

                        for (int i = 0; i < StickerFinal.mViewsFinalList.size(); i++) {
                            int inputIndex = VideoEditActivity.this.videoAudioIndex + 1 + i;
                            String scaledSticker = "[" + inputIndex + ":v]scale=" + videoWidth + ":" + videoHeight + "[sticker" + i + "]";
                            videoFilter.append(scaledSticker).append(";");

                            String overlayOutput = (i == StickerFinal.mViewsFinalList.size() - 1) ? "[video_out]" : "[overlay" + i + "]";

                            // Get timing info
                            long startTime, endTime;
                            if (StickerFinal.mViewsFinalList.get(i) instanceof BubbleTextView) {
                                BubbleTextView textView = (BubbleTextView) StickerFinal.mViewsFinalList.get(i);
                                startTime = textView.getmStartDuration() / 1000;
                                endTime = textView.getmEndDuration() / 1000;
                            } else {
                                StickerViewNew stickerView = (StickerViewNew) StickerFinal.mViewsFinalList.get(i);
                                startTime = stickerView.getmStartDuration() / 1000;
                                endTime = stickerView.getmEndDuration() / 1000;
                            }

                            String overlay = currentInput + "[sticker" + i + "]overlay=0:0:enable=between(t\\," + startTime + "\\," + endTime + ")" + overlayOutput;
                            videoFilter.append(overlay);

                            if (i < StickerFinal.mViewsFinalList.size() - 1) {
                                videoFilter.append(";");
                                currentInput = "[overlay" + i + "]";
                            }
                        }

                        String result = videoFilter.toString();
                        Log.d("VideoEdit", "buildVideoFilter: " + result);
                        return result;
                    }


                    private String buildMusicFilter() {
                        if (MusicList.musicFinal.size() == 0) {
                            return "";
                        }

                        StringBuilder musicFilter = new StringBuilder();
                        int baseIndex = StickerFinal.mViewsFinalList.size() + VideoEditActivity.this.videoAudioIndex + 1;

                        for (int i = 0; i < MusicList.musicFinal.size(); i++) {
                            int musicIndex = baseIndex + i;
                            float startTime = MusicList.musicFinal.get(i).getStartTime();
                            float volume = (float) MusicList.musicFinal.get(i).getVolume() / 100.0f;

                            String musicProcess = "[" + musicIndex + ":a]adelay=" + startTime + "|" + startTime + "[delayed" + i + "];" +
                                    "[delayed" + i + "]volume=" + volume + "[music" + i + "]";

                            musicFilter.append(musicProcess);
                            if (i < MusicList.musicFinal.size() - 1) {
                                musicFilter.append(";");
                            }
                        }

                        return musicFilter.toString();
                    }

                    private String buildFinalAudioMix() {
                        if (MusicList.musicFinal.size() == 0) {
                            return "[main_audio]acopy[audio_out]";
                        }

                        StringBuilder mixBuilder = new StringBuilder();
                        mixBuilder.append("[main_audio]");

                        for (int i = 0; i < MusicList.musicFinal.size(); i++) {
                            mixBuilder.append("[music").append(i).append("]");
                        }

                        mixBuilder.append("amix=inputs=").append(MusicList.musicFinal.size() + 1).append("[audio_out]");

                        return mixBuilder.toString();
                    }

                    private void addOutputMappings(ArrayList<String> arrayList) {
                        arrayList.add("-map");
                        arrayList.add("[video_out]");
                        arrayList.add("-map");
                        arrayList.add("[audio_out]");
                    }
                });
        this.mp4Composer = listener;
        listener.start();
    }

    @SuppressLint("SetTextI18n")
    public void saveName() {
        pauseAll();
        EditTextApp edName = findViewById(R.id.edName);
        TextViewApp textViewApp = findViewById(R.id.textLoiUserNhapTen);
        fix(edName, textViewApp);
    }

    void fix(EditTextApp edName, TextViewApp textViewApp) {
        if (createdNameVideoLayoutpa.getVisibility() != View.VISIBLE) {
            createdNameVideoLayoutpa.setVisibility(View.VISIBLE);
            binding.createNameVideo.exitName.setOnClickListener(v -> {
            });
            //point1
            binding.createNameVideo.saveVideoWithName.setOnClickListener(v -> {
                textViewApp.setVisibility(View.GONE);

                String nameVideo = Objects.requireNonNull(edName.getText()).toString().trim();
                nameVideoCon = StringUtils.encodeName(nameVideo);

                if (EmptyUtils.isNotEmpty(nameVideoCon)) {
                    createdNameVideoLayoutpa.setVisibility(View.GONE);
                    showReward();
                    Log.d("SaveName", "Tên video đã gán vào format: " + format);
                } else {
                    edName.requestFocus();
                    textViewApp.setVisibility(View.VISIBLE);
                }
            });

            binding.createNameVideo.cancelDialogSaveVideoBtn.setOnClickListener(v -> {
                createdNameVideoLayoutpa.setVisibility(View.GONE);
                binding.createNameVideo.edName.setText("");
            });
        }
    }
    void preloadAds() {
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.EDIT_VIDEO_SAVE_REWARD).isOn()) {
            RewardNormalAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                    this,
                    getString(R.string.AM_edit_video_save_reward),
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
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.EDIT_VIDEO_SAVE_REWARD).isOn()) {
            RewardNormalAdManager_preloadLiveData.INSTANCE.showAd(
                    this,
                    getString(R.string.AM_edit_video_save_reward),
                    new AdShow_RewardCallback() {
                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                            _handleClickExportVideo();
                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            _handleClickExportVideo();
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
            _handleClickExportVideo();
        }
    }
    void ExecuteFFmpeg(String[] strArr) {

        Log.e("AASSAVEccccc", "complete save" + VideoEditActivity.this.fileToDeletePath);

        FFmpegKit.executeAsync(TextUtils.join(" ", strArr), new FFmpegSessionCompleteCallback() {
            @Override
            public void apply(final FFmpegSession session) {
                ReturnCode returnCode = session.getReturnCode();

                if (ReturnCode.isSuccess(returnCode)) {
                    Log.e("AASSAVE", "Complete save: " + VideoEditActivity.this.fileToDeletePath);
                    try {
                        new File(VideoEditActivity.this.fileToDeletePath).delete();
                    } catch (Exception e) {
                        Log.e(TAG, "Error deleting file: " + e.getMessage());
                    }
                    VideoEditActivity.this.isSaving = false;
                    VideoEditActivity.this.audio_manipulation_after_video_created = false;
                    _handleExportFFMPEGKitFinish();
                } else if (ReturnCode.isCancel(returnCode)) {
                    Log.e(TAG, "FFmpeg execution was cancelled");
                    _handleExportProgressDialog(getString(R.string.record_error), false, "Cancelled");
                } else {
                    Log.e(TAG, "FFmpeg execution failed! Return Code: " + returnCode.getValue());
                    Log.e(TAG, "FFmpeg Log: " + session.getAllLogsAsString());
                    Log.e(TAG, "FFmpeg StackTrace: " + session.getFailStackTrace());
                    _handleExportProgressDialog(getString(R.string.record_error), false, "Failed");
                }
            }
        }, new LogCallback() {
            @Override
            public void apply(com.arthenica.ffmpegkit.Log log) {
                Log.e("FFmpegLog", log.getMessage());
            }
        }, new StatisticsCallback() {
            @Override
            public void apply(Statistics statistics) {
                Log.e("FFmpegStats", "Time: " + statistics.getTime() + " ms");
                VideoEditActivity editorActivity = VideoEditActivity.this;
                editorActivity.progressSave = editorActivity.Get_Percentages((int) Math.round(statistics.getTime()));
            }
        });
    }
//        FFmpegKit.executeAsync(strArr, new ExecuteCallback() {
//            @Override
//            public void apply(Session session) {
//                ReturnCode returnCode = session.getReturnCode();
//                if (returnCode.isSuccess()) {
//                    Log.e("AASSAVE", "complete save" + VideoEditActivity.this.fileToDeletePath);
//                    try {
//                        new File(VideoEditActivity.this.fileToDeletePath).delete();
//                    } catch (Exception e) {
//                        Log.e(TAG, "apply: " + e);
//                    }
//                    VideoEditActivity.this.isSaving = false;
//                    VideoEditActivity.this.audio_manipulation_after_video_created = false;
//                    _handleExportFFMPEGKitFinish();
//                } else {
//                    if (!returnCode.isSuccess()) {
//                        returnCode.isCancel();
//                        _handleExportProgressDialog(getString(R.string.vec_message_export_error), false, "is Not Saving");
    ////                        _handleExportFFMPEGKitFinishProcess();
//                    } else if (VideoEditActivity.this.audio_manipulation_after_video_created) {
//                        new File(VideoEditActivity.this.fileToDeletePath).delete();
//                        VideoEditActivity.this.isSaving = false;
//                        VideoEditActivity.this.audio_manipulation_after_video_created = false;
//                        _handleExportFFMPEGKitFinish();
//                    } else {
//                        _handleExportProgressDialog(getString(R.string.vec_message_export_error), false, "UNK");
//                    }
//                }
//
//            }
//
//        }, new LogCallback() {
//            @Override
//            public void apply(com.arthenica.ffmpegkit.Log log) {
//                Log.e("TAG", "apply: log" + log);
//            }
//        }, new StatisticsCallback() {
//            @Override
//            public void apply(Statistics statistics) {
//                Log.e("TAG", "apply: statistics" + statistics);
//                VideoEditActivity editorActivity = VideoEditActivity.this;
//                editorActivity.progressSave = editorActivity.Get_Percentages(statistics.getTime());
//            }
//        });

    public int Get_Percentages(int i) {
        int duration = (int) ((((float) i) / ((float) ((int) this.mPlayer.getDuration()))) * 100.0f);
        if (duration >= 100) {
            return 100;
        }
        return duration;
    }

    public void showAdInter(){
        if(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.EDIT_VIDEO_INTER).isOn()){
            InterAdManager_preloadLiveData.INSTANCE.loadAndShow(
                    this,
                    getString(R.string.AM_edit_video_inter),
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


    public Bitmap getIconBitmap(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = (float) height;
        Matrix matrix = new Matrix();
        matrix.postScale(((float) ((int) ((f / f2) * 50.0f))) / f, 50.0f / f2);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        bitmap.recycle();
        Log.e("MainActivity_TimeLine", "" + createBitmap);
        return createBitmap;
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

    private void setVideoPreviewSize(Integer num, int i) {
        GPUPlayerView gPUPlayerView = _getCurrentVideoPreview();
        ViewGroup.LayoutParams layoutParams = gPUPlayerView.getLayoutParams();
        if (this.twidth < this.theight) {
            layoutParams.width = (int) (this.outRatio * ((double) num.intValue()));
            layoutParams.height = num.intValue();
//            gPUPlayerView.setPlayerScaleType(PlayerScaleType.RESIZE_FIT_HEIGHT);
        } else {
            layoutParams.height = (int) (((double) num.intValue()) / this.outRatio);
            layoutParams.width = num.intValue();
//            gPUPlayerView.setPlayerScaleType(PlayerScaleType.RESIZE_FIT_WIDTH);
        }
        gPUPlayerView.setLayoutParams(layoutParams);
        _getNewMainStickerView().setLayoutParams(layoutParams);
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

    public void calculateTargetWidthOri(int i, int i2) {
        double figmaHeight = 720;
        this.theight = (int) figmaHeight;
        double d = ((double) i) / ((double) i2);
        this.outRatio = d;
        this.twidth = (int) (d * figmaHeight);
    }

    public void pauseAll() {
        this.binding.playPauseMain.setImageResource(R.drawable.play_thumb);
        this.binding.playPauseMain2.setImageResource(R.drawable.play_thumb);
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
        this.binding.playPauseMain2.setImageResource(R.drawable.ic_pause_vide);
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

    public void setVideoisMute() {
        this.videoVolume = 0.0f;
        this.isVideoMute = true;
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


    private void startThread() {
        if (this.mUpdater != null) {
            Log.e(getClass().getSimpleName(), "Another executor is still active");
            return;
        }
        this.mUpdater = Executors.newSingleThreadScheduledExecutor();
        if (this.updateTask == null) {
            this.updateTask = new VideoEditActivity.UpdateTask(1);
        }
        this.mUpdater.scheduleAtFixedRate(this.updateTask, 10, 10, TimeUnit.MILLISECONDS);
    }

    public void setFilterByType(GlitchGpuFilter glitchGpuFilter, int i, long j) {
        glitchGpuFilter.setOffset(0.0f);
        glitchGpuFilter.setOffset2(0.0f);
        if (i == FilterTypes.JITTER.getType()) {
            glitchGpuFilter.setType(FilterTypes.JITTER.getType());
            if (j % 20 < 10) {
                glitchGpuFilter.setWave(SquareGlitch.generate());
            }
        } else if (i == FilterTypes.JITTER_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.JITTER.getType());
            if (j % 50 < 10) {
                glitchGpuFilter.setWave(SquareGlitch2.generate());
            }
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
        } else if (i == FilterTypes.LINES.getType()) {
            glitchGpuFilter.setType(FilterTypes.LINES.getType());
            glitchGpuFilter.setWave(LineGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 10000.0f);
        } else if (i == FilterTypes.LINE_WAVES.getType()) {
            glitchGpuFilter.setType(FilterTypes.LINE_WAVES.getType());
            glitchGpuFilter.setWave(LineMoveGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 3000)) / 3000.0f);
            glitchGpuFilter.setOffset2(((float) (j % 500)) / 500.0f);
        } else if (i == FilterTypes.VHS.getType()) {
            glitchGpuFilter.setType(FilterTypes.VHS.getType());
            glitchGpuFilter.setOffset(((float) (j % 3000)) / 3000.0f);
        } else if (i == FilterTypes.VHS_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.VHS.getType());
            glitchGpuFilter.setOffset(((float) (j % 3000)) / 3000.0f);
            if (j % 60 < 30) {
                glitchGpuFilter.setType(100);
            }
        } else if (i == FilterTypes.SOUL.getType()) {
            glitchGpuFilter.setType(FilterTypes.SOUL.getType());
            float f = ((float) (j % 500)) / 500.0f;
            glitchGpuFilter.setOffset((f / 2.0f) + 1.0f);
            glitchGpuFilter.setOffset2((1.0f - f) / 4.0f);
        } else if (i == FilterTypes.HBEAT.getType()) {
            glitchGpuFilter.setType(FilterTypes.HBEAT.getType());
            float abs = ((float) Math.abs(250 - (j % 500))) / 500.0f;
            glitchGpuFilter.setOffset((abs / 10.0f) + 1.0f);
            glitchGpuFilter.setOffset2((Math.abs(0.5f - abs) / 10.0f) + 1.0f);
        } else if (i == FilterTypes.HBEAT_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.HBEAT.getType());
            long j2 = j % 1000;
            int i2 = (j2 > 250 ? 1 : (j2 == 250 ? 0 : -1));
            char c = i2 > 0 ? 1 : i2 == 0 ? (char) 0 : 65535;
            float abs2 = ((float) (c < 0 ? Math.abs(125 - j2) : (c <= 0 || j2 >= 500) ? 0 : -Math.abs(125 - j2))) / 125.0f;
            glitchGpuFilter.setOffset((abs2 / 10.0f) + 1.0f);
            glitchGpuFilter.setOffset2((Math.abs(0.5f - abs2) / 10.0f) + 1.0f);
        } else if (i == FilterTypes.CURVES.getType()) {
            glitchGpuFilter.setType(FilterTypes.CURVES.getType());
            glitchGpuFilter.setWave(CurveGlitch2.generate());
            float f2 = ((float) (j % 1000)) / 1000.0f;
            glitchGpuFilter.setOffset(f2);
            glitchGpuFilter.setOffset2(f2);
        } else if (i == FilterTypes.CURVES_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.CURVES_2.getType());
            glitchGpuFilter.setWave(CurveGlitch.generate());
            float f3 = ((float) (j % 1000)) / 1000.0f;
            glitchGpuFilter.setOffset(f3);
            glitchGpuFilter.setOffset2(f3);
        } else if (i == FilterTypes.WHITES.getType()) {
            glitchGpuFilter.setType(FilterTypes.WHITES.getType());
            glitchGpuFilter.setWave(SquareGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
            glitchGpuFilter.setOffset2(0.1f);
            glitchGpuFilter.setRandom1((float) Math.random());
        } else if (i == FilterTypes.WHITES_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.WHITES_2.getType());
            glitchGpuFilter.setWave(SquareGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
            glitchGpuFilter.setOffset2(0.1f);
            glitchGpuFilter.setRandom1((float) Math.random());
        } else if (i == FilterTypes.SHAKE.getType()) {
            glitchGpuFilter.setType(FilterTypes.SHAKE.getType());
            glitchGpuFilter.setWave(SquareGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
            glitchGpuFilter.setOffset2(0.1f);
            glitchGpuFilter.setRandom1((((float) Math.random()) * 0.2f) - 0.1f);
        } else if (i == FilterTypes.SHAKE_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.SHAKE_2.getType());
            glitchGpuFilter.setWave(SquareGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
            glitchGpuFilter.setOffset2(0.1f);
            glitchGpuFilter.setRandom1((((float) Math.random()) * 0.2f) - 0.1f);
        } else if (i == FilterTypes.OLD_CINEMA.getType()) {
            glitchGpuFilter.setType(FilterTypes.OLD_CINEMA.getType());
            glitchGpuFilter.setWave(SquareGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
            glitchGpuFilter.setOffset2(0.1f);
            glitchGpuFilter.setRandom1((((float) Math.random()) * 0.2f) - 0.1f);
        } else if (i == FilterTypes.OLD_CINEMA_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.OLD_CINEMA_2.getType());
            glitchGpuFilter.setWave(SquareGlitch.generate());
            glitchGpuFilter.setOffset(((float) (j % 1000)) / 1000.0f);
            glitchGpuFilter.setOffset2(0.1f);
            glitchGpuFilter.setRandom1((((float) Math.random()) * 0.2f) - 0.1f);
        } else if (i == FilterTypes.LEAK.getType()) {
            glitchGpuFilter.setType(FilterTypes.LEAK.getType());
            long j3 = j % 4000;
            glitchGpuFilter.setOffset((j3 < 2000 ? (float) j3 : (float) (4000 - j3)) / 2000.0f);
        } else if (i == FilterTypes.LEAK_2.getType()) {
            glitchGpuFilter.setType(FilterTypes.LEAK_2.getType());
            long j4 = j % 4000;
            glitchGpuFilter.setOffset((j4 < 2000 ? (float) j4 : (float) (4000 - j4)) / 2000.0f);
        } else if (i == FilterTypes.NEWONE.getType()) {
            glitchGpuFilter.setType(FilterTypes.NEWONE.getType());
            long j5 = j % 4000;
            glitchGpuFilter.setOffset(((float) new Random().nextInt((int) j)) / 10.0f);
        } else if (i == FilterTypes.NEWTWO.getType()) {
            glitchGpuFilter.setType(FilterTypes.NEWTWO.getType());
            long j6 = j % 4000;
            glitchGpuFilter.setOffset(((float) new Random().nextInt((int) j)) / 10.0f);
        }
    }

    public void setFilterByTime(GlitchGpuFilter glitchGpuFilter, long j) {
        glitchGpuFilter.setType(0);
        for (int size = this.filterUsedList.size() - 1; size >= 0; size--) {
            FilterUsed filterUsed = this.filterUsedList.get(size);



            if (j > filterUsed.getTimeStart() && j < filterUsed.getTimeEnd()) {

                setFilterByType(glitchGpuFilter, filterUsed.getFilterType(), j);
                return;
            }
        }
    }

    public void setHandler() {
        this.mHandler = new VideoEditActivity.VideoPlayHandler();
    }

    @Override
    protected void onPause() {
        super.onPause();
        pauseAll();
    }


    public class VideoPlayHandler extends Handler {
        @Override
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (VideoEditActivity.this.mPlayer != null && message.what == 1 && !VideoEditActivity.this.isSaving && VideoEditActivity.this.mPlayer.isPlaying()) {
                if (VideoEditActivity.this.mPlayer.getContentPosition() < VideoEditActivity.this.mediaList.get(0).getStartTrim()) {
                    VideoEditActivity.this.mPlayer.seekTo(VideoEditActivity.this.mediaList.get(0).getStartTrim());
                }
                if (VideoEditActivity.this.mPlayer.getContentPosition() > VideoEditActivity.this.mediaList.get(0).getEndTrim()) {
                    VideoEditActivity.this.pauseAll();
                }
                VideoEditActivity.this.binding.stickerTimeline.setCurrentTime(VideoEditActivity.this.mPlayer.getCurrentPosition());
                VideoEditActivity.this.binding.effectTimeline.setCurrentTime(VideoEditActivity.this.mPlayer.getCurrentPosition());
                VideoEditActivity.this.binding.trimTimeline.setCurrentTime(VideoEditActivity.this.mPlayer.getCurrentPosition());
                VideoEditActivity.this.binding.musicTimeline.setCurrentTime(VideoEditActivity.this.mPlayer.getCurrentPosition());
                VideoEditActivity.this.binding.defaultTimeline.setCurrentTime(VideoEditActivity.this.mPlayer.getCurrentPosition());
                TextView textView = VideoEditActivity.this.binding.endTime;
                textView.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim() - VideoEditActivity.this.media.getStartTrim()));
//                TextView textView2 = VideoEditActivity.this.binding.effectEndTime;
//                textView2.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim() - VideoEditActivity.this.media.getStartTrim()));
                TextView textView3 = VideoEditActivity.this.binding.musicDurationTv;
                textView3.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim() - VideoEditActivity.this.media.getStartTrim()));
//                TextView textView4 = VideoEditActivity.this.binding.stickerDurationTv;
//                textView4.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim() - VideoEditActivity.this.media.getStartTrim()));
//                TextView textView5 = VideoEditActivity.this.binding.trimEndDuration;
//                textView5.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim()));
//                TextView textView6 = VideoEditActivity.this.binding.trimmedStartDuration;
//                textView6.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getStartTrim()));
//                TextView textView7 = VideoEditActivity.this.binding.trimmedDuration;
//                textView7.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim() - VideoEditActivity.this.media.getStartTrim()));
                int currentPosition = (int) VideoEditActivity.this.mPlayer.getCurrentPosition();
                TextView textView8 = VideoEditActivity.this.binding.currentTime;
                StringBuilder sb = new StringBuilder();
                sb.append("");
                long j = (long) currentPosition;
                sb.append(Utils.formatTimeUnit(j - VideoEditActivity.this.media.getStartTrim()));
                textView8.setText(sb.toString());
//                TextView textView9 = VideoEditActivity.this.binding.effectCurrentTime;
//                textView9.setText("" + Utils.formatTimeUnit(j - VideoEditActivity.this.media.getStartTrim()));
                TextView textView10 = VideoEditActivity.this.binding.musicCurrentTimeTv;
                textView10.setText("" + Utils.formatTimeUnit(j - VideoEditActivity.this.media.getStartTrim()));
//                TextView textView11 = VideoEditActivity.this.binding.stickerCurrentimeTv;
//                textView11.setText("" + Utils.formatTimeUnit(j - VideoEditActivity.this.media.getStartTrim()));
                if (VideoEditActivity.this.isEffectPressed) {
                    VideoEditActivity editorActivity = VideoEditActivity.this;
                    editorActivity.setFilterByType(editorActivity.glitchGpuFilter, VideoEditActivity.this.typeEffectPressed, VideoEditActivity.this.mPlayer.getCurrentPosition());
                    VideoEditActivity.this.filterUsedTemp.setTimeEnd(VideoEditActivity.this.mPlayer.getCurrentPosition());
                } else {
                    VideoEditActivity editorActivity2 = VideoEditActivity.this;
                    editorActivity2.setFilterByTime(editorActivity2.glitchGpuFilter, VideoEditActivity.this.mPlayer.getCurrentPosition());
                }
            }
            if (message.what == 3) {
                if (!VideoEditActivity.this.isSaving && VideoEditActivity.this.binding.progressView.getVisibility() == View.VISIBLE) {
//                    if (VideoEditActivity.this.export_dialog.isShowing()) {
//                        VideoEditActivity.this.export_dialog.dismiss();
//                    }
                    _handleExportProgressDialog(getString(R.string.record_error), false, "message.what == 3");
                    VideoEditActivity.this.updateTask.setWhat(1);
                }
                if (VideoEditActivity.this.isSaving) {
                    VideoEditActivity.this.progressPercent.setText(VideoEditActivity.this.progressSave + "%");
                    TextView textView12 = VideoEditActivity.this.progressTxt;
                    textView12.setText("Exporting Video... (" + VideoEditActivity.this.processCount + "/2)");
                    VideoEditActivity.this.progressSeekbar.setProgress(VideoEditActivity.this.progressSave);
                }
            }
            if (message.what == 1 && VideoEditActivity.this.mPlayer != null) {
                for (int i2 = 0; i2 < StickerFinal.mViewsFinalList.size(); i2++) {
                    if (StickerFinal.mViewsFinalList.get(i2) instanceof StickerViewNew) {
                        if (VideoEditActivity.this.mPlayer.getCurrentPosition() < ((StickerViewNew) StickerFinal.mViewsFinalList.get(i2)).getmStartDuration() || VideoEditActivity.this.mPlayer.getCurrentPosition() > ((StickerViewNew) StickerFinal.mViewsFinalList.get(i2)).getmEndDuration()) {
                            StickerFinal.mViewsFinalList.get(i2).setVisibility(View.GONE);
                        } else {
                            StickerFinal.mViewsFinalList.get(i2).setVisibility(View.VISIBLE);
                        }
                    } else if (VideoEditActivity.this.mPlayer.getCurrentPosition() < ((BubbleTextView) StickerFinal.mViewsFinalList.get(i2)).getmStartDuration() || VideoEditActivity.this.mPlayer.getCurrentPosition() > ((BubbleTextView) StickerFinal.mViewsFinalList.get(i2)).getmEndDuration()) {
                        StickerFinal.mViewsFinalList.get(i2).setVisibility(View.GONE);
                    } else {
                        StickerFinal.mViewsFinalList.get(i2).setVisibility(View.VISIBLE);
                    }
                }
                for (int i3 = 0; i3 < MusicList.musicFinal.size(); i3++) {
                    float volume = ((float) MusicList.musicFinal.get(i3).getVolume()) / 100.0f;
                    if (MusicList.musicFinal.get(i3).getMediaPlayer() != null) {
                        MusicList.musicFinal.get(i3).getMediaPlayer().setVolume(volume, volume);
                    }
                    if (((float) VideoEditActivity.this.mPlayer.getCurrentPosition()) < MusicList.musicFinal.get(i3).getStartTime() || ((float) VideoEditActivity.this.mPlayer.getCurrentPosition()) > MusicList.musicFinal.get(i3).getEndTime()) {
                        if (VideoEditActivity.this.musicPlayingIds.size() != 0 && VideoEditActivity.this.musicPlayingIds.contains(Integer.valueOf(i3))) {
                            VideoEditActivity.this.musicPlayingIds.remove(i3);
                        }
                        MusicList.musicFinal.get(i3).getMediaPlayer();
                    } else if (!MusicList.musicFinal.get(i3).getMediaPlayer().isPlaying() && VideoEditActivity.this.mPlayer.isPlaying() && !VideoEditActivity.this.musicPlayingIds.contains(Integer.valueOf(i3))) {
                        try {
                            MediaPlayer create = MediaPlayer.create(VideoEditActivity.this.getBaseContext(), MusicList.musicFinal.get(i3).getMusicURI());
                            create.seekTo((int) (((float) VideoEditActivity.this.mPlayer.getCurrentPosition()) - MusicList.musicFinal.get(i3).getStartTime()));
                            create.setVolume(volume, volume);
                            create.start();
                            MusicList.musicFinal.get(i3).setMediaPlayer(create);
                        } catch (Exception e) {
                            Log.e("HelloCrashCheck", "" + e);
                        }
                        VideoEditActivity.this.musicPlayingIds.add(Integer.valueOf(i3));
                    }
                }
            }
            if (VideoEditActivity.this.mPlayer == null) {
                return;
            }
            if (VideoEditActivity.this.mPlayer.getPlaybackState() == Player.STATE_ENDED || VideoEditActivity.this.mPlayer.getContentPosition() > VideoEditActivity.this.mediaList.get(0).getEndTrim()) {
                VideoEditActivity.this.mPlayer.seekTo(VideoEditActivity.this.mediaList.get(0).getStartTrim());
                VideoEditActivity.this.pauseAll();
            }
        }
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
            VideoEditActivity.this.mHandler.sendEmptyMessage(this.what);
        }
    }

    void _applySpeedToVideo(
            @NonNull VECCompleteListener completeListener,
            @NonNull String currentPath,
            float quality,
            @NonNull String savePath
    ) {
        String[] command = {"-i", currentPath, "-filter_complex", "setpts=PTS-STARTPTS[v1];[v1]setpts=" + quality + "*PTS[v2]", "-map", "[v2]", "-preset", "ultrafast", savePath};
        FFmpegKit.executeAsync(
                TextUtils.join(" ",command),
                new FFmpegSessionCompleteCallback() {
                    @Override
                    public void apply(FFmpegSession session) {
                        VideoEditActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (ReturnCode.isSuccess(session.getReturnCode())) {
                                    // TODO: Remove temp file
                                    completeListener.onComplete(true);
                                    Log.d("VEC", "Command isSuccess");
                                } else if (ReturnCode.isCancel(session.getReturnCode())) {
                                    // TODO: Remove temp file
                                    completeListener.onComplete(false);
                                    Log.d("VEC", "Command isCancel");
                                } else {
                                    // TODO: Remove temp file
                                    completeListener.onComplete(false);
                                    Log.d("VEC", String.format("Command failed with state %s and rc %s.%s",
                                            session.getState(),
                                            session.getReturnCode(),
                                            session.getFailStackTrace()
                                    ));
                                }
                            }
                        });
                    }
                },
                new LogCallback() {
                    @Override
                    public void apply(com.arthenica.ffmpegkit.Log log) {
//                        float calculateProgress = com.slideshow.makerUtil.calculateProgress(log.getMessage(), (mDuration) / VideoEditActivity.this.vecVideoSpeed);
//                        // TODO: ??? 2
//                        if (VideoEditActivity.this.vecCurrentVideoConvertingProgress < calculateProgress) {
//                            VideoEditActivity.this.vecCurrentVideoConvertingProgress = calculateProgress;
//                            VideoEditActivity.this.runOnUiThread(new Runnable() {
//                                @Override
//                                public void run() {
////                                    TextView textView = VideoEditActivity.this.vecDialogProgressText;
////                                    textView.setText(getString(R.string.vec_common_converting_video) + String.valueOf(VideoEditActivity.this.vecCurrentVideoConvertingProgress) + "%");
//                                }
//                            });
//                        }
                    }
                },
                new StatisticsCallback() {
                    @Override
                    public void apply(Statistics statistics) {

                    }
                }
        );
    }

    boolean _checkMusicEmpty() {
        return MusicList.musicFinal.size() == 0;
    }

    boolean _checkVideoSpeedChanged() {
        return VideoEditActivity.this.vecVideoSpeedValue != VideoEditActivity.this.vecVideoSpeedValueDefault;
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

    int _convertQualityToVideoBitrate(int height, float qualityValue, int width) {
        int result = 750; // default cho 360p
        if (qualityValue == 1) {
            result = 750;
        } else if (qualityValue == 2) {
            result = 1000;
        } else if (qualityValue == 3) {
            result = 2500;
        } else if (qualityValue == 4) {
            result = 4500;
        }
        int bitrate = result * 1000;
        Log.d("BitrateCalc", "Width: " + width + ", Height: " + height + ", Quality: " + qualityValue + ", ResultBitrate: " + bitrate);
        return bitrate;
    }

    float _convertSpeedValueToQuality(float speedValue) {
        float quality = 1.0f;
        if (speedValue == -5) {
            quality = 3.5f;
        } else if (speedValue == -4) {
            quality = 3.0f;
        } else if (speedValue == -3) {
            quality = 2.5f;
        } else if (speedValue == -2) {
            quality = 2.0f;
        } else if (speedValue == 0 || speedValue == 1 || speedValue == -1)  {
            quality = 1.0f;
        } else if (speedValue == 2) {
            quality = 0.5f;
        } else if (speedValue == 3) {
            quality = 0.33333334f;
        } else if (speedValue == 4) {
            quality = 0.25f;
        } else if (speedValue == 5) {
            quality = 0.2f;
        }
        return quality;
    }

    float _convertSpeedValueToSpeed(float speedValue) {
        float speed = 1.0f;
        if (speedValue == -5) {
            speed = 0.2f;
        } else if (speedValue == -4) {
            speed = 0.25f;
        } else if (speedValue == -3) {
            speed = 0.3333f;
        } else if (speedValue == -2) {
            speed = 0.5f;
        } else if (speedValue == 0 || speedValue == 1 || speedValue == -1)  {
            speed = 1.0f;
        }  else if (speedValue == 2) {
            speed = 1.5f;
        } else if (speedValue == 3) {
            speed = 2.0f;
        } else if (speedValue == 4) {
            speed = 2.5f;
        } else if (speedValue == 5) {
            speed = 3.0f;
        }
        return speed;
    }

    MediaMetadataRetriever _getCurrentMediaMetadataRetriever() {
        if (this.videoPath == null) {
            Log.d("VideoEdit", "videoPath is null in _getCurrentMediaMetadataRetriever");
            return null;
        }

        File videoFile = new File(this.videoPath);
        if (!videoFile.exists()) {
            Log.d("VideoEdit", "Video file does not exist: " + videoPath);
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
            Log.d("VideoEdit", "Không thể setDataSource với Uri: " + uriForFile, e);
            return null;
        }

        return mediaMetadataRetriever;
    }




    ViewGroup _getNewMainStickerView() {
        if (vecExportMode) {
            return VideoEditActivity.this.binding.newMainStickerView2;
        } else {
            return VideoEditActivity.this.binding.newMainStickerView;
        }
    }

    GPUPlayerView _getCurrentVideoPreview() {
        if (vecExportMode) {
            return VideoEditActivity.this.binding.videoPreview2;
        } else {
            return VideoEditActivity.this.binding.videoPreview;
        }
    }

    void _handleClickAddMusic() {
        VideoEditActivity.this.startActivityForResult(new Intent(VideoEditActivity.this, AddMusicActivity.class), VideoEditActivity.MUSIC_SELECT);
    }

    void _handleClickAdjustment(VECGlFilterItem filter) {
        if (filter.getFilter() == null) {
            _resetAdjustment();
        } else {
            if (filter.equals(VideoEditActivity.this.vecAdjustmentGlFilterItemFocused)) {
                VideoEditActivity.this.vecAdjustmentAdapter.updateVECGlFilterItemFocused(null);
                VideoEditActivity.this.vecAdjustmentGlFilterItemFocused = null;
            } else {
                VideoEditActivity.this.vecAdjustmentAdapter.updateVECGlFilterItemFocused(filter);
                VideoEditActivity.this.vecAdjustmentGlFilterItemFocused = filter;
            }
            if (VideoEditActivity.this.vecAdjustmentGlFilterItemFocused != null) {
                boolean showSeek2 = filter.getValueTitleList().size() == 2;
                VideoEditActivity.this.binding.adjustmentSeekContainer.setVisibility(View.VISIBLE);
                VideoEditActivity.this.binding.adjustmentSeekLayout.setVisibility(View.VISIBLE);
                float currentAdjustmentValue = VideoEditActivity.this.vecAdjustmentGlFilterItemFocused.getValue();
                if (currentAdjustmentValue == -1) {
                    currentAdjustmentValue = vecAdjustmentValueDefault;
                }
                VideoEditActivity.this.binding.adjustmentSeek.setValue(currentAdjustmentValue);
                if (showSeek2) {
                    float currentAdjustmentValue2 = VideoEditActivity.this.vecAdjustmentGlFilterItemFocused.getValue2();
                    if (currentAdjustmentValue2 == -1) {
                        currentAdjustmentValue2 = vecAdjustmentValueDefault;
                    }
                    VideoEditActivity.this.binding.adjustmentSeek2.setValue(currentAdjustmentValue2);
                    VideoEditActivity.this.binding.adjustmentSeekTitle.setVisibility(View.VISIBLE);
                    VideoEditActivity.this.binding.adjustmentSeekTitle.setText(filter.getValueTitleList().get(0));
                    VideoEditActivity.this.binding.adjustmentSeekTitle2.setVisibility(View.VISIBLE);
                    VideoEditActivity.this.binding.adjustmentSeekTitle2.setText(filter.getValueTitleList().get(1));
                    VideoEditActivity.this.binding.adjustmentSeekContainer2.setVisibility(View.VISIBLE);
                } else {
                    VideoEditActivity.this.binding.adjustmentSeekTitle.setVisibility(View.GONE);
                    VideoEditActivity.this.binding.adjustmentSeekTitle2.setVisibility(View.GONE);
                    VideoEditActivity.this.binding.adjustmentSeekContainer2.setVisibility(View.GONE);
                }
                VideoEditActivity.this.binding.adjustmentSeekIcon.setImageResource(VideoEditActivity.this.vecAdjustmentGlFilterItemFocused.getDrawableId());
            } else {
                VideoEditActivity.this.binding.adjustmentSeekContainer2.setVisibility(View.GONE);
                VideoEditActivity.this.binding.adjustmentSeekContainer.setVisibility(View.INVISIBLE);
                VideoEditActivity.this.binding.adjustmentSeekLayout.setVisibility(View.INVISIBLE);
            }
            _getCurrentVideoPreview().setGlFilter(_convertFinalFilter(VideoEditActivity.this.glitchGpuFilter));
        }
    }

//    void _handleClickApplySpeed() {
//        _showProgressDialog();
//        com.slideshow.makerStorageUtils storageUtils = new com.slideshow.makerStorageUtils(VideoEditActivity.this);
//        File packageStorageDir = storageUtils.getPackageStorageDir(getResources().getString(R.string.vec_system_directory_name) + getResources().getString(R.string.vec_system_temporary_sub_directory));
//        VideoEditActivity.this.vecTemporaryFile = packageStorageDir;
//        if (!packageStorageDir.exists()) {
//            VideoEditActivity.this.vecTemporaryFile.mkdirs();
//        }
//        VideoEditActivity.this.vecTemporarySavePath = VideoEditActivity.this.vecTemporaryFile.getAbsolutePath() + "/" + System.currentTimeMillis() + ".mp4";
//        _applySpeedToVideo(
//                new VECCompleteListener() {
//                    @Override
//                    public void onComplete(boolean success) {
//                        if (success) {
//                            _startMediaScanFile(new VECCompleteListener() {
//                                @Override
//                                public void onComplete(boolean success) {
//                                    vecDialogProgress.dismiss();
//                                    _restartActivity();
    ////                                            VideoEditActivity.this.runOnUiThread(new Runnable() {
    ////                                                @Override
    ////                                                public void run() {
    ////                                                    _loadVideoFromPath(VideoEditActivity.this.vecTemporarySavePath);
    ////                                                    _updateDuration();
    ////                                                }
    ////                                            });
//                                }
//                            });
//                        } else {
//                            vecDialogProgress.dismiss();
//                        }
//                    }
//                },
//                VideoEditActivity.this.videoPath,
//                _convertSpeedValueToQuality(VideoEditActivity.this.vecVideoSpeedValue),
//                VideoEditActivity.this.vecTemporarySavePath
//        );
//    }

    void _handleClickExportVideo() {
        _handleExportProgressDialog("", true, "");
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (VideoEditActivity.this.posForCreateSticker < StickerFinal.mViewsFinalList.size()) {
                    if (VideoEditActivity.this.isCreated) {
                        VideoEditActivity.this.isCreated = false;
                        Log.e("TstFilePathCreated--", "true isCreaeted");
                        VideoEditActivity.this.hideAllStickersNew();
                        VideoEditActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                StickerFinal.mViewsFinalList.get(VideoEditActivity.this.posForCreateSticker)
                                        .setVisibility(View.VISIBLE);
                            }
                        });
                        VideoEditActivity.this.loadBitmapFromView(VideoEditActivity.this.binding.newMainStickerView,
                                StickerFinal.mViewsFinalList.get(VideoEditActivity.this.posForCreateSticker));
                        VideoEditActivity.this.isCreated = true;
                        // Increment the position so that next sticker can be processed
                        VideoEditActivity.this.posForCreateSticker++;
                    }
                    handler.postDelayed(this, 10);
                    if (!StickerFinal.mViewsFinalList.isEmpty()) {
                        VideoEditActivity.this.progressSave =
                                (VideoEditActivity.this.posForCreateSticker * 100) / StickerFinal.mViewsFinalList.size();
                    } else {
                        VideoEditActivity.this.progressSave = 0;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(VideoEditActivity.this.progressSave);
                    sb.append("% (" + VideoEditActivity.this.processCount + "/2)");
                    VideoEditActivity.this.progressPercent.setText(sb.toString());
                    VideoEditActivity.this.progressTxt.setText("Exporting Video... (" + VideoEditActivity.this.processCount + "/2)");
                    VideoEditActivity.this.progressSeekbar.setProgress(VideoEditActivity.this.progressSave);
                    Log.e("TstFilePathCreated--", "" + VideoEditActivity.this.progressSave);
                    return;
                }
                Log.e("TstFilePathCreated--", "savevideoCalled");
                VideoEditActivity.this.saveVideo();
                handler.removeCallbacks(this);
            }
        }, 5);
        new Bundle().putString("item_name", "saveVideo");
    }


    void _handleClickToggleExportMode() {
        pauseAll();
        vecExportMode = !vecExportMode;
        binding.exportModeLayout.setVisibility(vecExportMode ? View.VISIBLE : View.GONE);
        binding.wholeLayout.setVisibility(vecExportMode ? View.GONE : View.VISIBLE);

        if (vecExportMode) {
            MediaMetadataRetriever mediaMetadataRetriever = _getCurrentMediaMetadataRetriever();
            binding.qualitySeek.setValue(vecQualitySeekValue);

            long duration = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
            binding.textViewDurationExport.setText(Utils.formatTimeUnit(duration));

            _resetSpeed();
            _updatePlayerSpeed();
        } else {
            _resetSpeed();
        }
        _updateCurrentVideoPreview();
    }

    void _handleExportFFMPEGKitFinish() {
        if (_checkVideoSpeedChanged()) {
            String[] fileNameArray = VideoEditActivity.this.fileSavePath.split("/");
            String fileName = fileNameArray[fileNameArray.length - 1];
            vecTemporarySavePath = VideoEditActivity.this.fileSavePath.replaceAll(fileName, "speed-" + fileName);
            _startMediaScanFile(VideoEditActivity.this.fileSavePath, new VECCompleteListener() {
                @Override
                public void onComplete(boolean success) {
                    _applySpeedToVideo(
                            new VECCompleteListener() {
                                @Override
                                public void onComplete(boolean success) {
                                    if (success) {
                                        _startMediaScanFile(VideoEditActivity.this.vecTemporarySavePath, new VECCompleteListener() {
                                            @Override
                                            public void onComplete(boolean success) {
                                                VideoEditActivity.this.fileSavePath = vecTemporarySavePath;
                                                _handleExportFFMPEGKitFinishProcess();
                                            }
                                        });
                                    } else {
                                        _handleExportProgressDialog(getString(R.string.record_error),false, "speed error");
                                    }
                                }
                            },
                            VideoEditActivity.this.fileSavePath,
                            _convertSpeedValueToQuality(VideoEditActivity.this.vecVideoSpeedValue),
                            vecTemporarySavePath
                    );
                }
            });
        } else {
            vecTemporarySavePath = VideoEditActivity.this.fileSavePath;
            _startMediaScanFile(vecTemporarySavePath, new VECCompleteListener() {
                @Override
                public void onComplete(boolean success) {
                    VideoEditActivity.this.fileSavePath = vecTemporarySavePath;
                    _handleExportFFMPEGKitFinishProcess();
                }
            });
        }
    }

    void _handleExportFFMPEGKitFinishProcess() {
        runOnUiThread(() -> {
            _handleExportProgressDialog(getString(R.string.download_success), false, "isSuccess");
            VideoEditActivity.this.binding.frVideoSuccess.setVisibility(View.VISIBLE);
            deleteFileByAbsolutePath(finalMusicPath);
            finishActivity();
        });
    }
    void finishActivity(){
        if (fragmentSuccess != null && fragmentSuccess.getView() != null) {
            View fragmentRoot = fragmentSuccess.getView();
//            ViewGroup adContainer = fragmentRoot.findViewById(R.id.bannerAdsExitSaved);
//            load_adNative(getString(R.string.pop_up_hooray), AdConfig.POP_UP_HOORAY, adContainer);

            Button btnGoHome = fragmentRoot.findViewById(R.id.btn_go_to_home);
            btnGoHome.setOnClickListener(v -> {
                Log.d("VideoEditFormat", format);

                VideoModel videoModel=new VideoModel(format, System.currentTimeMillis(), fileSavePath, String.valueOf(mDuration), fileSavePath, 0);
                VideoStoreManager.saveVideo(videoModel);
                Intent intent = new Intent(VideoEditActivity.this, HomeActivityV2.class);
                finish();
                startActivity(intent);
            });
        } else {
            Toast.makeText(VideoEditActivity.this.getApplicationContext(), getString(R.string.record_error), Toast.LENGTH_LONG).show();
        }
    }

//    private void load_adNative(String AdsId, AdConfig adConfig, ViewGroup adContainerf) {
//        Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(adConfig);
//        NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(
//                config_ad.getCtaColor(),
//                config_ad.getBackGroundColor(),
//                config_ad.getTextContentColor(),
//                config_ad.getTextCTAColor()
//        );
//        adRequestTime = SystemClock.elapsedRealtime();
//        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.POP_UP_HOORAY).isOn()) {
//            NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this, adContainerf,
//                    config_ad.getLayoutTemplate(), config, AdsId, new AdLoad_NativeCallback() {
//                        @Override
//                        public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
//
//                        }
//
//                        @Override
//                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
//                            VideoMakerApp.getRoasManager().addAdImpression("native");
//                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
//                        }
//
//                        @Override
//                        public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
//                            VideoMakerApp.getRoasManager().addAdRevenue("native",logAdRevenue.getRevenue());
//
//                        }
//
//                        @Override
//                        public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
//
//                        }
//
//                        @Override
//                        public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
//
//                        }
//
//                        @Override
//                        public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//                            VideoMakerApp.getRoasManager().addAdClick("native");
//                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
//
//                        }
//
//
//                    });
//        }
//    }

    void _handleExportProgressDialog(@NonNull String message, boolean show, @NonNull String tag) {
        if (show) {
            if (!VideoEditActivity.this.export_dialog.isShowing()) {
                VideoEditActivity.this.progressSeekbar.setProgress(0);
                VideoEditActivity.this.export_dialog.show();
                if (videoPath != null && !videoPath.isEmpty()) {
                    File file = new File(videoPath);
                    if (videoThumbnail == null) {
                        Log.e("VideoThumbnail", "videoThumbnail ImageView is NULL!");
                        return;
                    }
                    Glide.with(VideoEditActivity.this)
                            .asBitmap()
                            .load(videoPath)
                            .frame(0)
                            .transform(new RoundedCorners(16))
                            .placeholder(android.R.drawable.ic_media_play)
                            .error(android.R.drawable.ic_delete)
                            .into(videoThumbnail);
                }
            }
        } else {
            if (VideoEditActivity.this.export_dialog.isShowing()) {
                VideoEditActivity.this.export_dialog.dismiss();
            }
        }
    }

    void _hidemusictab(){
        if (this.binding.musicOptions.getVisibility() == View.VISIBLE) {
            this.binding.musicOptions.setVisibility(View.GONE);
        }
    }

    void _handleHideAllTab(VECConfirmDialogListener confirmDialogListener, boolean skipSubmenu) {
        boolean needConfirm = false;
        if (this.binding.adjustmentOptions.getVisibility() == View.VISIBLE) {
            this.binding.adjustmentOptions.setVisibility(View.GONE);
        }
        if (this.binding.filterOptions.getVisibility() == View.VISIBLE) {
            this.binding.filterOptions.setVisibility(View.GONE);
        }
        if (this.binding.glitchCons.getVisibility() == View.VISIBLE) {
            this.binding.glitchCons.setVisibility(View.GONE);
        }
        if (this.binding.layoutEditSubmenuEdit.getVisibility() == View.VISIBLE) {
            if (!skipSubmenu) {
                this.binding.layoutEditSubmenuEdit.setVisibility(View.GONE);
            }
        }
        if (this.binding.ratioOptions.getVisibility() == View.VISIBLE) {
            if (!skipSubmenu) {
                this.binding.ratioOptions.setVisibility(View.GONE);
            }
        }
        if (this.binding.speedOpt.getVisibility() == View.VISIBLE) {
            if (!skipSubmenu) {
                this.binding.speedOpt.setVisibility(View.GONE);
            }
        }
        if (this.binding.qualityOption.getVisibility() == View.VISIBLE) {
            if (!skipSubmenu) {
                this.binding.qualityOption.setVisibility(View.GONE);
            }
        }

        if (this.binding.ratioOptions.getVisibility() == View.VISIBLE) {
            this.binding.ratioOptions.setVisibility(View.GONE);
        }
        if (this.binding.speedOptions.getVisibility() == View.VISIBLE) {
            if (_checkVideoSpeedChanged()) {
                needConfirm = true;
                _showConfirmDialog(
                        new VECConfirmDialogListener() {
                            @Override
                            public void onCancel() {
                                confirmDialogListener.onCancel();
                            }

                            @Override
                            public void onConfirm() {
                                _resetSpeed();
                                VideoEditActivity.this.binding.speedOptions.setVisibility(View.GONE);
                                confirmDialogListener.onConfirm();
                            }
                        }
                );
            } else {
                VideoEditActivity.this.binding.speedOptions.setVisibility(View.GONE);
            }
        }
        if (this.binding.stickerOptions.getVisibility() == View.VISIBLE) {
            this.binding.stickerOptions.setVisibility(View.GONE);
            this.binding.stickerTimeline.setVisibility(View.GONE);
        }
//        if (this.binding.stickeLists.getVisibility() == View.VISIBLE) {
//            this.binding.stickeLists.setVisibility(View.GONE);
//        }
        if (this.binding.textFontOptions.getVisibility() == View.VISIBLE) {
            this.binding.textFontOptions.setVisibility(View.GONE);
        }
        if (this.binding.trimTimeline.getVisibility() == View.VISIBLE) {
            _handleShowTimelineDefault();
        }
        if (this.binding.videoVolumeOptions.getVisibility() == View.VISIBLE) {
            this.binding.videoVolumeOptions.setVisibility(View.GONE);
        }
//        else if (this.binding.trimOptions.getVisibility() == View.VISIBLE) {
//            this.binding.trimOptions.setVisibility(View.GONE);
//        }
        if (!needConfirm) {
            confirmDialogListener.onConfirm();
        }
    }

    void _handleShowTimeline(
            boolean def,
            boolean effect,
            boolean music,
            boolean sticker,
            boolean trim
    ) {
        this.binding.defaultTimeline.setVisibility(def ? View.VISIBLE : View.GONE);
        this.binding.effectTimeline.setVisibility(effect ? View.VISIBLE : View.GONE);
        this.binding.musicTimeline.setVisibility(music ? View.VISIBLE : View.GONE);
        this.binding.stickerTimeline.setVisibility(sticker ? View.VISIBLE : View.GONE);
        this.binding.trimTimeline.setVisibility(trim ? View.VISIBLE : View.GONE);
    }

    void _handleShowTimelineDefault() {
        _handleShowTimeline(
                true,
                false,
                false,
                false,
                false
        );
    }

    void _handleUpdateEffect(int index) {
        this.endEffectTime = this.mPlayer.getContentPosition();
        addEffectToList();
        if (this.isEffectPressedWhenPaused) {
            pauseAll();
        }
        this.typeEffectPressed = 0;
        this.isEffectPressed = false;
        this.filterUsedTemp.setFilterType(0);
        this.filterUsedTemp.setTimeStart(-1);
        this.filterUsedTemp.setTimeEnd(-1);
//        if ((index + 1) % 2 == 0) {
//            AdAdmob adAdmob = new AdAdmob( VideoEditActivity.this);
//            adAdmob.FullscreenAd(VideoEditActivity.this, AdConfigId.interstitialChangeFilter, new AdAdmob.OnAdCompleteListener() {
//                @Override
//                public void onComplete(boolean next) {
//
//                }
//            });
//        }
    }

    void _handleUpdateFilter(int index) {
        VideoEditActivity.this.glitchGpuFilter.setFilterType(index);
        VideoEditActivity.filterType = index;
        if (vecFilterAdapter != null) {
            vecFilterAdapter.updateUI();
        }
    }

    void _handleUpdateSubMenuSelected() {
        _handleUpdateSubMenuSelectedItem(
                this.binding.btnTrimSubmenuEdit,
                R.drawable.vec_ic_trim_submenu_edit,
                R.drawable.vec_ic_trim_active_submenu_edit,
                this.binding.trimTimeline
        );
        _handleUpdateSubMenuSelectedItem(
                this.binding.btnVolumeSubmenuEdit,
                R.drawable.vec_ic_volume_submenu_edit,
                R.drawable.vec_ic_volume_active_submenu_edit,
                this.binding.videoVolumeOptions
        );
        _handleUpdateSubMenuSelectedItem(
                this.binding.btnScaleSubmenuTransform,
                R.drawable.vec_ic_scale_submenu_transform,
                R.drawable.vec_ic_scale_active_submenu_transform,
                this.binding.ratioOptions
        );
    }

    void _handleUpdateSubMenuSelectedItem(@NonNull MaterialButton button, int drawable, int drawableSelected, @NonNull View layout) {
        if (layout.getVisibility() == View.VISIBLE) {
            button.setIcon(AppCompatResources.getDrawable(getApplicationContext(), drawableSelected));
        } else {
            button.setIcon(AppCompatResources.getDrawable(getApplicationContext(), drawable));
        }
        button.setTextColor(getColor(R.color.vec_textColor));
    }

    void _handleUpdateTabSelected() {
        _handleUpdateTabSelectedItem(
                this.binding.adjustmentBg,
                this.binding.adjustmentOptions
        );
        _handleUpdateTabSelectedItem(
                this.binding.editBg,
                this.binding.layoutEditSubmenuEdit
        );
        _handleUpdateTabSelectedItem(
                this.binding.effectBg,
                this.binding.glitchCons
        );
        _handleUpdateTabSelectedItem(
                this.binding.filterBg,
                this.binding.filterOptions
        );
        _handleUpdateTabSelectedItem(
                this.binding.textBg,
                this.binding.textFontOptions
        );
        _handleUpdateTabSelectedItem(
                this.binding.speedBg,
                this.binding.speedOpt
        );
        _handleUpdateTabSelectedItem(
                this.binding.transformBg,
                this.binding.ratioOptions
        );
        _handleUpdateTabSelectedItem(
                this.binding.resolutionBg,
                this.binding.qualityOption
        );
//        _handleUpdateTabSelectedItem(
//                this.binding.stickerBg,
//                this.binding.stickerOptions
//        );
//        _handleUpdateTabSelectedItem(
//                this.binding.stickerBg,
//                this.binding.stickeLists
//        );
//        _handleUpdateTabSelectedItem(
//                this.binding.videoVolumeBg,
//                this.binding.videoVolumeOptions
//        );
//        _handleUpdateTabSelectedItem(
//                this.binding.trimBg,
//                this.binding.trimOptions
//        );
    }

    void _handleUpdateTabSelectedItem(@NonNull MaterialButton button, @NonNull View layout) {
        if (layout.getVisibility() == View.VISIBLE) {
            button.setIconTintResource(R.color.colorPrimary);
            button.setTextColor(getColor(R.color.colorPrimary));
        } else {
            button.setIconTintResource(R.color.vec_textColor);
            button.setTextColor(getColor(R.color.vec_textColor));
        }
    }

    void _handleUpdateUI() {
        _handleUpdateTabSelected();
        _handleUpdateSubMenuSelected();
        boolean showTimelineDefault = true;
        if (this.binding.glitchCons.getVisibility() == View.VISIBLE) {
            showTimelineDefault = false;
            _handleShowTimeline(
                    false,
                    true,
                    false,
                    false,
                    false
            );
        } else if (this.binding.layoutEditSubmenuEdit.getVisibility() == View.VISIBLE) {
            if (this.binding.videoVolumeOptions.getVisibility() == View.VISIBLE) {
                showTimelineDefault = true;
            } else {
                showTimelineDefault = false;
            }
        }
        else if (this.binding.stickerOptions.getVisibility() == View.VISIBLE) {
            showTimelineDefault = false;
            _handleShowTimeline(
                    false,
                    false,
                    false,
                    true,
                    false
            );
        } else if (this.binding.textFontOptions.getVisibility() == View.VISIBLE) {
            showTimelineDefault = false;
            _handleShowTimeline(
                    false,
                    false,
                    false,
                    true,
                    false
            );
        }
        if (showTimelineDefault) {
            _handleShowTimelineDefault();
        }
        if (_checkMusicEmpty()) {
            this.binding.musicButtonView.setVisibility(View.VISIBLE);
            this.binding.musicTimeline.setVisibility(View.GONE);
        } else {
            this.binding.musicButtonView.setVisibility(View.GONE);
            this.binding.musicTimeline.setVisibility(View.VISIBLE);
        }
    }

    void _initAdjustmentGlFilterItemList() {
        if (VideoEditActivity.this.vecAdjustmentGlFilterItemList == null) {
            VideoEditActivity.this.vecAdjustmentGlFilterItemList = new ArrayList<>();
        }
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.clear();
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_reset,
                        null,
                        getString(R.string.vec_common_reset),
                        -1
                )
        );
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_brightness,
                        new GlBrightnessFilter(),
                        "Brightness",
                        -1
                )
        );
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_contrast,
                        new GlContrastFilter(),
                        "Contrast",
                        -1
                )
        );
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_exposure,
                        new GlExposureFilter(),
                        "Exposure",
                        -1
                )
        );
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_saturation,
                        new GlSaturationFilter(),
                        "Saturation",
                        -1
                )
        );
        VECGlFilterItem vignetteItem = new VECGlFilterItem(
                R.drawable.vec_ic_adjustment_vignette,
                new GlVignetteFilter(),
                "Vignette",
                -1
        );
        vignetteItem.setValue2(-1);
        vignetteItem.setValueTitleList(Arrays.asList("Start", "End"));
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(vignetteItem);
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_vibrance,
                        new GlVibranceFilter(),
                        "Vibrance",
                        -1
                )
        );
        VECGlFilterItem highlightsShadowsItem = new VECGlFilterItem(
                R.drawable.vec_ic_adjustment_highlights_shadows,
                new GlHighlightShadowFilter(),
                "Highlights & Shadows",
                -1
        );
        highlightsShadowsItem.setValue2(-1);
        highlightsShadowsItem.setValueTitleList(Arrays.asList("Highlights", "Shadows"));
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(highlightsShadowsItem);
        VideoEditActivity.this.vecAdjustmentGlFilterItemList.add(
                new VECGlFilterItem(
                        R.drawable.vec_ic_adjustment_sharpen,
                        new GlSharpenFilter(),
                        "Sharpen",
                        -1
                )
        );
    }

    void _initFirstValue() {
        _initAdjustmentGlFilterItemList();
        VideoEditActivity.this.videoVolume = 1.0f;
        VideoEditActivity.this.vecVideoSpeed = 1.0f;
    }

    void _loadVideoFromPath(String path) {
        releasePlayer();
        _resetMedia();
        this.updateTask = null;
//        _resetUpdateTask();
        this.videoPath = path;
        if (!isVideoHaveAudioTrack(path)) {
            setVideoisMute();
        }

        MediaMetadataRetriever mediaMetadataRetriever = _getCurrentMediaMetadataRetriever();
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
        this.frameAtTime = frameAtTime;
        try {
            this.widthSrc = frameAtTime.getWidth();
            this.heightSrc = this.frameAtTime.getHeight();
        } catch (Exception unused) {
            Log.e("TAG", "onCreate: " + unused);
            this.widthSrc = PsExtractor.VIDEO_STREAM_MASK;
            this.heightSrc = PsExtractor.VIDEO_STREAM_MASK;
        }

        this.mDuration = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
        this.binding.textViewDurationEdit.setText(Utils.formatTimeUnit(mDuration));

        this.glitchGpuFilter = new GlitchGpuFilter(this);
        SimpleExoPlayer build = new SimpleExoPlayer.Builder(this).build();
        this.mPlayer = build;
        Context context = this.context;
        this.mPlayer.prepare(new ProgressiveMediaSource.Factory(new DefaultDataSourceFactory(context, Util.getUserAgent(context, BuildConfig.APPLICATION_ID))).createMediaSource(this.fileProvider));

        this.glitchGpuFilter.setWave(SquareGlitch.generate());
        this.glitchGpuFilter.setType(0);
        this.glitchGpuFilter.setFilterType(0);
        _getCurrentVideoPreview().setSimpleExoPlayer(this.mPlayer);
        _getCurrentVideoPreview().setGlFilter(_convertFinalFilter(this.glitchGpuFilter));

        this.media = new Media(this.context, UUID.randomUUID().toString()).setDefault_timelineView(this.binding.musicTimeline).setFilePath(this.fileProvider).setStartTimeLine(0).setStartTrim(0).setEndTrim(this.mDuration).setFileDurationMs(this.mDuration).setIcon(getIconBitmap(this.frameAtTime)).init();
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                VideoEditActivity.this.mediaList.clear(); // TODO: Multiple
                VideoEditActivity.this.mediaList.add(VideoEditActivity.this.media);
            }
        });

        this.frameAtTime.recycle();

        setHandler();
        startThread();
        this.binding.defaultTimeline.setmediaList(this.mediaList);
        DefaultTimelineViewCallbackImplementation defaultTimelineViewCallbackImplementation = new DefaultTimelineViewCallbackImplementation(this.mPlayer, null);
        this.defaultTimelineViewCallbackImplementation = defaultTimelineViewCallbackImplementation;
        defaultTimelineViewCallbackImplementation.SetEndTimeTextView(this.binding.endTime);
        this.binding.defaultTimeline.setCallback(this.defaultTimelineViewCallbackImplementation);
        this.binding.defaultTimeline.setMode(Default_TimelineView.ViewMode.MUSIC);
        this.binding.defaultTimeline.setCallback(new Default_TimelineViewCallback() {
            @Override
            public void setTiming(long j, long j2) {
            }

            @Override
            public void onSeekEnd(long j) {
                VideoEditActivity.this.seekAll(j);
                Log.e("ViewTouchedCheck", "Ended");
            }

            @Override
            public void onSeekStart(long j) {
                VideoEditActivity.this.pauseAll();
                Log.e("ViewTouchedCheck", "Started");
            }
        });

        this.binding.trimTimeline.setMode(Trim_TimelineView.ViewMode.TRIM);
        this.binding.trimTimeline.setmediaList(this.mediaList);

        this.trimTimelineViewCallbackImplementation = new TrimTimelineViewCallbackImplementation(this.mPlayer, null);
        this.defaultTimelineViewCallbackImplementation.SetEndTimeTextView(this.binding.endTime);
        this.binding.trimTimeline.setCallback(this.trimTimelineViewCallbackImplementation);
        this.binding.trimTimeline.setMode(Trim_TimelineView.ViewMode.TRIM);
        this.binding.trimTimeline.setCallback(new Trim_TimelineViewCallback() {
            @Override
            public void setTiming(long j, long j2) {
            }

            @Override
            public void onSeekEnd(long j) {
                VideoEditActivity.this.seekAll(j);
                Log.e("ViewTouchedCheck", "Ended");
            }

            @Override
            public void onSeekStart(long j) {
                VideoEditActivity.this.pauseAll();
                Log.e("ViewTouchedCheck", "Started");
            }

            @Override
            public void onTrim() {
//                    TextView textView5 = VideoEditActivity.this.binding.trimEndDuration;
//                    textView5.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim()));
//                    TextView textView6 = VideoEditActivity.this.binding.trimmedStartDuration;
//                    textView6.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getStartTrim()));
//                    TextView textView7 = VideoEditActivity.this.binding.trimmedDuration;
//                    textView7.setText("" + Utils.formatTimeUnit(VideoEditActivity.this.media.getEndTrim() - VideoEditActivity.this.media.getStartTrim()));
            }
        });
        this.binding.effectTimeline.setMode(Effect_TimelineView.ViewMode.TRIM);
        this.binding.effectTimeline.setmediaList(this.mediaList);

        this.binding.effectTimeline.setGlitchCamEditorFilterUsedList(this.filterUsedList);
        this.binding.effectTimeline.setGlitchCamEditorFilterUsedTemp(this.filterUsedTemp);
        this.effectTimelineViewCallbackImplementation = new EffectTimelineViewCallbackImplementation(this.mPlayer, null);
        this.defaultTimelineViewCallbackImplementation.SetEndTimeTextView(this.binding.endTime);
        this.binding.effectTimeline.setCallback(this.effectTimelineViewCallbackImplementation);
        this.binding.effectTimeline.setMode(Effect_TimelineView.ViewMode.EFFECT);
        this.binding.effectTimeline.setCallback(new Effect_TimelineViewCallback() {
            @Override
            public void setTiming(long jStart, long jEnd) {
                Log.d("EffectTimeline", "setTiming: start=" + jStart + ", end=" + jEnd + ", duration=" + (jEnd - jStart));
            }

            @Override
            public void onSeekEnd(long position) {
                VideoEditActivity.this.seekAll(position);
                Log.d("EffectTimeline", "onSeekEnd → position = " + position);
            }

            @Override
            public void onSeekStart(long position) {
                VideoEditActivity.this.pauseAll();
                Log.d("EffectTimeline", "onSeekStart ← position = " + position);
            }
        });


        this.binding.musicTimeline.setMode(Music_TimelineView.ViewMode.MUSIC);
        this.binding.musicTimeline.setBindingEditor(this.binding);
        this.binding.musicTimeline.setmediaList(this.mediaList);

        this.musicTimelineViewCallbackImplementation = new MusicTimelineViewCallbackImplementation(this.mPlayer, null);
        this.defaultTimelineViewCallbackImplementation.SetEndTimeTextView(this.binding.endTime);
        this.binding.musicTimeline.setCallback(this.musicTimelineViewCallbackImplementation);
        this.binding.musicTimeline.setMode(Music_TimelineView.ViewMode.MUSIC);
        this.binding.musicTimeline.setCallback(new Music_TimelineViewCallback() {
            @Override
            public void setTiming(long j, long j2) {
            }

            @Override
            public void onSeekEnd(long j) {
                VideoEditActivity.this.seekAll(j);
                Log.e("ViewTouchedCheck", "Ended");
            }

            @Override
            public void onSeekStart(long j) {
                VideoEditActivity.this.pauseAll();
                Log.e("ViewTouchedCheck", "Started");
            }
        });
        this.binding.stickerTimeline.setMode(Sticker_TimelineView.ViewMode.MUSIC);
        this.binding.stickerTimeline.setmediaList(this.mediaList);

        this.stickerTimelineViewCallbackImplementation = new StickerTimelineViewCallbackImplementation(this.mPlayer, null);
        this.defaultTimelineViewCallbackImplementation.SetEndTimeTextView(this.binding.endTime);
        this.binding.stickerTimeline.setCallback(this.stickerTimelineViewCallbackImplementation);
        this.binding.stickerTimeline.setMode(Sticker_TimelineView.ViewMode.MUSIC);
        this.binding.stickerTimeline.setCallback(new Sticker_TimelineViewCallback() {
            @Override
            public void setTiming(long j, long j2) {
            }

            @Override
            public void onSeekEnd(long j) {
                VideoEditActivity.this.seekAll(j);
                Log.e("ViewTouchedCheck", "Ended");
            }

            @Override
            public void onSeekStart(long j) {
                VideoEditActivity.this.pauseAll();
                Log.e("ViewTouchedCheck", "Started");
            }
        });
    }

    void _resetAdjustment() {
        vecAdjustmentGlFilterItemFocused = null;
        VideoEditActivity.this.vecAdjustmentAdapter.updateVECGlFilterItemFocused(null);
        _initAdjustmentGlFilterItemList();
        VideoEditActivity.this.vecAdjustmentAdapter.updateList(vecAdjustmentGlFilterItemList);
        _getCurrentVideoPreview().setGlFilter(_convertFinalFilter(VideoEditActivity.this.glitchGpuFilter));
        VideoEditActivity.this.binding.adjustmentSeekContainer2.setVisibility(View.GONE);
        VideoEditActivity.this.binding.adjustmentSeekContainer.setVisibility(View.INVISIBLE);
        VideoEditActivity.this.binding.adjustmentSeekLayout.setVisibility(View.INVISIBLE);
    }

    void _resetEditMenu() {
        _updateVideoVolume(100);
        this.media.setEndTrim(mDuration);
        this.media.setStartTrim(0);
        _showToastShort(getString(R.string.reset));
    }

    void _resetMedia() {
        Media media = this.media;
        if (media != null) {
            media.destroyTimelineDraw();
        }
    }

    void _resetSpeed() {
        VideoEditActivity.this.vecVideoSpeed = VideoEditActivity.this.vecVideoSpeedDefault;
        VideoEditActivity.this.vecVideoSpeedValue = VideoEditActivity.this.vecVideoSpeedValueDefault;
    }

    void _resetUpdateTask() {
        VideoEditActivity.UpdateTask updateTask = this.updateTask;
        if (updateTask != null) {
            updateTask.setWhat(3);
        }
    }

    void _restartActivity() {
        finish();
        Intent currentIntent = getIntent();
        currentIntent.putExtra("uri", this.vecTemporarySavePath);
        startActivity(currentIntent);
    }

    void _showConfirmDialog(VECConfirmDialogListener confirmDialogListener) {
        Dialog newDialog = new Dialog(this);
        this.vecDialogConfirm = newDialog;
        newDialog.setContentView(R.layout.vec_dialog_confirm);
        AppCompatButton cancelButton = this.vecDialogConfirm.findViewById(R.id.button_cancel_dialog_confirm);
        AppCompatButton confirmButton = this.vecDialogConfirm.findViewById(R.id.button_confirm_dialog_confirm);
        cancelButton.setOnClickListener(view -> {
            this.vecDialogConfirm.dismiss();
            confirmDialogListener.onCancel();
        });
        confirmButton.setOnClickListener(view -> {
            this.vecDialogConfirm.dismiss();
            confirmDialogListener.onConfirm();
        });
        this.vecDialogConfirm.setCancelable(true);
        this.vecDialogConfirm.show();
    }

//    void _showProgressDialog() {
//        Dialog newDialog = new Dialog(this);
//        this.vecDialogProgress = newDialog;
//        newDialog.setContentView(R.layout.vec_dialog_progress);
//        Glide.with(this).load((int) R.raw.progress_loader).into((ImageView) this.vecDialogProgress.findViewById(R.id.image_loading_dialog_progress));
//        this.vecDialogProgressText = this.vecDialogProgress.findViewById(R.id.text_message_dialog_progress);
//        this.vecDialogProgress.setCancelable(false);
//        this.vecDialogProgress.show();
//    }

    void _showToastLong(@NonNull String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
    }

    void _showToastLongDebug(@NonNull String message) {
        if (BuildConfig.DEBUG) {
            _showToastLong("(Debug) " + message);
        }
    }

    void _showToastShort(@NonNull String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
    }

    void _showToastShortDebug(@NonNull String message) {
        if (BuildConfig.DEBUG) {
            _showToastShort("(Debug) " + message);
        }
    }

    void _startMediaScanFile(@NonNull String filePath, @NonNull VECCompleteListener listener) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(new File(filePath)));
        VideoEditActivity.this.sendBroadcast(intent);
        if (Build.VERSION.SDK_INT >= 19) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent2.setData(Uri.fromFile(new File(filePath)));
            VideoEditActivity.this.sendBroadcast(intent2);
        } else {
            VideoEditActivity.this.sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.fromFile(new File(filePath))));
        }
        VideoEditActivity aVEMainFastMotion1 = VideoEditActivity.this;
        MediaScannerConnection.scanFile(aVEMainFastMotion1, new String[]{filePath}, null, new MediaScannerConnection.MediaScannerConnectionClient() {
            @Override
            public void onMediaScannerConnected() {
            }
            @Override
            public void onScanCompleted(String s, Uri uri) {
                listener.onComplete(true);
            }
        });
    }

    void _updateCurrentVideoPreview() {
        _getCurrentVideoPreview().setSize(new Size(this.widthSrc, this.heightSrc), new Size(this.twidth, this.theight));
        int i = this.maxWidth;
        if (i >= 0) {
            setVideoPreviewSize(Integer.valueOf(i), this.maxHeight);
        }
        _getNewMainStickerView().setLayoutParams(_getCurrentVideoPreview().getLayoutParams());
        _getCurrentVideoPreview().setSimpleExoPlayer(this.mPlayer);
        _getCurrentVideoPreview().setGlFilter(_convertFinalFilter(this.glitchGpuFilter));
    }

    void _updateDuration() {
        TextView textView6 = this.binding.currentTime;
        textView6.setText(Utils.formatTimeUnit(0));
        TextView textView5 = this.binding.startTime;
        textView5.setText(Utils.formatTimeUnit(0));
        TextView textView = this.binding.endTime;
        textView.setText("" + Utils.formatTimeUnit(this.mDuration));
//        TextView textView2 = this.binding.effectEndTime;
//        textView2.setText("" + Utils.formatTimeUnit(this.mDuration));
        TextView textView3 = this.binding.musicDurationTv;
        textView3.setText("" + Utils.formatTimeUnit(this.mDuration));
//        TextView textView4 = this.binding.stickerDurationTv;
//        textView4.setText("" + Utils.formatTimeUnit(this.mDuration));

        this.binding.defaultTimeline.setDurationTime(this.mDuration);
        this.binding.effectTimeline.setDurationTime(this.mDuration);
        this.binding.musicTimeline.setDurationTime(this.mDuration);
        this.binding.stickerTimeline.setDurationTime(this.mDuration);
        this.binding.trimTimeline.setDurationTime(this.mDuration);
    }

    void _updatePlayerSpeed() {
        _updateVideoSpeed(VideoEditActivity.this.vecVideoSpeedValue);
        VideoEditActivity.this.binding.speedSeek.setValue(VideoEditActivity.this.vecVideoSpeedValue);
    }

    void _updateVideoAdjustment(boolean isValue2, float value) {
        if (vecAdjustmentGlFilterItemFocused != null) {
            List<VECGlFilterItem> vecAdjustmentGlFilterItemListNew = new ArrayList<>();
            for (int index = 0; index < vecAdjustmentGlFilterItemList.size(); index++) {
                VECGlFilterItem item = vecAdjustmentGlFilterItemList.get(index);
                if (item.equals(vecAdjustmentGlFilterItemFocused)) {
                    if (!isValue2) {
                        item.setValue(value);
                    } else {
                        item.setValue2(value);
                    }
                    vecAdjustmentGlFilterItemListNew.add(item);
                } else {
                    vecAdjustmentGlFilterItemListNew.add(item);
                }
            }
            if (vecAdjustmentGlFilterItemListNew.size() == vecAdjustmentGlFilterItemList.size()) {
                vecAdjustmentGlFilterItemList.clear();
                vecAdjustmentGlFilterItemList.addAll(vecAdjustmentGlFilterItemListNew);
            }
        }
        VideoEditActivity.this.vecAdjustmentAdapter.updateList(vecAdjustmentGlFilterItemList);
        _getCurrentVideoPreview().setGlFilter(_convertFinalFilter(VideoEditActivity.this.glitchGpuFilter));
    }

    void _updateVideoQualityForExport(float value) {
        vecQualitySeekValue = value;
    }

    void _updateVideoSpeed(float value) {
        VideoEditActivity.this.vecVideoSpeedValue = value;
        VideoEditActivity.this.vecVideoSpeed = _convertSpeedValueToSpeed(value);
        VideoEditActivity.this.mPlayer.setPlaybackParameters(new PlaybackParameters(VideoEditActivity.this.vecVideoSpeed));
    }

    void _updateVideoVolume(float value) {
        VideoEditActivity.this.videoVolume = ((float) value) / 100.0f;
        VideoEditActivity.this.mPlayer.setVolume(VideoEditActivity.this.videoVolume);
    }

    public static void _updateVECBubbleTextView(int fontIndex) {
        if (VideoEditActivity.mCurrentView instanceof BubbleTextView && fontIndex >= 0) {
            Typeface typeface1 = Typeface.createFromFile(VideoEditActivity.fontlistes.get(fontIndex));
            if (VideoEditActivity.vecTypefaceBold) {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setFontStyle(Typeface.create(typeface1, Typeface.BOLD));
            }
            if (VideoEditActivity.vecTypefaceItalic) {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setFontStyle(Typeface.create(typeface1, Typeface.ITALIC));
            }
            if (VideoEditActivity.vecTypefaceMedium) {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setFontStyle(Typeface.create(typeface1, Typeface.NORMAL));
            }
            ((BubbleTextView) VideoEditActivity.mCurrentView).setSelectedFontPos(fontIndex);
        }
    }

    protected void onResume() {
        super.onResume();
        pauseAll();
    }

    @Override
    protected void onStart() {
        super.onStart();
        playAll();
    }

    void _updateVECButtonTypeface() {
        Drawable drawableSelected = ContextCompat.getDrawable(getApplicationContext(), R.drawable.vec_bg_btn_typeface);
        int textColorNormal = ContextCompat.getColor(getApplicationContext(), R.color.vec_textColor);
        int textColorSelected = ContextCompat.getColor(getApplicationContext(), R.color.white);
        if (vecTypefaceBold) {
            this.binding.buttonTypefaceBold.setBackground(drawableSelected);
            this.binding.buttonTypefaceBold.setTextColor(textColorSelected);
        } else {
            this.binding.buttonTypefaceBold.setBackground(null);
            this.binding.buttonTypefaceBold.setTextColor(textColorNormal);
        }
        if (vecTypefaceItalic) {
            this.binding.buttonTypefaceItalic.setBackground(drawableSelected);
            this.binding.buttonTypefaceItalic.setTextColor(textColorSelected);
        } else {
            this.binding.buttonTypefaceItalic.setBackground(null);
            this.binding.buttonTypefaceItalic.setTextColor(textColorNormal);
        }
        if (vecTypefaceMedium) {
            this.binding.buttonTypefaceMedium.setBackground(drawableSelected);
            this.binding.buttonTypefaceMedium.setTextColor(textColorSelected);
        } else {
            this.binding.buttonTypefaceMedium.setBackground(null);
            this.binding.buttonTypefaceMedium.setTextColor(textColorNormal);
        }
    }

    void _updateVECTypeface(boolean bold, boolean italic, boolean medium) {
        vecTypefaceBold = bold;
        vecTypefaceItalic = italic;
        vecTypefaceMedium = medium;

        if (VideoEditActivity.mCurrentView instanceof BubbleTextView) {
            BubbleTextView textView = (BubbleTextView) VideoEditActivity.mCurrentView;
            _updateVECBubbleTextView(textView.getSelectedFontPos());
        } else {
            Log.w("TypefaceDebug", "mCurrentView is not a BubbleTextView: " +
                    (VideoEditActivity.mCurrentView != null ?
                            VideoEditActivity.mCurrentView.getClass().getSimpleName() : "null"));
        }
        _updateVECButtonTypeface();
    }

    void _updateVECTypefaceBold() {
        _updateVECTypeface(
                true,
                false,
                false
        );
    }

    void _updateVECTypefaceItalic() {
        _updateVECTypeface(
                false,
                true,
                false
        );
    }

    void _updateVECTypefaceMedium() {
        _updateVECTypeface(
                false,
                false,
                true
        );
    }
    public boolean deleteFileByAbsolutePath(String path) {
        if (path == null) return false;
        File file = new File(path);
        if (file.exists()) {
            boolean deleted = file.delete();
            return deleted;
        } else {
            return false;
        }
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        Context context = LanguageUtils.getInstance().setLocale(newBase);
        super.attachBaseContext(context);
    }
}

interface VECCompleteListener {
    void onComplete(boolean success);
}

interface VECConfirmDialogListener {
    void onCancel();
    void onConfirm();
}
