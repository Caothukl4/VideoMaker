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
    OPEN_APP1("open_app1"),
    OPEN_APP2("open_app2"),
    OPEN_APP3("open_app3"),
    BANNER_HOME("collapsible_banner"),
    ONBOARDING1("native_onboard_1"),
    ONBOARDING2("native_onboard_2"),
    ONBOARDING_FULL_SCREAN("native_onboard_full_screan"),
    ONBOARDING3("native_onboard_3"),
    INTER_SPLASH_SCREAN("inter_splash"),
    INTER_SPLASH_SCREAN_HIGH("inter_splash_high"),
    BANNER_SPLASH_SCREAN("banner_splash"),
    INTER_SELECT_PHOTO("inter_select_photo"),
    NATIVE_SELECT_PHOTO("native_select_photo"),
    NATIVE_LANGUE("native_language"),
    NATIVE_LANGUE_HIGH("native_language_high"),
    NATIVE_LANGUE_DUP("native_language_dup"),
    NATIVE_LANGUE_DUP_HIGH("native_language_dup_high"),
    BANNER_EDIT_IMG("banner_edit_img"),
    BANNER_EDIT_MOVIE("banner_edit_movie"),
    RESUME_APP("resume"),
    NATIVE_MY_PROJECT("native_my_project"),
    REWARD_SAVE_VIDEO("reward_save_video");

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
        val configSettings = FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0).build()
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
