package com.slideshow.maker.features.reminder;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.triple.photo.video.maker.R;

import java.util.Random;

public class ReminderWorker extends Worker {
    private static final String CHANNEL_ID = "reminder_channel";

    public ReminderWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
//        setForegroundAsync(getForegroundInfo());
        String reminderType = getInputData().getString("reminder_type");
        String message = getReminderMessage(reminderType);
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.POST_NOTIFICATIONS)
                        == PackageManager.PERMISSION_GRANTED) {
            sendNotification(message);
        }

        return Result.success();
    }

    private void sendNotification(String message) {
        Context context = getApplicationContext();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Reminder", NotificationManager.IMPORTANCE_HIGH);
            notificationManager.createNotificationChannel(channel);
        }
        Log.d("Notification","Sent");
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.iconstartnow)
                .setContentTitle(message)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setGroup("Reminder")
                .setAutoCancel(true);


        notificationManager.notify(1, builder.build());
    }

    private String getReminderMessage(String type) {
        String[] openAppMessages = {
                "Hey! Your progress is waiting for you. Jump back in! 🚀",
                "Time for a quick check-in! Take 2 minutes to stay on track ⏰",
                "Don't lose your streak! Tap to continue where you left off 🔥",
                "Something exciting is happening! Come see what's new ✨"
        };

        String[] editVideoMessages = {
                "Your video project is waiting! 🎬 Continue editing where you left off",
                "Don't let your creativity pause - your unfinished video needs final touches ✨",
                "⏸ Your project is 70% complete. Tap to finish your masterpiece",
                "Ready to make your video even better? Your draft is saved and ready to edit 🎯",
                "Missing the perfect ending? Complete your video project in just a few taps 🎥"
        };

        if ("edit_video".equals(type)) {
            return editVideoMessages[new Random().nextInt(editVideoMessages.length)];
        }
        return openAppMessages[new Random().nextInt(openAppMessages.length)];
    }
}
