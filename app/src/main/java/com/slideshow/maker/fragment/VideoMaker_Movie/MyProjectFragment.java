package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.slideshow.maker.Activitie.SelectTemplateActivity;
import com.slideshow.maker.Activitie.TemplateActivity;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.ads.popup.PopupManage;
import com.slideshow.maker.dialog.SettingDialog;
import com.slideshow.maker.features.home.adapter.RecentTemplateAdapter;
import com.slideshow.maker.features.project.MyTemplateViewModel;
import com.slideshow.maker.features.project.SpacingItemDecoration;
import com.slideshow.maker.features.project.adapter.VideoAdapter;
import com.slideshow.maker.features.video.FinalVideoActivity;
import com.slideshow.maker.helper.ImagePickerHelper;
import com.slideshow.maker.helper.JvmContextProvider;
import com.slideshow.maker.helper.JvmImagePickerCallback;
import com.slideshow.maker.imagepickerlib.listener.OnDeleteMode;
import com.slideshow.maker.imagepickerlib.model.Image;
import com.slideshow.maker.imagepickerlib.model.ImagePickerConfig;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePicker;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePickerLauncher;
import com.slideshow.maker.model.TemplateModel;
import com.slideshow.maker.model.VideoSampleModel;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.RecyclerUtils;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.FragmentMyProjectBinding;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class MyProjectFragment extends Fragment implements OnDeleteMode {

    private FragmentMyProjectBinding binding;
    private ImagePickerConfig imagePickerConfig;

    private RecentTemplateAdapter recentTemplateAdapter;
    private VideoAdapter videoAdapter;
    private MyTemplateViewModel viewModel; // Khai báo ViewModel
    private boolean isDeleteMode = false;
    private OnDeleteMode listener;

    private long adRequestTime = 0;
    private long adDisplayStartTime = 0;
    ImageView imageView;
    private String currentScreen = "MyProjectScreen";


    public MyProjectFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMyProjectBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Khởi tạo ViewModel đúng cách
        viewModel = new ViewModelProvider(this).get(MyTemplateViewModel.class);

        initAdapter();
        initListener();
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen);
    }

    private void initAdapter() {
        // 1. Ẩn ngay để tránh nhấp nháy
        binding.llEmpty.setVisibility(View.GONE);
        imageView = binding.image;
        imageView.setVisibility(View.GONE);

        // 2. Adapter + Layout
        recentTemplateAdapter = new RecentTemplateAdapter();
        RecyclerUtils.setLinearLayoutManager(requireContext(), binding.recyclerView, recentTemplateAdapter);
        binding.recyclerView1.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        int spacingInPixels = getResources().getDimensionPixelSize(R.dimen.space_for_items_rview);
        binding.recyclerView1.addItemDecoration(new SpacingItemDecoration(spacingInPixels));
        binding.recyclerView1.setAdapter(videoAdapter);

        // 3. Gọi ViewModel
        viewModel.getListMyTemplate(new Function1<List<TemplateModel>, Void>() {
            @Override
            public Void invoke(List<TemplateModel> projectList) {
                recentTemplateAdapter.setList(projectList);

                // 4. Kiểm tra dữ liệu sau khi đã load xong
                boolean isEmpty = EmptyUtils.isEmpty(projectList);
                binding.llEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
                imageView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);

                return null;
            }
        });

        listener = recentTemplateAdapter;
    }


    private void initListener() {
        binding.textViewCreate.setOnClickListener(v -> createNewProject());
    }


    private void createNewProject() {
        Intent intent = new Intent(requireContext(), SelectTemplateActivity.class);
        startActivity(intent);
    }


    private void openVideo(VideoSampleModel video) {
        Intent intent = new Intent(requireContext(), FinalVideoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("template_key", video);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override
    public void toogleDeleteMode(boolean isDelete) {
        this.isDeleteMode = isDelete;
        if (recentTemplateAdapter != null) {
            recentTemplateAdapter.toogleDeleteMode(isDelete);
        }
    }
}
