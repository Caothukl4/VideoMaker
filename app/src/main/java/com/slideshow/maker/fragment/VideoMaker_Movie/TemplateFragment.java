package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slideshow.maker.adaper.TemplateAdapter;
import com.slideshow.maker.dialog.LoadingDialogAppV2;
import com.slideshow.maker.model.AnimationTemplate;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.Activitie.TemplatePreviewActivity;
import java.util.ArrayList;
import java.util.List;

public class TemplateFragment extends Fragment implements TemplateAdapter.OnTemplateClickListener {

    private RecyclerView recyclerView;
    private TemplateAdapter adapter;
    private boolean isInMainScreen = false;

    private List<AnimationTemplate> templates;
    private TextView btn1, btn2, btn3, btn4, btn5;

    // Bộ dữ liệu mẫu cho từng button
    private ArrayList<AnimationTemplate> dataSet1 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet2 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet3 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet4 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet5 = new ArrayList<>();

    public TemplateFragment() {
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        isInMainScreen = getArguments() != null && getArguments().getBoolean("isInMain", false);

    }
    private List<AnimationTemplate> getLimitedList(List<AnimationTemplate> fullList) {
        return isInMainScreen ? fullList.subList(0, Math.min(6, fullList.size())) : fullList;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_template, container, false);

        recyclerView = view.findViewById(R.id.TemplateRecyclerView);

        // Init button
        btn1 = view.findViewById(R.id.btn1);
        btn2 = view.findViewById(R.id.btn2);
        btn3 = view.findViewById(R.id.btn3);
        btn4 = view.findViewById(R.id.btn4);
        btn5 = view.findViewById(R.id.btn5);

        // Set layout manager
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        loadDataSet2();
        List<AnimationTemplate> initialList = getLimitedList(dataSet2);
        adapter = new TemplateAdapter(requireContext(), initialList, this);
        recyclerView.setAdapter(adapter);
        setupButtonListeners();

