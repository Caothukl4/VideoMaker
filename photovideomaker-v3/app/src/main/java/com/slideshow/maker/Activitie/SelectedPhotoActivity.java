package com.slideshow.maker.Activitie;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.adaper.PhotoAdapter;
import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.AdsManager;
import com.slideshow.maker.ads.popup.PopupManage;
import com.slideshow.maker.base.BaseActivity;
import com.slideshow.maker.base.viewmodel.NoneViewModel;
import com.slideshow.maker.dialog.LoadingDialogApp;
import com.slideshow.maker.features.photo.ListPhotoActivity;
import com.slideshow.maker.helper.ImagePickerHelper;
import com.slideshow.maker.helper.JvmContextProvider;
import com.slideshow.maker.helper.JvmImagePickerCallback;
import com.slideshow.maker.listener.itemClickListener;
import com.slideshow.maker.model.VideoMaker_Photo;
import com.slideshow.maker.remote.FbRemoteConfig;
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

    private AppCompatImageView prewedding_btnAddMore;
    private AppCompatImageView prewedding_btnEditPhoto;
    private int prewedding_countAd = 1;
    private RecyclerViewDragDropManager prewedding_dragMgr;
    private DrawerLayout prewedding_drawerLayout;
    public ImageView prewedding_imgPhoto;

    public ArrayList<VideoMaker_Photo> prewedding_listPhoto = new ArrayList<>();
    private VideoMaker_RoundRectView prewedding_llHolderRecyclerView;

    public String prewedding_pathSelected;
    private VideoMaker_Photo prewedding_photo1;

    public PhotoAdapter prewedding_photoAdapter;

    private LoadingDialogApp loadingDialogApp  ;
    private ArrayList<String> prewedding_photos = null;

    public VideoMaker_Photo prewedding_photoselected;

    public int prewedding_positionSelected = 0;
    private RecyclerView prewedding_recyclerPhoto;
    private ArrayList<String> prewedding_selectedPhotos = new ArrayList<>();
    private final ArrayList<String> prewedding_sendPhotos = new ArrayList<>();
    private Uri prewedding_uriSelected = null;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getBinding().getRoot());

//        AdAdmob adAdmob = new AdAdmob(this);
//        adAdmob.FullscreenAd(this);
//        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);

        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            public void uncaughtException(Thread thread, Throwable th) {
                Log.e("EXCEPTION_IN_THREAD", thread.getName() + " : " + th.getMessage());
            }
        });
        prewedding_addControls();
        prewedding_addRecyclerView();
        initDataPhotos();
        findViewById(R.id.back).setOnClickListener(v -> {
            finish();
        });

        findViewById(R.id.btnNext).setOnClickListener(v -> {
            prewedding_createMovie();
        });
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
                prewedding_gotoPhotoEditor();
                return;
//            case R.id.movie_add:
//                prewedding_addPhoto();
//                return;
//            case R.id.movie_add_float:
//
//                ProgressDialog progressDialog2 = new ProgressDialog(SelectedPhotoActivity.this);
//                SelectedPhotoActivity.this.prewedding_progressDialog = progressDialog2;
//                progressDialog2.setMessage(getString(R.string.com_facebook_loading));
//                SelectedPhotoActivity.this.prewedding_progressDialog.setCanceledOnTouchOutside(false);
//                SelectedPhotoActivity.this.prewedding_progressDialog.show();
//                SelectedPhotoActivity.this.prewedding_countAd++;
//                SelectedPhotoActivity.this.prewedding_photoAdapter.notifyDataSetChanged();
//                SelectedPhotoActivity.this.prewedding_sendPhotos.clear();
//                for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
//                    SelectedPhotoActivity.this.prewedding_sendPhotos.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
//                }
//                prewedding_createMovie();
//
//                return;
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
                loadingDialogApp = new LoadingDialogApp();
                loadingDialogApp.show(getSupportFragmentManager(), LoadingDialogApp.class.getName());
                new Handler().postDelayed(() -> {
                    SelectedPhotoActivity.this.prewedding_countAd++;
                    SelectedPhotoActivity.this.prewedding_photoAdapter.notifyDataSetChanged();
                    SelectedPhotoActivity.this.prewedding_sendPhotos.clear();
                    for (int i = 0; i < SelectedPhotoActivity.this.prewedding_listPhoto.size(); i++) {
                        SelectedPhotoActivity.this.prewedding_sendPhotos.add(SelectedPhotoActivity.this.prewedding_listPhoto.get(i).paths);
                    }
                    prewedding_photoAdapter.notifyDataSetChanged();
                    if (prewedding_sendPhotos.size() < 3) {
                        if (loadingDialogApp != null && loadingDialogApp.isVisible()) {
                            loadingDialogApp.dismiss();
                        }
                        Toast.makeText(SelectedPhotoActivity.this, getString(R.string.more_than_3_photos), Toast.LENGTH_SHORT).show();
                        return;
                    }
                    PopupManage.getInstance().countInterSelectPhotoClick = PopupManage.getInstance().countInterSelectPhotoClick + 1;
                    if (PopupManage.getInstance().checkShowSelectPhotoClick()) {
                        AdMobManage.getInstance().showAdsPopup(AdsManager.INSTANCE.getInterstitialAdSelectPhoto(), () -> {
                            gotoMovieActivity();
                        });
                    } else {
                        gotoMovieActivity();
                    }
                },300L);
            }
        });

    }

    private void gotoMovieActivity() {
        Intent intent = new Intent(SelectedPhotoActivity.this, MovieActivity.class);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("PHOTO", prewedding_sendPhotos);
        intent.putExtras(bundle);
        startActivity(intent);
        finish();
    }


    private void prewedding_addPhoto() {
//        Intent intent = new Intent(this, ListPhotoActivity.class);
//        intent.putExtra(ListPhotoActivity.class.getName(), true);
//        Matisse.from(SelectedPhotoActivity.this).choose(MimeType.ofImage(), false).showSingleMediaType(true).theme(R.style.Matisse_Dracula).countable(true).maxSelectable(30).restrictOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED).thumbnailScale(0.85f).imageEngine(new GlideEngine()).showPreview(false).forResult(intent, 100);
        ImagePickerHelper.pick(
                SelectedPhotoActivity.this,
                launcher
        );
    }

    private void prewedding_addPhoto1() {
//        Matisse.from(SelectedPhotoActivity.this).choose(MimeType.ofImage(), false).showSingleMediaType(true).theme(R.style.Matisse_Dracula).countable(true).maxSelectable(30).restrictOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED).thumbnailScale(0.85f).imageEngine(new GlideEngine()).showPreview(false).forResult(100);
//        ImagePickerHelper.pick(
//                SelectedPhotoActivity.this,
//                null,
//                launcher
//        );
    }

    public void onPostResume() {
        super.onPostResume();
    }


    public void onDestroy() {
        super.onDestroy();
        Runtime.getRuntime().gc();
    }


    public void onStop() {
        if (loadingDialogApp != null && loadingDialogApp.isVisible()) {
            loadingDialogApp.dismiss();
        }
        super.onStop();
    }


    public void prewedding_gotoPhotoEditor() {
        runOnUiThread(() -> {
            loadingDialogApp = new LoadingDialogApp();
            loadingDialogApp.show(getSupportFragmentManager(), LoadingDialogApp.class.getName());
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
            }, 500L);
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!FbRemoteConfig.getRemoteConfig().isNativeArrangePhoto()) {
            getBinding().itemAds.removeAllViews();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (FbRemoteConfig.getRemoteConfig().isNativeArrangePhoto()) {
            getBinding().bannerNative.loadAds();
        }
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
