package com.slideshow.videomaker.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import java.util.ArrayList;
import java.util.List;

public class VideoMaker_PreWedding_ViewPagerAdapter extends FragmentPagerAdapter {
    private final List<Fragment> prewedding_mFragmentList = new ArrayList();
    private final List<String> prewedding_mFragmentTitleList = new ArrayList();

    public int getItemPosition(Object obj) {
        return -2;
    }

    public VideoMaker_PreWedding_ViewPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    public Fragment getItem(int i) {
        return this.prewedding_mFragmentList.get(i);
    }

    public int getCount() {
        return this.prewedding_mFragmentList.size();
    }

    public void addFrag(Fragment fragment, String str) {
        this.prewedding_mFragmentList.add(fragment);
        this.prewedding_mFragmentTitleList.add(str);
    }

    public CharSequence getPageTitle(int i) {
        return this.prewedding_mFragmentTitleList.get(i);
    }
}
