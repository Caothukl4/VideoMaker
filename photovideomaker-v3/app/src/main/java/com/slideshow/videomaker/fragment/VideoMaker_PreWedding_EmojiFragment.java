package com.slideshow.videomaker.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_PhotoEditor;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_EmojiFragment extends Fragment {

    public EmojiListener prewedding_mEmojiListener;
    RecyclerView prewedding_recyclerView;

    public interface EmojiListener {
        void onEmojiClick(String str);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_image_emoji, viewGroup, false);
        this.prewedding_recyclerView = inflate.findViewById(R.id.recyclerEmoji);
        this.prewedding_recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 7));
        this.prewedding_recyclerView.setAdapter(new EmojiAdapter());
        return inflate;
    }

    public void setEmojiListener(EmojiListener emojiListener) {
        this.prewedding_mEmojiListener = emojiListener;
    }

    public class EmojiAdapter extends RecyclerView.Adapter<EmojiAdapter.ViewHolder> {
        ArrayList<String> prewedding_emojiList = VideoMaker_PreWedding_PhotoEditor.getEmojis(VideoMaker_PreWedding_EmojiFragment.this.getActivity());

        public EmojiAdapter() {
        }

        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_emoji, viewGroup, false));
        }

        public void onBindViewHolder(ViewHolder viewHolder, int i) {
            viewHolder.prewedding_txtEmoji.setText(this.prewedding_emojiList.get(i));
        }

        public int getItemCount() {
            return this.prewedding_emojiList.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            TextView prewedding_txtEmoji;

            public ViewHolder(View view) {
                super(view);
                this.prewedding_txtEmoji =  view.findViewById(R.id.txtEmoji);
                view.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (VideoMaker_PreWedding_EmojiFragment.this.prewedding_mEmojiListener != null) {
                            VideoMaker_PreWedding_EmojiFragment.this.prewedding_mEmojiListener.onEmojiClick(EmojiAdapter.this.prewedding_emojiList.get(ViewHolder.this.getLayoutPosition()));
                        }
                    }
                });
            }
        }
    }
}
