package com.slideshow.maker.vec.common.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.slideshow.maker.vec.common.VECModel;

import java.util.ArrayList;
import java.util.List;

public class VECAdapter<M extends VECModel, VH extends VECAdapter.VECViewHolder> extends RecyclerView.Adapter<VH> {

    Context context;
    LayoutInflater inflater;
    List<M> modelList;

    public VECAdapter(@NonNull Context context, @NonNull List<M> modelList) {
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.modelList = modelList;
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {

    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = this.inflater.inflate(getLayoutId(), parent, false);
        return (VH) new VECViewHolder(view);
    }

    @Override
    public int getItemCount() {
        return getModelList().size();
    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public LayoutInflater getInflater() {
        return inflater;
    }

    public void setInflater(LayoutInflater inflater) {
        this.inflater = inflater;
    }

    public int getLayoutId() {
        return 0;
    }

    public List<M> getModelList() {
        return modelList;
    }

    public void setModelList(List<M> modelList) {
        this.modelList = modelList;
    }

    public void updateList(@NonNull List<M> newList) {
        getModelList().clear();
        getModelList().addAll(new ArrayList<>(newList));
        this.notifyDataSetChanged();
    }

    public class VECViewHolder extends RecyclerView.ViewHolder {

        public VECViewHolder(@NonNull View itemView) {
            super(itemView);
        }

    }
}
