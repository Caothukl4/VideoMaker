package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Overplay;

import android.annotation.SuppressLint;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_OverlayListener;
import com.slideshow.videomaker.view.MyLinearLayoutManager;
import com.slideshow.videomaker.view.NoneRecyclerView;
import com.bumptech.glide.Glide;
import com.triple.photo.video.maker.R;

import java.util.Arrays;

public class OverlayEditTextFragment extends Fragment {
    private int[] dataListOverlay;
    private final int[] christmasList = {R.drawable.vb_christmas0, R.drawable.vb_christmas1, R.drawable.vb_christmas2, R.drawable.vb_christmas3, R.drawable.vb_christmas4, R.drawable.vb_christmas5, R.drawable.vb_christmas6, R.drawable.vb_christmas7, R.drawable.vb_christmas8, R.drawable.vb_christmas9, R.drawable.vb_christmas10, R.drawable.vb_christmas11, R.drawable.vb_christmas12, R.drawable.vb_christmas13, R.drawable.vb_christmas14, R.drawable.vb_christmas15, R.drawable.vb_christmas16, R.drawable.vb_christmas17, R.drawable.vb_christmas18, R.drawable.vb_christmas19, R.drawable.vb_christmas20, R.drawable.vb_christmas21, R.drawable.vb_christmas22, R.drawable.vb_christmas23, R.drawable.vb_christmas24, R.drawable.vb_christmas25, R.drawable.vb_christmas26, R.drawable.vb_christmas27, R.drawable.vb_christmas28, R.drawable.vb_christmas29, R.drawable.vb_christmas30};
    private final int[] prewedding_phrasesList = {R.drawable.vb_phrase, R.drawable.vb_phrase0, R.drawable.vb_phrase1, R.drawable.vb_phrase2, R.drawable.vb_phrase3, R.drawable.vb_phrase4, R.drawable.vb_phrase5, R.drawable.vb_phrase6, R.drawable.vb_phrase7, R.drawable.vb_phrase8, R.drawable.vb_phrase9, R.drawable.vb_phrase10, R.drawable.vb_phrase11, R.drawable.vb_phrase12, R.drawable.vb_phrase13, R.drawable.vb_phrase14, R.drawable.vb_phrase15, R.drawable.vb_phrase16, R.drawable.vb_phrase17, R.drawable.vb_phrase18, R.drawable.vb_phrase19, R.drawable.vb_phrase20, R.drawable.vb_phrase21, R.drawable.vb_phrase22, R.drawable.vb_phrase23, R.drawable.vb_phrase24, R.drawable.vb_phrase25, R.drawable.vb_phrase26, R.drawable.vb_phrase27, R.drawable.vb_phrase28, R.drawable.vb_phrase29, R.drawable.vb_phrase30, R.drawable.vphrase31, R.drawable.vb_phrase32, R.drawable.vb_phrase33, R.drawable.vb_phrase34, R.drawable.vb_phrase35, R.drawable.vb_phrase36, R.drawable.vb_phrase37, R.drawable.vb_phrase38, R.drawable.vb_phrase39};
    private final int[] prewedding_loveList = {R.drawable.vb_love_photo, R.drawable.vb_love0, R.drawable.vb_love1, R.drawable.vb_love2, R.drawable.vb_love3, R.drawable.vb_love4, R.drawable.vb_love5, R.drawable.vb_love6, R.drawable.vb_love7, R.drawable.vb_love8, R.drawable.vb_love9, R.drawable.vb_love10, R.drawable.vb_love11, R.drawable.vb_love12, R.drawable.vb_love13, R.drawable.vb_love14, R.drawable.vb_love15, R.drawable.vb_love16, R.drawable.vb_love17, R.drawable.vb_love18, R.drawable.vb_love19, R.drawable.vb_love20, R.drawable.vb_love21, R.drawable.vb_love22, R.drawable.vb_love23, R.drawable.vb_love24, R.drawable.vb_love25, R.drawable.vb_love26, R.drawable.vb_love27, R.drawable.vb_love28, R.drawable.vb_love29, R.drawable.vb_love30, R.drawable.vb_love31, R.drawable.vb_love32, R.drawable.vb_love33, R.drawable.vb_love34, R.drawable.vb_love35, R.drawable.vb_love36, R.drawable.vb_love37, R.drawable.vb_love38, R.drawable.vb_love39, R.drawable.vb_love40, R.drawable.vb_love41, R.drawable.vb_love42};
    private final int[] prewedding_foodList = {R.drawable.vb_food, R.drawable.vb_food0, R.drawable.vb_food1, R.drawable.vb_food2, R.drawable.vb_food3, R.drawable.vb_food4, R.drawable.vb_food5, R.drawable.vb_food6, R.drawable.vb_food7, R.drawable.vb_food8, R.drawable.vb_food9, R.drawable.vb_food10, R.drawable.vb_food11, R.drawable.vb_food12, R.drawable.vb_food13, R.drawable.vb_food14, R.drawable.vb_food15};
    private final int[] prewedding_sayList = {R.drawable.vb_saying, R.drawable.vb_saying0, R.drawable.vb_saying1, R.drawable.vb_saying2, R.drawable.vb_saying3, R.drawable.vb_saying4, R.drawable.vb_saying5, R.drawable.vb_saying6, R.drawable.vb_saying7, R.drawable.vb_saying8, R.drawable.vb_saying9, R.drawable.vb_saying10, R.drawable.vb_saying11, R.drawable.vb_saying12, R.drawable.vb_saying13, R.drawable.vb_saying14, R.drawable.vb_saying15, R.drawable.vb_saying16, R.drawable.vb_saying17, R.drawable.vb_saying18, R.drawable.vb_saying19, R.drawable.vb_saying20, R.drawable.vb_saying21, R.drawable.vb_saying22, R.drawable.vb_saying23, R.drawable.vb_saying24, R.drawable.vb_saying25, R.drawable.vb_saying26, R.drawable.vb_saying27, R.drawable.vb_saying28, R.drawable.vb_saying29, R.drawable.vb_saying30, R.drawable.vb_saying31, R.drawable.vb_saying32, R.drawable.vb_saying33, R.drawable.vb_saying34, R.drawable.vb_saying35, R.drawable.vb_saying36, R.drawable.vb_saying37, R.drawable.vb_saying38};
    private final int[] prewedding_summerList = {R.drawable.vb_summer_photo, R.drawable.vb_summer0, R.drawable.vb_summer1, R.drawable.vb_summer2, R.drawable.vb_summer3, R.drawable.vb_summer4, R.drawable.vb_summer5, R.drawable.vb_summer6, R.drawable.vb_summer7, R.drawable.vb_summer8, R.drawable.vb_summer9, R.drawable.vb_summer10, R.drawable.vb_summer11, R.drawable.vb_summer12, R.drawable.vb_summer13, R.drawable.vb_summer14, R.drawable.vb_summer15, R.drawable.vb_summer16, R.drawable.vb_summer17, R.drawable.vb_summer18, R.drawable.vb_summer19, R.drawable.vb_summer20, R.drawable.vb_summer21};
    private final int[] prewedding_winterList = {R.drawable.vb_winter, R.drawable.vb_winter0, R.drawable.vb_winter1, R.drawable.vb_winter2, R.drawable.vb_winter3, R.drawable.vb_winter4, R.drawable.vb_winter5, R.drawable.vb_winter6, R.drawable.vb_winter7, R.drawable.vb_winter8, R.drawable.vb_winter9, R.drawable.vb_winter10};
    private final int[] prewedding_travelList = {R.drawable.vb_travel_photo, R.drawable.vb_travel0, R.drawable.vb_travel1, R.drawable.vb_travel2, R.drawable.vb_travel3, R.drawable.vb_travel4, R.drawable.vb_travel5, R.drawable.vb_travel6, R.drawable.vb_travel7, R.drawable.vb_travel8, R.drawable.vb_travel9, R.drawable.vb_travel10, R.drawable.vb_travel11, R.drawable.vb_travel12, R.drawable.vb_travel13, R.drawable.vb_travel14, R.drawable.vb_travel15, R.drawable.vb_travel16, R.drawable.vb_travel17, R.drawable.vb_travel18, R.drawable.vb_travel19, R.drawable.vb_travel20, R.drawable.vb_travel21, R.drawable.vb_travel22, R.drawable.vb_travel23, R.drawable.vb_travel24, R.drawable.vb_travel25, R.drawable.vb_travel26, R.drawable.vb_travel27};
    private final int[] prewedding_motivationList = {R.drawable.vb_motivation, R.drawable.vb_motivation0, R.drawable.vb_motivation1, R.drawable.vb_motivation2, R.drawable.vb_motivation3, R.drawable.vb_motivation4, R.drawable.vb_motivation5, R.drawable.vb_motivation6, R.drawable.vb_motivation7, R.drawable.vb_motivation8, R.drawable.vb_motivation9, R.drawable.vb_motivation10, R.drawable.vb_motivation11, R.drawable.vb_motivation12, R.drawable.vb_motivation13, R.drawable.vb_motivation14, R.drawable.vb_motivation15, R.drawable.vb_motivation16, R.drawable.vb_motivation17, R.drawable.vb_motivation18, R.drawable.vb_motivation19, R.drawable.vb_motivation20, R.drawable.vb_motivation21, R.drawable.vb_motivation22, R.drawable.vb_motivation23, R.drawable.vb_motivation24, R.drawable.vb_motivation25, R.drawable.vb_motivation26, R.drawable.vb_motivation27, R.drawable.vb_motivation28, R.drawable.vb_motivation29, R.drawable.vb_motivation30, R.drawable.vb_motivation31, R.drawable.vb_motivation32, R.drawable.vb_motivation33, R.drawable.vb_motivation34, R.drawable.vb_motivation35, R.drawable.vb_motivation36, R.drawable.vb_motivation37};

