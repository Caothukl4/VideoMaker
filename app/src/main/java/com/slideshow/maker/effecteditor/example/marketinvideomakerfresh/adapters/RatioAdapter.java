package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.AspectRatio;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.ChooseRatioOnClick;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.RatioButtonCallback;
import com.triple.photo.video.maker.R;

public class RatioAdapter extends RecyclerView.Adapter<RatioAdapter.MyViewHolder> {
    Context context;
    RatioButtonCallback glitchCamEditorRatioButtonCallback;
    int[] intArr;
    AspectRatio.RatioChoice[] ratioChoices;
    int selectedPos = -1;
    String[] strArr;

    public RatioAdapter(Context context, String[] strArr, int[] iArr, AspectRatio.RatioChoice[] ratioChoiceArr, RatioButtonCallback ratioButtonCallback) {
        this.context = context;
        this.strArr = strArr;
        this.intArr = iArr;
        this.ratioChoices = ratioChoiceArr;
        this.glitchCamEditorRatioButtonCallback = ratioButtonCallback;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.context).inflate(R.layout.vec_item_ratio, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(final MyViewHolder myViewHolder, int i) {
        int position = myViewHolder.getAdapterPosition();
        if (position == RecyclerView.NO_POSITION) return; // Kiểm tra tránh lỗi

        myViewHolder.imageView.setSelected(VideoEditActivity.ratio_selected == position);

        if (position == VideoEditActivity.ratio_selected) {
            myViewHolder.textView.setTextColor(context.getColor(R.color.colorPrimary));
            myViewHolder.imageView.setColorFilter(
                    ContextCompat.getColor(context, R.color.white), android.graphics.PorterDuff.Mode.SRC_IN
            );
            myViewHolder.imageView.setBackground(
                    ContextCompat.getDrawable(context, R.drawable.vec_bg_button_circle_primary)
            );
        } else {
            myViewHolder.textView.setTextColor(context.getColor(R.color.vec_textColor));
            myViewHolder.imageView.setColorFilter(
                    ContextCompat.getColor(context, R.color.vec_textColor), android.graphics.PorterDuff.Mode.SRC_IN
            );
            myViewHolder.imageView.setBackground(
                    ContextCompat.getDrawable(context, R.drawable.vec_bg_button_circle_grey)
            );
        }

        myViewHolder.textView.setText(this.strArr[position]);
        myViewHolder.imageView.setImageResource(this.intArr[position]);

        myViewHolder.imageView.setOnClickListener(view -> {
            myViewHolder.imageView.setSelected(true);
            RatioAdapter.this.selectedPos = position;
            RatioAdapter.this.notifyDataSetChanged();
            new ChooseRatioOnClick(
                    RatioAdapter.this.glitchCamEditorRatioButtonCallback,
                    RatioAdapter.this.ratioChoices,
                    position
            ).onClick(view);
        });
    }



    @Override
    public int getItemCount() {
        return this.ratioChoices.length;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView textView;
        LinearLayout toolcont1;

        public MyViewHolder(View view) {
            super(view);
            this.imageView = (ImageView) view.findViewById(R.id.filter_image);
            this.textView = (TextView) view.findViewById(R.id.filter_text);
            this.toolcont1 = (LinearLayout) view.findViewById(R.id.toolcont1);
        }
    }
}
