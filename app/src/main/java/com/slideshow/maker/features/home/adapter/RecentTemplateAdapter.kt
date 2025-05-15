package com.slideshow.maker.features.home.adapter

import android.app.Dialog
import android.content.Intent
import android.media.MediaMetadataRetriever
import android.util.Log
import android.view.View
import android.widget.Button
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.slideshow.maker.base.adapter.BaseRecyclerViewAdapter
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.project.MyTemplateViewModel
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.imagepickerlib.listener.OnDeleteMode
import com.slideshow.maker.model.TemplateModel
import com.slideshow.maker.utils.GlideUtil
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ItemRecentProjectBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class RecentTemplateAdapter : BaseRecyclerViewAdapter<TemplateModel, ItemRecentProjectBinding>(), OnDeleteMode {
    private val events = MutableLiveData<Boolean>()
    val event: LiveData<Boolean> get() = events
    private var isDeleteMode = false
    private lateinit var activityResultLauncher: ActivityResultLauncher<Intent>

    override fun bindData(binding: ItemRecentProjectBinding, item: TemplateModel, position: Int) {
        // Load ảnh cho video từ đường dẫn item.pathImage
        GlideUtil.loadImage(context, binding.avatar, item.thumbnailPath)

        // Hiển thị tên video
        binding.nameVideo.text = item.title

        // Lấy thời gian video
        val duration: Long = getVideoDuration(item.templatePath)

        // ✅ Đặt log kiểm tra duration
        Log.d("RecentTemplateAdapter", "Video duration for ${item.templatePath}: $duration ms")

        // Hiển thị thời gian video đã chuyển đổi
        binding.duration.text = context.getString(R.string.label_duration, formatDuration(duration))

        // Hiển thị ngày tạo video
        binding.createOnVideo.text = context.getString(
            R.string.label_created_on_video, TimeUtils.convertTime(item.createdAt)
        )

        // Thực hiện hành động khi nhấn vào item
        itemListener(item, binding)

        // Hiển thị hoặc ẩn nút xóa
        binding.toolTipDeleteBtn.visibility = if (isDeleteMode) View.VISIBLE else View.GONE
    }

    private fun getVideoDuration(videoPath: String): Long {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(videoPath)
            val time = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
            val duration = time?.toLong() ?: 0L
            Log.d("RecentTemplateAdapter", "getVideoDuration: path=$videoPath, duration=$duration ms")
            duration
        } catch (e: Exception) {
            Log.e("RecentTemplateAdapter", "getVideoDuration error: ${e.message}")
            0L
        } finally {
            retriever.release()
        }
    }


    // Chuyển đổi thời gian từ mili giây sang định dạng phút:giây
    private fun formatDuration(duration: Int): String {
        // Kiểm tra giá trị duration để đảm bảo không phải số âm
        if (duration < 0) {
            return "00.00" // Trả về giá trị mặc định nếu duration không hợp lệ
        }

        // Chuyển đổi thời gian từ mili giây sang phút và giây
        val minutes = (duration / 1000) / 60
        val seconds = (duration / 1000) % 60

        // Trả về chuỗi định dạng MM:SS
        return String.format("%02d.%02d", minutes, seconds)
    }



    // Hàm chuyển đổi milliseconds thành định dạng giờ:phút:giây
    private fun formatDuration(durationMillis: Long): String {
        val seconds = (durationMillis / 1000) % 60
        val minutes = (durationMillis / (1000 * 60)) % 60
        val hours = (durationMillis / (1000 * 60 * 60))

        return String.format("%02d.%02d.%02d", hours, minutes, seconds)

    }



    object TimeUtils {
        fun convertTime(timeCreated: Long): String {
            // Đảm bảo rằng định dạng bao gồm năm đầy đủ (yyyy)
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) // Hoặc bạn có thể tùy chỉnh định dạng
            return sdf.format(Date(timeCreated))
        }
        fun formatDuration(duration: Long): String {
            val hours = TimeUnit.MILLISECONDS.toHours(duration)
            val minutes = TimeUnit.MILLISECONDS.toMinutes(duration) - TimeUnit.HOURS.toMinutes(hours)
            val seconds = TimeUnit.MILLISECONDS.toSeconds(duration) - TimeUnit.MINUTES.toSeconds(
                TimeUnit.MILLISECONDS.toMinutes(duration))

            return String.format("%02d.%02d.%02d", hours, minutes, seconds) // "hh:mm:ss"
        }
    }



    private fun itemListener(item: TemplateModel, binding: ItemRecentProjectBinding) {

        val templateModel = MyTemplateViewModel()

        binding.toolTipDeleteBtn.setOnClickListener {
            val dialog = Dialog(context, R.style.AppDialogTheme)
            dialog.setContentView(R.layout.dialog_delete_project)
            dialog.show()
            val confirmBtn = dialog.findViewById<Button>(R.id.dialogConfirmBtn)
            val cancelBtn = dialog.findViewById<Button>(R.id.dialogCancelBtn)

            cancelBtn.setOnClickListener {
                dialog.dismiss()
            }

            confirmBtn.setOnClickListener {
                dialog.dismiss()
                templateModel.deleteTemplate(item) { updatedList ->
                    setList(updatedList)
                    if (updatedList.isEmpty()) {
                        onEmptyListProject()
                    }
                }
            }
        }

        binding.root.setOnClickListener {
            openVideo(item)
        }
    }

    private fun openVideo(item: TemplateModel) {
        val intent = Intent(context, FinalVideoActivity::class.java)
        intent.putExtras(pushBundle(item))
        context.startActivity(intent)

    }

    private fun onEmptyListProject() {
        events.value = true
    }

    // Hàm chuyển đổi chế độ xóa
    override fun toogleDeleteMode(isDelete: Boolean) {
        isDeleteMode = isDelete
        notifyDataSetChanged()
    }

}