        return view;
    }

    private void setupButtonListeners() {
        btn1.setOnClickListener(v -> {
            loadDataSet2();
            updateTemplateList(dataSet2);
            resetButtonBackgrounds();
            btn1.setTextColor(getResources().getColor(R.color.white));
            btn1.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn2.setOnClickListener(v -> {
            loadDataSet1();
            updateTemplateList(dataSet1);
            resetButtonBackgrounds();
            btn2.setTextColor(getResources().getColor(R.color.white));
            btn2.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn3.setOnClickListener(v -> {
            loadDataSet3();
            updateTemplateList(dataSet3);
            resetButtonBackgrounds();
            btn3.setTextColor(getResources().getColor(R.color.white));
            btn3.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn4.setOnClickListener(v -> {
            loadDataSet4();
            updateTemplateList(dataSet4);
            resetButtonBackgrounds();
            btn4.setTextColor(getResources().getColor(R.color.white));
            btn4.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn5.setOnClickListener(v -> {
            loadDataSet5();
            updateTemplateList(dataSet5);
            resetButtonBackgrounds();
            btn5.setTextColor(getResources().getColor(R.color.white));
            btn5.setBackgroundResource(R.drawable.uninstall_background);
        });
    }

    private void resetButtonBackgrounds() {
        btn1.setTextColor(getResources().getColor(R.color.black));
        btn1.setBackgroundResource(R.drawable.cancel_background);
        btn2.setTextColor(getResources().getColor(R.color.black));
        btn2.setBackgroundResource(R.drawable.cancel_background);
        btn3.setTextColor(getResources().getColor(R.color.black));
        btn3.setBackgroundResource(R.drawable.cancel_background);
        btn4.setTextColor(getResources().getColor(R.color.black));
        btn4.setBackgroundResource(R.drawable.cancel_background);
        btn5.setTextColor(getResources().getColor(R.color.black));
        btn5.setBackgroundResource(R.drawable.cancel_background);
    }


    private void updateTemplateList(List<AnimationTemplate> newData) {
        adapter.updateData(getLimitedList(newData));
    }

    private void loadDataSet1() {
        if (!dataSet1.isEmpty()) return;
        dataSet1.add(new AnimationTemplate(
                1,
                getString(R.string.template_daily_neon),
                "http://159.223.66.60:2025/public-pvm/image/dl1.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill1.mp3",
                R.drawable.dl1ex));

        dataSet1.add(new AnimationTemplate(
                2,
                getString(R.string.template_daily_party_lights),
                "http://159.223.66.60:2025/public-pvm/image/dl2.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill2.mp3",
                R.drawable.dl2ex));

        dataSet1.add(new AnimationTemplate(
                3,
                getString(R.string.template_daily_vibes),
                "http://159.223.66.60:2025/public-pvm/image/dl3.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill3.mp3",
                R.drawable.dl3ex));

        dataSet1.add(new AnimationTemplate(
                4,
                getString(R.string.template_chill_mode),
                "http://159.223.66.60:2025/public-pvm/image/dl4.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill4.mp3",
                R.drawable.dl4ex));

        dataSet1.add(new AnimationTemplate(
                5,
                getString(R.string.template_urban_glow),
                "http://159.223.66.60:2025/public-pvm/image/dl5.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill5.mp3",
                R.drawable.dl5ex));

        dataSet1.add(new AnimationTemplate(
                6,
                getString(R.string.template_everyday_motion),
                "http://159.223.66.60:2025/public-pvm/image/dl6.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill6.mp3",
                R.drawable.dl6ex));
        dataSet1.add(new AnimationTemplate(
                7,
                getString(R.string.template_daily_calm),
                "http://159.223.66.60:2025/public-pvm/image/dai8.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill7.mp3",
                R.drawable.dai8ex));
        dataSet1.add(new AnimationTemplate(
                9,
                getString(R.string.template_gentle_breeze),
                "http://159.223.66.60:2025/public-pvm/image/dai9.gif",
                "http://159.223.66.60:2025/public-pvm/music/chill6.mp3",
                R.drawable.dai9ex));
        dataSet1.add(new AnimationTemplate(
                10,
                getString(R.string.template_tranquil_moments),
                "http://159.223.66.60:2025/public-pvm/image/dai10.png",
                "http://159.223.66.60:2025/public-pvm/music/chill6.mp3",
                R.drawable.dai10ex));
        dataSet1.add(new AnimationTemplate(
                11,
                getString(R.string.template_peaceful_reflections),
                "http://159.223.66.60:2025/public-pvm/image/dai11.png",
                "http://159.223.66.60:2025/public-pvm/music/chill6.mp3",
                R.drawable.dai11ex));
        dataSet1.add(new AnimationTemplate(
                12,
                getString(R.string.template_soothing_lights),
                "http://159.223.66.60:2025/public-pvm/image/dai12.png",
                "http://159.223.66.60:2025/public-pvm/music/chill6.mp3",
                R.drawable.dai12ex));
        dataSet1.add(new AnimationTemplate(
                13,
                getString(R.string.template_dreamy_evening),
                "http://159.223.66.60:2025/public-pvm/image/dai13.png",
                "http://159.223.66.60:2025/public-pvm/music/chill6.mp3",
                R.drawable.dai13ex));
    }
    private void loadDataSet2() {
        if (!dataSet2.isEmpty()) return;
        dataSet2.add(new AnimationTemplate(
                1,
                getString(R.string.template_birthday_rainbow),
                "http://159.223.66.60:2025/public-pvm/image/bd1.gif",
                "http://159.223.66.60:2025/public-pvm/music/birth1.mp3",
                R.drawable.bd1ex));

        dataSet2.add(new AnimationTemplate(
                2,
                getString(R.string.template_birthday_sunset),
                "http://159.223.66.60:2025/public-pvm/image/bd2.gif",
                "http://159.223.66.60:2025/public-pvm/music/birth2.mp3",
                R.drawable.bd2ex));

        dataSet2.add(new AnimationTemplate(
                3,
                getString(R.string.template_ocean_birthday),
                "http://159.223.66.60:2025/public-pvm/image/bd3.gif",
                "http://159.223.66.60:2025/public-pvm/music/birth3.mp3",
                R.drawable.bd3ex));

        dataSet2.add(new AnimationTemplate(
                4,
                getString(R.string.template_birthday_fireworks),
                "http://159.223.66.60:2025/public-pvm/image/bd4.gif",
                "http://159.223.66.60:2025/public-pvm/music/birth4.mp3",
                R.drawable.bd4ex));

        dataSet2.add(new AnimationTemplate(
                5,
                getString(R.string.template_galaxy_birthday),
                "http://159.223.66.60:2025/public-pvm/image/bd5.gif",
                "http://159.223.66.60:2025/public-pvm/music/birth5.mp3",
                R.drawable.bd5ex));

        dataSet2.add(new AnimationTemplate(
                6,
                getString(R.string.template_rainbow_celebration),
                "http://159.223.66.60:2025/public-pvm/image/bd7.gif",
                "http://159.223.66.60:2025/public-pvm/music/birth6.mp3",
                R.drawable.bd7ex));
        dataSet2.add(new AnimationTemplate(
                7,
                getString(R.string.template_sunset_party),
                "http://159.223.66.60:2025/public-pvm/image/bd9.png",
                "http://159.223.66.60:2025/public-pvm/music/birth6.mp3",
                R.drawable.bd9ex));
        dataSet2.add(new AnimationTemplate(
                8,
                getString(R.string.template_ocean_bliss),
                "http://159.223.66.60:2025/public-pvm/image/bd10.png",
                "http://159.223.66.60:2025/public-pvm/music/birth6.mp3",
                R.drawable.bd10ex));
        dataSet2.add(new AnimationTemplate(
                9,
                getString(R.string.template_fireworks_extravaganza),
                "http://159.223.66.60:2025/public-pvm/image/bd11.png",
                "http://159.223.66.60:2025/public-pvm/music/birth6.mp3",
                R.drawable.bd11ex));
        dataSet2.add(new AnimationTemplate(
                10,
                getString(R.string.template_galactic_celebration),
                "http://159.223.66.60:2025/public-pvm/image/bd12.png",
                "http://159.223.66.60:2025/public-pvm/music/birth6.mp3",
                R.drawable.bd12ex));
    }

    private void loadDataSet3(){
        if (!dataSet3.isEmpty()) return;
        dataSet3.add(new AnimationTemplate(
                1,
                getString(R.string.animation_love_1),
                "http://159.223.66.60:2025/public-pvm/image/love1.gif",
                "http://159.223.66.60:2025/public-pvm/music/love1.mp3",
                R.drawable.love1ex));
//
        dataSet3.add(new AnimationTemplate(
                2,
                getString(R.string.animation_love_2),
                "http://159.223.66.60:2025/public-pvm/image/love2.gif",
                "http://159.223.66.60:2025/public-pvm/music/love2.mp3",
                R.drawable.love2ex));

        dataSet3.add(new AnimationTemplate(
                3,
                getString(R.string.animation_love_3),
                "http://159.223.66.60:2025/public-pvm/image/love3.gif",
                "http://159.223.66.60:2025/public-pvm/music/love3.mp3",
                R.drawable.love3ex));

        dataSet3.add(new AnimationTemplate(
                4,
                getString(R.string.animation_love_4),
                "http://159.223.66.60:2025/public-pvm/image/love4.gif",
                "http://159.223.66.60:2025/public-pvm/music/love4.mp3",
                R.drawable.love4ex));

        dataSet3.add(new AnimationTemplate(
                5,
                getString(R.string.animation_love_5),
                "http://159.223.66.60:2025/public-pvm/image/love5.gif",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.love5ex));
        dataSet3.add(new AnimationTemplate(
                6,
                getString(R.string.animation_love_6),
                "http://159.223.66.60:2025/public-pvm/image/lo7.gif",
                "http://159.223.66.60:2025/public-pvm/music/love6.mp3",
                R.drawable.lo7ex));
        dataSet3.add(new AnimationTemplate(
                7,
                getString(R.string.animation_love_7),
                "http://159.223.66.60:2025/public-pvm/image/lo8.gif",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.lo8ex));
        dataSet3.add(new AnimationTemplate(
                8,
                getString(R.string.animation_love_8),
                "http://159.223.66.60:2025/public-pvm/image/lo9.png",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.lo9ex));
        dataSet3.add(new AnimationTemplate(
                9,
                getString(R.string.animation_love_9),
                "http://159.223.66.60:2025/public-pvm/image/lo10.png",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.lo10ex));

        dataSet3.add(new AnimationTemplate(
                10,
                getString(R.string.animation_love_10),
                "http://159.223.66.60:2025/public-pvm/image/lo11.png",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.lo11ex));
        dataSet3.add(new AnimationTemplate(
                11,
                getString(R.string.animation_love_11),
                "http://159.223.66.60:2025/public-pvm/image/lo12.png",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.lo12ex));
        dataSet3.add(new AnimationTemplate(
                12,
                getString(R.string.animation_love_12),
                "http://159.223.66.60:2025/public-pvm/image/lo13.png",
                "http://159.223.66.60:2025/public-pvm/music/love5.mp3",
                R.drawable.lo13ex));
    }

    private void loadDataSet4(){
        if (!dataSet4.isEmpty()) return;
        dataSet4.add(new AnimationTemplate(
                1,
                getString(R.string.animation_christmas_1),
                "http://159.223.66.60:2025/public-pvm/image/mc1.gif",
                "http://159.223.66.60:2025/public-pvm/music/cere1.mp3",
                R.drawable.mc1ex));

        dataSet4.add(new AnimationTemplate(
                2,
                getString(R.string.animation_christmas_2),
                "http://159.223.66.60:2025/public-pvm/image/mc2.gif",
                "http://159.223.66.60:2025/public-pvm/music/cere2.mp3",
                R.drawable.mc2ex));

        dataSet4.add(new AnimationTemplate(
                3,
                getString(R.string.animation_christmas_3),
                "http://159.223.66.60:2025/public-pvm/image/mc3.gif",
                "http://159.223.66.60:2025/public-pvm/music/cere3.mp3",
                R.drawable.mc3ex));

        dataSet4.add(new AnimationTemplate(
                4,
                getString(R.string.animation_christmas_4),
                "http://159.223.66.60:2025/public-pvm/image/mc5.gif",
                "http://159.223.66.60:2025/public-pvm/music/cere5.mp3",
                R.drawable.mc4ex));

        dataSet4.add(new AnimationTemplate(
                5,
                getString(R.string.animation_christmas_5),
                "http://159.223.66.60:2025/public-pvm/image/mc6.gif",
                "http://159.223.66.60:2025/public-pvm/music/cere6.mp3",
                R.drawable.mc5ex));
        dataSet4.add(new AnimationTemplate(
                6,
                getString(R.string.animation_christmas_6),
                "http://159.223.66.60:2025/public-pvm/image/ch8.png",
                "http://159.223.66.60:2025/public-pvm/music/cere7.mp3",
                R.drawable.ch8ex));
        dataSet4.add(new AnimationTemplate(
                7,
                getString(R.string.animation_christmas_7),
                "http://159.223.66.60:2025/public-pvm/image/ch9.png",
                "http://159.223.66.60:2025/public-pvm/music/cere6.mp3",
                R.drawable.ch9ex));
        dataSet4.add(new AnimationTemplate(
                8,
                getString(R.string.animation_christmas_8),
                "http://159.223.66.60:2025/public-pvm/image/ch10.png",
                "http://159.223.66.60:2025/public-pvm/music/cere6.mp3",
                R.drawable.ch10ex));
        dataSet4.add(new AnimationTemplate(
                9,
                getString(R.string.animation_christmas_9),
                "http://159.223.66.60:2025/public-pvm/image/ch11.png",
                "http://159.223.66.60:2025/public-pvm/music/cere6.mp3",
                R.drawable.ch11ex));
        dataSet4.add(new AnimationTemplate(
                10,
                getString(R.string.animation_christmas_10),
                "http://159.223.66.60:2025/public-pvm/image/ch12.png",
                "http://159.223.66.60:2025/public-pvm/music/cere6.mp3",
                R.drawable.ch12ex));
    }

    private void loadDataSet5(){
        if (!dataSet5.isEmpty()) return;
        dataSet5.add(new AnimationTemplate(
                1,
                getString(R.string.animation_newyear_1),
                "http://159.223.66.60:2025/public-pvm/image/ny1.gif",
                "http://159.223.66.60:2025/public-pvm/music/new1.mp3",
                R.drawable.ny1ex));

        dataSet5.add(new AnimationTemplate(
                2,
                getString(R.string.animation_newyear_2),
                "http://159.223.66.60:2025/public-pvm/image/ny2.gif",
                "http://159.223.66.60:2025/public-pvm/music/new2.mp3",
                R.drawable.ny1ex));

        dataSet5.add(new AnimationTemplate(
                3,
                getString(R.string.animation_newyear_3),
                "http://159.223.66.60:2025/public-pvm/image/ny3.gif",
                "http://159.223.66.60:2025/public-pvm/music/new3.mp3",
                R.drawable.ny3ex));

        dataSet5.add(new AnimationTemplate(
                4,
                getString(R.string.animation_newyear_4),
                "http://159.223.66.60:2025/public-pvm/image/ny4.gif",
                "http://159.223.66.60:2025/public-pvm/music/new4.mp3",
                R.drawable.ny4ex));
        dataSet5.add(new AnimationTemplate(
                5,
                getString(R.string.animation_newyear_5),
                "http://159.223.66.60:2025/public-pvm/image/ny7.gif",
                "http://159.223.66.60:2025/public-pvm/music/new4.mp3",
                R.drawable.ney7ex));
        dataSet5.add(new AnimationTemplate(
                6,
                getString(R.string.animation_newyear_6),
                "http://159.223.66.60:2025/public-pvm/image/ney8.png",
                "http://159.223.66.60:2025/public-pvm/music/new4.mp3",
                R.drawable.ney8ex));
        dataSet5.add(new AnimationTemplate(
                7,
                getString(R.string.animation_newyear_7),
                "http://159.223.66.60:2025/public-pvm/image/ney9.png",
                "http://159.223.66.60:2025/public-pvm/music/new4.mp3",
                R.drawable.ney9ex));
        dataSet5.add(new AnimationTemplate(
                8,
                getString(R.string.animation_newyear_8),
                "http://159.223.66.60:2025/public-pvm/image/ney10.png",
                "http://159.223.66.60:2025/public-pvm/music/new4.mp3",
                R.drawable.ney10ex));
    }
    private void show_popUp_before_OnScreen(AnimationTemplate template) {
        LoadingDialogAppV2 loadingDialogAppV2 = new LoadingDialogAppV2(getActivity(), () -> {
            if (isAdded() && getContext() != null) {
                chuyen(template);
            }
        });
        loadingDialogAppV2.show();

    }
    private void chuyen(AnimationTemplate template) {
        Context context = getContext();
        if (context == null) return;

        Intent intent = new Intent(context, TemplatePreviewActivity.class);
        intent.putExtra("TEMPLATE_ID", template.getId());
        intent.putExtra("TEMPLATE_NAME", template.getName());
        intent.putExtra("FRAME_PATH", template.getFramePath());
        intent.putExtra("MUSIC_PATH", template.getMusicPath());
        intent.putExtra("PREVIEW_IMAGE", template.getPreviewImageRes());
        startActivity(intent);
    }
    @Override
    public void onTemplateClick(AnimationTemplate template) {
        show_popUp_before_OnScreen(template);
    }
}
