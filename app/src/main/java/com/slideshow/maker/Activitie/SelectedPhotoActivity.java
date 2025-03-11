package com.slideshow.maker.Activitie;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.InterAdManager;
import com.library.ads.code.admanager_livedata_reloadImprove.InterAdManager_preloadLiveData;
import com.slideshow.maker.adaper.PhotoAdapter;
import com.slideshow.maker.ads.natip.NativeVideoCreationView;
import com.slideshow.maker.analyze.AnalyticsHelper;
import com.slideshow.maker.analyze.FirebaseLogAnalyze;
import com.slideshow.maker.base.BaseActivity;
import com.slideshow.maker.base.viewmodel.NoneViewModel;
import com.slideshow.maker.dialog.LoadingDialogAppV2;
import com.slideshow.maker.dialog.PhotoDiscardDialogV2;
import com.slideshow.maker.features.photo.ListPhotoActivity;
import com.slideshow.maker.helper.ImagePickerHelper;
import com.slideshow.maker.helper.JvmContextProvider;
import com.slideshow.maker.helper.JvmImagePickerCallback;
import com.slideshow.maker.listener.itemClickListener;
import com.slideshow.maker.model.VideoMaker_Photo;
import com.slideshow.maker.remote.FbRemoteConfig;
import com.slideshow.maker.utils.Contants;
import com.slideshow.maker.viewsvideo.VideoMaker_RoundRectView;
import com.slideshow.videomaker.activity.VideoMaker_PreWedding_EditPhotoActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.h6ah4i.android.widget.advrecyclerview.draggable.RecyclerViewDragDropManager;
import com.slideshow.maker.imagepickerlib.model.Image;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePicker;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePickerLauncher;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivitySelectedPhotoBinding;
import com.zhihu.matisse.Matisse;

import java.io.File;
import java.util.ArrayList;
import java.util.Objects;

import kotlin.Unit;


public class SelectedPhotoActivity extends BaseActivity<ActivitySelectedPhotoBinding, NoneViewModel> implements View.OnClickListener {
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

    /*private void initImagePicker() {
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == Activity.RESULT_OK) {
                Intent data = result.getData();
                if (data != null) {
                    ArrayList<Image> imageList = ImagePickerHelper;
                    if (!imageList.isEmpty()) {
                        ImagePickerHelper.handleReceiveImage(
                                SelectedPhotoActivity.class,
                                imageList,
                                SelectedPhotoActivity.this
                        );
                    }
                }
            }
        });
    }*/
    private NativeVideoCreationView nativeProgress;

    private AppCompatImageView prewedding_btnAddMore;
    private AppCompatImageView prewedding_btnEditPhoto;
    private int prewedding_countAd = 1;
    private RecyclerViewDragDropManager prewedding_dragMgr;
    private DrawerLayout prewedding_drawerLayout;
    public ImageView prewedding_imgPhoto;

    public ArrayList<VideoMaker_Photo> prewedding_listPhoto = new ArrayList<>();
    private VideoMaker_RoundRectView prewedding_llHolderRecyclerView;
    private AnalyticsHelper analyticsHelper;
    public String prewedding_pathSelected;
    private VideoMaker_Photo prewedding_photo1;

    public PhotoAdapter prewedding_photoAdapter;

    private ArrayList<String> prewedding_photos = null;

    public VideoMaker_Photo prewedding_photoselected;

