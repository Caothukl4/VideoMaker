package com.slideshow.maker.vec.common.database;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;

import androidx.annotation.NonNull;

public class VECLocalDatabase {

    private static String kCreatedAt = "CREATED_AT_";
    private static String kUpdatedAt = "UPDATED_AT_";

    public static boolean getBool(@NonNull Context context, @NonNull String key) {
        return getSharedPreferences(context).getBoolean(key, false);
    }

    public static String getCreatedAtUrl(@NonNull Context context, @NonNull String url) {
        String value = getString(context, kCreatedAt + url);
        Log.i("VECLocalDatabase", "getCreatedAtUrl => " + url + " => " + value);
        return value;
    }

    public static String getString(@NonNull Context context, @NonNull String key) {
        return getSharedPreferences(context).getString(key, "");
    }

    public static SharedPreferences getSharedPreferences(@NonNull Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static SharedPreferences.Editor getSharedPreferencesEdit(@NonNull Context context) {
        return getSharedPreferences(context).edit();
    }

    public static String getUpdatedAtUrl(@NonNull Context context, @NonNull String url) {
        String value = getString(context, kUpdatedAt + url);
        Log.i("VECLocalDatabase", "getUpdatedAtUrl => " + url + " => " + value);
        return value;
    }

    public static void saveCreatedAtUrl(@NonNull Context context, @NonNull String date, @NonNull String url) {
        String key = kCreatedAt + url;
        Log.i("VECLocalDatabase", "saveCreatedAtUrl => " + url + " => " + date);
        String createdAtCache = getCreatedAtUrl(context, key);
        if (createdAtCache.isEmpty()) {
            setString(context, key, date);
        }
    }

    public static void setBool(@NonNull Context context, @NonNull String key, boolean value) {
        getSharedPreferencesEdit(context).putBoolean(key, value).apply();
    }

    public static void setString(@NonNull Context context, @NonNull String key, @NonNull String value) {
        getSharedPreferencesEdit(context).putString(key, value).apply();
    }

    public static void saveUpdatedAtUrl(@NonNull Context context, @NonNull String date, @NonNull String url) {
        String key = kUpdatedAt + url;
        Log.i("VECLocalDatabase", "saveUpdatedAtUrl => " + url + " => " + date);
        setString(context, key, date);
    }

}
