package com.slideshow.maker.features.intro

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class AdsViewAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    private var lisFragment: MutableList<AdsFragment> = mutableListOf()

    override fun createFragment(position: Int): Fragment {
        return lisFragment[position]
    }


    fun addFragment(position: Int) {
        lisFragment.add(AdsFragment.newInstance(position))
    }

    override fun getItemCount(): Int {
        return lisFragment.size
    }

    fun getCurrentFragment(position: Int): AdsFragment {
        return lisFragment[position]
    }

}