package com.slideshow.maker.Activitie;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.slideshow.maker.fragment.VideoMaker_Movie.FilterFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.MusicFragment;
import com.slideshow.maker.fragment.VideoMaker_Movie.RatioFragment;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker.VideoMaker_PreWedding_StickerFragment;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FormatTextFragmentListener;
import com.triple.photo.video.maker.R;

public class EditorActivity extends AppCompatActivity implements MusicFragment.MusicFragmentListener, VideoMaker_PreWedding_FormatTextFragmentListener, RatioFragment.RatioFragmentListener, FilterFragment.FilterFragmentListener, VideoMaker_PreWedding_StickerFragment

        .StickerFragmentListener, View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editor);
    }

    @Override
    public void onClick(View view) {

    }

    @Override
    public void onMyMusic() {

    }

    @Override
    public void onMusicSelected(String name, String path) {

    }

    @Override
    public void onTypeMusic(int i) {

    }

    @Override
    public void onMusicFragmentInteraction() {

    }

    @Override
    public void onTextAlign(int i) {

    }

    @Override
    public void onTextPadding(int i) {

    }

    @Override
    public void onTextSize(int i) {

    }

    @Override
    public void onTextStyle(int i) {

    }

    @Override
    public void onRatio(int i) {

    }

    @Override
    public void onFilter(FilterItem filterItem) {

    }

    @Override
    public void onStickerFragmentClick(Bitmap bitmap) {

    }
}