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

    import java.util.Random;

    public class ReminderWorker extends Worker {

        private static final String PREF_KEY_LAST_OPEN = "last_open_time";
        private static final String PREF_KEY_NOTIFICATION_PREFIX = "notification_sent_";
        private static final long HOUR_IN_MILLIS = 60 * 60 * 1000L;
        private static final int NOTIFICATION_ID_BASE = 1000;
        private static final String CHANNEL_ID = "reminder_channel";

        public ReminderWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
            super(context, workerParams);
        }

        @NonNull
        @Override
        public Result doWork() {
            try {
                Context context = LanguageUtils.getInstance().setLocale(getApplicationContext());
                SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);

                long lastOpenTime = sharedPreferences.getLong("last_open_time", -1);
                if (lastOpenTime == -1) {
                    Log.d("ReminderWorker", "No last open time recorded");
                    return Result.success();
                }

                long now = System.currentTimeMillis();
                long timeSinceLastOpen = now - lastOpenTime;

                checkAndSendReminder(context, sharedPreferences, timeSinceLastOpen, 24);
                checkAndSendReminder(context, sharedPreferences, timeSinceLastOpen, 36);
                checkAndSendReminder(context, sharedPreferences, timeSinceLastOpen, 60);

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
                String reminderKey = "notification_sent_" + hours;

                if (!sharedPreferences.getBoolean(reminderKey, false)) {
                    if (hasNotificationPermission(context)) {
                        sendNotification(context, hours);
                        sharedPreferences.edit().putBoolean(reminderKey, true).apply();
                        Log.i("ReminderWorker", "Notification sent for " + hours + " hours");
                    } else {
                        Log.w("ReminderWorker", "Notification permission not granted for " + hours + " hours");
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

            private void sendNotification(Context context, int hours) {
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
        }
