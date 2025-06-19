package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import com.slideshow.maker.features.widget.EditTextApp;
import com.triple.photo.video.maker.R;


public class BubbleInputDialog extends Dialog {
    private static final int MAX_COUNT = 33;
    private BubbleTextView bubbleTextView;
    private final String defaultStr;
    private EditTextApp et_bubble_input;
    private Button iv_action_done;
    private Button iv_add_text_cancel;
    private CompleteCallBack mCompleteCallBack;
    private Context mContext;

    
    public interface CompleteCallBack {
        void onComplete(View view, String str);
    }

    @SuppressLint("ResourceType")
    public BubbleInputDialog(Context context) {
        super(context, 16973840);
        this.mContext = context;
        this.defaultStr = context.getString(R.string.double_click_input_text);
        initView();
    }

    @SuppressLint("ResourceType")
    public BubbleInputDialog(Context context, BubbleTextView bubbleTextView) {
        super(context, 16973840);
        this.mContext = context;
        this.defaultStr = context.getString(R.string.double_click_input_text);
        this.bubbleTextView = bubbleTextView;
        initView();
    }

    public void clear() {
        EditText editText = this.et_bubble_input;
        if (editText != null) {
            editText.setText("");
        }
    }

    public void setBubbleTextView(BubbleTextView bubbleTextView) {
        this.bubbleTextView = bubbleTextView;
        if (this.defaultStr.equals(bubbleTextView.getmStr())) {
            this.et_bubble_input.setText("");
            return;
        }
        this.et_bubble_input.setText(bubbleTextView.getmStr());
        this.et_bubble_input.setSelection(bubbleTextView.getmStr().length());
    }

    private void initView() {
        setContentView(R.layout.fragment_text_editor);
        this.iv_action_done = (Button) findViewById(R.id.addButton);
        this.et_bubble_input = (EditTextApp) findViewById(R.id.edtQuotes);
        this.iv_add_text_cancel = (Button) findViewById(R.id.btnCancel);
        this.et_bubble_input.setFocusable(true);
        this.et_bubble_input.requestFocus();
        this.iv_add_text_cancel.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                BubbleInputDialog.this.dismiss();
            }
        });
        this.et_bubble_input.setOnEditorActionListener(new TextView.OnEditorActionListener() { 
            @Override 
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 6) {
                    return false;
                }
                BubbleInputDialog.this.done();
                return true;
            }
        });
        this.iv_action_done.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (BubbleInputDialog.this.et_bubble_input.getText().toString().trim().length() != 0) {
                    BubbleInputDialog.this.done();
                } else {
                    Toast.makeText(BubbleInputDialog.this.mContext, "please enter text.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override 
    public void show() {
        super.show();
        new Handler().postDelayed(new Runnable() { 
            @Override 
            public void run() {
                ((InputMethodManager) BubbleInputDialog.this.et_bubble_input.getContext().getSystemService(Context.INPUT_METHOD_SERVICE)).toggleSoftInput(0, 2);
            }
        }, 500);
    }

    @Override 
    public void dismiss() {
        super.dismiss();
        ((InputMethodManager) this.et_bubble_input.getContext().getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(this.et_bubble_input.getWindowToken(), 0);
    }

    public void setCompleteCallBack(CompleteCallBack completeCallBack) {
        this.mCompleteCallBack = completeCallBack;
    }

    
    public void done() {
        String str;
        if (Integer.valueOf(this.et_bubble_input.getText().toString().length()).intValue() < 0) {
            Context context = this.mContext;
            Toast.makeText(context, context.getString(R.string.over_text_limit), Toast.LENGTH_SHORT).show();
            return;
        }
        dismiss();
        if (this.mCompleteCallBack != null) {
            if (TextUtils.isEmpty(this.et_bubble_input.getText())) {
                str = "";
            } else {
                str = this.et_bubble_input.getText().toString();
            }
            this.mCompleteCallBack.onComplete(this.bubbleTextView, str);
        }
    }
}
