package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.adaper.MusicAdapter;
import com.slideshow.maker.model.MusicType;

public class MusicFragment extends Fragment {

    public MusicAdapter prewedding_adapter;
    private CardView prewedding_btnMyMusic;
    public ImageView prewedding_btnMyMusicCheck;
    public MusicFragmentListener prewedding_listener;
    private RecyclerView prewedding_recyclerMusic;
    private CardView prewedding_currentMusic;
    private TextView prewedding_currentMusicName;
    private CardView prewedding_btnDefaultMusic;
    private LinearLayout prewedding_musicList;
    private AlertDialog prewedding_select_music_dialog;

    public interface MusicFragmentListener {
        void onMyMusic();

        void onTypeMusic(int i);
    }

    public void prewedding_setMusicFragmentListener(MusicFragmentListener musicFragmentListener) {
        this.prewedding_listener = musicFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_music, viewGroup, false);
        this.prewedding_btnMyMusic = (CardView) inflate.findViewById(R.id.btnMyMusic);
        this.prewedding_btnMyMusicCheck = (ImageView) inflate.findViewById(R.id.imgUnChecked);
        this.prewedding_btnDefaultMusic = (CardView) inflate.findViewById(R.id.btnDefaultMusic);
        this.prewedding_currentMusic = (CardView) inflate.findViewById(R.id.currentMusic);
        this.prewedding_currentMusicName = (TextView) inflate.findViewById(R.id.currentMusicName);
        prewedding_recyclerMusic = inflate.findViewById(R.id.recyclerMusic);
        prewedding_setRecyclerMusic();
        this.prewedding_btnDefaultMusic.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), android.R.style.Theme_DeviceDefault_NoActionBar_Fullscreen);
                View dialogView = getLayoutInflater().inflate(R.layout.recycler_view_musics, null);
                builder.setView(dialogView);
                RecyclerView music_recycler_view = dialogView.findViewById(R.id.music_recyler_view);
                music_recycler_view.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.VERTICAL, false));
                music_recycler_view.setAdapter(prewedding_adapter);
                LinearLayout music_dialog_bar = dialogView.findViewById(R.id.music_dialog_bar);
                ImageView close_music_dialog_btn = music_dialog_bar.findViewById(R.id.close_music_dialog_btn);
                AlertDialog dialog = builder.create();
                dialog.show();

                DisplayMetrics displayMetrics = new DisplayMetrics();
                getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int screenHeight = displayMetrics.heightPixels;
                int dialogHeight = (int) (screenHeight * 0.7);

                dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, dialogHeight);
                dialog.getWindow().setGravity(Gravity.BOTTOM);

                prewedding_select_music_dialog = dialog;
                close_music_dialog_btn.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
            }
        });

        this.prewedding_btnMyMusic.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (MusicFragment.this.prewedding_listener != null) {
                    MusicFragment.this.prewedding_listener.onMyMusic();
                    MusicFragment.this.prewedding_adapter.setRowSelected(-1);
                    MusicFragment.this.prewedding_adapter.notifyDataSetChanged();
                    MusicFragment.this.prewedding_btnMyMusicCheck.setImageResource(R.drawable.vb_ic_music_check_shape);
                    return;
                }
                Toast.makeText(MusicFragment.this.getActivity(), MusicFragment.this.getString(R.string.try_again), Toast.LENGTH_SHORT).show();
            }
        });
        return inflate;
    }


    @SuppressLint("WrongConstant")
    private void prewedding_setRecyclerMusic() {
        this.prewedding_recyclerMusic.setHasFixedSize(true);
        this.prewedding_recyclerMusic.setLayoutManager(new LinearLayoutManager(getActivity(),RecyclerView.VERTICAL, false));
        ArrayList prewedding_arrayList = new ArrayList();
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth1, "Love"));
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth2, "Happy"));
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth3, "TRAVEL"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_bg_birth4, "SUMMER"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_love, "LOVE"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_friendship, "FRIEND"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_christmas, "CHRISTMAS"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_positive, "POSITIVE"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_movie, "MOVIE"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_beach, "BEACH"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_summer, "SUMMER"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_travel, "TRAVEL"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "HAPPY"));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "NEWSONG"));
        MusicAdapter musicAdapter = new MusicAdapter(prewedding_arrayList, getActivity(), new MusicAdapter.MusicAdapterListener() {
            public void onMusicSelected(int i) {
                if (MusicFragment.this.prewedding_listener != null) {
                    MusicFragment.this.prewedding_listener.onTypeMusic(i);
                    MusicFragment.this.prewedding_btnMyMusicCheck.setImageResource(0);
                    var selectedMusic = (MusicType) prewedding_arrayList.get(i);
                    MusicFragment.this.prewedding_currentMusicName.setText(selectedMusic.getNameMusic());
                    MusicFragment.this.prewedding_select_music_dialog.dismiss();
                    return;
                }
                Toast.makeText(MusicFragment.this.getActivity(), MusicFragment.this.getString(R.string.try_again), 0).show();
            }
        });

        this.prewedding_adapter = musicAdapter;
        this.prewedding_recyclerMusic.setAdapter(musicAdapter);
    }

}
