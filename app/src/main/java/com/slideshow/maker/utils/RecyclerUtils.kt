package com.slideshow.maker.utils

import android.content.Context
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

object RecyclerUtils {
    @JvmStatic
    fun setLinearLayoutManager(
        context: Context, rlv: RecyclerView, adapter: RecyclerView.Adapter<*>
    ) {
        val manager = LinearLayoutManager(context)
        manager.orientation = LinearLayoutManager.VERTICAL
        rlv.layoutManager = manager
        rlv.adapter = adapter
    }


    fun setLinearLayoutManagerH(
        context: Context, rlv: RecyclerView, adapter: RecyclerView.Adapter<*>
    ) {
        val manager = LinearLayoutManager(context)
        manager.orientation = LinearLayoutManager.HORIZONTAL
        rlv.layoutManager = manager
        rlv.adapter = adapter
    }

    fun setGridManage(m: Context, rlv: RecyclerView, lin: Int, adapter: RecyclerView.Adapter<*>) {
        val manager = GridLayoutManager(m, lin)
        rlv.layoutManager = manager
        rlv.adapter = adapter
    }
}