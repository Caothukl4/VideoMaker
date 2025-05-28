package com.slideshow.maker.utils;

public class StringUtils {
    public static String encodeName(String name) {
        return name.trim().replaceAll("\\s+", "_"); // thay nhiều dấu cách bằng 1 _
    }

    public static String decodeName(String encodedName) {
        return encodedName.replace("_", " ");
    }
}
