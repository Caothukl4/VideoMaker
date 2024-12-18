package com.ichime.photo.editor.collage.maker.remote_v2

import android.content.SharedPreferences
import com.google.android.gms.tasks.Task
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.gson.Gson
import com.slideshow.maker.callback.RemoteConfigListener
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.remotev2.Config_data_ad
import com.triple.photo.video.maker.R

enum class AdConfig(val configName: String) {
    APP_OPEN_RESUME("app_open_resume"),
    BANNER_HOME("banner_home"),
    HOME_NATIVE("home_native"),
    NATIVE_LANGUAGE("native_language"),
    NATIVEOB_FULL("nativeob_full"),
    INTER_BODY_SHAPE("inter_body_shape"),
    INTER_COLLAGE("inter_collage"),
    INTER_EDIT("inter_edit"),
    INTER_EDIT_EFFECT("inter_edit_effect"),
    INTER_EDIT_FILTER("inter_edit_filter"),
    INTER_FILTER("inter_filter"),
    INTER_HOME("inter_home"),
    INTER_IMAGE_SELECTION("inter_image_selection"),
    INTER_MAKEUP("inter_makeup"),
    INTER_MY_PROJECT("inter_my_project"),
    INTER_SPLASH("inter_splash"),
    REWARD_DOWNLOAD("reward_dowload"),
    REWARD_SAVE("reward_save");

    // Constructor to get the configName
    companion object {
        fun fromConfigName(configName: String): AdConfig? {
            return values().find { it.configName == configName }
        }
    }
}
//enum class AdNetwork(val networkName: String) {
//    INMOBI("inmobi"),
//    APPLOVIN("applovin"),
//    FACEBOOK("facebook"),
//    IRONSOURCE("ironsource"),
//    MINTEGRAL("mintegral"),
//    VUNGLE("vungle"),
//    PANGLE("pangle");
//    // Constructor to get the configName
//    companion object {
//        fun fromConfigName(configName: String): AdNetwork? {
//            return AdNetwork.values().find { it.networkName == configName }
//        }
//    }
//}


object FbRemoteConfig_v2 {
    private const val AD_CONFIG = "config_ads"
    var configData: Config_data_ad? = null

    fun requestRemoteConfig(listener: RemoteConfigListener) {
        val remoteConfig = FirebaseRemoteConfig.getInstance()
        val configSettings =
            FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0).build()
        remoteConfig.setConfigSettingsAsync(configSettings)
        remoteConfig.fetchAndActivate().addOnCanceledListener {}
            .addOnCompleteListener { task: Task<Boolean?> ->
                if (task.isSuccessful) {
                    remoteConfig.activate()
                    val configRemote = ConfigRemote_V2()

                    configRemote.AD_CONFIG = remoteConfig.getString(AD_CONFIG)

                    // Parse JSON thành đối tượng Java
                    val gson = Gson()
                    configData = gson.fromJson(configRemote.AD_CONFIG, Config_data_ad::class.java)
//                    StorageLocal.put(Config_data_ad::class.java.name, data)
                    println("WorkingController" + "runTimeSplash" + Gson().toJson(configRemote))
                } else {
                    println("FirebaseApp" + "Fetch failed\"")
                }
                listener.onLoadedRemote()
            }
    }
    fun find_remoteConfig_ad(nameConfig: AdConfig): Config_ad {
        return configData?.listConfig?.find { it.nameConfig == nameConfig.configName }
            ?: Config_ad(
                nameConfig.configName,
                false,
                "native",
                "#000000",
                R.layout.layout_native_preview_light ,
                "#FFFFFF",
                "#000000",
                "#FF00FF",
                "Default description"
            )
    }

//    @JvmStatic
//    val remoteConfig: Config_data_ad
//        get() {
//            val configRemote = StorageLocal.get<Config_data_ad>(Config_data_ad::class.java.name)
//            return configRemote ?: Config_data_ad()
//        }
}
