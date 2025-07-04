package com.slideshow.maker.remotev2.analyticsManager;
import android.content.Context;
import android.os.Bundle;

import com.google.firebase.analytics.FirebaseAnalytics;

public class FirebaseAnalyticsManager {
    private static FirebaseAnalyticsManager instance; // Singleton pattern instance
    private final FirebaseAnalytics firebaseAnalytics; // Firebase Analytics instance

    /**
     * Hàm khởi tạo riêng tư, chỉ có thể được gọi từ bên trong lớp này
     * Sử dụng mẫu thiết kế Singleton để đảm bảo chỉ có một instance của manager này
     *
     * @param context Context ứng dụng để khởi tạo Firebase Analytics
     */
    private FirebaseAnalyticsManager(Context context) {
        // Sử dụng application context để tránh rò rỉ bộ nhớ
        firebaseAnalytics = FirebaseAnalytics.getInstance(context.getApplicationContext());
    }

    /**
     * Lấy instance của FirebaseAnalyticsManager - triển khai mẫu thiết kế Singleton
     * synchronized giúp đảm bảo thread-safe khi nhiều thread cùng truy cập
     *
     * @param context Context ứng dụng
     * @return Instance duy nhất của FirebaseAnalyticsManager
     */
    public static synchronized FirebaseAnalyticsManager getInstance(Context context) {
        if (instance == null) {
            instance = new FirebaseAnalyticsManager(context);
        }
        return instance;
    }

    /**
     * Lấy đối tượng FirebaseAnalytics gốc nếu cần truy cập trực tiếp
     *
     * @return Đối tượng FirebaseAnalytics
     */
    public FirebaseAnalytics getFirebaseAnalytics() {
        return firebaseAnalytics;
    }

    /**
     * Thiết lập ID người dùng để theo dõi hành vi xuyên suốt các phiên
     * ID này giúp kết nối các sự kiện từ cùng một người dùng
     *
     * @param userId ID duy nhất của người dùng (không phải thông tin nhận dạng cá nhân)
     */
    public void setUserId(String userId) {
        if (userId != null && !userId.isEmpty()) {
            firebaseAnalytics.setUserId(userId);
        }
    }

    /**
     * Thiết lập thuộc tính người dùng để phân đoạn trong phân tích
     *
     * @param name Tên thuộc tính
     * @param value Giá trị thuộc tính
     */
    public void setUserProperty(String name, String value) {
        firebaseAnalytics.setUserProperty(name, value);
    }

    /**
     * Gửi sự kiện tùy chỉnh đến Firebase Analytics
     *
     * @param eventName Tên sự kiện (tối đa 40 ký tự)
     * @param params Các tham số của sự kiện (Bundle)
     */
    public void logEvent(String eventName, Bundle params) {
        firebaseAnalytics.logEvent(eventName, params);
    }
}
