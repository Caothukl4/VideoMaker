package com.slideshow.maker.ads;


import com.slideshow.maker.base.WorkingManager;
import com.slideshow.maker.utils.ThreadUtils;

import java.util.Objects;

public class FullScreenDialogManager {
    private static volatile FullScreenDialogManager manage = null;
    public FullScreenDialogAds loadingAdsDialog;
    public boolean isShowing = false;
    private FullScreenDialogListener fullScreenDialogListener;

    public static FullScreenDialogManager getInstance() {
        if (manage == null) {
            synchronized (FullScreenDialogManager.class) {
                if (manage == null) {
                    manage = new FullScreenDialogManager();
                }
            }
        }
        return manage;
    }

    public void showDialog(FullScreenDialogListener fullScreenDialogListener) {
        if (isShowing) return;
        if (loadingAdsDialog == null) {
            loadingAdsDialog = new FullScreenDialogAds();
        }
        this.fullScreenDialogListener = fullScreenDialogListener;
        try {
            loadingAdsDialog.show(Objects.requireNonNull(WorkingManager.getTopActivity()).getSupportFragmentManager(), FullScreenDialogAds.class.getName());
        } finally {
            isShowing = true;
        }
    }

    public void hideDialog() {
        fullScreenDialogListener = null;
        try {
            if (loadingAdsDialog != null) {
                loadingAdsDialog.dismissAllowingStateLoss();
            }
        } finally {
            loadingAdsDialog = null;
            isShowing = false;
        }
    }

    public void showAd() {
        if (fullScreenDialogListener != null) {
            fullScreenDialogListener.onShowAd();
        } else {
            ThreadUtils.runOnMainThread(this::hideDialog);
        }
    }

    public void handleShowAd() {
        if (loadingAdsDialog != null) {
            loadingAdsDialog.handleShowAd();
        } else {
            ThreadUtils.runOnMainThread(this::hideDialog);
        }
    }

    public interface FullScreenDialogListener {
        void onShowAd();
    }
}
