package com.slideshow.maker.base;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class WorkingManager {
    private static final List<AppCompatActivity> activities = new ArrayList<>();

    public static void addActivity(AppCompatActivity activity) {
        activities.add(activity);
    }

    public static void removeActivity(AppCompatActivity activity) {
        activities.remove(activity);
    }

    public static AppCompatActivity getTopActivity() {
        if (activities.isEmpty()) {
            return null;
        }
        return activities.get(activities.size() - 1);
    }

    public static List<AppCompatActivity> getActivities() {
        return activities;
    }

    public static void finishAll() {
        for (AppCompatActivity activity : activities) {
            if (activity != null && !activity.isFinishing()) {
                activity.finish();
            }
        }
        activities.clear();
    }

    public static void goToBackHome() {
        if (activities.isEmpty()) {
            return;
        }
        int index = 0;
        synchronized (activities) {
            for (AppCompatActivity activity : activities) {
                if (activity != null && !activity.isFinishing() && index != 0) {
                    activity.finish();
                }
                index++;
            }
        }
    }

    public static void goToClearStack() {
        if (activities.isEmpty()) {
            return;
        }
        int index = 0;
        synchronized (activities) {
            for (AppCompatActivity activity : activities) {
                if (activity != null && !activity.isFinishing() && index != 0 && index != activities.size() - 1) {
                    activity.finish();
                }
                index++;
            }
        }
    }
}
