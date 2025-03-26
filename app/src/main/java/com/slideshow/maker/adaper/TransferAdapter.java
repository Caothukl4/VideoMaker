package com.slideshow.maker.adaper;

import static android.view.View.GONE;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FilterType;
import com.slideshow.maker.model.VideoMaker_TransferItem;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import de.hdodenhof.circleimageview.CircleImageView;

public class TransferAdapter extends RecyclerView.Adapter<TransferAdapter.ViewHolderTransfer> {
    TransferAdapterListener prewedding_listener;
    Context prewedding_mContext;
    int prewedding_row_selected = 0;
    ArrayList<VideoMaker_TransferItem> prewedding_transferItemArrayList;
    private final Set<Integer> viewedAdPositions = new HashSet<>();

    public interface TransferAdapterListener {
        void onTransferSelected(VideoMaker_TransferItem transferItem);
    }

    public TransferAdapter(ArrayList<VideoMaker_TransferItem> arrayList, Context context, TransferAdapterListener transferAdapterListener) {
        this.prewedding_transferItemArrayList = arrayList;
        this.prewedding_mContext = context;
        this.prewedding_listener = transferAdapterListener;
    }

    public ViewHolderTransfer onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolderTransfer(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_transfer, viewGroup, false));
    }

    @SuppressLint("ResourceType")
    public void onBindViewHolder(ViewHolderTransfer viewHolderTransfer, int i) {
        VideoMaker_TransferItem mTransferItem=prewedding_transferItemArrayList.get(i);
        viewHolderTransfer.ic_ads.setVisibility(GONE);
        if (this.prewedding_row_selected == i) {
            viewHolderTransfer.prewedding_imgTransfer.setImageResource(this.prewedding_transferItemArrayList.get(i).getImgRes());
            viewHolderTransfer.prewedding_imgTransfer.setBorderWidth(4);
            viewHolderTransfer.prewedding_imgTransfer.setBorderColor(this.prewedding_mContext.getResources().getColor(R.color.colorPrimary));
            viewHolderTransfer.prewedding_nameTransfer.setText(this.prewedding_transferItemArrayList.get(i).getName());
            viewHolderTransfer.prewedding_nameTransfer.setTextColor(this.prewedding_mContext.getResources().getColor(R.color.black));
            return;
        }
        if (i == 0) {
            viewHolderTransfer.prewedding_imgTransfer.setImageResource(R.drawable.vb_random_transfer_new_un_slected);
        } else {
            viewHolderTransfer.prewedding_imgTransfer.setImageResource(this.prewedding_transferItemArrayList.get(i).getImgRes());
        }
        viewHolderTransfer.prewedding_imgTransfer.setBorderWidth(0);
        viewHolderTransfer.prewedding_imgTransfer.setBorderColor(Color.TRANSPARENT);
        viewHolderTransfer.prewedding_nameTransfer.setText(this.prewedding_transferItemArrayList.get(i).getName());
        viewHolderTransfer.prewedding_nameTransfer.setTextColor(this.prewedding_mContext.getResources().getColor(R.color.black));
        if (shouldShowAd(mTransferItem.getName()) && !viewedAdPositions.contains(i)&& FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.TRANSITION_SELECTED_INTER).isOn()) {
            viewHolderTransfer.ic_ads.setVisibility(View.VISIBLE);
        } else {
            viewHolderTransfer.ic_ads.setVisibility(GONE);
        }

    }
    private boolean shouldShowAd(String transferName) {
        return transferName == prewedding_mContext.getString(R.string.str_window) || transferName == prewedding_mContext.getString(R.string.str_leftright) ||
                transferName == prewedding_mContext.getString(R.string.str_updown)  || transferName == prewedding_mContext.getString(R.string.str_scale) ;
    }

    public int getItemCount() {
        return this.prewedding_transferItemArrayList.size();
    }

    public class ViewHolderTransfer extends RecyclerView.ViewHolder {
        CircleImageView prewedding_imgTransfer;
        TextView prewedding_nameTransfer;
        ImageView ic_ads;

        public ViewHolderTransfer(View view) {
            super(view);
            this.prewedding_imgTransfer = (CircleImageView) view.findViewById(R.id.transfer_img);
            this.prewedding_nameTransfer = (TextView) view.findViewById(R.id.transfer_txt);
            ic_ads = view.findViewById(R.id.ic_ads);
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    if (ViewHolderTransfer.this.getAdapterPosition() < TransferAdapter.this.prewedding_transferItemArrayList.size()) {
                        VideoMaker_TransferItem selectedTransfer = prewedding_transferItemArrayList.get(position);
                        if (shouldShowAd(selectedTransfer.getName()) && !viewedAdPositions.contains(position)) {
                            viewedAdPositions.add(position);
                        }

                        TransferAdapter.this.prewedding_listener.onTransferSelected(selectedTransfer);

                        int previousSelected = prewedding_row_selected;
                        prewedding_row_selected = position;

                        if (previousSelected != prewedding_row_selected) {
                            notifyItemChanged(previousSelected);
                        }
                        notifyItemChanged(prewedding_row_selected);
                    }
                }
            });
        }
    }
}
