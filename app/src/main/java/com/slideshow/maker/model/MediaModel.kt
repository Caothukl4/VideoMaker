package com.slideshow.maker.model


/**
 * Interface chung cho cả VideoModel và TemplateModel
 * Giúp quản lý chung các loại media trong ứng dụng
 */
interface MediaModel {
    fun getId(): String
    fun getTitle(): String
    fun getCreatedAt(): Long
    fun getMediaPath(): String
    fun getThumbnailPath(): String

    // Phương thức mở rộng để kiểm tra nhanh loại media
    fun isVideo(): Boolean
    fun isTemplate(): Boolean
}