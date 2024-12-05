package com.slideshow.maker.Activitie;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.slideshow.video.render.GLTextureView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.triple.photo.video.maker.R;

public class ResultActivity extends AppCompatActivity {
    private FrameLayout btnBack; // Khai báo FrameLayout cho nút back

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        // Tìm kiếm FrameLayout btnBack trong layout
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }
    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}