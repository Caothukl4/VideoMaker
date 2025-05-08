package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slideshow.maker.adaper.TemplateAdapter;
import com.slideshow.maker.model.AnimationTemplate;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.Activitie.TemplatePreviewActivity;
import java.util.ArrayList;
import java.util.List;

public class TemplateFragment extends Fragment implements TemplateAdapter.OnTemplateClickListener {

    private RecyclerView recyclerView;
    private TemplateAdapter adapter;
    private List<AnimationTemplate> templates;
    private TextView btn1, btn2, btn3, btn4, btn5, btn6;

    // Bộ dữ liệu mẫu cho từng button
    private ArrayList<AnimationTemplate> dataSet1 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet2 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet3 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet4 = new ArrayList<>();
    private ArrayList<AnimationTemplate> dataSet5 = new ArrayList<>();

    public TemplateFragment() {
        // Required empty public constructor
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

        // Load datasets
        loadAllDataSets();

        // Setup adapter with default data
        adapter = new TemplateAdapter(requireContext(), dataSet1, this);
        recyclerView.setAdapter(adapter);

        // Set listeners cho các button
        setupButtonListeners();

        return view;
    }

    private void setupButtonListeners() {
        btn1.setOnClickListener(v -> {
            updateTemplateList(dataSet1);
            resetButtonBackgrounds();
            btn1.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn2.setOnClickListener(v -> {
            updateTemplateList(dataSet2);
            resetButtonBackgrounds();
            btn2.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn3.setOnClickListener(v -> {
            updateTemplateList(dataSet3);
            resetButtonBackgrounds();
            btn3.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn4.setOnClickListener(v -> {
            updateTemplateList(dataSet4);
            resetButtonBackgrounds();
            btn4.setBackgroundResource(R.drawable.uninstall_background);
        });

        btn5.setOnClickListener(v -> {
            updateTemplateList(dataSet5);
            resetButtonBackgrounds();
            btn5.setBackgroundResource(R.drawable.uninstall_background);
        });
    }

    private void resetButtonBackgrounds() {
        btn1.setBackgroundResource(R.drawable.cancel_background);
        btn2.setBackgroundResource(R.drawable.cancel_background);
        btn3.setBackgroundResource(R.drawable.cancel_background);
        btn4.setBackgroundResource(R.drawable.cancel_background);
        btn5.setBackgroundResource(R.drawable.cancel_background);
    }


    private void updateTemplateList(List<AnimationTemplate> newData) {
        adapter.updateData(newData);
    }

    private void loadAllDataSets() {
        // Dữ liệu mẫu dataset1
// dataSet1 - Daily
        dataSet1.add(new AnimationTemplate(
                1,
                "Daily Neon",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill1,
                R.drawable.example1));

//        dataSet1.add(new AnimationTemplate(
//                2,
//                "Daily Party Lights",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl2,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill2,
//                R.drawable.example2));

        dataSet1.add(new AnimationTemplate(
                3,
                "Daily Vibes",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill3,
                R.drawable.example2));

        dataSet1.add(new AnimationTemplate(
                4,
                "Chill Mode",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill4,
                R.drawable.example2));

//        dataSet1.add(new AnimationTemplate(
//                5,
//                "Urban Glow",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl5,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill5,
//                R.drawable.example2));
//
//        dataSet1.add(new AnimationTemplate(
//                6,
//                "Everyday Motion",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl6,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill6,
//                R.drawable.example2));

        dataSet1.add(new AnimationTemplate(
                7,
                "Daily Sparkle",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl8,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill7,
                R.drawable.example2));

//        dataSet1.add(new AnimationTemplate(
//                8,
//                "Morning Energy",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.dl7,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.chill8,
//                R.drawable.example2));

// dataSet2 - Birthday
//        dataSet2.add(new AnimationTemplate(
//                1,
//                "Birthday Rainbow",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb1,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth1,
//                R.drawable.example1));
//
//        dataSet2.add(new AnimationTemplate(
//                2,
//                "Birthday Sunset",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb2,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth2,
//                R.drawable.example2));

        dataSet2.add(new AnimationTemplate(
                3,
                "Ocean Birthday",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth3,
                R.drawable.example3));

//        dataSet2.add(new AnimationTemplate(
//                4,
//                "Birthday Fireworks",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb4,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth4,
//                R.drawable.example3));

        dataSet2.add(new AnimationTemplate(
                5,
                "Galaxy Birthday",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb5,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth5,
                R.drawable.example3));

//        dataSet2.add(new AnimationTemplate(
//                6,
//                "Spring Birthday",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb6,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
//                R.drawable.example3));

//        dataSet2.add(new AnimationTemplate(
//                7,
//                "Aurora Birthday",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.hb7,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.birth6,
//                R.drawable.example3));
//
//// dataSet3 - Love
//        dataSet3.add(new AnimationTemplate(
//                1,
//                "Neon Love",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love1,
//                R.drawable.example3));

//        dataSet3.add(new AnimationTemplate(
//                2,
//                "Glow of Love",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love2,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love2,
//                R.drawable.example3));

        dataSet3.add(new AnimationTemplate(
                3,
                "Love Trails",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love3,
                R.drawable.example3));

        dataSet3.add(new AnimationTemplate(
                4,
                "Heart Beat Love",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love4,
                R.drawable.example3));

        dataSet3.add(new AnimationTemplate(
                5,
                "Romantic Lights",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.love5,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.love5,
                R.drawable.example3));


// dataSet4 - Christmas
        dataSet4.add(new AnimationTemplate(
                1,
                "Santa’s Journey",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc1,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere1,
                R.drawable.example3));

        dataSet4.add(new AnimationTemplate(
                2,
                "Snowfall Magic",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc2,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere2,
                R.drawable.example3));

        dataSet4.add(new AnimationTemplate(
                3,
                "Christmas Lights",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere3,
                R.drawable.example3));

//        dataSet4.add(new AnimationTemplate(
//                4,
//                "Jingle Bells",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc5,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere5,
//                R.drawable.example3));

//        dataSet4.add(new AnimationTemplate(
//                5,
//                "Holiday Cheer",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc6,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere6,
//                R.drawable.example3));
//
//        dataSet4.add(new AnimationTemplate(
//                6,
//                "Winter Wonderland",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.mc7,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.cere7,
//                R.drawable.example3));

// dataSet5 - New Year
//        dataSet5.add(new AnimationTemplate(
//                1,
//                "New Year Party",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new1,
//                R.drawable.example1));
//
//        dataSet5.add(new AnimationTemplate(
//                2,
//                "Firework Blast",
//                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny1,
//                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new2,
//                R.drawable.example1));

        dataSet5.add(new AnimationTemplate(
                3,
                "Countdown Vibes",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny3,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new3,
                R.drawable.example1));

        dataSet5.add(new AnimationTemplate(
                4,
                "Midnight Sparkle",
                "android.resource://" + requireContext().getPackageName() + "/" + R.drawable.ny4,
                "android.resource://" + requireContext().getPackageName() + "/" + R.raw.new4,
                R.drawable.example1));

    }

    @Override
    public void onTemplateClick(AnimationTemplate template) {
        Intent intent = new Intent(requireContext(), TemplatePreviewActivity.class);
        intent.putExtra("TEMPLATE_ID", template.getId());
        intent.putExtra("TEMPLATE_NAME", template.getName());
        intent.putExtra("FRAME_PATH", template.getFramePath());
        intent.putExtra("MUSIC_PATH", template.getMusicPath());
        intent.putExtra("PREVIEW_IMAGE", template.getPreviewImageRes());
        startActivity(intent);
    }
}
