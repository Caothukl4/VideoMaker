package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;


import com.google.android.exoplayer2.util.MimeTypes;
import com.slideshow.maker.Util;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.VideoAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model.FileModel;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model.SpinnerModel;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model.VideoModel;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicList;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityChooseVideoBinding;
import com.zhihu.matisse.internal.entity.Album;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;


public class ChooseVideo_For_Editor_Activity extends AppCompatActivity {
    ArrayAdapter<String> adapter;
    ActivityChooseVideoBinding binding;
    Dialog progressDailog;
    VideoAdapter videoAdapter;
    public static ArrayList<VideoModel> al_videoFiles = new ArrayList<>();
    public static int VIDEOPICKREQUEST = 113;
    List<String> spinnerArray = new ArrayList();
    ArrayList<FileModel> filesListModels = new ArrayList<>();
    List<SpinnerModel> spinnerModelList = new ArrayList();
    ArrayList<String> bucketsID = new ArrayList<>();

    public static void blackIconStatusBar(Activity activity, int i) {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(67108864);
        activity.getWindow().getDecorView().setSystemUiVisibility(4);
        activity.getWindow().getDecorView().setSystemUiVisibility(8192);
        activity.getWindow().setStatusBarColor(ContextCompat.getColor(activity, i));
    }

