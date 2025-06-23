    package com.slideshow.maker.features.reminder;

    import android.Manifest;
    import android.app.NotificationChannel;
    import android.app.NotificationManager;
    import android.app.PendingIntent;
    import android.app.TaskStackBuilder;
    import android.content.Context;
    import android.content.Intent;
    import android.content.SharedPreferences;
    import android.content.pm.PackageManager;
    import android.os.Build;
    import android.util.Log;

    import androidx.annotation.NonNull;
    import androidx.core.app.NotificationCompat;
    import androidx.core.content.ContextCompat;
    import androidx.preference.PreferenceManager;
    import androidx.work.Worker;
    import androidx.work.WorkerParameters;

    import com.slideshow.maker.features.splash.SplashActivity;
    import com.slideshow.maker.utils.LanguageUtils;
    import com.triple.photo.video.maker.R;

    import java.util.Calendar;
    import java.util.Random;

    public class ReminderWorker extends Worker {

        private static final String PREF_KEY_LAST_OPEN = "last_open_time";
        private static final String PREF_KEY_NOTIFICATION_PREFIX = "notification_sent_";
        private static final String PREF_KEY_VIDEO_ENTERED_ACTIVITY = "video_entered_activity_time";
        private static final String PREF_KEY_VIDEO_SAVED = "video_saved";
        private static final String PREF_KEY_VIDEO_COMPLETED = "video_completed";
        private static final String PREF_KEY_DAILY_REMINDER_SENT = "daily_reminder_sent_";
        private static final String PREF_KEY_INCOMPLETE_REMINDER_SENT = "incomplete_reminder_sent_";
        private static final String PREF_KEY_DAILY_REMINDER_INDEX = "daily_reminder_index";
        private static final String PREF_KEY_INCOMPLETE_REMINDER_INDEX = "incomplete_reminder_index";

        private static final long HOUR_IN_MILLIS = 60 * 60 * 1000L;
        private static final long DAY_IN_MILLIS = 24 * HOUR_IN_MILLIS;
        private static final int NOTIFICATION_ID_BASE = 1000;
        private static final String CHANNEL_ID = "reminder_channel";

        private static final int DAILY_REMINDER_HOUR = 19;
        private static final int INCOMPLETE_REMINDER_HOUR = 10;

        public ReminderWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
            super(context, workerParams);
        }

        @NonNull
        @Override
        public Result doWork() {
            try {
                Context context = LanguageUtils.getInstance().setLocale(getApplicationContext());
                SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);

                long lastOpenTime = sharedPreferences.getLong(PREF_KEY_LAST_OPEN, -1);
                if (lastOpenTime == -1) {
                    Log.d("ReminderWorker", "No last open time recorded");
                    return Result.success();
                }

                long now = System.currentTimeMillis();
                long timeSinceLastOpen = now - lastOpenTime;

                checkAndSendReminder(context, sharedPreferences, timeSinceLastOpen, 24);
                checkAndSendReminder(context, sharedPreferences, timeSinceLastOpen, 36);
                checkAndSendReminder(context, sharedPreferences, timeSinceLastOpen, 60);

                checkVideoCompletionReminder(context, sharedPreferences, now);
                checkIncompleteVideoReminder(context, sharedPreferences, now);

                return Result.success();
            } catch (Exception e) {
                Log.e("ReminderWorker", "Error in doWork", e);
                return Result.failure();
            }
        }

        private void checkAndSendReminder(Context context, SharedPreferences sharedPreferences,
                                          long timeSinceLastOpen, int hours) {
            long thresholdMillis = (long) hours * HOUR_IN_MILLIS;

            if (timeSinceLastOpen >= thresholdMillis) {
                String reminderKey = PREF_KEY_NOTIFICATION_PREFIX + hours;

                if (!sharedPreferences.getBoolean(reminderKey, false)) {
                    if (hasNotificationPermission(context)) {
                        sendNotification(context, hours, "original");
                        sharedPreferences.edit().putBoolean(reminderKey, true).apply();
                        Log.i("ReminderWorker", "Notification sent for " + hours + " hours");
                    } else {
                        Log.w("ReminderWorker", "Notification permission not granted for " + hours + " hours");
                    }
                }
            }
        }

        /**
         * Logic 1: User đã hoàn thành video hoặc chưa bao giờ tạo video mà 2 ngày chưa vào app
         * Gửi reminder vào 19h hằng ngày, xoay vòng các tin nhắn
         */
        private void checkVideoCompletionReminder(Context context, SharedPreferences sharedPreferences, long now) {
            boolean hasCompletedVideo = sharedPreferences.getBoolean(PREF_KEY_VIDEO_COMPLETED, false);
            boolean hasEnteredVideoActivity = sharedPreferences.contains(PREF_KEY_VIDEO_ENTERED_ACTIVITY);
            long lastOpenTime = sharedPreferences.getLong(PREF_KEY_LAST_OPEN, -1);
            
            boolean shouldSendDailyReminder = hasCompletedVideo || !hasEnteredVideoActivity;

            if (shouldSendDailyReminder && lastOpenTime != -1) {
                long timeSinceLastOpen = now - lastOpenTime;

                if (timeSinceLastOpen >= 2 * DAY_IN_MILLIS) {
                    String todayKey = PREF_KEY_DAILY_REMINDER_SENT + getTodayDateString(now);

                    if (!sharedPreferences.getBoolean(todayKey, false) && isTimeToSendReminder(now, DAILY_REMINDER_HOUR)) {
                        if (hasNotificationPermission(context)) {
                            int reminderIndex = sharedPreferences.getInt(PREF_KEY_DAILY_REMINDER_INDEX, 0);
                            sendDailyReminderNotification(context, reminderIndex);

                            int nextIndex = (reminderIndex + 1) % getDailyReminderCount();
                            sharedPreferences.edit()
                                    .putBoolean(todayKey, true)
                                    .putInt(PREF_KEY_DAILY_REMINDER_INDEX, nextIndex)
                                    .apply();

                            Log.i("ReminderWorker", "Daily reminder sent, index: " + reminderIndex);
                        }
                    }
                }
            }
        }

        /**
         * Logic 2: User tạo video dở (vào activity nhưng không save) sau 1 ngày
         * Gửi reminder vào 10h sáng hằng ngày, xoay vòng các tin nhắn
         */
        private void checkIncompleteVideoReminder(Context context, SharedPreferences sharedPreferences, long now) {
            boolean hasEnteredVideoActivity = sharedPreferences.contains(PREF_KEY_VIDEO_ENTERED_ACTIVITY);
            boolean hasVideoSaved = sharedPreferences.getBoolean(PREF_KEY_VIDEO_SAVED, false);
            long lastOpenTime = sharedPreferences.getLong(PREF_KEY_LAST_OPEN, -1);

            if (hasEnteredVideoActivity && !hasVideoSaved && lastOpenTime != -1) {
                long timeSinceLastOpen = now - lastOpenTime;

                if (timeSinceLastOpen >= DAY_IN_MILLIS) {
                    String todayKey = PREF_KEY_INCOMPLETE_REMINDER_SENT + getTodayDateString(now);

                    if (!sharedPreferences.getBoolean(todayKey, false) && isTimeToSendReminder(now, INCOMPLETE_REMINDER_HOUR)) {
                        if (hasNotificationPermission(context)) {
                            int reminderIndex = sharedPreferences.getInt(PREF_KEY_INCOMPLETE_REMINDER_INDEX, 0);
                            sendIncompleteVideoReminderNotification(context, reminderIndex);

                            int nextIndex = (reminderIndex + 1) % getIncompleteReminderCount();
                            sharedPreferences.edit()
                                    .putBoolean(todayKey, true)
                                    .putInt(PREF_KEY_INCOMPLETE_REMINDER_INDEX, nextIndex)
                                    .apply();

                            Log.i("ReminderWorker", "Incomplete video reminder sent, index: " + reminderIndex);
                        }
                    }
                }
            }
        }

        private boolean hasNotificationPermission(Context context) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                return true;
            }
            return ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                    == PackageManager.PERMISSION_GRANTED;
        }

        private void sendNotification(Context context, int hours, String type) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

            Intent resultIntent = new Intent(context, SplashActivity.class);
            PendingIntent resultPendingIntent = PendingIntent.getActivity(
                    context,
                    0,
                    resultIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel(
                        CHANNEL_ID, "Reminder", NotificationManager.IMPORTANCE_HIGH
                );
                notificationManager.createNotificationChannel(channel);
            }

            String title = getTitleByHour(context, hours);
            String desc = getDescByHour(context, hours);

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(R.drawable.iconstartnow)
                    .setContentTitle(title)
                    .setContentText(desc)
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(desc))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setContentIntent(resultPendingIntent)
                    .setAutoCancel(true);

            notificationManager.notify((int) System.currentTimeMillis(), builder.build());
        }

        private void sendDailyReminderNotification(Context context, int reminderIndex) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

            Intent resultIntent = new Intent(context, SplashActivity.class);
            PendingIntent resultPendingIntent = PendingIntent.getActivity(
                    context,
                    0,
                    resultIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel(
                        CHANNEL_ID, "Reminder", NotificationManager.IMPORTANCE_HIGH
                );
                notificationManager.createNotificationChannel(channel);
            }

            String title = getDailyReminderTitle(context, reminderIndex);
            String desc = getDailyReminderDesc(context, reminderIndex);

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(R.drawable.iconstartnow)
                    .setContentTitle(title)
                    .setContentText(desc)
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(desc))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setContentIntent(resultPendingIntent)
                    .setAutoCancel(true);

            notificationManager.notify(NOTIFICATION_ID_BASE + 100 + reminderIndex, builder.build());
        }

        private void sendIncompleteVideoReminderNotification(Context context, int reminderIndex) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

            Intent resultIntent = new Intent(context, SplashActivity.class);
            PendingIntent resultPendingIntent = PendingIntent.getActivity(
                    context,
                    0,
                    resultIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel(
                        CHANNEL_ID, "Reminder", NotificationManager.IMPORTANCE_HIGH
                );
                notificationManager.createNotificationChannel(channel);
            }

            String title = getIncompleteVideoReminderTitle(context, reminderIndex);
            String desc = getIncompleteVideoReminderDesc(context, reminderIndex);

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(R.drawable.iconstartnow)
                    .setContentTitle(title)
                    .setContentText(desc)
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(desc))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setContentIntent(resultPendingIntent)
                    .setAutoCancel(true);

            notificationManager.notify(NOTIFICATION_ID_BASE + 200 + reminderIndex, builder.build());
        }

        private String getTitleByHour(Context context, int hours) {
            switch (hours) {
                case 24:
                    return context.getString(R.string.reminder_title_24);
                case 36:
                    return context.getString(R.string.reminder_title_36);
                case 60:
                    return context.getString(R.string.reminder_title_60);
                default:
                    return context.getString(R.string.reminder_title_24);
            }
        }

        private String getDescByHour(Context context, int hours) {
            switch (hours) {
                case 24:
                    return context.getString(R.string.reminder_desc_24);
                case 36:
                    return context.getString(R.string.reminder_desc_36);
                case 60:
                    return context.getString(R.string.reminder_desc_60);
                default:
                    return context.getString(R.string.reminder_desc_24);
            }
        }

        private String getDailyReminderTitle(Context context, int index) {
            return context.getString(R.string.app_name);
        }

        private String getDailyReminderDesc(Context context, int index) {
            switch (index) {
                case 0:
                    return context.getString(R.string.daily_reminder_desc_1);
                case 1:
                    return context.getString(R.string.daily_reminder_desc_2);
                case 2:
                    return context.getString(R.string.daily_reminder_desc_3);
                case 3:
                    return context.getString(R.string.daily_reminder_desc_4);
                case 4:
                    return context.getString(R.string.daily_reminder_desc_5);
                case 5:
                    return context.getString(R.string.daily_reminder_desc_6);
                case 6:
                    return context.getString(R.string.daily_reminder_desc_7);
                default:
                    return context.getString(R.string.daily_reminder_desc_1);
            }
        }

        private String getIncompleteVideoReminderTitle(Context context, int index) {
            return context.getString(R.string.app_name);
        }

        private String getIncompleteVideoReminderDesc(Context context, int index) {
            switch (index) {
                case 0:
                    return context.getString(R.string.incomplete_reminder_desc_1);
                case 1:
                    return context.getString(R.string.incomplete_reminder_desc_2);
                case 2:
                    return context.getString(R.string.incomplete_reminder_desc_3);
                case 3:
                    return context.getString(R.string.incomplete_reminder_desc_4);
                case 4:
                    return context.getString(R.string.incomplete_reminder_desc_5);
                case 5:
                    return context.getString(R.string.incomplete_reminder_desc_6);
                default:
                    return context.getString(R.string.incomplete_reminder_desc_1);
            }
        }

        private int getDailyReminderCount() {
            return 7;
        }

        private int getIncompleteReminderCount() {
            return 6;
        }

        private String getTodayDateString(long timeMillis) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(timeMillis);
            return calendar.get(Calendar.YEAR) + "_" +
                    calendar.get(Calendar.MONTH) + "_" +
                    calendar.get(Calendar.DAY_OF_MONTH);
        }

        private boolean isTimeToSendReminder(long now, int targetHour) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(now);
            int currentHour = calendar.get(Calendar.HOUR_OF_DAY);
            return currentHour == targetHour;
        }

        // Các phương thức helper để set trạng thái từ Activity
        public static void setVideoEnteredActivity(Context context) {
            SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            sharedPreferences.edit()
                    .putLong(PREF_KEY_VIDEO_ENTERED_ACTIVITY, System.currentTimeMillis())
                    .putBoolean(PREF_KEY_VIDEO_SAVED, false) // Reset save status
                    .apply();
        }

        public static void setVideoSaved(Context context) {
            SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            sharedPreferences.edit()
                    .putBoolean(PREF_KEY_VIDEO_SAVED, true)
                    .putBoolean(PREF_KEY_VIDEO_COMPLETED, true)
                    .apply();
        }

        public static void setLastOpenTime(Context context) {
            SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            sharedPreferences.edit()
                    .putLong(PREF_KEY_LAST_OPEN, System.currentTimeMillis())
                    .apply();
        }
    }
