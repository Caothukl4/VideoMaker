package com.slideshow.maker.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.TextView;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.slideshow.maker.Activitie.MovieActivity;
import com.slideshow.maker.Activitie.ResultActivity;
import com.triple.photo.video.maker.R;

public class PhotoDiscardDialog extends Dialog {
    Activity prewedding_context;
    TextView prewedding_tvDiscard;
    TextView prewedding_tvKeep;
    private static final MutableLiveData<Boolean> events = new MutableLiveData<>();
    public static LiveData<Boolean> getEvent(){
        return events;
    }

    public PhotoDiscardDialog(Activity activity) {
        super(activity);
        this.prewedding_context = activity;
        setContentView(R.layout.dialog_discard);


        prewedding_addControls();
        prewedding_addEvents();
    }

    private void prewedding_addEvents() {
        this.prewedding_tvDiscard.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                PhotoDiscardDialog.this.prewedding_context.finish();
                events.setValue(true);
                if (PhotoDiscardDialog.this.prewedding_context instanceof MovieActivity) {
                    ((MovieActivity) PhotoDiscardDialog.this.prewedding_context).prewedding_destroyMovie();

                } if (PhotoDiscardDialog.this.prewedding_context instanceof ResultActivity) {
                    ((ResultActivity) PhotoDiscardDialog.this.prewedding_context).prewedding_destroyMovie();

                }
            }
        });
        this.prewedding_tvKeep.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                PhotoDiscardDialog.this.dismiss();
            }
        });
    }

    private void prewedding_addControls() {
        this.prewedding_tvDiscard = (TextView) findViewById(R.id.tvDiscard);
        this.prewedding_tvKeep = (TextView) findViewById(R.id.tvStayHere);
        setCanceledOnTouchOutside(true);
    }

}