    public static void copyFile(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read > 0) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                fileInputStream.close();
                fileOutputStream.close();
                return;
            }
        }
    }

    public static String getPath(Context context, Uri uri) {
        Uri uri2 = null;
        if (!(Build.VERSION.SDK_INT >= 19) || !DocumentsContract.isDocumentUri(context, uri)) {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                if (isGooglePhotosUri(uri)) {
                    return uri.getLastPathSegment();
                }
                return getDataColumn(context, uri, null, null);
            } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        } else if (isExternalStorageDocument(uri)) {
            String[] split = DocumentsContract.getDocumentId(uri).split(":");
            if ("primary".equalsIgnoreCase(split[0])) {
                return Environment.getExternalStorageDirectory() + "/" + split[1];
            }
        } else if (isDownloadsDocument(uri)) {
            return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
        } else {
            if (isMediaDocument(uri)) {
                String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                String str = split2[0];
                if (Util.TAG_IMAGE.equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if (MimeTypes.BASE_TYPE_VIDEO.equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if (MimeTypes.BASE_TYPE_AUDIO.equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return getDataColumn(context, uri2, "_id=?", new String[]{split2[1]});
            }
        }
        return null;
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(query.getColumnIndexOrThrow("_data"));
                        if (query != null) {
                            query.close();
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
        return str;
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static boolean isVideoFile(Context context, String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, Uri.fromFile(new File(str)));
            return "yes".equals(mediaMetadataRetriever.extractMetadata(17));
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isVideoFile(String str) {
        try {
            String guessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
            if (guessContentTypeFromName == null) {
                return false;
            }
            if (guessContentTypeFromName.startsWith(MimeTypes.BASE_TYPE_VIDEO)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            Log.d("Exception", "" + e);
            return false;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Dialog dialog = this.progressDailog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    
    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityChooseVideoBinding inflate = ActivityChooseVideoBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        setSupportActionBar(this.binding.toolbar);

//        AdAdmob adAdmob = new AdAdmob( this);
//        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);



        this.spinnerArray.add(Album.ALBUM_NAME_ALL);
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this, (int) R.layout.spinner_item_view, this.spinnerArray);
        this.adapter = arrayAdapter;
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.binding.directoryListSpinner.setAdapter((SpinnerAdapter) this.adapter);
        al_videoFiles.clear();
        Dialog dialog = new Dialog(this);
        this.progressDailog = dialog;
        dialog.setContentView(R.layout.progress_loading);
        this.videoAdapter = new VideoAdapter(this, this.filesListModels, this.progressDailog);
        this.binding.videolistRv.setLayoutManager(new GridLayoutManager(this, 3));
        this.binding.videolistRv.setHasFixedSize(true);
        this.binding.videolistRv.setAdapter(this.videoAdapter);
        this.binding.directoryListSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                if (i == 0) {
                    ChooseVideo_For_Editor_Activity.this.getVideoFolders(Environment.getExternalStorageDirectory().getAbsolutePath());
                } else {
                    ChooseVideo_For_Editor_Activity chooseVideo_For_Editor_Activity = ChooseVideo_For_Editor_Activity.this;
                    chooseVideo_For_Editor_Activity.getVideoFolders(chooseVideo_For_Editor_Activity.spinnerModelList.get(i - 1).getFolderPath());
                }
                ChooseVideo_For_Editor_Activity.this.videoAdapter.notifyDataSetChanged();
                ChooseVideo_For_Editor_Activity.this.binding.videolistRv.scheduleLayoutAnimation();
            }
        });
        this.binding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChooseVideo_For_Editor_Activity.this.finish();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_choose_video, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_gallery) {
            return super.onOptionsItemSelected(menuItem);
        }
        chooseVideo();
        return true;
    }

    private void chooseVideo() {
        this.progressDailog.show();
        Intent intent = new Intent();
        intent.setType("video/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        startActivityForResult(Intent.createChooser(intent, "Select Video"), VIDEOPICKREQUEST);
    }

    
    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == VIDEOPICKREQUEST) {
            Uri data = intent.getData();
            if (Uri.EMPTY.equals(data) || !isVideoFile(getApplicationContext(), getPath(getApplicationContext(), data))) {
                Toast.makeText(this, "Video may be corrupted!", Toast.LENGTH_SHORT).show();
                return;
            }
            String path = getPath(this, data);
            File file = new File(getFilesDir().getAbsolutePath() + "/" + getResources().getString(R.string.app_dir_name) + "/.temp/");
            if (!file.exists()) {
                file.mkdirs();
            }
            String substring = path.substring(path.lastIndexOf("/") + 1);
            File file2 = new File(path);
            String str = getFilesDir().getAbsolutePath() + "/" + getResources().getString(R.string.app_dir_name) + "/.temp/" + substring;
            try {
                copyFile(file2, new File(str));
            } catch (IOException e) {
                e.printStackTrace();
            }
            MusicList.musicFinal.clear();
            Intent intent2 = new Intent(this, VideoEditActivity.class);
            intent2.putExtra("uri", str);
            startActivity(intent2);
        }
    }

    public ArrayList<VideoModel> getVideoFolders(String str) {
        al_videoFiles.clear();
        this.filesListModels.clear();
        Cursor query = getApplicationContext().getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "bucket_id", "_display_name", "bucket_display_name", "duration"}, "_data like ? ", new String[]{"%" + str + "%"}, "date_added DESC");
        int columnIndexOrThrow = query.getColumnIndexOrThrow("_data");
        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("bucket_id");
        int columnIndexOrThrow3 = query.getColumnIndexOrThrow("bucket_display_name");
        int columnIndexOrThrow4 = query.getColumnIndexOrThrow("duration");
        int columnIndexOrThrow5 = query.getColumnIndexOrThrow("_display_name");
        while (query.moveToNext()) {
            String string = query.getString(columnIndexOrThrow);
            if (!this.bucketsID.contains(query.getString(columnIndexOrThrow2))) {
                SpinnerModel spinnerModel = new SpinnerModel();
                Log.d("HelloCheckTest", "" + query.getString(columnIndexOrThrow3));
                spinnerModel.setFolderName(query.getString(columnIndexOrThrow3));
                spinnerModel.setFolderPath(new File(query.getString(columnIndexOrThrow)).getParent());
                if (query.getString(columnIndexOrThrow3) != null) {
                    this.spinnerModelList.add(spinnerModel);
                    this.bucketsID.add(query.getString(columnIndexOrThrow2));
                }
            }
            if (isVideoFile(string) && query.getLong(columnIndexOrThrow4) != 0) {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(string);
                VideoModel videoModel = new VideoModel();
                videoModel.setStr_folder(query.getString(columnIndexOrThrow3));
                videoModel.setAl_vieoPath(arrayList);
                videoModel.setDuration(query.getLong(columnIndexOrThrow4));
                videoModel.setBucketId(query.getString(columnIndexOrThrow2));
                videoModel.setNameFile(query.getString(columnIndexOrThrow5));
                videoModel.setVideo(true);
                al_videoFiles.add(videoModel);
            }
        }
        this.spinnerArray.clear();
        this.spinnerArray.add(Album.ALBUM_NAME_ALL);
        for (int i = 0; i < this.spinnerModelList.size(); i++) {
            Log.d("CheckTestHello", "" + this.spinnerModelList.get(i).getFolderName());
            this.spinnerArray.add(this.spinnerModelList.get(i).getFolderName());
        }
        if (al_videoFiles.size() == 0) {
            this.binding.videolistRv.setVisibility(View.GONE);
            this.binding.emptyView.setVisibility(View.VISIBLE);
        } else {
            this.binding.videolistRv.setVisibility(View.VISIBLE);
            this.binding.emptyView.setVisibility(View.GONE);
        }
        for (int i2 = 0; i2 < al_videoFiles.size(); i2++) {
            for (int i3 = 0; i3 < al_videoFiles.get(i2).getAl_videoPath().size(); i3++) {
                FileModel fileModel = new FileModel();
                fileModel.setPath(al_videoFiles.get(i2).getAl_videoPath().get(i3));
                if (al_videoFiles.get(i2).isVideo()) {
                    fileModel.setDuration(al_videoFiles.get(i2).getDuration());
                } else {
                    fileModel.setDuration(0);
                }
                fileModel.setName(al_videoFiles.get(i2).getNameFile());
                fileModel.setVideo(al_videoFiles.get(i2).isVideo());
                this.filesListModels.add(fileModel);
            }
        }
        this.adapter.notifyDataSetChanged();
        return al_videoFiles;
    }
}
