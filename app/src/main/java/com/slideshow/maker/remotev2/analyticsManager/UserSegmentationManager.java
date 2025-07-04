package com.slideshow.maker.remotev2.analyticsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

public class UserSegmentationManager {
    // Tên file lưu trữ SharedPreferences
    private static final String PREFS_NAME = "user_segmentation_prefs";
    // Số lần nhấp vào quảng cáo để được coi là người dùng giá trị cao
    private static final int HIGH_VALUE_THRESHOLD = 5;

    private final Context context;
    private final FirebaseAnalyticsManager analyticsManager;
    private final SharedPreferences preferences;

    /**
     * Khởi tạo UserSegmentationManager
     *
     * @param context Context ứng dụng
     */
    public UserSegmentationManager(Context context) {
        this.context = context.getApplicationContext();
        this.analyticsManager = FirebaseAnalyticsManager.getInstance(context);
        // Lấy hoặc tạo SharedPreferences để lưu dữ liệu phân đoạn
        this.preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Cập nhật thông tin người dùng dựa trên tương tác quảng cáo
     * Được gọi mỗi khi người dùng tương tác với quảng cáo
     *
     * @param interactionType Loại tương tác ("impression", "click", "conversion")
     */
    public void trackAdInteraction(String interactionType) {
        // Cập nhật bộ đếm tương tác - đếm số lần người dùng có tương tác cụ thể
        int interactionCount = preferences.getInt("ad_" + interactionType + "_count", 0) + 1;
        preferences.edit().putInt("ad_" + interactionType + "_count", interactionCount).apply();

        // Cập nhật thời gian tương tác gần nhất - quan trọng để biết người dùng hoạt động
        long currentTime = System.currentTimeMillis();
        preferences.edit().putLong("last_ad_interaction", currentTime).apply();

        // Cập nhật phân đoạn người dùng dựa trên dữ liệu mới
        updateUserSegment();
    }

    /**
     * Phân đoạn người dùng dựa trên hành vi
     * Gọi nội bộ sau khi người dùng có tương tác mới
     */
    private void updateUserSegment() {
        // Lấy số liệu thống kê tương tác hiện tại
        int impressionCount = preferences.getInt("ad_impression_count", 0);
        int clickCount = preferences.getInt("ad_click_count", 0);
        long lastInteraction = preferences.getLong("last_ad_interaction", 0);
        long currentTime = System.currentTimeMillis();
        // Tính số ngày kể từ lần tương tác cuối cùng
        long daysSinceLastInteraction = (currentTime - lastInteraction) / (1000 * 60 * 60 * 24);

        String segment;

        // Xác định phân đoạn người dùng dựa trên hành vi
        if (clickCount >= HIGH_VALUE_THRESHOLD) {
            // Người dùng nhấp nhiều vào quảng cáo - giá trị cao
            segment = "high_value";
        } else if (clickCount > 0) {
            // Người dùng đã nhấp ít nhất một lần - tương tác
            segment = "engaged";
        } else if (impressionCount > 0) {
            // Người dùng đã xem quảng cáo nhưng chưa nhấp - người xem
            segment = "viewer";
        } else {
            // Người dùng mới, chưa có tương tác với quảng cáo
            segment = "new_user";
        }

        // Cập nhật thuộc tính người dùng cho phân đoạn trong Firebase
        // Giúp phân đoạn báo cáo trong Firebase Analytics
        analyticsManager.setUserProperty("user_segment", segment);

        // Tính click-through rate (CTR) - tỷ lệ nhấp trên số lần hiển thị
        float ctr = impressionCount > 0 ? (float) clickCount / impressionCount : 0;

        // Log sự kiện phân đoạn cho phân tích nâng cao
        // Giúp tạo báo cáo tùy chỉnh và theo dõi sự thay đổi phân đoạn
        Bundle params = new Bundle();
        params.putString("segment", segment);
        params.putInt("impression_count", impressionCount);
        params.putInt("click_count", clickCount);
        params.putFloat("ctr", ctr);
        params.putLong("days_since_last_interaction", daysSinceLastInteraction);
        analyticsManager.logEvent("user_segment_updated", params);
    }

    /**
     * Lấy phân đoạn người dùng hiện tại
     * Hữu ích khi cần biết phân đoạn để điều chỉnh quảng cáo hoặc trải nghiệm
     *
     * @return Chuỗi phân đoạn ("high_value", "engaged", "viewer", "new_user")
     */
    public String getCurrentSegment() {
        int clickCount = preferences.getInt("ad_click_count", 0);
        int impressionCount = preferences.getInt("ad_impression_count", 0);

        // Logic phân đoạn giống hàm updateUserSegment
        if (clickCount >= HIGH_VALUE_THRESHOLD) {
            return "high_value";
        } else if (clickCount > 0) {
            return "engaged";
        } else if (impressionCount > 0) {
            return "viewer";
        } else {
            return "new_user";
        }
    }
}
