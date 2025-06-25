package com.slideshow.maker.features.home.adapter

import android.app.Dialog
import android.content.Intent
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.view.View
import android.widget.Button
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.bumptech.glide.Glide
import com.slideshow.maker.base.adapter.BaseRecyclerViewAdapter
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.project.MyProjectViewModel
import com.slideshow.maker.features.project.ProjectItem
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.imagepickerlib.listener.OnDeleteMode

import com.slideshow.maker.model.TemplateModel
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.utils.GlideUtil
import com.slideshow.maker.utils.StringUtils
import com.slideshow.maker.utils.TimeUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ItemRecentProjectBinding
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class RecentProjectAdapter : BaseRecyclerViewAdapter<ProjectItem, ItemRecentProjectBinding>(),
    OnDeleteMode {

    private val events = MutableLiveData<Boolean>()
    val event: LiveData<Boolean> get() = events
    private var isDeleteMode = false

    override fun bindData(binding: ItemRecentProjectBinding, item: ProjectItem, position: Int) {
        when (item) {
            is ProjectItem.Video -> bindVideo(binding, item.data)
            is ProjectItem.Template -> bindTemplate(binding, item.data)
        }

        binding.toolTipDeleteBtn.visibility = if (isDeleteMode) View.VISIBLE else View.GONE

        val viewModel = MyProjectViewModel()
        binding.toolTipDeleteBtn.setOnClickListener {
            val dialog = Dialog(context, R.style.AppDialogTheme)
            dialog.setContentView(R.layout.dialog_delete_project)
            dialog.show()
            val confirmBtn = dialog.findViewById<Button>(R.id.dialogConfirmBtn)
            val cancelBtn = dialog.findViewById<Button>(R.id.dialogCancelBtn)

            cancelBtn.setOnClickListener { dialog.dismiss() }

            confirmBtn.setOnClickListener {
                dialog.dismiss()
                viewModel.deleteProject(item) { updatedList ->
                    setList(updatedList)
                    if (updatedList.isEmpty()) {
                        events.value = true
                    }
                }
            }
        }

        binding.root.setOnClickListener {
            when (item) {
                is ProjectItem.Video -> openVideo(item.data)
                is ProjectItem.Template -> openTemplate(item.data)
            }
        }
    }

    private fun bindVideo(binding: ItemRecentProjectBinding, item: VideoModel) {
        if (!item.pathImage.isNullOrEmpty()) {
            GlideUtil.loadImage(context, binding.avatar, item.pathImage)
        } else {
            val videoUri = if (item.pathVideo.startsWith("content://") || item.pathVideo.startsWith("file://")) {
                Uri.parse(item.pathVideo)
            } else {
                Uri.fromFile(File(item.pathVideo))
            }

            Glide.with(context)
                .asBitmap()
                .load(videoUri)
                .frame(0)
                .into(binding.avatar)
        }

        // Hiển thị tên video
        binding.nameVideo.text = StringUtils.decodeName(item.nameVideo)

        // Duration
        val duration = getVideoDuration(item.pathVideo)
        binding.duration.text = context.getString(R.string.label_duration, formatDuration(duration))

        // Thời gian tạo
        binding.createOnVideo.text = context.getString(
            R.string.label_created_on_video,
            TimeUtils.convertTime(item.timeCreated)
        )
    }


    private fun bindTemplate(binding: ItemRecentProjectBinding, item: TemplateModel) {
        GlideUtil.loadImage(context, binding.avatar, item.thumbnailPath)
        binding.nameVideo.text = StringUtils.decodeName(item.title)
        val duration = getVideoDuration(item.templatePath)
        binding.duration.text = context.getString(R.string.label_duration, formatDuration(duration))
        binding.createOnVideo.text = context.getString(R.string.label_created_on_video, TimeUtils.convertTime(item.createdAt))
    }

    private fun openVideo(item: VideoModel) {
        val intent = Intent(context, FinalVideoActivity::class.java)
        intent.putExtras(pushBundle(item))
        context.startActivity(intent)
    }

    private fun openTemplate(item: TemplateModel) {
        val intent = Intent(context, FinalVideoActivity::class.java)
        intent.putExtras(pushBundle(item))
        context.startActivity(intent)
    }

    private fun getVideoDuration(videoPath: String): Long {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(videoPath)
            val time = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
            time?.toLong() ?: 0L
        } catch (e: Exception) {
            0L
        } finally {
            retriever.release()
        }
    }

    private fun formatDuration(durationMillis: Long): String {
        val seconds = (durationMillis / 1000) % 60
        val minutes = (durationMillis / (1000 * 60)) % 60
        val hours = (durationMillis / (1000 * 60 * 60))
        return String.format("%02d.%02d.%02d", hours, minutes, seconds)
    }

    override fun toogleDeleteMode(isDelete: Boolean) {
        isDeleteMode = isDelete
        notifyDataSetChanged()
    }
}