    public int prewedding_positionSelected = 0;
    private int countImageShowAds = 0;
    private RecyclerView prewedding_recyclerPhoto;
    private ArrayList<String> prewedding_selectedPhotos = new ArrayList<>();
    private final ArrayList<String> prewedding_sendPhotos = new ArrayList<>();
    private Uri prewedding_uriSelected = null;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getBinding().getRoot());
        clickEdit = 0;
        analyticsHelper=AnalyticsHelper.getInstance(this);
        PhotoDiscardDialogV2.preLoad(this);
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            public void uncaughtException(Thread thread, Throwable th) {
                Log.e("EXCEPTION_IN_THREAD", thread.getName() + " : " + th.getMessage());
            }
        });
        prewedding_addControls();
        prewedding_addRecyclerView();
        initDataPhotos();
        findViewById(R.id.back).setOnClickListener(v -> {
//            FirebaseLogAnalyze.logEvent(getApplicationContext(), Contants.SELECT_IMAGE,Contants.KEY_SELECT_IMAGE_CLICK_BACK);
            PhotoDiscardDialogV2 photoDiscardDialog = new PhotoDiscardDialogV2(SelectedPhotoActivity.this);
            Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
            photoDiscardDialog.setCancelable(false);
            photoDiscardDialog.show();
//            finish();
        });

        findViewById(R.id.btnNext).setOnClickListener(v -> {
//            FirebaseLogAnalyze.logEvent(getApplicationContext(), Contants.SELECT_IMAGE,Contants.KEY_SELECT_IMAGE_NEXT);
            show_popUp_before_OnScreen();
            //
        });

    }

    private void show_popUp_before_OnScreen() {
        LoadingDialogAppV2 loadingDialogAppV2 = new LoadingDialogAppV2(this, this::prewedding_createMovie);
        loadingDialogAppV2.show();
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            loadingDialogAppV2.dismiss();
            prewedding_createMovie();
            // Chuyển sang màn hình khác hoặc thực hiện hành động tiếp theo
        }, 3000);
    }

    private void prewedding_addRecyclerView() {
        this.prewedding_recyclerPhoto = findViewById(R.id.recyclerPhoto);
        RecyclerViewDragDropManager recyclerViewDragDropManager = new RecyclerViewDragDropManager();
        this.prewedding_dragMgr = recyclerViewDragDropManager;
        recyclerViewDragDropManager.setInitiateOnMove(false);
        this.prewedding_dragMgr.setInitiateOnLongPress(true);
        this.prewedding_recyclerPhoto.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        PhotoAdapter photoAdapter2 = new PhotoAdapter(this.prewedding_listPhoto, this, new itemClickListener() {
            public void onItemClick(View view, int i) {

                SelectedPhotoActivity.this.prewedding_positionSelected = i;
                SelectedPhotoActivity selectedPhotoActivity = SelectedPhotoActivity.this;
                selectedPhotoActivity.prewedding_photoselected = (VideoMaker_Photo) selectedPhotoActivity.prewedding_listPhoto.get(i);
                SelectedPhotoActivity selectedPhotoActivity2 = SelectedPhotoActivity.this;
                selectedPhotoActivity2.prewedding_pathSelected = selectedPhotoActivity2.prewedding_photoselected.paths;
                RequestOptions requestOptions = new RequestOptions();
                ((requestOptions.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
                Glide.with(SelectedPhotoActivity.this).load(SelectedPhotoActivity.this.prewedding_photoselected.paths).apply((BaseRequestOptions<?>) requestOptions).thumbnail(0.1f).into(SelectedPhotoActivity.this.prewedding_imgPhoto);


//                //AdsManager.INSTANCE.loadInterstitialAdPickImg();
//                if(AdsManager.INSTANCE.getLoadInterstitialAdPickImg() != null ){
//                    AdMobManage.getInstance().showAdsPopup(AdsManager.INSTANCE.getLoadInterstitialAdPickImg(), () -> {
//                        AdsManager.INSTANCE.setLoadInterstitialAdPickImg(null);
//                        SelectedPhotoActivity.this.prewedding_positionSelected = i;
//                        SelectedPhotoActivity selectedPhotoActivity = SelectedPhotoActivity.this;
//                        selectedPhotoActivity.prewedding_photoselected = (VideoMaker_Photo) selectedPhotoActivity.prewedding_listPhoto.get(i);
//                        SelectedPhotoActivity selectedPhotoActivity2 = SelectedPhotoActivity.this;
//                        selectedPhotoActivity2.prewedding_pathSelected = selectedPhotoActivity2.prewedding_photoselected.paths;
//                        RequestOptions requestOptions = new RequestOptions();
//                        ((requestOptions.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
//                        Glide.with(SelectedPhotoActivity.this).load(SelectedPhotoActivity.this.prewedding_photoselected.paths).apply((BaseRequestOptions<?>) requestOptions).thumbnail(0.1f).into(SelectedPhotoActivity.this.prewedding_imgPhoto);
//                    });}
//                else{
//                    SelectedPhotoActivity.this.prewedding_positionSelected = i;
//                    SelectedPhotoActivity selectedPhotoActivity = SelectedPhotoActivity.this;
//                    selectedPhotoActivity.prewedding_photoselected = (VideoMaker_Photo) selectedPhotoActivity.prewedding_listPhoto.get(i);
//                    SelectedPhotoActivity selectedPhotoActivity2 = SelectedPhotoActivity.this;
//                    selectedPhotoActivity2.prewedding_pathSelected = selectedPhotoActivity2.prewedding_photoselected.paths;
//                    RequestOptions requestOptions = new RequestOptions();
//                    ((requestOptions.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
//                    Glide.with(SelectedPhotoActivity.this).load(SelectedPhotoActivity.this.prewedding_photoselected.paths).apply((BaseRequestOptions<?>) requestOptions).thumbnail(0.1f).into(SelectedPhotoActivity.this.prewedding_imgPhoto);
//
//                }

            }

            public void onItemDeleteClick(View view, int i) {
                SelectedPhotoActivity.this.prewedding_listPhoto.remove(i);
                SelectedPhotoActivity.this.prewedding_photoAdapter.notifyDataSetChanged();
            }
        });
        this.prewedding_photoAdapter = photoAdapter2;
        photoAdapter2.setHasStableIds(true);
        this.prewedding_recyclerPhoto.setAdapter(this.prewedding_dragMgr.createWrappedAdapter(this.prewedding_photoAdapter));
        this.prewedding_dragMgr.attachRecyclerView(this.prewedding_recyclerPhoto);
    }

    private void prewedding_addControls() {
        this.prewedding_llHolderRecyclerView = (VideoMaker_RoundRectView) findViewById(R.id.llRecyclerView);
        this.prewedding_btnEditPhoto = (AppCompatImageView) findViewById(R.id.btnEditPhoto);
        this.prewedding_btnAddMore = (AppCompatImageView) findViewById(R.id.photo_add_float);
        this.prewedding_imgPhoto = (ImageView) findViewById(R.id.imageViewPhoto);
        this.prewedding_btnAddMore.setOnClickListener(this);
        this.prewedding_btnEditPhoto.setOnClickListener(this);
    }


    @SuppressLint("RestrictedApi")
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && intent != null && i == 100) {
            this.prewedding_selectedPhotos.clear();
            ArrayList<String> arrayList = (ArrayList) Matisse.obtainPathResult(intent);
            this.prewedding_selectedPhotos = arrayList;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (intent != null) {
                    this.prewedding_llHolderRecyclerView.setVisibility(View.VISIBLE);
                    this.prewedding_btnAddMore.setVisibility(View.VISIBLE);
                    this.prewedding_btnEditPhoto.setVisibility(View.VISIBLE);
                }
                for (int i3 = 0; i3 < this.prewedding_selectedPhotos.size(); i3++) {
                    this.prewedding_listPhoto.add(new VideoMaker_Photo((long) i3, this.prewedding_selectedPhotos.get(i3)));
                }
                this.prewedding_photo1 = this.prewedding_listPhoto.get(0);
                this.prewedding_uriSelected = Uri.fromFile(new File(this.prewedding_photo1.paths));
                RequestOptions requestOptions = new RequestOptions();
                ((RequestOptions) ((RequestOptions) requestOptions.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
                Glide.with((FragmentActivity) this).load(this.prewedding_uriSelected).apply((BaseRequestOptions<?>) requestOptions).thumbnail(0.1f).into(this.prewedding_imgPhoto);
                this.prewedding_photoAdapter.notifyDataSetChanged();
            }
        }
        if (i == 113 && i2 == 115) {
            this.prewedding_photos = intent.getStringArrayListExtra("AFTER");
            this.prewedding_selectedPhotos.clear();
            this.prewedding_sendPhotos.clear();
            this.prewedding_listPhoto.clear();
            ArrayList<String> arrayList2 = this.prewedding_photos;
            if (arrayList2 != null) {
                this.prewedding_selectedPhotos.addAll(arrayList2);
                for (int i4 = 0; i4 < this.prewedding_selectedPhotos.size(); i4++) {
                    this.prewedding_listPhoto.add(new VideoMaker_Photo((long) i4, this.prewedding_selectedPhotos.get(i4)));
                }
            }
            this.prewedding_photo1 = this.prewedding_listPhoto.get(0);
            this.prewedding_uriSelected = Uri.fromFile(new File(this.prewedding_photo1.paths));
            RequestOptions requestOptions2 = new RequestOptions();
            ((RequestOptions) ((RequestOptions) requestOptions2.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
            Glide.with((FragmentActivity) this).load(this.prewedding_uriSelected).apply((BaseRequestOptions<?>) requestOptions2).thumbnail(0.1f).into(this.prewedding_imgPhoto);
        }
    }

    private void handleOnActivityResult(ArrayList<Image> imageList) {
        this.prewedding_selectedPhotos.clear();
//        ArrayList<String> arrayList = (ArrayList) Matisse.obtainPathResult(intent);
        ArrayList<String> arrayList = new ArrayList<>(ImagePickerHelper.asListOfString(this, imageList));
        this.prewedding_selectedPhotos = arrayList;
        if (arrayList != null && !arrayList.isEmpty()) {
//            if (intent != null) {
            this.prewedding_llHolderRecyclerView.setVisibility(View.VISIBLE);
            this.prewedding_btnAddMore.setVisibility(View.VISIBLE);
            this.prewedding_btnEditPhoto.setVisibility(View.VISIBLE);
//            }
            for (int i3 = 0; i3 < this.prewedding_selectedPhotos.size(); i3++) {
                this.prewedding_listPhoto.add(new VideoMaker_Photo((long) i3, this.prewedding_selectedPhotos.get(i3)));
            }
            this.prewedding_photo1 = this.prewedding_listPhoto.get(0);
            this.prewedding_uriSelected = Uri.fromFile(new File(this.prewedding_photo1.paths));
            RequestOptions requestOptions = new RequestOptions();
            ((RequestOptions) ((RequestOptions) requestOptions.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
            Glide.with((FragmentActivity) this).load(this.prewedding_uriSelected).apply((BaseRequestOptions<?>) requestOptions).thumbnail(0.1f).into(this.prewedding_imgPhoto);
            this.prewedding_photoAdapter.notifyDataSetChanged();
        }
    }

    private void initDataPhotos() {
        this.prewedding_selectedPhotos.clear();
        ArrayList<String> arrayList = getIntent().getStringArrayListExtra(ListPhotoActivity.class.getName());
        this.prewedding_selectedPhotos = arrayList;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.prewedding_llHolderRecyclerView.setVisibility(View.VISIBLE);
            this.prewedding_btnAddMore.setVisibility(View.VISIBLE);
            this.prewedding_btnEditPhoto.setVisibility(View.VISIBLE);
            for (int i3 = 0; i3 < this.prewedding_selectedPhotos.size(); i3++) {
                this.prewedding_listPhoto.add(new VideoMaker_Photo((long) i3, this.prewedding_selectedPhotos.get(i3)));
            }
            this.prewedding_photo1 = this.prewedding_listPhoto.get(0);
            this.prewedding_uriSelected = Uri.fromFile(new File(this.prewedding_photo1.paths));
            RequestOptions requestOptions = new RequestOptions();
            ((RequestOptions) ((RequestOptions) requestOptions.centerCrop()).placeholder((int) R.drawable.vb_picker_ic_photo_black_48dp)).error((int) R.drawable.vb_picker_ic_broken_image_black_48dp);
            Glide.with((FragmentActivity) this).load(this.prewedding_uriSelected).apply((BaseRequestOptions<?>) requestOptions).thumbnail(0.1f).into(this.prewedding_imgPhoto);
            this.prewedding_photoAdapter.notifyDataSetChanged();
        }
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnEditPhoto:
//                FirebaseLogAnalyze.logEvent(getApplicationContext(), Contants.SELECT_IMAGE,Contants.KEY_SELECT_IMAGE_EDIT);
                prewedding_gotoPhotoEditor();
                return;

            case R.id.photo_add_float:
                prewedding_addPhoto();
                return;
            default:
        }
    }

    private void prewedding_createMovie() {
        runOnUiThread(new Runnable() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void run() {
//                loadingDialogApp = new LoadingDialogApp();
//                loadingDialogApp.show(getSupportFragmentManager(), LoadingDialogApp.class.getName());

                new Handler().postDelayed(() -> {
                    SelectedPhotoActivity.this.prewedding_countAd++;

                    // Cập nhật danh sách ảnh đã chọn
                    SelectedPhotoActivity.this.prewedding_sendPhotos.clear();
                    for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
                        SelectedPhotoActivity.this.prewedding_sendPhotos.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
                    }

                    // Kiểm tra số lượng ảnh trước khi thông báo
                    if (SelectedPhotoActivity.this.prewedding_sendPhotos.size() < 3) {

                        Toast.makeText(SelectedPhotoActivity.this, getString(R.string.more_than_3_photos), Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Chỉ cập nhật adapter nếu đủ ảnh
                    prewedding_photoAdapter.notifyDataSetChanged();
//
//                    PopupManage.getInstance().countInterSelectPhotoClick = PopupManage.getInstance().countInterSelectPhotoClick + 1;
//
//                    if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SELECT_IMAGE_INTER).isOn()){
//                        ArrayList<String> adIds = new ArrayList<>();
//                        adIds.add(getString(R.string.selected_image_inter));
//                        new InterAdManager(SelectedPhotoActivity.this,adIds,new AdLoad_InterstitialCallback(){
//
//                            @Override
//                            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull InterstitialAd interstitialAd) {
//
//                            }
//
//                            @Override
//                            public void onAdLoaded() {
//
//                            }
//
//                            @Override
//                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//
//                            }
//                        }).showAd(SelectedPhotoActivity.this, new AdShow_InterstitialCallback() {
//                            @Override
//                            public void onAdShowed() {
//
//                            }
//
//                            @Override
//                            public void onAdImpression() {
//
//                            }
//
//                            @Override
//                            public void onAdFailedToShow(@NonNull AdError adError) {
//                                gotoMovieActivity();
//
//                            }
//
//                            @Override
//                            public void onAdDismissed() {
//                                gotoMovieActivity();
//
//                            }
//
//                            @Override
//                            public void onAdClicked() {
//
//                            }
//                        });
//
//                    }else{
                    gotoMovieActivity();
//                    }


//                    if (PopupManage.getInstance().checkShowSelectPhotoClick()) {
//                        AdMobManage.getInstance().showAdsPopup(AdsManager.INSTANCE.getInterstitialAdSelectPhoto(), () -> {
////                            gotoResultActivity();
//                        });
//                    } else {
//                        gotoMovieActivity();
////                        gotoResultActivity();
//
//                    }
//
//                    if (loadingDialogApp != null && loadingDialogApp.isVisible()) {
//                        loadingDialogApp.dismiss(); // Đảm bảo rằng dialog được đóng
//                    }

                }, 10L);
            }

        });

    }

    private void gotoMovieActivity() {
        Intent intent = new Intent(SelectedPhotoActivity.this, MovieActivity.class);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("PHOTO", prewedding_sendPhotos);
        intent.putExtras(bundle);
        startActivity(intent);
        //finish();
    }

    private void gotoResultActivity() {
        Intent intent = new Intent(SelectedPhotoActivity.this, ResultActivity.class);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("PHOTO", prewedding_sendPhotos);
        intent.putExtras(bundle);
        startActivity(intent);
        //finish();
    }


    private void prewedding_addPhoto() {
        ImagePickerHelper.pick(
                SelectedPhotoActivity.this,
                launcher
        );
//        finish();
    }

    public void onPostResume() {
        super.onPostResume();
    }


    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }


    public void onStop() {

        super.onStop();
    }

    private int clickEdit = 0;

    public void prewedding_gotoPhotoEditor() {
        runOnUiThread(() -> {

            if (!FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.EDIT_IMAGE_INTER).isOn() || clickEdit > 0) {
                ArrayList<String> arrayList = new ArrayList<String>();
                for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
                    arrayList.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
                }
                new Handler().postDelayed(() -> {
                    Intent intent = new Intent(SelectedPhotoActivity.this, VideoMaker_PreWedding_EditPhotoActivity.class);
                    intent.putStringArrayListExtra("PHOTO", arrayList);
                    intent.putExtra("POSITION", SelectedPhotoActivity.this.prewedding_positionSelected);
                    if (SelectedPhotoActivity.this.prewedding_positionSelected < arrayList.size()) {

                        startActivityForResult(intent, 113);
                    }
                }, 10L);
                return;
            }
            ;
            clickEdit = 1;

            ArrayList<String> adIds = new ArrayList<>();
            adIds.add(getString(R.string.edit_image_inter));

            //interads1
            InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                    this, getString(R.string.edit_image_inter), new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                            analyticsHelper.logAdClick(logAdClick);
                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                            analyticsHelper.logAdClosed(logAdClosed);

                            ArrayList<String> arrayList = new ArrayList<String>();
                            for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
                                arrayList.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
                            }
                            new Handler().postDelayed(() -> {
                                Intent intent = new Intent(SelectedPhotoActivity.this, VideoMaker_PreWedding_EditPhotoActivity.class);
                                intent.putStringArrayListExtra("PHOTO", arrayList);
                                intent.putExtra("POSITION", SelectedPhotoActivity.this.prewedding_positionSelected);
                                if (SelectedPhotoActivity.this.prewedding_positionSelected < arrayList.size()) {

                                    startActivityForResult(intent, 113);
                                }
                            }, 10L);
                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            analyticsHelper.logAdShowFailure(logAdShowFailure);
                            ArrayList<String> arrayList = new ArrayList<String>();
                            for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
                                arrayList.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
                            }
                            new Handler().postDelayed(() -> {
                                Intent intent = new Intent(SelectedPhotoActivity.this, VideoMaker_PreWedding_EditPhotoActivity.class);
                                intent.putStringArrayListExtra("PHOTO", arrayList);
                                intent.putExtra("POSITION", SelectedPhotoActivity.this.prewedding_positionSelected);
                                if (SelectedPhotoActivity.this.prewedding_positionSelected < arrayList.size()) {

                                    startActivityForResult(intent, 113);
                                }
                            }, 10L);
                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                            analyticsHelper.logAdImpression(logAdImpression);

                        }

                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }
                    },true
            );
