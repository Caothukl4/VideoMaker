
package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment;

import android.text.TextUtils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;


public class SystemProperties {

    public static final int PROP_NAME_MAX = 31;
    public static final int PROP_VALUE_MAX = 91;


    public static String get(String key) {
        if (key.length() > PROP_NAME_MAX) {
            throw new IllegalArgumentException("key.length > " + PROP_NAME_MAX);
        }
        try {
            return native_get(key);
        } catch (Exception e) {
            return "";
        }
    }


    public static String get(String key, String def) {
        if (key.length() > PROP_NAME_MAX) {
            throw new IllegalArgumentException("key.length > " + PROP_NAME_MAX);
        }
        try {
            String ret = native_get(key);
            if (TextUtils.isEmpty(ret)) {
                return def;
            }
            return ret;
        } catch (Exception e) {
            return def;
        }
    }


    public static int getInt(String key, int def) {
        if (key.length() > PROP_NAME_MAX) {
            throw new IllegalArgumentException("key.length > " + PROP_NAME_MAX);
        }
        try {
            return Integer.parseInt(native_get(key));
        } catch (Exception e) {
            return def;
        }
    }


    public static long getLong(String key, long def) {
        if (key.length() > PROP_NAME_MAX) {
            throw new IllegalArgumentException("key.length > " + PROP_NAME_MAX);
        }
        try {
            return Long.parseLong(native_get(key));
        } catch (Exception e) {
            return def;
        }
    }


    public static boolean getBoolean(String key, boolean def) {
        if (key.length() > PROP_NAME_MAX) {
            throw new IllegalArgumentException("key.length > " + PROP_NAME_MAX);
        }
        try {
            return Boolean.parseBoolean(native_get(key));
        } catch (Exception e) {
            return def;
        }
    }

    private static Map<String, String> cache = new HashMap<String, String>();

    private static String native_get(String key) throws Exception {
        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        Process p = Runtime.getRuntime().exec("/system/bin/getprop " + key);
        p.waitFor();
        BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
        String ln = reader.readLine();
        reader.close();
        p.destroy();

        cache.put(key, ln);
        return ln;
    }
}