package com.slideshow.maker.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.os.Build
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import java.io.File

object GlideUtil {

    fun loadImage(
        context: Context, img: ImageView, path: String?
    ) {
        path?.let { url ->
            context.let { ctx ->
                try {
                    Glide.with(ctx).load(url).dontAnimate().diskCacheStrategy(DiskCacheStrategy.ALL)
                        .into(img)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    fun loadImage(
        context: Context, img: ImageView, path: Int
    ) {
        context.let {
            Glide.with(it).load(path).dontAnimate().diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(img)
        }

    }

    fun loadImage(
        context: Context, img: ImageView, path: String?, int: Int
    ) {
        context.let {
            try {
                Glide.with(it).load(path).apply(
                    RequestOptions().error(int).optionalCenterCrop()
                ).centerCrop().dontAnimate().placeholder(int)
                    .diskCacheStrategy(DiskCacheStrategy.ALL).into(img)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    }

    fun getBitmapOption(photoUri: String): BitmapFactory.Options {
        val options = BitmapFactory.Options()
        options.inJustDecodeBounds = true
        BitmapFactory.decodeFile(File(photoUri).absolutePath, options)
        return options
    }

}

fun Context.getBitmapFromVectorDrawable(drawableId: Int): Bitmap? {
    var drawable = ContextCompat.getDrawable(this, drawableId)
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP && drawable != null) {
        drawable = DrawableCompat.wrap(drawable).mutate()
    }
    val bitmap = drawable?.intrinsicWidth?.let {
        Bitmap.createBitmap(it, drawable.intrinsicHeight, Bitmap.Config.ARGB_8888)
    }
    val canvas = bitmap?.let { Canvas(it) }
    canvas?.height?.let { drawable?.setBounds(0, 0, canvas.width, it) }
    canvas?.let { drawable?.draw(it) }
    return bitmap
}