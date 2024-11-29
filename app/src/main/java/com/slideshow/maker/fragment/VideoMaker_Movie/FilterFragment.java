package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.adaper.FilterAdapter;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FilterType;

public class FilterFragment extends Fragment {
    FilterAdapter prewedding_adapter;
    FilterFragmentListener prewedding_mfilterFragmentListener;
    RecyclerView prewedding_recyclerFilter;

    public interface FilterFragmentListener {
        void onFilter(FilterItem filterItem);
    }

    public void setFilterFragmentListener(FilterFragmentListener filterFragmentListener) {
        this.prewedding_mfilterFragmentListener = filterFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_filter, viewGroup, false);
        this.prewedding_recyclerFilter = (RecyclerView) inflate.findViewById(R.id.recyclerFilter);
        prewedding_setRecyclerFilter();
        return inflate;
    }

    private void prewedding_setRecyclerFilter() {
        this.prewedding_recyclerFilter.setHasFixedSize(true);
        this.prewedding_recyclerFilter.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FilterItem(R.drawable.vb_filter_new,getString(R.string.text_filter_1), FilterType.NONE));
        arrayList.add(new FilterItem(R.drawable.vb_filter_black_white,getString(R.string.text_filter_2), FilterType.GRAY));
        arrayList.add(new FilterItem(R.drawable.vb_filter_snow_new,getString(R.string.text_filter_3), FilterType.SNOW));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l1_new, getString(R.string.text_filter_4), FilterType.LUT1));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l2_new, getString(R.string.text_filter_5), FilterType.LUT2));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l3_new, getString(R.string.text_filter_6), FilterType.LUT3));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l4_new, getString(R.string.text_filter_7), FilterType.LUT4));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l5_new, getString(R.string.text_filter_8), FilterType.LUT5));
        arrayList.add(new FilterItem(R.drawable.vb_filter_cameo_new,getString(R.string.text_filter_9), FilterType.CAMEO));
        FilterAdapter filterAdapter = new FilterAdapter(arrayList, getActivity(), new FilterAdapter.FilterAdapterListener() {
            public void onFilterSelected(FilterItem filterItem) {
                if (FilterFragment.this.prewedding_mfilterFragmentListener != null) {
                    FilterFragment.this.prewedding_mfilterFragmentListener.onFilter(filterItem);
                } else {
                    Toast.makeText(FilterFragment.this.getActivity(), FilterFragment.this.getString(R.string.try_again), Toast.LENGTH_SHORT).show();
                }
            }
        });
        this.prewedding_adapter = filterAdapter;
        this.prewedding_recyclerFilter.setAdapter(filterAdapter);
    }
}
