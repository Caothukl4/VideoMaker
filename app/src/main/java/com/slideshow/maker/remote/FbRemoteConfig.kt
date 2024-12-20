package com.slideshow.maker.remote

import android.util.Log
import com.slideshow.maker.callback.RemoteConfigListener
import com.slideshow.maker.model.ConfigRemote
import com.slideshow.maker.storage.data.StorageLocal
import com.google.android.gms.tasks.Task
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.gson.Gson

object FbRemoteConfig {
    private const val APP_OPEN_RESUME = "app_open_resume"
    private const val BANNER = "banner"
    private const val BANNER_HOME = "banner_home"
    private const val NATIVE_HOME = "native_home"
    private const val BANNER_SPLASH = "banner_splash"
    private const val INTER_HOME = "inter_home"
    private const val INTER_HOME_CLICK = "inter_home_show"
    private const val INTER_SELECT_PHOTO = "inter_select_photo"
    private const val INTER_SELECT_PHOTO_CLICK = "inter_select_photo_show"
    private const val INTER_SPLASH = "key_ads_inter_splash"
    private const val INTER_SPLASH_HIGH = "inter_splash_high"
    private const val NATIVE_ARRANGE_PHOTO = "native_arrange_photo"
    private const val NATIVE_LANGUAGE = "native_language"
    private const val NATIVE_LANGUAGE_HIGH = "native_language_high"
    private const val NATIVE_LANGUAGE_DUP = "native_language_dup"
    private const val NATIVE_LANGUAGE_DUP_HIGH = "native_language_dup_high"
    private const val NATIVE_ONBOARDING_1 = "native_onboarding_1"
    private const val NATIVE_ONBOARDING_2 = "native_onboarding_2"
    private const val NATIVE_ONBOARDING_3 = "native_onboarding_3"
    private const val NATIVE_RESULT = "native_result"
    private const val NATIVE_SELECT_PHOTO = "native_select_photo"
    private const val NATIVE_SELECT_PHOTO_HIGH = "native_select_photo_high"
    private const val REWARD_DOWNLOAD = "reward_download"
    private const val REWARD_SAVE_VIDEO = "reward_save_video"
    private const val NATIVE_FULL_SRC = "native_onboarding_full_scr"
    private const val SHOW_POPUP = "show_popup"
    private const val SPlASH_APP_OPEN_1 = "splash_app_open_1"
    private const val SPlASH_APP_OPEN_2 = "splash_app_open_2"
    private const val SPlASH_APP_OPEN_3 = "splash_app_open_3"

    fun requestRemoteConfig(listener: RemoteConfigListener) {
        val remoteConfig = FirebaseRemoteConfig.getInstance()
        val configSettings =
            FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0).build()
        remoteConfig.setConfigSettingsAsync(configSettings)
        remoteConfig.fetchAndActivate().addOnCanceledListener {}
            .addOnCompleteListener { task: Task<Boolean?> ->
                if (task.isSuccessful) {
                    remoteConfig.activate()
                    val configRemote = ConfigRemote()
                    configRemote.isBannerSplash = remoteConfig.getBoolean(BANNER_SPLASH)
                    configRemote.isAppOpenResume = remoteConfig.getBoolean(APP_OPEN_RESUME)
                    configRemote.isBanner = remoteConfig.getBoolean(BANNER)
                    configRemote.isBannerHome = remoteConfig.getBoolean(BANNER_HOME)
                    configRemote.isNativeHome = remoteConfig.getBoolean(NATIVE_HOME)
                    configRemote.isInterHome = remoteConfig.getBoolean(INTER_HOME)
                    configRemote.countInterHomeClick = remoteConfig.getString(INTER_HOME_CLICK)
                    configRemote.isInterSelectPhoto = remoteConfig.getBoolean(INTER_SELECT_PHOTO)
                    configRemote.countInterSelectPhotoClick = remoteConfig.getString(INTER_SELECT_PHOTO_CLICK)
                    configRemote.isInterSplash = remoteConfig.getBoolean(INTER_SPLASH)
                    configRemote.isInterSplashHigh = remoteConfig.getBoolean(INTER_SPLASH_HIGH)
                    configRemote.isNativeArrangePhoto = remoteConfig.getBoolean(NATIVE_ARRANGE_PHOTO)
                    configRemote.isNativeLanguage = remoteConfig.getBoolean(NATIVE_LANGUAGE)
                    configRemote.isNativeLanguageHigh = remoteConfig.getBoolean(NATIVE_LANGUAGE_HIGH)
                    configRemote.isNativeLanguageDup = remoteConfig.getBoolean(NATIVE_LANGUAGE_DUP)
                    configRemote.isNativeLanguageDupHigh = remoteConfig.getBoolean(NATIVE_LANGUAGE_DUP_HIGH)
                    configRemote.isNativeOnboarding1 = remoteConfig.getBoolean(NATIVE_ONBOARDING_1)
                    configRemote.isNativeOnboarding2 = remoteConfig.getBoolean(NATIVE_ONBOARDING_2)
                    configRemote.isNativeOnboarding3 = remoteConfig.getBoolean(NATIVE_ONBOARDING_3)
                    configRemote.isNativeResult = remoteConfig.getBoolean(NATIVE_RESULT)
                    configRemote.isNativeSelectPhoto = remoteConfig.getBoolean(NATIVE_SELECT_PHOTO)
                    configRemote.isNativeSelectPhotoHigh = remoteConfig.getBoolean(NATIVE_SELECT_PHOTO_HIGH)
                    configRemote.isRewardDownload = remoteConfig.getBoolean(REWARD_DOWNLOAD)
                    configRemote.isRewardSaveVideo = remoteConfig.getBoolean(REWARD_SAVE_VIDEO)
                    configRemote.isNativeOnboardingFull = remoteConfig.getBoolean(NATIVE_FULL_SRC)
                    configRemote.ratingDialogAppearingTimes = remoteConfig.getString(SHOW_POPUP).toInt()
                    configRemote.isSplashAppOpen1= remoteConfig.getBoolean(SPlASH_APP_OPEN_1)
                    configRemote.isSplashAppOpen2= remoteConfig.getBoolean(SPlASH_APP_OPEN_2)
                    configRemote.isSplashAppOpen3= remoteConfig.getBoolean(SPlASH_APP_OPEN_3)
                    StorageLocal.put(ConfigRemote::class.java.name, configRemote)
                    val allKeys = remoteConfig.all.map { it.key }
                    allKeys.forEach { key ->
                        Log.d("RemoteConfigKey", key)
                    }
                    println("WorkingController" + "runTimeSplash" + Gson().toJson(configRemote))
                } else {
                    println("FirebaseApp" + "Fetch failed\"")
                }
                listener.onLoadedRemote()
            }.addOnFailureListener { e: Exception? -> listener.onLoadedRemote() }
    }

    @JvmStatic
    val remoteConfig: ConfigRemote
        get() {
            val configRemote = StorageLocal.get<ConfigRemote>(ConfigRemote::class.java.name)
            return configRemote ?: ConfigRemote()
        }
}
