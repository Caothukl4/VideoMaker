package com.ichime.photo.editor.collage.maker.remote_v2

import android.util.Log
import com.google.android.gms.tasks.Task
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.gson.Gson
import com.slideshow.maker.model.ConfigRemote
import com.library.ads.code.admanager.NativeAdManager
import com.slideshow.maker.callback.RemoteConfigListener
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.remotev2.Config_data_ad
import com.slideshow.maker.remotev2.KeyAd
import com.slideshow.maker.storage.data.StorageLocal

enum class AdConfig(val configName: String) {
    APPOPENSPLASH("splash_app_open"),
    SPLASHBANNER("splash_banner"),
    NATIVELANGUAGE("language_native"),
    NATIVELANGUAGE_SELECT("language_native_select"),
    NATIVE_ONBOARDING_1("native_onboard_1"),
    NATIVE_ONBOARDING_2("native_onboard_2"),
    NATIVE_ONBOARDING_3("native_onboard_3"),
    NATIVE_ONBOARDING_4("native_onboard_4"),
    SAVING_PROCESS_NATIVE("Popup_Saving_process_native"),
    FULL_SCREEN_ONBOARDING("native_onboard_full_screen"),
    HOME_BANNER("home_banner"),
    ALL_MEDIA_BANNER_COLLAB("all_media_banner_collab"),
    EDIT_IMAGE_INTER_HIGH("edit_image_inter_high"),
    EDIT_IMAGE_INTER("edit_image_inter"),
    SELECT_IMAGE_INTER("selected_image_inter"),
    IMAGE_EDIT_BANNER("image_edit_banner"),
    VIDEO_EDIT_BANNER("video_edit_banner"),
    SAVE_VIDEO_REWARD_HIGH("save_video_reward_high"),
    SAVE_VIDEO_REWARD("save_video_reward"),
    STUIO_NATIVE("studio_native"),
    APP_RESUME_APP_OPEN("app_resume_app_open"),
    HOME_NATIVE("home_native"),
    HOME_NATIVE2("home_native2"),
    ALL_MEDIA_NATIVE("all_media_native"),
    SAMPLE_VIDEO_NATIVE("detail_sample_video"),
    FILTER_SELECTED_INTER("filter_selected_inter"),
    FRAME_SELECTED_INTER("frame_selected_inter"),
    TRANSITION_SELECTED_INTER("transition_selected_inter"),
    DEFAULT_MUSIC_NATIVE("default_music_native"),
    CATEGORY_MUSIC_INTER("category_music_inter"),
    LIST_MUSIC_NATIVE("list_music_native"),
    POP_UP_LOADING("Popup_loading"),
    POP_UP_DISCARD("Popup_discard"),
    POP_UP_HOORAY("Popup_hooray"),
    SAVE_VIDEO_REWARD_FINAL("save_video_reward_final"),
    SAVE_NATIVE("Popup_Save_native"),
    INTER_UNINSTALL_HIGH("uninstall_inter_high"),
    INTER_UNINSTALL("uninstall_inter"),
    NATIVE_UNINSTALL("uninstall_native"),
    INTER_CREATE_HIGH("create_inter_high"),
    INTER_CREATE("create_inter"),
    RATIO_SELECTED_REWARD("ratio_selected_reward"),
    SETTING_BANNER("setting_banner"),
    BANNER_TEMPLATE_MYPROJECT("template_my_project_banner"),
    BANNER_DETAIL("detail_template_banner"),
    INTER_DETAIL("detail_template_inter"),
    TEMPLATE_VIEW("template_view_banner"),
    BANNER_TEMPLATE("template_banner");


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
    private const val COUNTRY_LIST = "country_allow_home_ver_1"
    private const val isOnboardingEnable = "isOnboardingEnable"
    private const val NUMBERSHOWINTER = "number_show_inter"
    private var configData: Config_data_ad? = null
    private var CountryCode: Array<String>? = null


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
                    Log.d("Json", configRemote.AD_CONFIG)
                    configRemote.COUNTRY_LIST = remoteConfig.getString(COUNTRY_LIST)
                    configRemote.isOnboardingEnable = remoteConfig.getBoolean(isOnboardingEnable)
                    val numberInterShow = remoteConfig.getString(NUMBERSHOWINTER).toIntOrNull() ?: 0
                    configRemote.NUMBERINTERSHOW = numberInterShow
                    StorageLocal.put("create_project_threshold", numberInterShow)

                    // Parse JSON thành đối tượng Java
                    val gson = Gson()
                    configData = gson.fromJson(configRemote.AD_CONFIG, Config_data_ad::class.java)
                    CountryCode =
                        gson.fromJson(configRemote.COUNTRY_LIST, Array<String>::class.java)
                    StorageLocal.put("CountryCode", CountryCode)
                    if (configRemote.isOnboardingEnable) {
                        StorageLocal.put(IntroActivity::class.java.simpleName, false)
                    }
//                    else
//                    {
//                        StorageLocal.put(IntroActivity::class.java.simpleName, true)
//                    }
                    StorageLocal.put("isOnboardingEnable", configRemote.isOnboardingEnable)
                    println("WorkingController" + "runTimeSplash" + Gson().toJson(configRemote))
                } else {
                    println("FirebaseApp" + "Fetch failed\"")
                }
                listener.onLoadedRemote()
            }
    }
    @JvmStatic
    fun find_remoteConfig_ad(nameConfig: AdConfig): Config_ad {
        return configData?.listConfig?.find { it.nameConfig == nameConfig.configName }
            ?: Config_ad(
                nameConfig.configName,
                false,
                "native",
                "#000000",
                NativeAdManager.NativeAdType.NORMAL,
                "#FFFFFF",
                "#000000",
                "#FF00FF",
                "Default description",
                null
            )
    }

    @JvmStatic
    val IsV1ListCountry: Array<String>
        get() {
            val configRemote = StorageLocal.get<Array<String>>("CountryCode")
            return configRemote ?: emptyArray()
        }

    @JvmStatic
    fun findKeyConfig(adId: String): Boolean {
        val keyIsOn = configData?.listConfig?.stream()
            ?.flatMap { config ->
                config.keyAds?.stream()
                    ?: java.util.stream.Stream.empty() // Nếu keyAds là null, trả về stream rỗng
            } // Duyệt qua tất cả keyAds trong từng AppConfig
            ?.filter { keyAd -> keyAd.key.equals(adId) } // Lọc theo key cần tìm
            ?.map(KeyAd::isOn) // Lấy giá trị isOn
            ?.findFirst() // Lấy phần tử đầu tiên tìm được (nếu có)
            ?.orElse(false) ?: false; // Trả về false nếu không tìm thấy

        return true;
    }

    @JvmStatic
    fun getAdConfigData(): Config_data_ad? {
        return configData
    }
    @JvmStatic
    fun getCreateProjectAdThreshold(): Int {
        return StorageLocal.get("create_project_threshold") as? Int ?: 0
    }
}