//            new InterAdManager(this, adIds, new AdLoad_InterstitialCallback() {
//
//                @Override
//                public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
//                    analyticsHelper.logAdRequested(logAdRequested);
//                }
//
//                @Override
//                public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull InterstitialAd interstitialAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
//                    analyticsHelper.logAdRevenue(logAdRevenue);
//                }
//
//                @Override
//                public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
//                    analyticsHelper.logAdLoaded(logAdLoaded);
//
//                }
//
//                @Override
//                public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
//                    analyticsHelper.logAdLoadFailure(logAdLoadFailure);
//
//                }
//
//
//
//            }).showPreloadedAd(this, new AdShow_InterstitialCallback() {
//
//                @Override
//                public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
//                    analyticsHelper.logAdImpression(logAdImpression);
//                }
//
//                @Override
//                public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
//                    analyticsHelper.logAdShowFailure(logAdShowFailure);
//                    ArrayList<String> arrayList = new ArrayList<String>();
//                    for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
//                        arrayList.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
//                    }
//                    new Handler().postDelayed(() -> {
//                        Intent intent = new Intent(SelectedPhotoActivity.this, VideoMaker_PreWedding_EditPhotoActivity.class);
//                        intent.putStringArrayListExtra("PHOTO", arrayList);
//                        intent.putExtra("POSITION", SelectedPhotoActivity.this.prewedding_positionSelected);
//                        if (SelectedPhotoActivity.this.prewedding_positionSelected < arrayList.size()) {
//
//                            startActivityForResult(intent, 113);
//                        }
//                    }, 10L);
//                }
//
//                @Override
//                public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
//                    analyticsHelper.logAdClosed(logAdClosed);
//
//                    ArrayList<String> arrayList = new ArrayList<String>();
//                    for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
//                        arrayList.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
//                    }
//                    new Handler().postDelayed(() -> {
//                        Intent intent = new Intent(SelectedPhotoActivity.this, VideoMaker_PreWedding_EditPhotoActivity.class);
//                        intent.putStringArrayListExtra("PHOTO", arrayList);
//                        intent.putExtra("POSITION", SelectedPhotoActivity.this.prewedding_positionSelected);
//                        if (SelectedPhotoActivity.this.prewedding_positionSelected < arrayList.size()) {
//
//                            startActivityForResult(intent, 113);
//                        }
//                    }, 10L);
//                }
//
//                @Override
//                public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//                    analyticsHelper.logAdClick(logAdClick);
//                }
//
//                @Override
//                public void onAdShowed(@NonNull String s) {
//
//                }
//
//
//
//
//
//            },true);


        });

    }


    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
