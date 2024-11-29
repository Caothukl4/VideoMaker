package com.slideshow.maker.features.home

import com.slideshow.maker.base.viewmodel.BaseViewModel
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.storage.VideoStoreManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class HomeViewModel : BaseViewModel() {
    fun getListRecentProject(onDone: (List<VideoModel>) -> Unit) {
        launchHandler {
            flow {
                var array: List<VideoModel> = mutableListOf()
                array = VideoStoreManager.getListVideo()
                emit(array)
            }.flowOn(Dispatchers.IO).subscribe { data ->
                onDone.invoke(data)
            }
        }
    }
}