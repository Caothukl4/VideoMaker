package com.slideshow.videomaker.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_BannerCallback;
import com.library.ads.code.admanager.BannerAdManager;
import com.slideshow.maker.Activitie.BaseSplitActivity;
import com.slideshow.maker.Activitie.SelectedPhotoActivity;
import com.slideshow.maker.VideoMakerApp;

import com.slideshow.maker.dialog.PhotoDiscardDialogV2;
import com.slideshow.maker.helper.ColorFilterGenerator;
import com.slideshow.maker.model.FrameItem;
import com.slideshow.maker.remote.FbRemoteConfig;
import com.slideshow.maker.utils.Contants;
import com.slideshow.maker.viewsvideo.VideoMaker_RoundViewDelegate;
import com.slideshow.videomaker._utils.VideoMaker_PreWedding_BitmapProcess;
import com.slideshow.videomaker._utils.VideoMaker_PreWedding_ViewAnimation;
import com.slideshow.videomaker.adapter.VideoMaker_PreWedding_ColorAdapter;
import com.slideshow.videomaker.adapter.VideoMaker_PreWedding_ViewPagerAdapter;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_EmojiFragment;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_OverlaysFragment;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Overplay.OverlayEditTextFragment;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker.VideoMaker_PreWedding_StickerFragment;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Text.VideoMaker_PreWedding_TextFragment;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_TextEditorDialog;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_TuneImage.VideoMaker_PreWedding_TuneFragment;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_ColorFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FontFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FormatTextFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_HightLightFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_OverlayListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_OverlaysFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_ShadowFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_SpacingFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_StrokeFragmentListener;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_OnPhotoEditorListener;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_PhotoEditor;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_PhotoEditorView;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_SaveSettings;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_ViewType;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_RoundFrameLayout;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_StrokeTextView;
import com.bumptech.glide.Glide;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;
import com.google.android.material.tabs.TabLayout;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.EditPhotoBinding;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;


public class  VideoMaker_PreWedding_EditPhotoActivity extends BaseSplitActivity implements View.OnClickListener, VideoMaker_PreWedding_OnPhotoEditorListener, VideoMaker_PreWedding_FormatTextFragmentListener, VideoMaker_PreWedding_FontFragmentListener, VideoMaker_PreWedding_HightLightFragmentListener, VideoMaker_PreWedding_ColorFragmentListener, VideoMaker_PreWedding_SpacingFragmentListener, VideoMaker_PreWedding_StrokeFragmentListener, VideoMaker_PreWedding_ShadowFragmentListener, VideoMaker_PreWedding_EmojiFragment.EmojiListener, VideoMaker_PreWedding_StickerFragment.StickerFragmentListener, VideoMaker_PreWedding_OverlayListener, VideoMaker_PreWedding_OverlaysFragmentListener, VideoMaker_PreWedding_TuneFragment.TuneFragmentListener, VideoMaker_PreWedding_TextEditorDialog.TextFragmentListener {
    public static Typeface prewedding_defaultTypeface;

    public int prewedding_addTextTabIndex = 0;
    private VideoMaker_PreWedding_RoundFrameLayout prewedding_border;
    private int prewedding_brightnessFinal = 0;
    private ImageView prewedding_btnAddText;
    private ImageView prewedding_btnBack;
    private VideoMaker_PreWedding_RoundFrameLayout prewedding_btnColorPicker;
    private AppCompatTextView prewedding_btnFinish;
    private ImageView prewedding_btnRedo;
    private ImageView prewedding_btnUndo;
    private VideoMaker_PreWedding_ColorAdapter prewedding_colorAdapter;
    private int prewedding_colorBackground;
    private int prewedding_colorStroke = Color.parseColor("#000000");
    private int prewedding_colorTextShadow = Color.parseColor("#000000");
    private int prewedding_constrantFinal = 1;
    private int prewedding_countMain = 0;
    private int prewedding_countOverplay = 0;
    private int prewedding_countPhoto = 0;
    private int prewedding_countText = 0;
    private int prewedding_hueFinal = 1;
    public View prewedding_imageClose;

    public ImageView prewedding_imageViewMain;
    private VideoMaker_PreWedding_PhotoEditorView prewedding_imgPhotoEditor;
    Intent prewedding_intent = null;
    ArrayList<String> prewedding_listPhoto = new ArrayList<>();
    private String currentScreen="EditPhotoScreen";
    public VideoMaker_PreWedding_PhotoEditor prewedding_mPhotoEditor;
    private Bitmap mainBitmap;

    public int prewedding_numberAddedView;
    private String prewedding_opticalBackground = "66";
    private int prewedding_opticalText = 255;
    int prewedding_position = 0;
    public ProgressBar prewedding_progressBarLoading;
    private int prewedding_Radius = 0;


    private int rY = 0;
    private RecyclerView prewedding_recyclerPhotoColor;

    public Bitmap prewedding_resourceGraphic;
    private RelativeLayout prewedding_rlEdit;
    private RelativeLayout prewedding_rl_color_photo;