    public VideoMaker_PreWedding_OverlayListener prewedding_listener;

    public static OverlayEditTextFragment newInstance(int pos) {
        OverlayEditTextFragment overlayEditTextFragment = new OverlayEditTextFragment();
        if (pos == 0) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_phrasesList;
        } else if (pos == 1) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_foodList;
        } else if (pos == 2) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_loveList;
        } else if (pos == 3) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.christmasList;
        } else if (pos == 4) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_sayList;
        } else if (pos == 5) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_summerList;
        } else if (pos == 6) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_winterList;
        } else if (pos == 7) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_travelList;
        } else if (pos == 8) {
            overlayEditTextFragment.dataListOverlay = overlayEditTextFragment.prewedding_motivationList;
        }
        return overlayEditTextFragment;
    }

    @SuppressLint("ResourceType")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View inflate = inflater.inflate(R.layout.fragment_overlay_content, container, false);
        NoneRecyclerView rvTop = inflate.findViewById(R.id.rvTop);
        rvTop.setLayoutManager(new MyLinearLayoutManager(rvTop, RecyclerView.HORIZONTAL, false));
        NoneRecyclerView rvDown = inflate.findViewById(R.id.rvDown);
        rvDown.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        int[] firstHalf;
        int[] secondHalf;
        int[] firstHalfFix = Arrays.copyOfRange(dataListOverlay, 0, dataListOverlay.length / 2);
        int[] secondHalfFix = Arrays.copyOfRange(dataListOverlay, dataListOverlay.length / 2, dataListOverlay.length);
        if (secondHalfFix.length > firstHalfFix.length) {
            firstHalf = secondHalfFix;
            secondHalf = firstHalfFix;
        } else {
            firstHalf = firstHalfFix;
            secondHalf = secondHalfFix;
        }
        rvTop.setAdapter(new ChristmasAdapter(firstHalf));
        rvDown.setAdapter(new ChristmasAdapter(secondHalf));

        LinearLayout itemScrollView = inflate.findViewById(R.id.itemScrollView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(com.intuit.sdp.R.dimen._128sdp) * firstHalf.length, LinearLayout.LayoutParams.MATCH_PARENT);
        layoutParams.weight = 1f;
        itemScrollView.setLayoutParams(layoutParams);
        return inflate;
    }


    public void setOverlayListener(VideoMaker_PreWedding_OverlayListener overlayListener) {
        this.prewedding_listener = overlayListener;
    }


    public class ChristmasAdapter extends RecyclerView.Adapter<ChristmasAdapter.ViewHolder> {
        private final int[] listData;

        public ChristmasAdapter(int[] list) {
            this.listData = list;
            System.out.println("ChristmasAdapter" + listData.length);
        }

        @NonNull
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_sticker_new, viewGroup, false));
        }

        public void onBindViewHolder(ViewHolder viewHolder, int i) {
            Glide.with(requireActivity()).load(listData[i]).thumbnail(0.1f).into(viewHolder.imgSticker);
        }

        public int getItemCount() {
            return listData.length;
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView imgSticker;

            ViewHolder(View view) {
                super(view);
                this.imgSticker = view.findViewById(R.id.imgSticker);
                view.setOnClickListener(view1 -> {
                    if (OverlayEditTextFragment.this.prewedding_listener != null) {
                        OverlayEditTextFragment.this.prewedding_listener.onOverplayClick(BitmapFactory.decodeResource(OverlayEditTextFragment.this.getResources(), listData[ViewHolder.this.getLayoutPosition()]));
                    }
//                        OverlayEditTextFragment.this.dismiss();
                });
            }
        }
    }
}
