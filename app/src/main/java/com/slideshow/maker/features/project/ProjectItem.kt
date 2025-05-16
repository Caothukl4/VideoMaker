package com.slideshow.maker.features.project

import com.slideshow.maker.model.TemplateModel
import com.slideshow.maker.model.VideoModel

sealed class ProjectItem {
    data class Video(val data: VideoModel) : ProjectItem()
    data class Template(val data: TemplateModel) : ProjectItem()
}