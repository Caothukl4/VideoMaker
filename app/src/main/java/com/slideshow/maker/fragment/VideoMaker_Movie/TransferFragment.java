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

import com.slideshow.video.PhotoMovieFactory;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.adaper.TransferAdapter;
import com.slideshow.maker.model.VideoMaker_TransferItem;

public class TransferFragment extends Fragment {
    TransferAdapter prewedding_adapter;
    TransferFragmentListener prewedding_mListener;
    RecyclerView prewedding_recyclerTransfer;

    public interface TransferFragmentListener {
        void onTransfer(VideoMaker_TransferItem transferItem);
    }

    public void setTransferFragmentListener(TransferFragmentListener transferFragmentListener) {
        this.prewedding_mListener = transferFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_transfer, viewGroup, false);
        this.prewedding_recyclerTransfer = (RecyclerView) inflate.findViewById(R.id.recyclerTransfer);
        prewedding_setRecyclerTransfer();
        return inflate;
    }

    private void prewedding_setRecyclerTransfer() {
        
        this.prewedding_recyclerTransfer.setHasFixedSize(true);
        this.prewedding_recyclerTransfer.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        ArrayList prewedding_arrayList = new ArrayList();
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_random_transfer_new, getString(R.string.str_random), PhotoMovieFactory.PhotoMovieType.RANDOM));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_gradient_transfer_new, getString(R.string.str_gradient), PhotoMovieFactory.PhotoMovieType.GRADIENT));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_window_transfer_new, getString(R.string.str_window), PhotoMovieFactory.PhotoMovieType.WINDOW));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_tranlastion_transfer_new, getString(R.string.str_tranlation), PhotoMovieFactory.PhotoMovieType.SCALE_TRANS));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_leftright_transfer_new, getString(R.string.str_leftright), PhotoMovieFactory.PhotoMovieType.HORIZONTAL_TRANS));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_up_down_transfer_new, getString(R.string.str_updown), PhotoMovieFactory.PhotoMovieType.VERTICAL_TRANS));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_thaw_transfer_new, getString(R.string.str_thaw), PhotoMovieFactory.PhotoMovieType.THAW));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_scale_transfer_new, getString(R.string.str_scale), PhotoMovieFactory.PhotoMovieType.SCALE));
        TransferAdapter transferAdapter = new TransferAdapter(prewedding_arrayList, getActivity(), new TransferAdapter.TransferAdapterListener() {
            public void onTransferSelected(VideoMaker_TransferItem transferItem) {
                if (TransferFragment.this.prewedding_mListener != null) {
                    TransferFragment.this.prewedding_mListener.onTransfer(transferItem);
                } else {
                    Toast.makeText(TransferFragment.this.getActivity(), TransferFragment.this.getString(R.string.try_again), Toast.LENGTH_SHORT).show();
                }
            }
        });
        this.prewedding_adapter = transferAdapter;
        this.prewedding_recyclerTransfer.setAdapter(transferAdapter);
    }
}
