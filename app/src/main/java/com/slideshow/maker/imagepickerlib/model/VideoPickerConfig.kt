package com.slideshow.maker.imagepickerlib.model

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
class VideoPickerConfig(
    var isCameraMode: Boolean = false,
    var isSingleSelectMode: Boolean = false,
    var isFolderMode: Boolean = true,
    var isShowCamera: Boolean = true,
    var isAlwaysShowDoneButton: Boolean = true,
    var isSelectAllEnabled: Boolean = true,
    var isUnselectAllEnabled: Boolean = true,
    var isImageTransitionEnabled: Boolean = true,
    var statusBarContentMode: StatusBarContent = StatusBarContent.LIGHT,
    var selectedIndicatorType: IndicatorType = IndicatorType.NUMBER,
    var limitSize: Int = Int.MAX_VALUE,
    var folderGridCount: GridCount = GridCount(2, 4),
    var imageGridCount: GridCount = GridCount(3, 5),
    var imageSort: ImageSort = ImageSort(by = SortBy.DATE_ADDED, order = SortOrder.DESC),
    var doneButtonTitle: String? = null,
    var snackBarButtonTitle: String? = null,
    var folderTitle: String? = null,
    var imageTitle: String? = null,
    var rootDirectory: RootDirectory = RootDirectory.DCIM,
    var subDirectory: String? = null,
    var selectedImages: ArrayList<Image> = arrayListOf(),
    var customColor: CustomColor? = null,
    var customMessage: CustomMessage? = null,
    val isMultipleMode: Boolean = true,
    var customDrawable: CustomDrawable? = null
) : Parcelable {


}