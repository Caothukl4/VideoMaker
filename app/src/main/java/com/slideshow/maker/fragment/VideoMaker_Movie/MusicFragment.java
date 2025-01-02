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
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.slideshow.maker.adaper.ButtonAdapter;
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
                RecyclerView recyclerView = dialogView.findViewById(R.id.recyclerViewHorizontal);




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
                List<String> buttonTexts = Arrays.asList("All","Trending", "Love", "Birthday", "New Year","Chills","Ceremony");
                // Khởi tạo Adapter và truyền callback
                ButtonAdapter adapter = new ButtonAdapter(buttonTexts, position -> {
                    prewedding_adapter.updateData(position); // Cập nhật dữ liệu của music adapter.
                    music_recycler_view.scrollToPosition(0);
                });
                recyclerView.setAdapter(adapter);
// Sử dụng LinearLayoutManager với hướng ngang
                LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
                recyclerView.setLayoutManager(layoutManager);
                prewedding_adapter.updateData(0); // Cập nhật dữ liệu của music adapter.
                music_recycler_view.scrollToPosition(0);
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

    ArrayList prewedding_arrayList = new ArrayList();

    @SuppressLint("WrongConstant")
    private void prewedding_setRecyclerMusic() {
        this.prewedding_recyclerMusic.setHasFixedSize(true);
        this.prewedding_recyclerMusic.setLayoutManager(new LinearLayoutManager(getActivity(),RecyclerView.VERTICAL, false));
        prewedding_arrayList = new ArrayList();
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth1, "NONE","DEF",0));

// TRENDING
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Something cute","TRENDING",27));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Cute Song","TRENDING",28));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Please Please Please","TRENDING",29));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Look What You Made Me Do","TRENDING",30));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Look What You Made Me Do 2","TRENDING",31));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Espresso","TRENDING",32));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Die With A Smile","TRENDING",33));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Build a B","TRENDING",34));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Bird of Feather","TRENDING",35));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "APT","TRENDING",36));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "APT2","TRENDING",37));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "We cant be friends","TRENDING",38));
//new song
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Shinning","CEREMONY",13));

        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Winner","CEREMONY",14));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Award","CEREMONY",15));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Celebrate","CEREMONY",16));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Your time","CEREMONY",17));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Moment","CEREMONY",18));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Champion","CEREMONY",19));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Happy","CEREMONY",20));
// BIRTHDAY
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Your day","BIRTHDAY",21));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Happy Birthday","BIRTHDAY",22));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Let's celebrate","BIRTHDAY",23));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "It's your birthday","BIRTHDAY",24));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Happy Birthday to you","BIRTHDAY",25));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Birthday Song","BIRTHDAY",26));

//An do
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth1, "Love","DEF",1));
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth2, "Happy","DEF",2));
        prewedding_arrayList.add(new MusicType(R.drawable.avb_bg_birth3, "TRAVEL","DEF",3));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_bg_birth4, "SUMMER","DEF",4));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_love, "LOVE","DEF",5));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_friendship, "FRIEND","DEF",6));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_christmas, "CHRISTMAS","DEF",7));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_positive, "POSITIVE","DEF",8));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_movie, "MOVIE","DEF",9));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_beach, "BEACH","DEF",10));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_summer, "SUMMER","DEF",11));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_travel, "TRAVEL","DEF",12));
//        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "HAPPY","DEF",13));

// NEWYEAR
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Most beautiful time of the year","NEWYEAR",39));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "New Begin","NEWYEAR",40));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "New Year's Day","NEWYEAR",41));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Happy New Year","NEWYEAR",42));

// CHILLS
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Chill song","CHILLS",43));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Night","CHILLS",44));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Sunny","CHILLS",45));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Lofi","CHILLS",46));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Rainy day","CHILLS",47));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "On a date","CHILLS",48));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Glass","CHILLS",49));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Cute Song","CHILLS",50));

// LOVE
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Too Sweet","LOVE",51));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Sweet but Psycho","LOVE",52));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Die With A Smile","LOVE",53));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "Bird of Feather","LOVE",54));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "At My Worst","LOVE",55));
        prewedding_arrayList.add(new MusicType(R.drawable.vb_happy, "At My Worst2","LOVE",56));



        MusicAdapter musicAdapter = new MusicAdapter(prewedding_arrayList, getActivity(), new MusicAdapter.MusicAdapterListener() {
            public void onMusicSelected(int i) {
                if (MusicFragment.this.prewedding_listener != null) {
                    MusicFragment.this.prewedding_btnMyMusicCheck.setImageResource(0);
                    var selectedMusic = (MusicType) prewedding_arrayList.get(i);
                    MusicFragment.this.prewedding_listener.onTypeMusic(selectedMusic.getPos());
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
