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
    private TextView btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10, btn11;

    // Bộ dữ liệu mẫu cho từng button
    private ArrayList<AnimationTemplate> dataSet1 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet2 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet3 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet4 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet5 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet6 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet7 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet8 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet9 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet10 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet11 = new ArrayList<>();

    public TemplateFragment() {
        // Required empty public constructor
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
        btn6 = view.findViewById(R.id.btn6);
        btn7 = view.findViewById(R.id.btn7);
        btn8 = view.findViewById(R.id.btn8);
        btn9 = view.findViewById(R.id.btn9);
        btn10 = view.findViewById(R.id.btn10);
        btn11 = view.findViewById(R.id.btn11);

        // Set layout manager
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);

        // Load datasets
        loadAllDataSets();

        List<AnimationTemplate> initialList = getLimitedList(dataSet2);
        adapter = new TemplateAdapter(requireContext(), initialList, this);
        recyclerView.setAdapter(adapter);
        setupButtonListeners();

        return view;
    }

    private void setupButtonListeners() {
        btn1.setOnClickListener(v -> {
            updateTemplateList(dataSet2);
            resetButtonBackgrounds();
            btn1.setTextColor(getResources().getColor(R.color.white));
            btn1.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn2.setOnClickListener(v -> {
            updateTemplateList(dataSet1);
            resetButtonBackgrounds();
            btn2.setTextColor(getResources().getColor(R.color.white));
            btn2.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn3.setOnClickListener(v -> {
            updateTemplateList(dataSet3);
            resetButtonBackgrounds();
            btn3.setTextColor(getResources().getColor(R.color.white));
            btn3.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn4.setOnClickListener(v -> {
            updateTemplateList(dataSet4);
            resetButtonBackgrounds();
            btn4.setTextColor(getResources().getColor(R.color.white));
            btn4.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn5.setOnClickListener(v -> {
            updateTemplateList(dataSet5);
            resetButtonBackgrounds();
            btn5.setTextColor(getResources().getColor(R.color.white));
            btn5.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn6.setOnClickListener(v -> {
            updateTemplateList(dataSet6);
            resetButtonBackgrounds();
            btn6.setTextColor(getResources().getColor(R.color.white));
            btn6.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn7.setOnClickListener(v -> {
            updateTemplateList(dataSet7);
            resetButtonBackgrounds();
            btn7.setTextColor(getResources().getColor(R.color.white));
            btn7.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn8.setOnClickListener(v -> {
            updateTemplateList(dataSet8);
            resetButtonBackgrounds();
            btn8.setTextColor(getResources().getColor(R.color.white));
            btn8.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn9.setOnClickListener(v -> {
            updateTemplateList(dataSet9);
            resetButtonBackgrounds();
            btn9.setTextColor(getResources().getColor(R.color.white));
            btn9.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn10.setOnClickListener(v -> {
            updateTemplateList(dataSet10);
            resetButtonBackgrounds();
            btn10.setTextColor(getResources().getColor(R.color.white));
            btn10.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn11.setOnClickListener(v -> {
            updateTemplateList(dataSet11);
            resetButtonBackgrounds();
            btn11.setTextColor(getResources().getColor(R.color.white));
            btn11.setBackgroundResource(R.drawable.uninstall_background);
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

    private void loadAllDataSets() {
        dataSet1.add(new AnimationTemplate(
                1,
                getString(R.string.template_daily_neon),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill1,
                R.drawable.dl1ex));

        dataSet1.add(new AnimationTemplate(
                2,
                getString(R.string.template_daily_party_lights),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl2,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill2,
                R.drawable.dl2ex));

        dataSet1.add(new AnimationTemplate(
                3,
                getString(R.string.template_daily_vibes),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill3,
                R.drawable.dl3ex));

        dataSet1.add(new AnimationTemplate(
                4,
                getString(R.string.template_chill_mode),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill4,
                R.drawable.dl4ex));

        dataSet1.add(new AnimationTemplate(
                5,
                getString(R.string.template_urban_glow),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl5,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill5,
                R.drawable.dl5ex));

        dataSet1.add(new AnimationTemplate(
                6,
                getString(R.string.template_everyday_motion),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl6,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dl6ex));
        dataSet1.add(new AnimationTemplate(
                7,
                getString(R.string.template_daily_calm),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dai8,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dai8ex));
        dataSet1.add(new AnimationTemplate(
                9,
                getString(R.string.template_gentle_breeze),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dai9,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dai9ex));
        dataSet1.add(new AnimationTemplate(
                10,
                getString(R.string.template_tranquil_moments),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dai10,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dai10ex));
        dataSet1.add(new AnimationTemplate(
                11,
                getString(R.string.template_peaceful_reflections),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dai11,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dai11ex));
        dataSet1.add(new AnimationTemplate(
                12,
                getString(R.string.template_soothing_lights),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dai12,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dai12ex));
        dataSet1.add(new AnimationTemplate(
                13,
                getString(R.string.template_dreamy_evening),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dai13,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.dai13ex));


// dataSet2 - Birthday
        dataSet2.add(new AnimationTemplate(
                1,
                getString(R.string.template_birthday_rainbow),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth1,
                R.drawable.bd1ex));

        dataSet2.add(new AnimationTemplate(
                2,
                getString(R.string.template_birthday_sunset),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd2,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth2,
                R.drawable.bd2ex));

        dataSet2.add(new AnimationTemplate(
                3,
                getString(R.string.template_ocean_birthday),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth3,
                R.drawable.bd3ex));

        dataSet2.add(new AnimationTemplate(
                4,
                getString(R.string.template_birthday_fireworks),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth4,
                R.drawable.bd4ex));

        dataSet2.add(new AnimationTemplate(
                5,
                getString(R.string.template_galaxy_birthday),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd5,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth5,
                R.drawable.bd5ex));

        dataSet2.add(new AnimationTemplate(
                6,
                getString(R.string.template_rainbow_celebration),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd7,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
                R.drawable.bd7ex));
        dataSet2.add(new AnimationTemplate(
                7,
                getString(R.string.template_sunset_party),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd9,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
                R.drawable.bd9ex));
        dataSet2.add(new AnimationTemplate(
                8,
                getString(R.string.template_ocean_bliss),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd10,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
                R.drawable.bd10ex));
        dataSet2.add(new AnimationTemplate(
                9,
                getString(R.string.template_fireworks_extravaganza),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd11,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
                R.drawable.bd11ex));
        dataSet2.add(new AnimationTemplate(
                10,
                getString(R.string.template_galactic_celebration),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.bd12,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
                R.drawable.bd12ex));

//// dataSet3 - Love
        dataSet3.add(new AnimationTemplate(
                1,
                getString(R.string.animation_love_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love1,
                R.drawable.love1ex));
//
        dataSet3.add(new AnimationTemplate(
                2,
                getString(R.string.animation_love_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love2,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love2,
                R.drawable.love2ex));

        dataSet3.add(new AnimationTemplate(
                3,
                getString(R.string.animation_love_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love3,
                R.drawable.love3ex));

        dataSet3.add(new AnimationTemplate(
                4,
                getString(R.string.animation_love_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love4,
                R.drawable.love4ex));

        dataSet3.add(new AnimationTemplate(
                5,
                getString(R.string.animation_love_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love5,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.love5ex));
        dataSet3.add(new AnimationTemplate(
                6,
                getString(R.string.animation_love_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo7,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo7ex));
        dataSet3.add(new AnimationTemplate(
                7,
                getString(R.string.animation_love_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo8,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo8ex));
        dataSet3.add(new AnimationTemplate(
                8,
                getString(R.string.animation_love_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo9,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo9ex));
        dataSet3.add(new AnimationTemplate(
                9,
                getString(R.string.animation_love_9),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo10,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo10ex));

        dataSet3.add(new AnimationTemplate(
                10,
                getString(R.string.animation_love_10),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo11,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo11ex));
        dataSet3.add(new AnimationTemplate(
                11,
                getString(R.string.animation_love_11),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo12,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo12ex));
        dataSet3.add(new AnimationTemplate(
                12,
                getString(R.string.animation_love_12),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lo13,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.lo13ex));


// dataSet4 - Christmas
        dataSet4.add(new AnimationTemplate(
                1,
                getString(R.string.animation_christmas_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere1,
                R.drawable.mc1ex));

        dataSet4.add(new AnimationTemplate(
                2,
                getString(R.string.animation_christmas_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc2,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere2,
                R.drawable.mc2ex));

        dataSet4.add(new AnimationTemplate(
                3,
                getString(R.string.animation_christmas_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere3,
                R.drawable.mc3ex));

        dataSet4.add(new AnimationTemplate(
                4,
                getString(R.string.animation_christmas_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc5,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere5,
                R.drawable.mc4ex));

        dataSet4.add(new AnimationTemplate(
                5,
                getString(R.string.animation_christmas_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc6,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.mc5ex));
        dataSet4.add(new AnimationTemplate(
                6,
                getString(R.string.animation_christmas_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ch8,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.ch8ex));
        dataSet4.add(new AnimationTemplate(
                7,
                getString(R.string.animation_christmas_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ch9,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.ch9ex));
        dataSet4.add(new AnimationTemplate(
                8,
                getString(R.string.animation_christmas_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ch10,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.ch10ex));
        dataSet4.add(new AnimationTemplate(
                9,
                getString(R.string.animation_christmas_9),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ch11,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.ch11ex));
        dataSet4.add(new AnimationTemplate(
                10,
                getString(R.string.animation_christmas_10),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ch12,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.ch12ex));


// dataSet5 - New Year
        dataSet5.add(new AnimationTemplate(
                1,
                getString(R.string.animation_newyear_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new1,
                R.drawable.ny1ex));

        dataSet5.add(new AnimationTemplate(
                2,
                getString(R.string.animation_newyear_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny2,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new2,
                R.drawable.ny1ex));

        dataSet5.add(new AnimationTemplate(
                3,
                getString(R.string.animation_newyear_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new3,
                R.drawable.ny3ex));

        dataSet5.add(new AnimationTemplate(
                4,
                getString(R.string.animation_newyear_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new4,
                R.drawable.ny4ex));
        dataSet5.add(new AnimationTemplate(
                5,
                getString(R.string.animation_newyear_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ney7,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new4,
                R.drawable.ney7ex));
        dataSet5.add(new AnimationTemplate(
                6,
                getString(R.string.animation_newyear_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ney8,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new4,
                R.drawable.ney8ex));
        dataSet5.add(new AnimationTemplate(
                7,
                getString(R.string.animation_newyear_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ney9,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new4,
                R.drawable.ney9ex));
        dataSet5.add(new AnimationTemplate(
                8,
                getString(R.string.animation_newyear_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ney10,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new4,
                R.drawable.ney10ex));

        //Animal
        dataSet6.add(new AnimationTemplate(
                1,
                getString(R.string.animation_animal_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.animal,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.us_love_us,
                R.drawable.animalex));
        dataSet6.add(new AnimationTemplate(
                2,
                getString(R.string.animation_animal_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.capy,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill8,
                R.drawable.capybaraex));
        dataSet6.add(new AnimationTemplate(
                3,
                getString(R.string.animation_animal_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.deepsea,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill7,
                R.drawable.deepseaex));
        dataSet6.add(new AnimationTemplate(
                4,
                getString(R.string.animation_animal_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.jelly,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.jellyex));
        dataSet6.add(new AnimationTemplate(
                5,
                getString(R.string.animation_animal_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lion,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill5,
                R.drawable.lionex));
        dataSet6.add(new AnimationTemplate(
                6,
                getString(R.string.animation_animal_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mokey,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill4,
                R.drawable.monkeyex));
        dataSet6.add(new AnimationTemplate(
                7,
                getString(R.string.animation_animal_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ocean,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill3,
                R.drawable.oceanex));
        dataSet6.add(new AnimationTemplate(
                8,
                getString(R.string.animation_animal_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.snake,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill2,
                R.drawable.snakeex));
        dataSet6.add(new AnimationTemplate(
                9,
                getString(R.string.animation_animal_9),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.meow,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill1,
                R.drawable.meowex));
        //Cute
        dataSet7.add(new AnimationTemplate(
                1,
                getString(R.string.animation_romantic_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.cute,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love1,
                R.drawable.cuteex));
        dataSet7.add(new AnimationTemplate(
                2,
                getString(R.string.animation_romantic_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dream,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love2,
                R.drawable.dreamex));
        dataSet7.add(new AnimationTemplate(
                3,
                getString(R.string.animation_romantic_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.fairytale,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love3,
                R.drawable.fairytaleex));
        dataSet7.add(new AnimationTemplate(
                4,
                getString(R.string.animation_romantic_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.flower,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love4,
                R.drawable.flowerex));
        dataSet7.add(new AnimationTemplate(
                5,
                getString(R.string.animation_romantic_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.memory,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.memoryex));
        dataSet7.add(new AnimationTemplate(
                6,
                getString(R.string.animation_romantic_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.pink,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.pinkex));
        dataSet7.add(new AnimationTemplate(
                7,
                getString(R.string.animation_romantic_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.strawberry,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.strawberryex));
        dataSet7.add(new AnimationTemplate(
                8,
                getString(R.string.animation_romantic_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.watermelon,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.watermelonex));

        //Food
        dataSet8.add(new AnimationTemplate(
                1,
                getString(R.string.animation_food_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.delicious,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere1,
                R.drawable.deepseaex));
        dataSet8.add(new AnimationTemplate(
                2,
                getString(R.string.animation_food_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.food,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere2,
                R.drawable.foodex));
        dataSet8.add(new AnimationTemplate(
                3,
                getString(R.string.animation_food_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.foodlog,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere3,
                R.drawable.foodlogex));
        dataSet8.add(new AnimationTemplate(
                4,
                getString(R.string.animation_food_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.foodpower,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere4,
                R.drawable.foodpowerex));
        dataSet8.add(new AnimationTemplate(
                5,
                getString(R.string.animation_food_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.fruit,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere5,
                R.drawable.fruitex));
        dataSet8.add(new AnimationTemplate(
                6,
                getString(R.string.animation_food_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.goodfood,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
                R.drawable.goodfoodex));
        dataSet8.add(new AnimationTemplate(
                7,
                getString(R.string.animation_food_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.sushi,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere7,
                R.drawable.sushiex));
        dataSet8.add(new AnimationTemplate(
                8,
                getString(R.string.animation_food_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.taste,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere8,
                R.drawable.tasteex));
        dataSet8.add(new AnimationTemplate(
                9,
                getString(R.string.animation_food_9),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.yummm,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere8,
                R.drawable.yummmex));

        //Holiday

        dataSet9.add(new AnimationTemplate(
                1,
                getString(R.string.animation_event_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.children,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill1,
                R.drawable.childrenex));
        dataSet9.add(new AnimationTemplate(
                2,
                getString(R.string.animation_event_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.easter,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill2,
                R.drawable.easterex));
        dataSet9.add(new AnimationTemplate(
                3,
                getString(R.string.animation_event_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.eastertradition,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill3,
                R.drawable.eastertraditionex));
        dataSet9.add(new AnimationTemplate(
                4,
                getString(R.string.animation_event_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.happyeaster,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill4,
                R.drawable.happyeasterex));
        dataSet9.add(new AnimationTemplate(
                5,
                getString(R.string.animation_event_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ilovemom,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill5,
                R.drawable.ilovemomex));
        dataSet9.add(new AnimationTemplate(
                6,
                getString(R.string.animation_event_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lovely,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
                R.drawable.lovelyex));
        dataSet9.add(new AnimationTemplate(
                7,
                getString(R.string.animation_event_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mother,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill7,
                R.drawable.motherex));
        dataSet9.add(new AnimationTemplate(
                8,
                getString(R.string.animation_event_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.tulip,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill8,
                R.drawable.tulipex));

        //Sport
        dataSet10.add(new AnimationTemplate(
                1,
                getString(R.string.animation_sport_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.basketball,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song1,
                R.drawable.basketballex));
        dataSet10.add(new AnimationTemplate(
                2,
                getString(R.string.animation_sport_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.celebration,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song2,
                R.drawable.celebrationex));
        dataSet10.add(new AnimationTemplate(
                3,
                getString(R.string.animation_sport_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.champion,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song3,
                R.drawable.championex));
        dataSet10.add(new AnimationTemplate(
                4,
                getString(R.string.animation_sport_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.skating,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill4,
                R.drawable.skatingex));
        dataSet10.add(new AnimationTemplate(
                5,
                getString(R.string.animation_sport_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.sport,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song5,
                R.drawable.sportex));
        dataSet10.add(new AnimationTemplate(
                6,
                getString(R.string.animation_sport_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.sporty,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song6,
                R.drawable.sportyex));
        dataSet10.add(new AnimationTemplate(
                7,
                getString(R.string.animation_sport_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.winning,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song7,
                R.drawable.winningex));
        dataSet10.add(new AnimationTemplate(
                8,
                getString(R.string.animation_sport_8),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.workout,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.song8,
                R.drawable.workoutex));

        //Travel
        dataSet11.add(new AnimationTemplate(
                1,
                getString(R.string.animation_travel_1),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.explore,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend1,
                R.drawable.exploreex));
        dataSet11.add(new AnimationTemplate(
                2,
                getString(R.string.animation_travel_2),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.gotravel,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend2,
                R.drawable.gotravelex));
        dataSet11.add(new AnimationTemplate(
                3,
                getString(R.string.animation_travel_3),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.holiday,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend3,
                R.drawable.holidayex));
        dataSet11.add(new AnimationTemplate(
                4,
                getString(R.string.animation_travel_4),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.lovetravel,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend4,
                R.drawable.lovetravelex));
        dataSet11.add(new AnimationTemplate(
                5,
                getString(R.string.animation_travel_5),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.timetravel,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend5,
                R.drawable.timetravelex));
        dataSet11.add(new AnimationTemplate(
                6,
                getString(R.string.animation_travel_6),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.travel,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend6,
                R.drawable.travelex));
        dataSet11.add(new AnimationTemplate(
                7,
                getString(R.string.animation_travel_7),
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.vacation,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.trend7,
                R.drawable.vacationex));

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
