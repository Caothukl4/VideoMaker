package com.slideshow.maker.adaper;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.triple.photo.video.maker.R;

import java.util.List;

public class ButtonAdapter extends RecyclerView.Adapter<ButtonAdapter.ButtonViewHolder> {

    private List<String> buttonTexts;
    private int selectedPosition = 0; // Vị trí nút được chọn
    private OnButtonClickListener listener; // Callback interface

    public ButtonAdapter(List<String> buttonTexts, OnButtonClickListener listener) {
        this.buttonTexts = buttonTexts;
        this.listener = listener; // Truyền callback từ Activity/Fragment

    }

    @NonNull
    @Override
    public ButtonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_button, parent, false);
        return new ButtonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ButtonViewHolder holder, @SuppressLint("RecyclerView") int position) {
        // Gán text cho nút

        holder.button.setText(buttonTexts.get(position));
        // Kiểm tra trạng thái để thay đổi background
        if (position == selectedPosition ) {
            holder.button.setBackgroundResource(R.drawable.btn_music_check);
        } else {
            holder.button.setBackgroundResource(R.drawable.btn_music_uncheck);
        }

        // Xử lý sự kiện bấm vào nút
        holder.button.setOnClickListener(v -> {
            // Cập nhật vị trí nút được chọn
            int oldPosition = selectedPosition;
            selectedPosition = position;

            // Cập nhật lại cả nút mới và nút cũ để giao diện thay đổi
            notifyItemChanged(oldPosition); // Làm mới nút trước đó
            notifyItemChanged(selectedPosition); // Làm mới nút hiện tại
            // Gọi callback ra ngoài
            if (listener != null) {
                listener.onButtonClick(position); // Truyền vị trí nút được bấm
            }
        });
    }



    @Override
    public int getItemCount() {
        return buttonTexts.size();
    }

    static class ButtonViewHolder extends RecyclerView.ViewHolder {
        Button button;

        public ButtonViewHolder(@NonNull View itemView) {
            super(itemView);
            button = itemView.findViewById(R.id.button);
        }
    }
}
