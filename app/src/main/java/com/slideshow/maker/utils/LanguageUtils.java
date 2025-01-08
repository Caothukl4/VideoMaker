package com.slideshow.maker.utils;

import static android.os.Build.VERSION_CODES.N;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;

import androidx.preference.PreferenceManager;

import com.slideshow.maker.features.intro.IntroActivity;
import com.slideshow.maker.model.Lang;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.storage.data.StorageLocal;

import java.lang.reflect.Type;
import java.util.Locale;

public class LanguageUtils {

    private static volatile LanguageUtils languageUtils;

    public static LanguageUtils getInstance() {
        synchronized (LanguageUtils.class) {
            if (languageUtils == null) {
                languageUtils = new LanguageUtils();
            }
        }
        return languageUtils;
    }

    public Locale getLocale(Resources res) {
        Configuration config = res.getConfiguration();
        return isAtLeastVersion(N) ? config.getLocales().get(0) : config.locale;
    }

    public boolean isAtLeastVersion(int version) {
        return Build.VERSION.SDK_INT >= version;
    }

    public Context setLocale(Context context) {
        Lang lang = getLanguageModel(context, Lang.class.getSimpleName(), Lang.class);
        System.out.println("LoadChatControl" + new Gson().toJson(lang));
        if (lang == null) {
            return context;
        }
        return updateResources(context, lang.getCode());
    }

    private Context updateResources(Context context, String language) {
        Locale locale = new Locale(language);
        Locale.setDefault(locale);

        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);

        return updateResourcesLegacy(context, language);
    }

    private Context updateResourcesLegacy(Context context, String language) {
        Locale locale = new Locale(language);
        Locale.setDefault(locale);

        Resources resources = context.getResources();

        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);

        resources.updateConfiguration(configuration, resources.getDisplayMetrics());

        return context;
    }

    public static void saveLanguageModel(Context context, String key, Lang value) {
        if (context == null) {
            return;
        }
        Type type = new TypeToken<Lang>() {
        }.getType();
        String json = "";
        if (value != null) {
            json = new Gson().toJson(value, type);
        }
        SharedPreferences.Editor editor = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editor.putString(key, json);
        editor.apply();
    }

    public static Lang getLanguageModel(Context context, String key, Class<Lang> type) {
        if (context == null) {
            return null;
        }
        String json = PreferenceManager.getDefaultSharedPreferences(context).getString(key, "");
        if (!TextUtils.isEmpty(json)) {
            return new Gson().fromJson(json, type);
        } else {
            return null;
        }
    }
}
