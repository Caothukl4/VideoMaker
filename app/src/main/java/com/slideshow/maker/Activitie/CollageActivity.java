package com.slideshow.maker.Activitie;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.adaper.LayoutSelectorAdapter;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.dialog.PhotoDiscardDialogV2;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.fragment.CollageFragment;
import com.slideshow.maker.layer.Collage;
import com.triple.photo.video.maker.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CollageActivity extends AppCompatActivity {

    private RecyclerView layoutSelector;
    private FrameLayout collageContainer;

    TextView btnFinish;
    ImageView btnBack;

    TextView tittletxt;
    private List<Bitmap> selectedBitmaps = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collage);
        layoutSelector = findViewById(R.id.layoutSelectorRecycler);
        collageContainer = findViewById(R.id.collageContainer);

        if (layoutSelector == null) {
            return;
        }

        if (collageContainer == null) {
            return;
        }
        ImageView imageView = (ImageView) findViewById(R.id.btnBack);
        this.btnBack = imageView;
        TextView imageView2 = (TextView) findViewById(R.id.btnFinish);
        this.btnFinish = imageView2;
        imageView2.setText(R.string.export);
        TextView textView = (TextView) findViewById(R.id.selected_album);
        this.tittletxt = textView;
        textView.setText(getString(R.string.collage));

        btnFinish.setOnClickListener(v -> saveCollageImage());
        btnBack.setOnClickListener(v -> goBack());


        loadBitmaps();
        initLayoutSelector();
    }


    private void loadBitmaps() {
        Log.d("CollageActivity", "loadBitmaps() started");

        Intent intent = getIntent();
        int imageCount = intent.getIntExtra("image_count", 0);

        if (imageCount <= 0) {
            Toast.makeText(this, "No images received! Count: " + imageCount, Toast.LENGTH_LONG).show();
            return;
        }

        selectedBitmaps.clear();

        for (int i = 0; i < imageCount; i++) {
            String imagePath = intent.getStringExtra("image_path_" + i);

            if (imagePath != null) {
                Bitmap bitmap = BitmapFactory.decodeFile(imagePath);
                Bitmap scaledBitmap = loadScaledBitmap(bitmap, 1000, 1000);
                if (scaledBitmap != null) {
                    selectedBitmaps.add(scaledBitmap);
                }
            }
        }
        if (selectedBitmaps.isEmpty()) {
            Toast.makeText(this, "Failed to decode all images!", Toast.LENGTH_LONG).show();
        }
    }


    private void saveCollageImage() {
        collageContainer.post(() -> {
            try {
                Bitmap bitmap = Bitmap.createBitmap(
                        collageContainer.getWidth(),
                        collageContainer.getHeight(),
                        Bitmap.Config.ARGB_8888
                );

                Canvas canvas = new Canvas(bitmap);
                collageContainer.draw(canvas);

                String fileName = "collage_" + System.currentTimeMillis() + ".png";

                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
                    contentValues.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
                    contentValues.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/MyCollages");

                    ContentResolver resolver = getContentResolver();
                    Uri imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);

                    if (imageUri != null) {
                        OutputStream outputStream = resolver.openOutputStream(imageUri);
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                        outputStream.close();

                        Toast.makeText(this, "Collage saved successfully", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(this, HomeActivityV2.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(this, "Failed to save collage!", Toast.LENGTH_LONG).show();
                    }

                } else {
                    File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES + "/MyCollages");
                    if (!directory.exists()) directory.mkdirs();

                    File imageFile = new File(directory, fileName);
                    FileOutputStream outputStream = new FileOutputStream(imageFile);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                    outputStream.close();

                    sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(imageFile)));

                    Toast.makeText(this, "Collage saved successfully" , Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(this, HomeActivityV2.class);
                    startActivity(intent);
                }

            } catch (Exception e) {
                Toast.makeText(this, "Error saving collage", Toast.LENGTH_LONG).show();
                e.printStackTrace();
            }
        });
    }


    private Bitmap loadScaledBitmap(Bitmap bitmap, int maxWidth, int maxHeight) {
        if (bitmap == null) return null;

        int width = bitmap.getWidth();
        int height = bitmap.getHeight();

        if (width <= maxWidth && height <= maxHeight) {
            return bitmap;
        }

        float scaleWidth = (float) maxWidth / width;
        float scaleHeight = (float) maxHeight / height;
        float scale = Math.min(scaleWidth, scaleHeight);

        int newWidth = Math.round(width * scale);
        int newHeight = Math.round(height * scale);

        Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true);

        if (scaledBitmap != bitmap) {
            bitmap.recycle();
        }

        return scaledBitmap;
    }

    private void initLayoutSelector() {

        int numImages = selectedBitmaps.size();


        if (numImages <= 0) {
            numImages = 2;
        }
        if (Collage.collageIconArray == null) {
            Toast.makeText(this, "Error: collageIconArray is null!", Toast.LENGTH_LONG).show();
            return;
        }

        if (numImages > Collage.collageIconArray.length) {
            Toast.makeText(this, "Error", Toast.LENGTH_LONG).show();
            return;
        }

        int[] layoutThumbnails = Collage.collageIconArray[numImages - 1];

        if (layoutThumbnails == null || layoutThumbnails.length == 0) {
            Toast.makeText(this, "No layout thumbnails found!", Toast.LENGTH_LONG).show();
            return;
        }

        RecyclerView recyclerView = findViewById(R.id.layoutSelectorRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        LayoutSelectorAdapter adapter = new LayoutSelectorAdapter(layoutThumbnails, layoutIndex -> {
            renderLayoutForSelectedImages(layoutIndex, selectedBitmaps);
        });
        recyclerView.setAdapter(adapter);


        collageContainer.post(() -> {
            Log.d("CollageDebug", "collageContainer size: w=" + collageContainer.getWidth() + ", h=" + collageContainer.getHeight());
            renderLayoutForSelectedImages(0, selectedBitmaps);
        });


    }

    private void renderLayoutForSelectedImages(int layoutIndex, List<Bitmap> images) {
        collageContainer.post(() -> {
            collageContainer.removeAllViews();

            int layoutWidth = collageContainer.getWidth();
            int layoutHeight = collageContainer.getHeight();

            Log.d("CollageDebug", "collageContainer đo xong: width=" + layoutWidth + ", height=" + layoutHeight);

            if (layoutWidth <= 0 || layoutHeight <= 0) {
                return;
            }

            int numImages = images.size();
            int collageType = layoutIndex + 1;

            try {
                Collage collage = Collage.CreateCollage(numImages, layoutWidth, layoutHeight, false);

                if (collage == null) {
                    Toast.makeText(this, "Cannot create collage!", Toast.LENGTH_LONG).show();
                    return;
                }

                collage.setBitmaps(images);

                View collageView = collage.getLayout(this, layoutIndex);

                if (collageView != null) {

//                    collageView.setScaleX(0.9f);
//                    collageView.setScaleY(0.9f);

                    FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                            FrameLayout.LayoutParams.WRAP_CONTENT,
                            FrameLayout.LayoutParams.WRAP_CONTENT
                    );
                    params.gravity = Gravity.CENTER;

                    collageContainer.addView(collageView, params);
                } else {
                    Toast.makeText(this, "Cannot create collage!", Toast.LENGTH_LONG).show();
                }

            } catch (Exception e) {
                Toast.makeText(this,"Error", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void deleteTemporaryImages() {
        Intent intent = getIntent();
        int imageCount = intent.getIntExtra("image_count", 0);
        for (int i = 0; i < imageCount; i++) {
            String path = intent.getStringExtra("image_path_" + i);
            if (path != null) {
                File file = new File(path);
                if (file.exists()) {
                    boolean deleted = file.delete();
                }
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (selectedBitmaps != null) {
            for (Bitmap bitmap : selectedBitmaps) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            selectedBitmaps.clear();
        }
        deleteTemporaryImages();
    }

    public void goBack() {
        PhotoDiscardDialogV2 photoDiscardDialog = new PhotoDiscardDialogV2(CollageActivity.this);
        Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
        photoDiscardDialog.setCancelable(false);
        photoDiscardDialog.show();
    }
}