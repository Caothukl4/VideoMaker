package com.slideshow.maker.remotev2.analyticsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;


public class PrivacyConsentManager {
    // Tên file SharedPreferences để lưu trạng thái đồng ý
    private static final String PREFS_NAME = "privacy_consent_prefs";
    // Khóa lưu trạng thái đồng ý theo dõi phân tích
    private static final String KEY_ANALYTICS_CONSENT = "analytics_consent";
    // Khóa lưu trạng thái đồng ý cá nhân hóa quảng cáo
    private static final String KEY_AD_PERSONALIZATION_CONSENT = "ad_personalization_consent";

    private final Context context;
    private final SharedPreferences preferences;
    private final FirebaseAnalyticsManager analyticsManager;

    /**
     * Khởi tạo PrivacyConsentManager
     *
     * @param context Context ứng dụng
     */
    public PrivacyConsentManager(Context context) {
        this.context = context.getApplicationContext();
        this.preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.analyticsManager = FirebaseAnalyticsManager.getInstance(context);
    }

    /**
     * Kiểm tra xem người dùng đã đồng ý theo dõi phân tích chưa
     *
     * @return true nếu người dùng đã đồng ý, false nếu chưa
     */
    public boolean hasAnalyticsConsent() {
        return preferences.getBoolean(KEY_ANALYTICS_CONSENT, false);
    }

    /**
     * Kiểm tra xem người dùng đã đồng ý cá nhân hóa quảng cáo chưa
     *
     * @return true nếu người dùng đã đồng ý, false nếu chưa
     */
    public boolean hasAdPersonalizationConsent() {
        return preferences.getBoolean(KEY_AD_PERSONALIZATION_CONSENT, false);
    }

    /**
     * Đặt trạng thái đồng ý theo dõi phân tích
     *
     * @param consent true nếu người dùng đồng ý, false nếu từ chối
     */
    public void setAnalyticsConsent(boolean consent) {
        // Lưu trạng thái đồng ý vào SharedPreferences
        preferences.edit().putBoolean(KEY_ANALYTICS_CONSENT, consent).apply();

        // Áp dụng thiết lập vào Firebase Analytics - bật/tắt thu thập dữ liệu
        analyticsManager.getFirebaseAnalytics().setAnalyticsCollectionEnabled(consent);

        // Log sự kiện thay đổi đồng ý (chỉ nếu đã đồng ý theo dõi)
        if (consent) {
            Bundle params = new Bundle();
            params.putBoolean("analytics_enabled", consent);
            analyticsManager.logEvent("privacy_settings_changed", params);
        }
    }

    /**
     * Đặt trạng thái đồng ý cá nhân hóa quảng cáo
     *
     * @param consent true nếu người dùng đồng ý, false nếu từ chối
     */
    public void setAdPersonalizationConsent(boolean consent) {
        // Lưu trạng thái đồng ý vào SharedPreferences
        preferences.edit().putBoolean(KEY_AD_PERSONALIZATION_CONSENT, consent).apply();

        // Log sự kiện thay đổi đồng ý (chỉ nếu đã đồng ý theo dõi phân tích)
        if (hasAnalyticsConsent()) {
            Bundle params = new Bundle();
            params.putBoolean("ad_personalization", consent);
            analyticsManager.logEvent("privacy_settings_changed", params);
        }

        // Lưu ý: Cần phải thêm code để cập nhật cài đặt cá nhân hóa quảng cáo thực tế với AdMob
        // Thường thực hiện thông qua UMP SDK (User Messaging Platform) của Google
    }

    /**
     * Hiển thị hộp thoại đồng ý và xử lý phản hồi
     * Triển khai để hiển thị giao diện người dùng yêu cầu sự đồng ý
     *
     * @param callback Callback để nhận kết quả đồng ý
     */
    public void showConsentDialog(ConsentDialogCallback callback) {
        // Triển khai hộp thoại đồng ý tùy chỉnh theo nhu cầu
        // Đây chỉ là mã giả định

        // Khi người dùng phản hồi, gọi:
        // callback.onConsentResult(analyticsConsent, adPersonalizationConsent);

        // Lưu ý: Một triển khai thực tế sẽ sử dụng AlertDialog hoặc tùy chỉnh UI
        // và gọi callback khi người dùng đưa ra lựa chọn
    }

    /**
     * Interface callback cho hộp thoại đồng ý
     * Cho phép lớp gọi nhận kết quả đồng ý của người dùng
     */
    public interface ConsentDialogCallback {
        /**
         * Được gọi khi người dùng đã đưa ra lựa chọn đồng ý
         *
         * @param analyticsConsent true nếu đồng ý theo dõi phân tích
         * @param adPersonalizationConsent true nếu đồng ý cá nhân hóa quảng cáo
         */
        void onConsentResult(boolean analyticsConsent, boolean adPersonalizationConsent);
    }
}
