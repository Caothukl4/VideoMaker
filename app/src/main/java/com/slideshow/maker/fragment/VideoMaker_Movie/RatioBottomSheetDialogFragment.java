package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.triple.photo.video.maker.R;

public class RatioBottomSheetDialogFragment extends BottomSheetDialogFragment {
    private int selectedRatio = 11;
    private OnRatioSelectedListener listener;

    public interface OnRatioSelectedListener {
        void onRatioSelected(int ratio);
    }

    public void setOnRatioSelectedListener(OnRatioSelectedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_select_ratio, container, false);

        view.findViewById(R.id.btnCancel).setOnClickListener(v -> dismiss());

        view.findViewById(R.id.btnDone).setOnClickListener(v -> {
            if (listener != null) listener.onRatioSelected(selectedRatio);
            dismiss();
        });

        getChildFragmentManager().beginTransaction()
                .replace(R.id.fragment_container_ratio, new RatioFragment())
                .commit();

        getChildFragmentManager().executePendingTransactions();

        RatioFragment ratioFragment =
                (RatioFragment) getChildFragmentManager().findFragmentById(R.id.fragment_container_ratio);

        if (ratioFragment != null) {
            ratioFragment.RatioFragmentListener(ratio -> selectedRatio = ratio);
        }

        return view;
    }
}
