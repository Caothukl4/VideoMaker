package com.slideshow.maker.features.home.adapter

import android.app.Dialog
import android.content.Intent
import android.widget.Button
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.slideshow.maker.base.adapter.BaseRecyclerViewAdapter
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.project.MyProjectViewModel
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.model.BindingModel.Bindings
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.utils.GlideUtil
import com.slideshow.maker.utils.TimeUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ItemRecentProjectBinding

class RecentProjectAdapter : BaseRecyclerViewAdapter<VideoModel, ItemRecentProjectBinding>() {

    private var bindings: MutableList<Bindings> = mutableListOf()
    private val events = MutableLiveData<Boolean>()
    val event: LiveData<Boolean> get() = events
    override fun bindData(binding: ItemRecentProjectBinding, item: VideoModel, position: Int) {
        GlideUtil.loadImage(context, binding.avatar, item.pathImage)
        binding.nameVideo.text = item.nameVideo
        binding.duration.text = context.getString(R.string.label_duration, item.duration)
        binding.createOnVideo.text = context.getString(
            R.string.label_created_on_video, TimeUtils.convertTime(item.timeCreated)
        )
        val b = Bindings(videoName = item.nameVideo, binding = binding)
        bindings.add(b)
        itemListener(item, binding)
    }

    private fun itemListener(item: VideoModel, binding: ItemRecentProjectBinding) {

        val viewModel = MyProjectViewModel()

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
                 viewModel.deleteProject(item){
                     updatedList -> setList(updatedList)
                     if(updatedList.isEmpty()){
                        onEmptyListProject()
                     }
                 }
             }
         }

         binding.root.setOnClickListener{
             openVideo(item)
         }
    }

    private fun openVideo(item: VideoModel){
        val intent = Intent(context, FinalVideoActivity::class.java)
        intent.putExtras(pushBundle(item))
        context.startActivity(intent);
    }

    private fun onEmptyListProject(){
        events.value = true
    }
}