    public RelativeLayout prewedding_rl_main_tool;
    private RelativeLayout prewedding_rl_photo_tools;
    private int prewedding_saturationFinal = 1;
    private SeekBar prewedding_sbRotatePhoto;
    private SeekBar prewedding_sbTranparencyPhoto;
    private int prewedding_styleText;
    public TabLayout prewedding_tablayoutImageTools;

    private VideoMaker_PreWedding_StrokeTextView prewedding_textViewMain;
    private Typeface prewedding_typeface;

    public View prewedding_viewMain;
    private ViewPager prewedding_viewPagerImageTools;
    private int prewedding_widthDevice;
    private int prewedding_widthStroke = 1;

    private long adRequestTime=0;
    public VideoMaker_PreWedding_StrokeTextView getPrewedding_textViewMain() {
        return prewedding_textViewMain;
    }

    public void onEmoticons() {
    }

    public void onFitness() {
    }

    public void onGeometry() {
    }

    public void onHalloween() {
    }

    public void onNative() {
    }

    public void onStartViewChangeListener(VideoMaker_PreWedding_ViewType viewType) {
    }

    public void onStopViewChangeListener(VideoMaker_PreWedding_ViewType viewType) {
    }

    private EditPhotoBinding binding;


    public void onCreate(Bundle bundle) {
        binding = EditPhotoBinding.inflate(LayoutInflater.from(this));
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        VideoMaker_PreWedding_EditPhotoActivity.super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setContentView(binding.getRoot());
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen);
        Log.d("XXXXXX", "Time1 " + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis));
        long currentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
        prewedding_addControls();
        prewedding_addPhotoColor();
        prewedding_setImageTranparency();
        Log.d("XXXXXX", "Time2 " + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis2));
        long currentThreadTimeMillis3 = SystemClock.currentThreadTimeMillis();
        prewedding_defaultTypeface = Typeface.createFromAsset(getAssets(), "font/san_regular.ttf");
        VideoMaker_PreWedding_PhotoEditor build = new VideoMaker_PreWedding_PhotoEditor.Builder(this, this.prewedding_imgPhotoEditor).setPinchTextScalable(true).setDefaultEmojiTypeface(prewedding_defaultTypeface).build();
        this.prewedding_mPhotoEditor = build;
        build.setOnPhotoEditorListener(this);
        Log.d("XXXXXX", "Time3 " + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis3));
        long currentThreadTimeMillis4 = SystemClock.currentThreadTimeMillis();
        prewedding_getData();
        Log.d("XXXXXX", "Time4 " + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis4));
        long currentThreadTimeMillis5 = SystemClock.currentThreadTimeMillis();
        prewedding_setupViewPagerImageTools(this.prewedding_viewPagerImageTools);
        this.prewedding_tablayoutImageTools.setupWithViewPager(this.prewedding_viewPagerImageTools);
        Log.d("XXXXXX", "Time5 " + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis5));
        long currentThreadTimeMillis6 = SystemClock.currentThreadTimeMillis();
        prewedding_setupTabIconsImageTool();
        Log.d("XXXXXX", "Time6 " + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis6));
        SystemClock.currentThreadTimeMillis();
        binding.backFragment.setOnClickListener(v -> {
            binding.itemContainFragment.setVisibility(View.GONE);
            binding.viewpagerImageTools.setVisibility(View.VISIBLE);
        });
    }

    private void prewedding_setImageTranparency() {
        this.prewedding_sbTranparencyPhoto.setMax(255);
        this.prewedding_sbTranparencyPhoto.setProgress(255);
        this.prewedding_sbTranparencyPhoto.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_imageViewMain != null) {
                    VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_imageViewMain.setImageAlpha(i);
                }
            }
        });
        this.prewedding_sbRotatePhoto.setMax(360);
        this.prewedding_sbRotatePhoto.setProgress(0);
        this.prewedding_sbRotatePhoto.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_viewMain != null) {
                    VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_viewMain.setRotation((float) i);
                }
            }
        });
    }

    private void prewedding_addPhotoColor() {
        this.prewedding_recyclerPhotoColor.setHasFixedSize(true);
        this.prewedding_recyclerPhotoColor.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        VideoMaker_PreWedding_ColorAdapter colorAdapter2 = new VideoMaker_PreWedding_ColorAdapter(this, new VideoMaker_PreWedding_ColorAdapter.ColorAdapterListener() {
            public void onColorItemSelected(int i) {
                VideoMaker_PreWedding_BitmapProcess.changeBitmapColor(VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_resourceGraphic, VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_imageViewMain, i);
            }
        });
        this.prewedding_colorAdapter = colorAdapter2;
        this.prewedding_recyclerPhotoColor.setAdapter(colorAdapter2);
        this.prewedding_btnColorPicker.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ColorPickerDialogBuilder.with(VideoMaker_PreWedding_EditPhotoActivity.this).setTitle("Select color").wheelType(ColorPickerView.WHEEL_TYPE.FLOWER).density(12).setPositiveButton((CharSequence) "OK", (ColorPickerClickListener) new ColorPickerClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i, Integer[] numArr) {
                        VideoMaker_PreWedding_BitmapProcess.changeBitmapColor(VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_resourceGraphic, VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_imageViewMain, i);
                    }
                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }).build().show();
            }
        });
    }

    @SuppressLint("WrongConstant")
    private void prewedding_setupTabIconsImageTool() {
        TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView.setText(R.string.icon_edit_1);
        textView.setTextColor(Color.parseColor("#FF8008"));
        textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_add_sticker, 0, 0);
        Objects.requireNonNull(this.prewedding_tablayoutImageTools.getTabAt(0)).setCustomView(textView);

        TextView textView2 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView2.setText(R.string.icon_edit_2);
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_overplay, 0, 0);
        Objects.requireNonNull(this.prewedding_tablayoutImageTools.getTabAt(1)).setCustomView(textView2);

        // Switch Text and Emoji positions
        TextView textView4 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView4.setText(R.string.icon_edit_3);
        textView4.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_add_text, 0, 0);
        this.prewedding_addTextTabIndex = 2;  // Moved to index 2
        Objects.requireNonNull(this.prewedding_tablayoutImageTools.getTabAt(2)).setCustomView(textView4);

        TextView textView3 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView3.setText(R.string.icon_edit_4);
        textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_emoji, 0, 0);
        Objects.requireNonNull(this.prewedding_tablayoutImageTools.getTabAt(3)).setCustomView(textView3);

        TextView textView5 = (TextView) LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        textView5.setText(R.string.icon_edit_5);
        textView5.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vb_ic_tune, 0, 0);
        Objects.requireNonNull(this.prewedding_tablayoutImageTools.getTabAt(4)).setCustomView(textView5);

        if ((getResources().getConfiguration().screenLayout & 15) == 4) {
            this.prewedding_tablayoutImageTools.setTabMode(1);
        }

        this.prewedding_tablayoutImageTools.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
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
                binding.backFragment.performClick();
            }

            @SuppressLint({"ResourceType", "ShowToast"})
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }


    private void prewedding_setupViewPagerImageTools(ViewPager viewPager) {
        VideoMaker_PreWedding_ViewPagerAdapter viewPagerAdapter = new VideoMaker_PreWedding_ViewPagerAdapter(getSupportFragmentManager());

        VideoMaker_PreWedding_StickerFragment stickerFragment = new VideoMaker_PreWedding_StickerFragment();
        viewPagerAdapter.addFrag(stickerFragment, "Sticker");
        stickerFragment.setStickerFragmentListener(this);

        VideoMaker_PreWedding_OverlaysFragment overlaysFragment = new VideoMaker_PreWedding_OverlaysFragment();
        viewPagerAdapter.addFrag(overlaysFragment, "Overlays");
        overlaysFragment.setprewedding_listener(this);

        // Swap Text and Emoji fragment positions
        VideoMaker_PreWedding_TextFragment textFragment = new VideoMaker_PreWedding_TextFragment();
        viewPagerAdapter.addFrag(textFragment, "Text");
        textFragment.setListener(this);

        VideoMaker_PreWedding_EmojiFragment emojiFragment = new VideoMaker_PreWedding_EmojiFragment();
        viewPagerAdapter.addFrag(emojiFragment, "Emoji");
        emojiFragment.setEmojiListener(this);

        VideoMaker_PreWedding_TuneFragment tuneFragment = new VideoMaker_PreWedding_TuneFragment();
        viewPagerAdapter.addFrag(tuneFragment, "Tunes");
        tuneFragment.setTuneFragmentListener(this);

        viewPager.setAdapter(viewPagerAdapter);
    }


    private void prewedding_getData() {
        Intent intent2 = getIntent();
        this.prewedding_intent = intent2;
        this.prewedding_listPhoto = intent2.getStringArrayListExtra("PHOTO");
        int intExtra = this.prewedding_intent.getIntExtra("POSITION", 0);
        this.prewedding_position = intExtra;
        if (intExtra >= this.prewedding_listPhoto.size()) {
            finish();
        } else {
            Glide.with(this)
                    .asBitmap()
                    .load(this.prewedding_listPhoto.get(this.prewedding_position))
                    .override(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL) // Đảm bảo ảnh giữ nguyên kích thước gốc
                    .fitCenter()
                    .into(new CustomTarget<Bitmap>() {
                        @Override
                        public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            prewedding_imgPhotoEditor.getSource().setImageBitmap(resource);
                            prewedding_imgPhotoEditor.getSource().setScaleType(ImageView.ScaleType.FIT_CENTER);
                        }

                        @Override
                        public void onLoadCleared(@Nullable Drawable placeholder) {
                        }
                    });

        }
    }

    private void prewedding_addControls() {
        this.prewedding_btnUndo = (ImageView) findViewById(R.id.btnUndo);
        this.prewedding_btnBack = (ImageView) findViewById(R.id.btnBackPhoto);
        this.prewedding_btnRedo = (ImageView) findViewById(R.id.btnRedo);
        this.prewedding_btnFinish = (AppCompatTextView) findViewById(R.id.btnFinishPhoto);
        this.prewedding_btnAddText = (ImageView) findViewById(R.id.btnAddText_toolbar);
        this.prewedding_rl_main_tool = (RelativeLayout) findViewById(R.id.rl_main_tool);
        this.prewedding_rl_photo_tools = (RelativeLayout) findViewById(R.id.rl_photo_tool);
        this.prewedding_rl_color_photo = (RelativeLayout) findViewById(R.id.rl_color_photo);
        this.prewedding_rlEdit = (RelativeLayout) findViewById(R.id.relativeEdit);
        this.prewedding_imgPhotoEditor = (VideoMaker_PreWedding_PhotoEditorView) findViewById(R.id.imgPhotoEditor);
        this.prewedding_viewPagerImageTools = findViewById(R.id.viewpagerImageTools);
        this.prewedding_tablayoutImageTools = findViewById(R.id.tablayoutImageTools);
        this.prewedding_progressBarLoading = (ProgressBar) findViewById(R.id.progress_circular_loading);

        this.prewedding_btnBack.setOnClickListener(this);
        this.prewedding_btnUndo.setOnClickListener(this);
        this.prewedding_btnRedo.setOnClickListener(this);
        this.prewedding_btnFinish.setOnClickListener(this);
        this.prewedding_imgPhotoEditor.setOnClickListener(this);
        this.prewedding_btnAddText.setOnClickListener(this);
        this.prewedding_recyclerPhotoColor = findViewById(R.id.recycler_color_photo);
        this.prewedding_sbTranparencyPhoto = (SeekBar) findViewById(R.id.seekbar_photo_transparency);
        this.prewedding_sbRotatePhoto = (SeekBar) findViewById(R.id.seekbar_rotate);
        this.prewedding_btnColorPicker = (VideoMaker_PreWedding_RoundFrameLayout) findViewById(R.id.btn_picker_color_photo);
    }


    @SuppressLint("ResourceType")
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.imgPhotoEditor) {
            switch (id) {
                case R.id.btnAddText_toolbar:
                    if (this.prewedding_numberAddedView < 6) {
                        this.prewedding_mPhotoEditor.addText(getString(R.string.doubletap), getResources().getColor(17170443));
                        return;
                    } else {
                        Toast.makeText(this, R.string.maxtext, Toast.LENGTH_SHORT).show();
                        return;
                    }
                case R.id.btnBackPhoto:
                    try {

                        VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.btnBackPhoto ),Contants.KEY_EDIT_IMAGE_BACK, Contants.EDIT_IMAGE);
//                        FirebaseLogAnalyze.logEvent(getApplicationContext(), Contants.EDIT_IMAGE,Contants.KEY_EDIT_IMAGE_BACK);
                        PhotoDiscardDialogV2 photoDiscardDialog = new PhotoDiscardDialogV2(VideoMaker_PreWedding_EditPhotoActivity.this);
                        Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
                        photoDiscardDialog.setCancelable(false);
                        photoDiscardDialog.show();
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                default:
                    switch (id) {
                        case R.id.btnFinishPhoto:
//                            FirebaseLogAnalyze.logEvent(getApplicationContext(), Contants.EDIT_IMAGE,Contants.KEY_EDIT_IMAGE_DONE);
                            VideoMakerApp.getAdEventTracker().logButtonClick(String.valueOf(R.id.btnFinishPhoto ),Contants.KEY_EDIT_IMAGE_DONE, Contants.EDIT_IMAGE);

                            prewedding_savePhoto();
                            return;
                        case R.id.btnRedo:
                            this.prewedding_mPhotoEditor.redo();
                            return;
                        case R.id.btnUndo:
                            this.prewedding_mPhotoEditor.undo();
                            return;
                        default:
                    }
            }
        } else if (this.prewedding_countMain == 0) {
            this.prewedding_mPhotoEditor.clearHelperBox();
            VideoMaker_PreWedding_ViewAnimation.animationView(this.prewedding_rl_main_tool);
            this.prewedding_rl_photo_tools.setVisibility(View.GONE);

            this.prewedding_countText = 0;
            this.prewedding_countMain++;
            this.prewedding_countPhoto = 0;
            this.prewedding_countOverplay = 0;
        }
    }

    public void askForPermissions() {
        // Save to app's internal storage instead of external storage
        File internalFile = new File(getFilesDir(), "edited_photo_" + System.currentTimeMillis() + ".jpg");

        try {
            internalFile.createNewFile();
            VideoMaker_PreWedding_SaveSettings build = new VideoMaker_PreWedding_SaveSettings.Builder()
                    .setClearViewsEnabled(true)
                    .setTransparencyEnabled(true)
                    .build();

            this.prewedding_mPhotoEditor.saveAsFile(internalFile.getAbsolutePath(), build, new VideoMaker_PreWedding_PhotoEditor.OnSaveListener() {
                public void onFailure(Exception exc) {
                    // Handle failure
                }

                public void onSuccess(String str) {
                    // Update the list with the new file path
                    VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_listPhoto.set(
                            VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_position,
                            internalFile.getAbsolutePath());

                    // Set the result and add the updated list to the intent
                    VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_intent.putStringArrayListExtra(
                            "AFTER",
                            VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_listPhoto);

                    VideoMaker_PreWedding_EditPhotoActivity editPhotoActivity = VideoMaker_PreWedding_EditPhotoActivity.this;
                    editPhotoActivity.setResult(115, editPhotoActivity.prewedding_intent);
                    VideoMaker_PreWedding_EditPhotoActivity.this.finish();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

// You can remove the askForPermissions() method since we're not using it anymore
// Also, you can remove the prewedding_getOutputMediaFile() method if it was only used for external storage

//    public void askForPermissions() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            File outputMediaFile = prewedding_getOutputMediaFile();
//
//            try {
//                outputMediaFile.createNewFile();
//                VideoMaker_PreWedding_SaveSettings build = new VideoMaker_PreWedding_SaveSettings.Builder().setClearViewsEnabled(true).setTransparencyEnabled(true).build();
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ? ActivityCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_IMAGES") == 0 && ActivityCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_VIDEO") == 0 && ActivityCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_AUDIO") == 0 : ActivityCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
//
//                    this.prewedding_mPhotoEditor.saveAsFile(outputMediaFile.getAbsolutePath(), build, new VideoMaker_PreWedding_PhotoEditor.OnSaveListener() {
//                        public void onFailure(Exception exc) {
//                        }
//
//                        public void onSuccess(String str) {
//                            VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_listPhoto.set(VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_position, str);
//                            VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_intent.putStringArrayListExtra("AFTER", VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_listPhoto);
//                            VideoMaker_PreWedding_EditPhotoActivity editPhotoActivity = VideoMaker_PreWedding_EditPhotoActivity.this;
//                            editPhotoActivity.setResult(115, editPhotoActivity.prewedding_intent);
//                            VideoMaker_PreWedding_EditPhotoActivity.this.finish();
//                        }
//                    });
//
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        } else {
//            File outputMediaFile = prewedding_getOutputMediaFile();
//
//            try {
//                outputMediaFile.createNewFile();
//                VideoMaker_PreWedding_SaveSettings build = new VideoMaker_PreWedding_SaveSettings.Builder().setClearViewsEnabled(true).setTransparencyEnabled(true).build();
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ? ActivityCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_IMAGES") == 0 && ActivityCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_VIDEO") == 0 && ActivityCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_AUDIO") == 0 : ActivityCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
//                    this.prewedding_mPhotoEditor.saveAsFile(outputMediaFile.getAbsolutePath(), build, new VideoMaker_PreWedding_PhotoEditor.OnSaveListener() {
//                        public void onFailure(Exception exc) {
//                        }
//
//                        public void onSuccess(String str) {
//                            VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_listPhoto.set(VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_position, str);
//                            VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_intent.putStringArrayListExtra("AFTER", VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_listPhoto);
//                            VideoMaker_PreWedding_EditPhotoActivity editPhotoActivity = VideoMaker_PreWedding_EditPhotoActivity.this;
//                            editPhotoActivity.setResult(115, editPhotoActivity.prewedding_intent);
//                            VideoMaker_PreWedding_EditPhotoActivity.this.finish();
//                        }
//                    });
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//    }

    private void prewedding_savePhoto() {

        askForPermissions();



    }


    private File prewedding_getOutputMediaFile() {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/TextPhoto");
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return new File(file.getPath() + File.separator + ("MI_" + new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date()) + ".jpg"));
    }

    public void onEditTextChangeListener(View view, String str, int i) {
        prewedding_showTextEditorFragment(str.substring(0, str.length() - 1));
    }

    private void prewedding_showTextEditorFragment(String str) {
        VideoMaker_PreWedding_TextEditorDialog textEditorDialog = new VideoMaker_PreWedding_TextEditorDialog(this, str);
        textEditorDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            public void onDismiss(DialogInterface dialogInterface) {
                View currentFocus = VideoMaker_PreWedding_EditPhotoActivity.this.getCurrentFocus();
                if (currentFocus != null) {
                    ((InputMethodManager) VideoMaker_PreWedding_EditPhotoActivity.this.getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
                if (VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_rl_main_tool != null && VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_rl_main_tool.getVisibility() == View.VISIBLE) {
                    VideoMaker_PreWedding_EditPhotoActivity.this.prewedding_tablayoutImageTools.getTabAt(prewedding_addTextTabIndex).select();
                }
            }
        });
        textEditorDialog.setTextListener(this);
        textEditorDialog.show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        VideoMakerApp.getRoasManager().sendSessionReport();
    }

    public void onClickGetEditTextChangeListener(VideoMaker_PreWedding_StrokeTextView strokeTextView, VideoMaker_PreWedding_RoundFrameLayout roundFrameLayout) {
        this.prewedding_textViewMain = strokeTextView;
        this.prewedding_border = roundFrameLayout;
    }

    public void onClickGetImageViewListener(ImageView imageView, View view) {
        this.prewedding_imageViewMain = imageView;
        this.prewedding_viewMain = view;
        if (this.prewedding_countPhoto == 0) {
            VideoMaker_PreWedding_ViewAnimation.animationView(this.prewedding_rl_photo_tools);
            this.prewedding_rl_main_tool.setVisibility(View.GONE);
            this.prewedding_rl_color_photo.setVisibility(View.GONE);
            this.prewedding_countPhoto++;
            this.prewedding_countMain = 0;
            this.prewedding_countText = 0;
            this.prewedding_countOverplay = 0;
        }
    }

    public void onAddViewListener(VideoMaker_PreWedding_ViewType viewType, int i) {
        this.prewedding_numberAddedView = i;
    }

    public void onRemoveViewListener(int i) {
        this.prewedding_numberAddedView = i;
    }

    public void onRemoveViewListener(VideoMaker_PreWedding_ViewType viewType, int i) {
        VideoMaker_PreWedding_ViewAnimation.animationView(this.prewedding_rl_main_tool);
        this.prewedding_rl_color_photo.setVisibility(View.GONE);
        this.prewedding_rl_photo_tools.setVisibility(View.GONE);
        this.prewedding_countText = 0;
        this.prewedding_countMain++;
        this.prewedding_countOverplay = 0;
        this.prewedding_countPhoto = 0;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @SuppressLint("WrongConstant")
    public void onTextAlign(int i) {
        if (i == 1) {
            this.prewedding_textViewMain.setGravity(3);
        } else if (i == 2) {
            this.prewedding_textViewMain.setGravity(17);
        } else if (i == 3) {
            this.prewedding_textViewMain.setGravity(5);
            VideoMaker_PreWedding_StrokeTextView strokeTextView = this.prewedding_textViewMain;
            strokeTextView.setTypeface(strokeTextView.getTypeface(), 2);
        }
    }

    @SuppressLint("WrongConstant")
    public void onTextStyle(int i) {
        if(this.prewedding_textViewMain == null){
            return;
        }
        switch (i) {
            case 1:
                VideoMaker_PreWedding_StrokeTextView strokeTextView = this.prewedding_textViewMain;
                strokeTextView.setTypeface(strokeTextView.getTypeface(), 3);
                this.prewedding_styleText = i;
                return;
            case 2:
                VideoMaker_PreWedding_StrokeTextView strokeTextView2 = this.prewedding_textViewMain;
                strokeTextView2.setTypeface(strokeTextView2.getTypeface(), 1);
                this.prewedding_styleText = i;
                return;
            case 3:
                VideoMaker_PreWedding_StrokeTextView strokeTextView3 = this.prewedding_textViewMain;
                strokeTextView3.setTypeface(strokeTextView3.getTypeface(), 2);
                this.prewedding_styleText = i;
                return;
            case 4:
                VideoMaker_PreWedding_StrokeTextView strokeTextView4 = this.prewedding_textViewMain;
                strokeTextView4.setTypeface(Typeface.create(strokeTextView4.getTypeface(), 0));
                this.prewedding_styleText = i;
                return;
            case 5:
                this.prewedding_textViewMain.setAllCaps(true);
                return;
            case 6:
                this.prewedding_textViewMain.setAllCaps(false);
                return;
            default:
        }
    }

    public void onTextWeight(int i) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            boolean isItalic = this.prewedding_textViewMain.getTypeface().isItalic();
            Log.e("HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH", "onTextWeight: " + i);
            this.prewedding_textViewMain.setTypeface(Typeface.create(this.prewedding_textViewMain.getTypeface(), i, isItalic));
        }
    }

    public void onTextSize(int i) {
        this.prewedding_textViewMain.setTextSize((float) i);
        Log.d("TEXTTTTT", "onTextSize " + i);
    }

    public void onTextPadding(int i) {
        this.prewedding_border.setPadding(i, i, i, i);
    }

    @SuppressLint("WrongConstant")
    public void onFontSelected(String str) {
        if(this.prewedding_textViewMain == null){
            return;
        }
        this.prewedding_textViewMain.setFontFamily(str);
        AssetManager assets = getAssets();
        Typeface createFromAsset = Typeface.createFromAsset(assets, "font/" + str);
        this.prewedding_typeface = createFromAsset;
        int i = this.prewedding_styleText;
        if (i == 1) {
            this.prewedding_textViewMain.setTypeface(createFromAsset, 3);
        } else if (i == 2) {
            this.prewedding_textViewMain.setTypeface(createFromAsset, 1);
        } else if (i == 3) {
            this.prewedding_textViewMain.setTypeface(createFromAsset, 2);
        } else if (i != 4) {
            this.prewedding_textViewMain.setTypeface(createFromAsset, 0);
        } else {
            this.prewedding_textViewMain.setTypeface(createFromAsset, 0);
        }
    }

    public void onHightLightColorSelected(int i) {
        this.prewedding_colorBackground = i;
        String format = String.format("%06X", Integer.valueOf(i & 16777215));
        VideoMaker_RoundViewDelegate delegate = this.prewedding_border.getprewedding_delegate();
        delegate.setprewedding_backgroundColor(Color.parseColor("#" + this.prewedding_opticalBackground + format));
    }

    public void onHightLightColorOpacityChangeListerner(String str) {
        String format = String.format("%06X", Integer.valueOf(this.prewedding_colorBackground & 16777215));
        this.prewedding_opticalBackground = str;
        VideoMaker_RoundViewDelegate delegate = this.prewedding_border.getprewedding_delegate();
        delegate.setprewedding_backgroundColor(Color.parseColor("#" + this.prewedding_opticalBackground + format));
    }

    public void onHighLightRadius(int i) {
        this.prewedding_border.getprewedding_delegate().setprewedding_cornerRadius(i);
    }

    public void onColorSelected(int i) {
        this.prewedding_colorTextShadow = i;
        if(this.prewedding_textViewMain != null){
            this.prewedding_textViewMain.getPaint().setShader((Shader) null);
            this.prewedding_textViewMain.setTextColor(i);
            VideoMaker_PreWedding_StrokeTextView strokeTextView = this.prewedding_textViewMain;
            strokeTextView.setTextColor(strokeTextView.getTextColors().withAlpha(this.prewedding_opticalText));
        }
    }

    public void onColorOpacityChangeListerner(int i) {
        this.prewedding_opticalText = i;
        VideoMaker_PreWedding_StrokeTextView strokeTextView = this.prewedding_textViewMain;
        strokeTextView.setTextColor(strokeTextView.getTextColors().withAlpha(i));
    }

    public void onLineHeight(int i) {
        setLineGeight(this.prewedding_textViewMain, i);
    }

    private void setLineGeight(TextView textView, int i) {
        textView.setLineSpacing((float) (dpToPixel((float) i) - textView.getPaint().getFontMetricsInt((Paint.FontMetricsInt) null)), 1.0f);
    }

    public int dpToPixel(float f) {
        return (int) (f * (((float) getResources().getDisplayMetrics().densityDpi) / 160.0f));
    }

    public void onSpacingLetter(float f) {
        this.prewedding_textViewMain.setLetterSpacing(f);
    }

    public void onStrokeColorSelected(int i) {
        this.prewedding_colorStroke = i;
        this.prewedding_textViewMain.prewedding_setStrokeColor(i);
    }

    public void onStrokeWidthChangeListener(int i) {
        this.prewedding_widthStroke = i;
        this.prewedding_textViewMain.prewedding_setStrokeWidth(i);
    }

    public void onDyShadowChangeListener(int i) {
        this.rY = i;
        this.prewedding_textViewMain.prewedding_setStrokeWidth(0);
        float f = (float) i;
        this.prewedding_textViewMain.setShadowLayer((float) this.prewedding_Radius, f, f, this.prewedding_colorTextShadow);
    }

    public void onRadiusChangeListener(int i) {
        this.prewedding_Radius = i;
        this.prewedding_textViewMain.prewedding_setStrokeWidth(0);
        int i2 = this.rY;
        this.prewedding_textViewMain.setShadowLayer((float) this.prewedding_Radius, (float) i2, (float) i2, this.prewedding_colorTextShadow);
    }

    public void onShadowColorSelected(int i) {
        this.prewedding_colorTextShadow = i;
        this.prewedding_textViewMain.prewedding_setStrokeWidth(0);
        int i2 = this.rY;
        this.prewedding_textViewMain.setShadowLayer((float) this.prewedding_Radius, (float) i2, (float) i2, this.prewedding_colorTextShadow);
    }

    public void onEmojiClick(String str) {
        if (this.prewedding_numberAddedView < 16) {
            this.prewedding_mPhotoEditor.addEmoji(str);
        } else {
            Toast.makeText(this, R.string.max_item, Toast.LENGTH_SHORT).show();
        }
    }

    public void onStickerFragmentClick(Bitmap bitmap) {
        if (this.prewedding_numberAddedView < 16) {
            this.prewedding_mPhotoEditor.addImage(bitmap);
        } else {
            Toast.makeText(this, R.string.max_item, Toast.LENGTH_SHORT).show();
        }
    }

    public void onOverplayClick(Bitmap bitmap) {
        int i;
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            i2 = (int) ((300.0f / ((float) width)) * ((float) height));
            i = (int) 300.0f;
        } else {
            i = (int) ((300.0f / ((float) height)) * ((float) width));
            i2 = (int) 300.0f;
        }
        if (this.prewedding_numberAddedView < 16) {
            this.prewedding_mPhotoEditor.addImage2(Bitmap.createScaledBitmap(bitmap, i, i2, false));
        } else {
            Toast.makeText(this, R.string.max_item, Toast.LENGTH_SHORT).show();
        }
    }

    private void replaceFragment(int pos) {
        binding.itemContainFragment.setVisibility(View.VISIBLE);
        binding.viewpagerImageTools.setVisibility(View.GONE);
        OverlayEditTextFragment overlayEditTextFragment = OverlayEditTextFragment.newInstance(pos);
        overlayEditTextFragment.setOverlayListener(this);
        getSupportFragmentManager().beginTransaction().replace(R.id.containFragment, overlayEditTextFragment).commitAllowingStateLoss();
    }

    public void onPhrases() {
        replaceFragment(0);
    }

    public void onFood() {
        replaceFragment(1);
    }

    public void onLove() {
        replaceFragment(2);
    }

    public void onChristmas() {
        replaceFragment(3);
    }

    public void onSayings() {
        replaceFragment(4);
    }

    public void onSummer() {
        replaceFragment(5);
    }

    public void onWinter() {
        replaceFragment(6);
    }

    public void onTravel() {
        replaceFragment(7);
    }

    public void onMotivation() {
        replaceFragment(8);
    }

    public void onBrightnessChosse(int i) {
        this.prewedding_brightnessFinal = i;
        this.prewedding_imgPhotoEditor.getSource().setColorFilter(ColorFilterGenerator.prewedding_adjustColor(this.prewedding_brightnessFinal, this.prewedding_saturationFinal, this.prewedding_constrantFinal, this.prewedding_hueFinal));
    }

    public void onConstrastChosse(int i) {
        this.prewedding_constrantFinal = i;
        this.prewedding_imgPhotoEditor.getSource().setColorFilter(ColorFilterGenerator.prewedding_adjustColor(this.prewedding_brightnessFinal, this.prewedding_saturationFinal, this.prewedding_constrantFinal, this.prewedding_hueFinal));
    }

    public void onHueChosee(int i) {
        this.prewedding_hueFinal = i;
        this.prewedding_imgPhotoEditor.getSource().setColorFilter(ColorFilterGenerator.prewedding_adjustColor(this.prewedding_brightnessFinal, this.prewedding_saturationFinal, this.prewedding_constrantFinal, this.prewedding_hueFinal));
    }

    public void onSaturationChosse(int i) {
        this.prewedding_saturationFinal = i;
        this.prewedding_imgPhotoEditor.getSource().setColorFilter(ColorFilterGenerator.prewedding_adjustColor(this.prewedding_brightnessFinal, this.prewedding_saturationFinal, this.prewedding_constrantFinal, this.prewedding_hueFinal));
    }

    public void onClickGetBitmapOverlay(Bitmap bitmap) {
        this.prewedding_resourceGraphic = bitmap;
    }

    public void onClickGetGraphicViewListener(ImageView imageView, View view, View view2) {
        this.prewedding_imageViewMain = imageView;
        this.prewedding_imageClose = view2;
        this.prewedding_viewMain = view;
        if (this.prewedding_countOverplay == 0) {
            VideoMaker_PreWedding_ViewAnimation.animationView(this.prewedding_rl_photo_tools);
            this.prewedding_rl_main_tool.setVisibility(View.GONE);
            this.prewedding_rl_color_photo.setVisibility(View.VISIBLE);
            this.prewedding_countPhoto = 0;
            this.prewedding_countOverplay++;
            this.prewedding_countMain = 0;
            this.prewedding_countText = 0;
        }
    }

    public void onAdded(VideoMaker_PreWedding_StrokeTextView strokeTextView, VideoMaker_PreWedding_RoundFrameLayout roundFrameLayout) {
        this.prewedding_textViewMain = strokeTextView;
        this.prewedding_border = roundFrameLayout;
    }

    public void onText(String str) {
        this.prewedding_textViewMain.setText(str);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.IMAGE_EDIT_BANNER).isOn()) {
            adRequestTime = SystemClock.elapsedRealtime();
            new BannerAdManager().loadBannerAds(this, this, binding.bannerAds, getString(R.string.image_edit_banner), new AdLoad_BannerCallback() {
                @Override
                public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                    VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"banner",logAdRequested.getAdType(),currentScreen);

                }

                @Override
                public void onClick(@NonNull String s, @NonNull AdView adView, @NonNull AdData.LogAdClick logAdClick) {
                    VideoMakerApp.getRoasManager().addAdImpression("click");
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
                    VideoMakerApp.getRoasManager().addAdRevenue("banner",logAdRevenue.getRevenue());

                    VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"banner",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);

                }

                @Override
                public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                    VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"banner",logAdLoaded.getAdType(),currentScreen);

//                    analyticsHelper.logAdLoaded(s,"Banner",loadTime,true);
                }

                @Override
                public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                    VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"banner",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());

                }
            });
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.IMAGE_EDIT_BANNER).isOn()) {
            binding.itemAds.removeAllViews();
        }
    }
    @Override
    public void onChangeToTextFragment() {
        this.prewedding_viewPagerImageTools.setCurrentItem(this.prewedding_addTextTabIndex);
    }

}
