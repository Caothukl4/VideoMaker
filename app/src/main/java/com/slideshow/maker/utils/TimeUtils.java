package com.slideshow.maker.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimeUtils {

    public static String convertTime(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy", Locale.getDefault());
        Date date = new Date(timestamp);
        return sdf.format(date);
    }

    public static String calculateLastEdited(long timestamp) {
        // Calculate the difference in milliseconds
        long currentTime = System.currentTimeMillis();
        long timeDifference = currentTime - timestamp;

        // Calculate the difference in hours
        long hoursDifference = timeDifference / (60 * 60 * 1000);

        if (hoursDifference == 0) {
            long minutesDifference = timeDifference / (60 * 1000);
            if (minutesDifference == 0) {
                long secondsDifference = timeDifference / 1000;
                return (secondsDifference) + " seconds";
            }
            return (minutesDifference) + " minutes";
        }
        return (hoursDifference) + " hours";
    }
}
