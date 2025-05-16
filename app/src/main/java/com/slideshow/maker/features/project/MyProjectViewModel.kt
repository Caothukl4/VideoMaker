package com.slideshow.maker.features.project

import com.slideshow.maker.base.viewmodel.BaseViewModel
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.storage.TemplateManager
import com.slideshow.maker.storage.VideoStoreManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MyProjectViewModel : BaseViewModel() {
    fun getListMyProject(onDone: (List<ProjectItem>) -> Unit) {
        launchHandler {
            flow {
                val array = mutableListOf<ProjectItem>()
                array.addAll(VideoStoreManager.getListVideo().map { ProjectItem.Video(it) })
                array.addAll(TemplateManager.getListTemplate().map { ProjectItem.Template(it) })
                emit(array)
            }.flowOn(Dispatchers.IO).subscribe { data ->
                onDone.invoke(data)
            }
        }
    }
    fun deleteProject(item: ProjectItem, onDone: (List<ProjectItem>) -> Unit) {
        launchHandler {
            flow {
                when (item) {
                    is ProjectItem.Video -> VideoStoreManager.deleteVideo(item.data)
                    is ProjectItem.Template -> TemplateManager.deleteTemplate(item.data)
                }
                val array = mutableListOf<ProjectItem>()
                array.addAll(VideoStoreManager.getListVideo().map { ProjectItem.Video(it) })
                array.addAll(TemplateManager.getListTemplate().map { ProjectItem.Template(it) })
                emit(array)
            }.flowOn(Dispatchers.IO).subscribe { data -> onDone.invoke(data) }
        }
    }
//    fun getListMyProject(onDone: (List<VideoModel>) -> Unit) {
//
//        launchHandler {
//            flow {
//                var array: List<VideoModel> = mutableListOf()
//                array = VideoStoreManager.getListVideo()
//                emit(array)
//            }.flowOn(Dispatchers.IO).subscribe { data ->
//                onDone.invoke(data)
//            }
//        }
//    }
//
//    fun deleteProject(videoToDelete: VideoModel ,onDone: (List<VideoModel>) -> Unit){
//        launchHandler {
//            flow{
//                var array: List<VideoModel> = mutableListOf()
//                VideoStoreManager.deleteVideo(videoToDelete)
//                array = VideoStoreManager.getListVideo()
//                emit(array)
//            }.flowOn(Dispatchers.IO).subscribe{data -> onDone.invoke(data)}
//        }
//    }
}