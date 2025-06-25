package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.makeramen.roundedimageview.RoundedImageView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.FilterTypesName;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.VfxButtonCallback;
import com.triple.photo.video.maker.R;


public class GlitchEffectsAdaptr extends RecyclerView.Adapter<GlitchEffectsAdaptr.MyViewHolder> {
    public static boolean effectStarted = false;
    private static float xStartTouch;
    Context context;
    VfxButtonCallback glitchCamEditorVfxButtonCallback;
    Handler handler = new Handler();
    String[] names;
    Runnable runnable;

    public GlitchEffectsAdaptr(Context context, String[] strArr, VfxButtonCallback vfxButtonCallback) {
        this.context = context;
        this.names = strArr;
        this.glitchCamEditorVfxButtonCallback = vfxButtonCallback;
    }

    void startEffect(final int i) {
        Runnable r0 = new Runnable() {
            @Override
            public void run() {
                GlitchEffectsAdaptr.this.glitchCamEditorVfxButtonCallback.startAddEffect(i + 1);
                GlitchEffectsAdaptr.effectStarted = true;
            }
        };
        this.runnable = r0;
        this.handler.postDelayed(r0, 200);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.context).inflate(R.layout.filter_button, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(final MyViewHolder myViewHolder, int i) {
        int adapterPosition = myViewHolder.getAdapterPosition();
        if (adapterPosition == RecyclerView.NO_POSITION) {
            return; // Tránh lỗi khi ViewHolder không hợp lệ
        }

        myViewHolder.textView.setText(this.names[adapterPosition]);
        int[] icons = FilterTypesName.getFilterIcons();
        if (adapterPosition >= 0 && adapterPosition < icons.length) {
            myViewHolder.imageView.setImageResource(icons[adapterPosition]);
        } else {
            myViewHolder.imageView.setImageResource(R.drawable.vb_filter_new); // hoặc ẩn ImageView
        }

        myViewHolder.bg_borderview.setVisibility(View.GONE);

        myViewHolder.bg_adsView.setVisibility((adapterPosition + 1) % 2 == 0 ? View.VISIBLE : View.GONE);

        myViewHolder.toolcont1.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                int currentPosition = myViewHolder.getAdapterPosition(); // Lấy vị trí chính xác
                if (currentPosition == RecyclerView.NO_POSITION) {
                    return false;
                }

                if (action == MotionEvent.ACTION_DOWN) {
                    GlitchEffectsAdaptr.xStartTouch = motionEvent.getX();
                    GlitchEffectsAdaptr.this.startEffect(currentPosition);
                    Log.d("GlitchVideoTestClick", "" + currentPosition);
                    myViewHolder.bg_borderview.setBackgroundResource(R.drawable.cancel_background);
                } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                    if (GlitchEffectsAdaptr.this.runnable != null) {
                        GlitchEffectsAdaptr.this.handler.removeCallbacks(GlitchEffectsAdaptr.this.runnable);
                    }
                    if (GlitchEffectsAdaptr.effectStarted) {
                        GlitchEffectsAdaptr.effectStarted = false;
                        GlitchEffectsAdaptr.this.glitchCamEditorVfxButtonCallback.endAddEffect(currentPosition, motionEvent.getX() - GlitchEffectsAdaptr.xStartTouch);
                    }
                    myViewHolder.bg_borderview.setBackgroundResource(R.drawable.cancel_button_background);
                }
                return true;
            }
        });
    }


    @Override
    public int getItemCount() {
        return this.names.length;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        ViewGroup bg_adsView;
        ViewGroup bg_borderview;
        RoundedImageView imageView;
        TextView textView;
        LinearLayout toolcont1;

        public MyViewHolder(View view) {
            super(view);
            this.imageView = (RoundedImageView) view.findViewById(R.id.filter_image);
            this.bg_adsView = (ViewGroup) view.findViewById(R.id.filter_image_ads);
            this.bg_borderview = (ViewGroup) view.findViewById(R.id.filter_image_selected_layout);
            this.textView = (TextView) view.findViewById(R.id.filter_text);
            this.toolcont1 = (LinearLayout) view.findViewById(R.id.toolcont1);
        }
    }
}
