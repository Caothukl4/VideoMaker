package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker;

import android.content.Context;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.slideshow.maker.listener.StickerListener;

public class VideoMaker_PreWedding_StickerViewPagerAdapter extends FragmentPagerAdapter implements StickerListener {
    private Fragment[] prewedding_chilFragment;
    private Context prewedding_mContext;
    StickerViewPagerAdapterListener prewedding_mlistener;

    public interface StickerViewPagerAdapterListener {
        void onSticker(int i);
    }

    public CharSequence getPageTitle(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "Firework" : "Flowers" : "Chistmas" : "Light" : "Heart";
    }

    public VideoMaker_PreWedding_StickerViewPagerAdapter(FragmentManager fragmentManager, Context context, StickerViewPagerAdapterListener stickerViewPagerAdapterListener) {
        super(fragmentManager);

        VideoMaker_PreWedding_ChistmasFragment chistmasFragment = new VideoMaker_PreWedding_ChistmasFragment();
        chistmasFragment.setStickerListener(this);
        VideoMaker_PreWedding_LightFragment lightFragment = new VideoMaker_PreWedding_LightFragment();
        lightFragment.setStickerListener(this);
        VideoMaker_PreWedding_LoveFragment loveFragment = new VideoMaker_PreWedding_LoveFragment();
        loveFragment.setStickerListener(this);
        VideoMaker_PreWedding_FlowersFragment flowersFragment = new VideoMaker_PreWedding_FlowersFragment();
        flowersFragment.setStickerListener(this);
        VideoMaker_PreWedding_FireWorkFragment fireWorkFragment = new VideoMaker_PreWedding_FireWorkFragment();
        fireWorkFragment.setStickerListener(this);
        this.prewedding_chilFragment = new Fragment[]{loveFragment, lightFragment, chistmasFragment, flowersFragment, fireWorkFragment};
        this.prewedding_mContext = context;
        this.prewedding_mlistener = stickerViewPagerAdapterListener;
    }

    public VideoMaker_PreWedding_StickerViewPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    public Fragment getItem(int i) {
        return this.prewedding_chilFragment[i];
    }

    public int getCount() {
        return this.prewedding_chilFragment.length;
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        VideoMaker_PreWedding_StickerViewPagerAdapter.super.setPrimaryItem(viewGroup, i, obj);
    }

    public void onStickerClick(int i) {
        this.prewedding_mlistener.onSticker(i);
    }
}
