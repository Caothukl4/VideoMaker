package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_TuneImage;

import android.content.Context;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.slideshow.maker.listener.TuneImageFragmentListener;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_TuneViewPagerAdapter extends FragmentPagerAdapter implements VideoMaker_PreWedding_BrightnessFragment.BrightnessFragmentListener, VideoMaker_PreWedding_ContrastFragment.ConstrastFragmentListener, VideoMaker_PreWedding_HueFragment.HueFragmentListener, VideoMaker_PreWedding_SaturationFragment.SaturationFragmentListener {
    private final Fragment[] prewedding_chilFragment;
    private final Context prewedding_mContext;
    TuneImageFragmentListener prewedding_mlistener;

    public CharSequence getPageTitle(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : prewedding_mContext.getString(R.string.text_tune_1) : prewedding_mContext.getString(R.string.text_tune_2) : prewedding_mContext.getString(R.string.text_tune_3) : prewedding_mContext.getString(R.string.text_tune_4);
    }

    public VideoMaker_PreWedding_TuneViewPagerAdapter(FragmentManager fragmentManager, Context context, TuneImageFragmentListener tuneImageFragmentListener) {
        super(fragmentManager);
        VideoMaker_PreWedding_BrightnessFragment brightnessFragment = new VideoMaker_PreWedding_BrightnessFragment();
        brightnessFragment.setBrightnessListener(this);
        VideoMaker_PreWedding_ContrastFragment contrastFragment = new VideoMaker_PreWedding_ContrastFragment();
        contrastFragment.setConstrastListener(this);
        VideoMaker_PreWedding_HueFragment hueFragment = new VideoMaker_PreWedding_HueFragment();
        hueFragment.setHueListener(this);
        VideoMaker_PreWedding_SaturationFragment saturationFragment = new VideoMaker_PreWedding_SaturationFragment();
        saturationFragment.setSaturationListener(this);
        this.prewedding_chilFragment = new Fragment[]{brightnessFragment, contrastFragment, hueFragment, saturationFragment};
        this.prewedding_mContext = context;
        this.prewedding_mlistener = tuneImageFragmentListener;
    }

    public Fragment getItem(int i) {
        return this.prewedding_chilFragment[i];
    }

    public int getCount() {
        return this.prewedding_chilFragment.length;
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        VideoMaker_PreWedding_TuneViewPagerAdapter.super.setPrimaryItem(viewGroup, i, obj);
    }

    public void onBrightnessChoose(int i) {
        this.prewedding_mlistener.onBrightnessChanged(i);
    }

    public void onConstrastChoose(int i) {
        this.prewedding_mlistener.onConstrantChanged(i);
    }

    public void onHueChoose(int i) {
        this.prewedding_mlistener.onHueChanged(i);
    }

    public void onSaturationChoose(int i) {
        this.prewedding_mlistener.onSaturationChanged(i);
    }
}