//        if (!FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.Se).isOn()) {

        getBinding().itemAds.removeAllViews();
//        }
    }


    @Override
    protected void onResume() {
        super.onResume();

        // Load ads if the photo arrangement feature is enabled
//        if (FbRemoteConfig.getRemoteConfig().isNativeArrangePhoto()) {
//            try {
//                getBinding().bannerCollapView.loadAd(true);
//            } catch (Exception e) {
//                Log.e("AdsDebug", "Error loading Native Arrange Photo Ad: " + e.getMessage());
//            }
//        }
//
//        // Load ads if the banner feature is enabled
//        if (FbRemoteConfig.getRemoteConfig().isBanner()) {
//            try {
//                getBinding().bannerCollapView.loadAd(true);
//            } catch (Exception e) {
//                Log.e("AdsDebug", "Error loading Banner Ad: " + e.getMessage());
//            }
//        }
//
//        // Load the progress ad if the banner is visible
//        if (nativeProgress != null && getBinding().bannerCollapView.getVisibility() == View.VISIBLE) {
//            try {
//                nativeProgress.loadAd();
//            } catch (Exception e) {
//                Log.e("AdsDebug", "Error loading Native Progress Ad: " + e.getMessage());
//            }
//        }

        // Handle collapsing or expanding the banner
//        if (shouldCollapseBanner()) {
//            collapseBanner();
//        } else {
//            expandBanner();
//        }
    }

    // Method to collapse the banner with an animation
