package com.slideshow.maker.features.project.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.slideshow.maker.model.VideoSampleModel
import com.triple.photo.video.maker.R

class VideoAdapter(
    private val videoList: List<VideoSampleModel>,
    private val listener: OnVideoClickListener // Thêm listener vào constructor
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    class VideoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgThumbnail: ImageView = view.findViewById(R.id.imgThumbnail)
        val txtTitle: TextView = view.findViewById(R.id.txtTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_sample_video, parent, false)
        return VideoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val video = videoList[position]
        holder.txtTitle.text = video.nameVideo
        holder.imgThumbnail.setImageResource(video.imageRes) // Nếu dùng ảnh drawable
        // Bắt sự kiện click và gọi listener
        holder.itemView.setOnClickListener {
            listener.onVideoClick(video)
        }
    }

    override fun getItemCount(): Int = videoList.size
}
interface OnVideoClickListener {
    fun onVideoClick(video: VideoSampleModel)
}