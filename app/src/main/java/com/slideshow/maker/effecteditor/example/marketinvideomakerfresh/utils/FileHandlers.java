package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.FileProvider;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.interfaces.FileTools;

import java.io.File;
import java.util.ArrayList;


public class FileHandlers {
    private static final String TAG = "Delete File";
    private Context context;
    private FileTools tools;

    public FileHandlers(Context context) {
        this.context = context;
    }

    public FileHandlers(Context context, FileTools fileTools) {
        this.context = context;
        this.tools = fileTools;
    }

    public void deleteFile(final String str, String str2) {
        final Dialog dialog = new Dialog(this.context);
        dialog.setContentView(R.layout.delete_dailog);
        ((TextView) dialog.findViewById(R.id.exit_btn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    dialog.dismiss();
                    File file = new File(str);
                    if (file.delete()) {
                        FileHandlers.this.context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
                        Log.e(FileHandlers.TAG, "onClick path : " + str);
                        FileHandlers.this.tools.isDeleted(true);
                    } else {
                        Log.e(FileHandlers.TAG, "onClick path : " + str);
                        FileHandlers.this.tools.isDeleted(false);
                    }
                } catch (Exception e) {
                    Log.e(FileHandlers.TAG, "onClick: " + e.getMessage());
                }
            }
        });
        ((TextView) dialog.findViewById(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void shareTOALL(String str) {
        String string = this.context.getResources().getString(R.string.app_name);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.SUBJECT", string);
        Uri uriForFile = FileProvider.getUriForFile(this.context, this.context.getPackageName()+".provider", new File(str));
        intent.setType("video/*");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        this.context.startActivity(Intent.createChooser(intent, "Share Video"));
    }

    public void shareMultiple(ArrayList<Uri> arrayList) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType("video/*");
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        this.context.startActivity(Intent.createChooser(intent, "Share Video(s)"));
    }
}