//    private void collapseBanner() {
//        // Kiểm tra xem banner đã hiển thị chưa
//        if (getBinding().bannerCollapView.getVisibility() == View.VISIBLE) {
//            getBinding().bannerCollapView.animate()
//                    .translationY(getBinding().bannerCollapView.getHeight()) // Đưa banner lên trên
//                    .setDuration(300) // Thời gian animation
//                    .withEndAction(() -> {
//                        getBinding().bannerCollapView.setVisibility(View.GONE); // Ẩn banner
//                    })
//                    .start();
//        } else {
//            Log.d("AdsDebug", "Banner is already hidden, skipping collapse.");
//        }
//    }

    // Method to expand the banner with an animation
//    private void expandBanner() {
//        // Đặt banner xuất hiện và bắt đầu animation từ vị trí ngoài màn hình
//        getBinding().bannerCollapView.setVisibility(View.VISIBLE);
//        getBinding().bannerCollapView.setTranslationY(getBinding().bannerCollapView.getHeight()); // Đưa banner xuống ngoài màn hình
//        getBinding().bannerCollapView.animate()
//                .translationY(0) // Đưa về vị trí ban đầu
//                .setDuration(300) // Thời gian animation
//                .start();
//    }
    // Method to determine if the banner should collapse
    private boolean shouldCollapseBanner() {
        boolean isBannerEnabled = FbRemoteConfig.getRemoteConfig().isBanner();
        Log.d("AdsDebug", "Should collapse banner: " + !isBannerEnabled);
        return !isBannerEnabled;
    }


    @Override
    public void initData() {

    }

    @Override
    public void initListener() {

    }

    @Override
    public void initView() {

    }
}
