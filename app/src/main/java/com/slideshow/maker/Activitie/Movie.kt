package com.slideshow.maker.Activitie

import android.net.Uri
import com.slideshow.maker.model.ConfigRemote
import com.slideshow.maker.model.FilterItem
import com.slideshow.maker.model.FrameItem
import com.slideshow.maker.model.VideoMaker_TransferItem
import com.slideshow.maker.storage.data.StorageLocal

public object Movie {
    var frame: FrameItem? = null
    var filter: FilterItem? = null
    var trasition: VideoMaker_TransferItem? = null
    var music: Uri? = null
    var musicType: Int? = null;
    var musicData: Int? = null;
    var duration: Int? = null
    var ratio: Int? = null
}
