package com.slideshow.maker.features.language

import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.base.viewmodel.BaseViewModel
import com.slideshow.maker.model.Lang
import com.slideshow.maker.utils.LanguageUtils
import com.triple.photo.video.maker.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class LanguageViewModel : BaseViewModel() {
    var lang: Lang? = null

    fun getLang(onDone: (List<Lang>) -> Unit) {
        launchHandler {
            flow {
                lang = LanguageUtils.getLanguageModel(
                    VideoMakerApp.getInstance().applicationContext,
                    Lang::class.java.simpleName,
                    Lang::class.java
                )
                val array = arrayListOf<Lang>()

                array.add(
                    Lang(
                        "en", "English", R.drawable.ic_flag_english, false
                    )
                )

                array.add(
                    Lang(
                        "hi", "Hindi", R.drawable.ic_flag_hindi, false
                    )
                )

                array.add(
                    Lang(
                        "pt", "Portuguese", R.drawable.ic_flag_portuguese, false
                    )
                )

                array.add(
                    Lang(
                        "es", "Spanish", R.drawable.ic_flag_spanish, false
                    )
                )

                array.add(
                    Lang(
                        "id", "Indonesian", R.drawable.ic_flag_indonesian, false
                    )
                )

                array.add(
                    Lang(
                        "ko", "Korean", R.drawable.ic_flag_korean, false
                    )
                )
                emit(array)
            }.flowOn(Dispatchers.IO).subscribe { data ->
                    data.find { it.code == lang?.code }?.isChecked = true
                onDone.invoke(data)
            }
        }
    }

}