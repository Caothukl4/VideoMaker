package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;

import java.io.File;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;


public class Utils {
    public static String formatTimeUnit(long j) {
        String str;
        String str2;
        long j2 = (j / 1000) % 60;
        long j3 = (j / 60000) % 60;
        long j4 = j / 3600000;
        StringBuilder sb = new StringBuilder();
        if (j4 == 0) {
            str = "";
        } else if (j4 < 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(String.valueOf("0" + j4));
            sb2.append(":");
            str = sb2.toString();
        } else {
            str = String.valueOf(j4) + ":";
        }
        sb.append(str);
        String str3 = "00";
        if (j3 == 0) {
            str2 = str3;
        } else if (j3 < 10) {
            str2 = String.valueOf("0" + j3);
        } else {
            str2 = String.valueOf(j3);
        }
        sb.append(str2);
        sb.append(":");
        if (j2 != 0) {
            if (j2 < 10) {
                str3 = String.valueOf("0" + j2);
            } else {
                str3 = String.valueOf(j2);
            }
        }
        sb.append(str3);
        return sb.toString();
    }

    public static String ffmpegTimeFormat(long j) {
        return String.format("%02d:%02d:%02d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(j)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(j))));
    }

    public static long getDuration(File file) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            return Long.parseLong(mediaMetadataRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String formatMediaDate(String date){
        String formattedDate = "";
        try {
            Date inputDate = new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.getDefault()).parse(date);
            formattedDate = new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault()).format(inputDate);
        }
        catch (Exception e){
            Log.w("TAG", "error parsing date: ", e);
            try {
                Date inputDate = new SimpleDateFormat("yyyy MM dd", Locale.getDefault()).parse(date);
                formattedDate = new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault()).format(inputDate);
            } catch (Exception ex) {
                Log.e("TAG", "error parsing date: ", ex);
            }
        }
        return formattedDate;
    }

    public static String timestampToDateString(@NonNull String format, @NonNull String timestamp){
        long timestampValue = Long.parseLong(timestamp);
        Calendar cal = Calendar.getInstance();
        TimeZone tz = cal.getTimeZone();//get your local time zone.
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setTimeZone(tz);//set time zone.
        String result = sdf.format(new Date(timestampValue * 1000));
        return result;
    }

    public static MediaMetadataRetriever getMediaMetadataRetriever(File file) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            return mediaMetadataRetriever;
        } catch (Exception unused) {
            return null;
        }
    }

    public static long getDurationFromURI(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            return Long.parseLong(mediaMetadataRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getTitleFromURI(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            return mediaMetadataRetriever.extractMetadata(7);
        } catch (Exception unused) {
            return "AudioFile.mp3";
        }
    }

    public static String getDurationInFormat(File file) {
        return formatTimeUnit(getDuration(file));
    }

    public static String getDurationInFormat(Context context, Uri uri) {
        return formatTimeUnit(getDurationFromURI(context, uri));
    }

    public static String getFileSize(File file) {
        long length = file.length();
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        float f = (float) length;
        if (f < 1048576.0f) {
            return decimalFormat.format((double) (f / 1024.0f)) + " KB";
        } else if (f < 1.07374182E9f) {
            return decimalFormat.format((double) (f / 1048576.0f)) + " MB";
        } else if (f >= 1.09951163E12f) {
            return "";
        } else {
            return decimalFormat.format((double) (f / 1.07374182E9f)) + " GB";
        }
    }

//    public static void changeLocale(@NonNull Activity activity, @NonNull String languageCode) {
//        Locale locale = new Locale(languageCode);
//        Locale.setDefault(locale);
//        Resources resources = activity.getResources();
//        Configuration config = resources.getConfiguration();
//        config.setLocale(locale);
//        resources.updateConfiguration(config, resources.getDisplayMetrics());
//        VECLocalDatabase.setString(activity, "locale_code_cache", languageCode);
//    }
//
//    public static Locale getCurrentLocale(Context context) {
//        return context.getResources().getConfiguration().getLocales().get(0);
//    }
//
//    public static VECLanguageModel getLanguageModelFromSystem(@NonNull Context context, @NonNull String codeFromSystem) {
//        VECLanguageModel languageModelFromSystem = null;
//        List<VECLanguageModel> list = getLanguageModelList(context);
//        for (int index = 0; index < list.size(); index++) {
//            VECLanguageModel languageModel = list.get(index);
//            if (languageModel.getCode().equals(codeFromSystem)) {
//                languageModelFromSystem = languageModel;
//            }
//        }
//        return languageModelFromSystem;
//    }
//
//    public static List<VECLanguageModel> getLanguageModelList(Context context) {
//        List<VECLanguageModel> result = new ArrayList<>();
//        result = new ArrayList<>();
//        result.add(
//                new VECLanguageModel(
//                        "en",
//                        R.drawable.vec_img_flag_english,
//                        context.getString(R.string.vec_language_english)
//                )
//        );
//        result.add(
//                new VECLanguageModel(
//                        "hi",
//                        R.drawable.vec_img_flag_hindi,
//                        context.getString(R.string.vec_language_hindi)
//                )
//        );
//        result.add(
//                new VECLanguageModel(
//                        "pt",
//                        R.drawable.vec_img_flag_portuguese,
//                        context.getString(R.string.vec_language_portuguese)
//                )
//        );
//        result.add(
//                new VECLanguageModel(
//                        "es",
//                        R.drawable.vec_img_flag_spanish,
//                        context.getString(R.string.vec_language_spanish)
//                )
//        );
//        result.add(
//                new VECLanguageModel(
//                        "id",
//                        R.drawable.vec_img_flag_indonesian,
//                        context.getString(R.string.vec_language_indonesian)
//                )
//        );
//        result.add(
//                new VECLanguageModel(
//                        "ko",
//                        R.drawable.vec_img_flag_korean,
//                        context.getString(R.string.vec_language_korean)
//                )
//        );
//        return result;
//    }
}
