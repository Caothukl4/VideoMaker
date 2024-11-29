/*
 * Copyright (C) 2023 Image Picker
 * Author: Nguyen Hoang Lam <hoanglamvn90@gmail.com>
 */

package com.slideshow.maker.imagepickerlib.ui.imagepicker

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.imagepickerlib.helper.CustomGridLayoutManager
import com.slideshow.maker.imagepickerlib.helper.ImageHelper
import com.slideshow.maker.imagepickerlib.helper.LayoutManagerHelper
import com.slideshow.maker.imagepickerlib.listener.OnImageLongPressListener
import com.slideshow.maker.imagepickerlib.listener.OnImagePreviewListener
import com.slideshow.maker.imagepickerlib.listener.OnImageSelectListener
import com.slideshow.maker.imagepickerlib.model.CallbackStatus
import com.slideshow.maker.imagepickerlib.model.GridCount
import com.slideshow.maker.imagepickerlib.model.Image
import com.slideshow.maker.imagepickerlib.model.Result
import com.slideshow.maker.imagepickerlib.ui.adapter.ImagePickerAdapter
import com.slideshow.maker.imagepickerlib.widget.GridSpacingItemDecoration
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ImagepickerFragmentBinding

class ImageFragment : BaseFragment(), OnImageLongPressListener {

    private var _binding: ImagepickerFragmentBinding? = null
    private val binding get() = _binding!!

    private var bucketId: Long? = null
    private lateinit var gridCount: GridCount

    private lateinit var viewModel: ImagePickerViewModel
    private lateinit var imageAdapter: ImagePickerAdapter
    private lateinit var gridLayoutManager: CustomGridLayoutManager
    private lateinit var itemDecoration: GridSpacingItemDecoration

    private var isShowingPreview = false

    companion object {

        const val BUCKET_ID = "BucketId"
        const val GRID_COUNT = "GridCount"

        fun newInstance(bucketId: Long, gridCount: GridCount): ImageFragment {
            val fragment = ImageFragment()
            val args = Bundle()
            args.putLong(BUCKET_ID, bucketId)
            args.putParcelable(GRID_COUNT, gridCount)
            fragment.arguments = args
            return fragment
        }

        fun newInstance(gridCount: GridCount): ImageFragment {
            val fragment = ImageFragment()
            val args = Bundle()
            args.putParcelable(GRID_COUNT, gridCount)
            fragment.arguments = args
            return fragment
        }
    }

    private val selectedImageObserver = object : Observer<ArrayList<Image>> {
        override fun onChanged(value: ArrayList<Image>) {
            imageAdapter.setSelectedImages(value)
            viewModel.selectedImages.removeObserver(this)
        }
    }

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bucketId = arguments?.getLong(BUCKET_ID)
        gridCount = arguments?.getParcelable(GRID_COUNT)!!

        viewModel = requireActivity().run {
            ViewModelProvider(
                this,
                ImagePickerViewModelFactory(requireActivity().application)
            )[ImagePickerViewModel::class.java]
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val config = viewModel.getConfig()



        imageAdapter =
            ImagePickerAdapter(
                requireActivity(),
                config,
                activity as OnImageSelectListener,
                this
            )
        gridLayoutManager = LayoutManagerHelper.newInstance(requireContext(), gridCount)
        itemDecoration = GridSpacingItemDecoration(
            gridLayoutManager.spanCount,
            resources.getDimension(R.dimen.imagepicker_grid_spacing).toInt()
        )

        _binding = ImagepickerFragmentBinding.inflate(inflater, container, false)

//        val selec  = binding.root.findViewById<ImageView>(R.id.image_eva_arrow_up_fill)
//        selec.setOnClickListener {
//            toggleAlbumVisibility()
//        }

        binding.apply {
            root.setBackgroundColor(Color.parseColor(config.customColor!!.background))
            progressIndicator.setIndicatorColor(Color.parseColor(config.customColor!!.loadingIndicator))
            recyclerView.apply {
                setHasFixedSize(true)
                layoutManager = gridLayoutManager
                addItemDecoration(itemDecoration)
                adapter = imageAdapter
                addOnItemTouchListener(object : OnItemTouchListener {
                    override fun onInterceptTouchEvent(rv: RecyclerView, e: MotionEvent): Boolean {
                        if (isShowingPreview && (e.action == MotionEvent.ACTION_UP || e.action == MotionEvent.ACTION_CANCEL)) {
                            gridLayoutManager.setScrollEnabled(true)
                            (activity as OnImagePreviewListener).onHideImagePreview()
                            isShowingPreview = false

                            return true
                        }

                        return false
                    }

                    override fun onTouchEvent(rv: RecyclerView, e: MotionEvent) {

                    }

                    override fun onRequestDisallowInterceptTouchEvent(disallowIntercept: Boolean) {

                    }

                })
            }


        }


        viewModel.apply {
            result.observe(viewLifecycleOwner) {
                handleResult(it)
            }
            selectedImages.observe(viewLifecycleOwner, selectedImageObserver)
        }

        return binding.root
    }

