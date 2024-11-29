package com.slideshow.videomaker.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.TextView;

import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_DiscardDialog extends Dialog {
    Activity prewedding_context;
    TextView prewedding_tvDiscard;
    TextView prewedding_tvKeep;

    public VideoMaker_PreWedding_DiscardDialog(Activity activity) {
        super(activity);
        this.prewedding_context = activity;
        setContentView(R.layout.discard_dialog);
        addControls();
        addEvents();
    }

    private void addEvents() {
        this.prewedding_tvDiscard.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                VideoMaker_PreWedding_DiscardDialog.this.prewedding_context.finish();
            }
        });
        this.prewedding_tvKeep.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                VideoMaker_PreWedding_DiscardDialog.this.dismiss();
            }
        });
    }

    private void addControls() {
        this.prewedding_tvDiscard =  findViewById(R.id.tv_discard);
        this.prewedding_tvKeep =  findViewById(R.id.tv_keep);
        setCanceledOnTouchOutside(true);
    }
}
