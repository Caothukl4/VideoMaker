package com.slideshow.maker.features.project

import com.slideshow.maker.base.viewmodel.BaseViewModel
import com.slideshow.maker.model.TemplateModel
import com.slideshow.maker.storage.TemplateManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MyTemplateViewModel : BaseViewModel() {
    fun getListMyTemplate(onDone: (MutableList<TemplateModel>) -> Void) {

        launchHandler {
            flow {
                var array: List<TemplateModel> = mutableListOf()
                array = TemplateManager.getListTemplate()
                emit(array)
            }.flowOn(Dispatchers.IO).subscribe { data ->
                onDone.invoke(data)
            }
        }
    }

    fun deleteTemplate(videoToDelete: TemplateModel, onDone: (List<TemplateModel>) -> Unit){
        launchHandler {
            flow{
                var array: List<TemplateModel> = mutableListOf()
                TemplateManager.deleteTemplate(videoToDelete)
                array = TemplateManager.getListTemplate()
                emit(array)
            }.flowOn(Dispatchers.IO).subscribe{data -> onDone.invoke(data)}
        }
    }
}