    fun getBucketId(): Long? {
        return bucketId
    }
//    private fun toggleAlbumVisibility() {
//        if (binding.recyclerView.visibility == View.VISIBLE) {
//            binding.recyclerView.visibility = View.GONE
//        } else {
//            binding.recyclerView.visibility = View.VISIBLE
//        }
//    }

    fun selectAllImages() {
        val images = viewModel.result.value?.images ?: arrayListOf()
        val selectedImages = viewModel.selectedImages.value ?: arrayListOf()

        if (bucketId != null && bucketId != 0L) {
            val imagesByBucket = ImageHelper.filter(images, bucketId)
            selectedImages.addAll(imagesByBucket)
            imageAdapter.setSelectedAndAddedImages(selectedImages, imagesByBucket)
        } else {
            selectedImages.addAll(images)
            imageAdapter.setSelectedAndAddedImages(selectedImages, images)
        }

        viewModel.selectedImages.value = selectedImages
    }

    fun unselectAllImages() {
        val selectedImages = viewModel.selectedImages.value ?: arrayListOf()
        val selectedImagesByBucket = ImageHelper.filter(selectedImages, bucketId)

        selectedImages.removeAll(selectedImagesByBucket.toSet())
        imageAdapter.setSelectedAndRemovedImages(
            selectedImages,
            selectedImagesByBucket
        )

        viewModel.selectedImages.value = selectedImages

    }

    private fun handleResult(result: Result) {
        if (result.status is CallbackStatus.SUCCESS) {
            val images = ImageHelper.filter(result.images, bucketId)
            if (images.isNotEmpty()) {
                imageAdapter.setImages(images)
                binding.recyclerView.visibility = View.VISIBLE
            } else {
                binding.recyclerView.visibility = View.GONE
            }
        } else {
            binding.recyclerView.visibility = View.GONE
        }

        binding.apply {
            emptyText.visibility =
                if (result.status is CallbackStatus.SUCCESS && result.images.isEmpty()) View.VISIBLE else View.GONE
            progressIndicator.visibility =
                if (result.status is CallbackStatus.FETCHING) View.VISIBLE else View.GONE
        }
    }

    override fun handleOnConfigurationChanged() {
        val newSpanCount =
            LayoutManagerHelper.getSpanCountForCurrentConfiguration(requireContext(), gridCount)
        itemDecoration =
            GridSpacingItemDecoration(
                gridLayoutManager.spanCount,
                resources.getDimension(R.dimen.imagepicker_grid_spacing).toInt()
            )
        gridLayoutManager.spanCount = newSpanCount
        binding.recyclerView.addItemDecoration(itemDecoration)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onLongPress(image: Image) {
        gridLayoutManager.setScrollEnabled(false)
        (activity as OnImagePreviewListener).onShowImagePreview(image)
        isShowingPreview = true
    }
}