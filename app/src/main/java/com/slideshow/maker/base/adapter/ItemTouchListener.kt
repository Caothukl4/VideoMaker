package com.slideshow.maker.base.adapter

interface ItemTouchListener {
    fun onItemMove(fromPosition: Int, toPosition: Int)
}