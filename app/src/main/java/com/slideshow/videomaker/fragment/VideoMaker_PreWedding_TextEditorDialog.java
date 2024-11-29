package com.slideshow.videomaker.fragment;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import com.slideshow.maker.features.widget.EditTextApp;
import com.slideshow.videomaker.activity.VideoMaker_PreWedding_EditPhotoActivity;
import com.triple.photo.video.maker.R;

import java.util.Objects;

public class VideoMaker_PreWedding_TextEditorDialog extends Dialog implements View.OnClickListener {
    private final VideoMaker_PreWedding_EditPhotoActivity prewedding_context;

    public EditTextApp prewedding_edtQuotes;
    private TextFragmentListener prewedding_listener;

    public interface TextFragmentListener {
        void onText(String str);
    }

    public void setTextListener(TextFragmentListener textFragmentListener) {
        this.prewedding_listener = textFragmentListener;
    }

    @Override
    protected void onStart() {
        super.onStart();
        setWindowParams();
    }

    private void setWindowParams() {
        Objects.requireNonNull(getWindow()).setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
    }

    @SuppressLint("MissingInflatedId")
    public VideoMaker_PreWedding_TextEditorDialog(final VideoMaker_PreWedding_EditPhotoActivity r4, String str) {
        super(r4);
        this.prewedding_context = r4;
        setContentView(R.layout.fragment_text_editor);
        prewedding_edtQuotes = (findViewById(R.id.edtQuotes));
        findViewById(R.id.btnCancel).setOnClickListener(this);
        findViewById(R.id.addButton).setOnClickListener(this);
        if (!str.equals(r4.getString(R.string.doubletap))) {
            this.prewedding_edtQuotes.setText(str);
        }
        if (this.prewedding_edtQuotes.requestFocus()) {
            new Handler().postDelayed(new Runnable() {
                @SuppressLint("WrongConstant")
                public void run() {
                    ((InputMethodManager) r4.getSystemService("input_method")).showSoftInput(VideoMaker_PreWedding_TextEditorDialog.this.prewedding_edtQuotes, 1);
                }
            }, 200);
        }
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnCancel:
                dismiss();
                return;
            case R.id.addButton:
                String obj = this.prewedding_edtQuotes.getText().toString().trim(); // Lấy giá trị và loại bỏ khoảng trắng

                // Kiểm tra xem giá trị có rỗng không
                if (obj.isEmpty()) {
                    // Hiển thị cảnh báo khi không nhập gì
                    Toast.makeText(getContext(), getContext().getString(R.string.text_10), Toast.LENGTH_SHORT).show();

                    return; // Dừng lại nếu không có gì được nhập
                }

                // Nếu có văn bản nhập vào, gọi listener và đóng dialog
                TextFragmentListener textFragmentListener = this.prewedding_listener;
                if (textFragmentListener != null) {
                    textFragmentListener.onText(obj + " ");
                    dismiss();
                    return;
                }
                return;
            default:
        }

    }
}
