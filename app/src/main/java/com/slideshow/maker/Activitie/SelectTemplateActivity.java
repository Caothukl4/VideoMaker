package com.slideshow.maker.Activitie;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.slideshow.maker.dialog.PhotoDiscardDialog;
import com.slideshow.maker.features.home.HomeActivityV2;
import com.slideshow.maker.fragment.VideoMaker_Movie.TemplateFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.MyProjectFragment;
import com.triple.photo.video.maker.R;

import java.util.Objects;


public class SelectTemplateActivity extends AppCompatActivity {

    ImageView buttonDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_template);

//        findViewById(R.id.btn_back).setOnClickListener(v -> HomeActivityV2);
        findViewById(R.id.btn_back).setOnClickListener(v -> {
            onBackPressed();
//            finish(); // Optional: nếu bạn muốn đóng TemplateActivity luôn
        });

        buttonDelete = findViewById(R.id.btn_delete);
        buttonDelete.setVisibility(View.GONE);

        if (savedInstanceState == null) {
            loadFragment(new TemplateFragment());
        }

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int itemId = item.getItemId();
            if (itemId == R.id.menu_template) {
                selectedFragment = new TemplateFragment();
                buttonDelete.setVisibility(View.GONE);
            } else if (itemId == R.id.menu_my_project) {
                selectedFragment = new MyProjectFragment();
                buttonDelete.setVisibility(View.VISIBLE);
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
            PhotoDiscardDialog photoDiscardDialog = new PhotoDiscardDialog(SelectTemplateActivity.this);
            Objects.requireNonNull(photoDiscardDialog.getWindow()).setBackgroundDrawable(new ColorDrawable(0));
            photoDiscardDialog.setCancelable(false);
            photoDiscardDialog.show();
    }
}
