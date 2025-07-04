package com.slideshow.maker.remotev2.analyticsManager;
import android.content.Context;
import android.os.Bundle;

import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.HashMap;
import java.util.Map;

public class ROASReportingManager {

    private final FirebaseAnalyticsManager analyticsManager;

    private final Map<String, Double> adRevenueData;
    private final Map<String, Integer> adImpressionData;
    private final Map<String, Integer> adClickData;

    /**
     * Khởi tạo ROASReportingManager
     *
     * @param context Context ứng dụng
     */
    public ROASReportingManager(Context context) {
        this.analyticsManager = FirebaseAnalyticsManager.getInstance(context);
        this.adRevenueData = new HashMap<>();
        this.adImpressionData = new HashMap<>();
        this.adClickData = new HashMap<>();
    }

    /**
     * Thêm dữ liệu doanh thu quảng cáo
     * Được gọi mỗi khi phát sinh doanh thu từ quảng cáo
     *
     * @param adType Loại quảng cáo
     * @param revenue Số tiền doanh thu
     */
    public void addAdRevenue(String adType, double revenue) {
        Double currentRevenue = adRevenueData.getOrDefault(adType, 0.0);
        adRevenueData.put(adType, currentRevenue + revenue);
    }

    /**
     * Thêm số lần hiển thị quảng cáo
     * Được gọi mỗi khi quảng cáo được hiển thị
     *
     * @param adType Loại quảng cáo
     */
    public void addAdImpression(String adType) {
        Integer currentImpressions = adImpressionData.getOrDefault(adType, 0);
        adImpressionData.put(adType, currentImpressions + 1);
    }

    /**
     * Thêm số lần nhấp quảng cáo
     * Được gọi mỗi khi người dùng nhấp vào quảng cáo
     *
     * @param adType Loại quảng cáo
     */
    public void addAdClick(String adType) {
        Integer currentClicks = adClickData.getOrDefault(adType, 0);
        adClickData.put(adType, currentClicks + 1);
    }


    /**
     * Gửi báo cáo tóm tắt quảng cáo cho phiên
     * Nên được gọi khi người dùng kết thúc phiên (onPause hoặc onStop)
     */
    public void sendSessionReport() {
        // Tính toán tổng doanh thu từ tất cả loại quảng cáo
        double totalRevenue = 0;
        for (Double revenue : adRevenueData.values()) {
            totalRevenue += revenue;
        }

        int totalImpressions = 0;
        for (Integer impressions : adImpressionData.values()) {
            totalImpressions += impressions;
        }

        int totalClicks = 0;
        for (Integer clicks : adClickData.values()) {
            totalClicks += clicks;
        }

        float ctr = totalImpressions > 0 ? (float) totalClicks / totalImpressions : 0;

        float ecpm = totalImpressions > 0 ? (float) (totalRevenue * 1000 / totalImpressions) : 0;

        Bundle params = new Bundle();
        params.putDouble(FirebaseAnalytics.Param.VALUE, totalRevenue);
        params.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
        params.putInt("total_impressions", totalImpressions);
        params.putInt("total_clicks", totalClicks);
        params.putFloat("ctr", ctr);
        params.putFloat("ecpm", ecpm);


        // Thêm dữ liệu chi tiết theo loại quảng cáo
        // Giúp phân tích hiệu suất của từng loại quảng cáo
        for (String adType : adRevenueData.keySet()) {
            params.putDouble("revenue_" + adType, adRevenueData.get(adType));
            params.putInt("impressions_" + adType, adImpressionData.getOrDefault(adType, 0));
            params.putInt("clicks_" + adType, adClickData.getOrDefault(adType, 0));
        }

        analyticsManager.logEvent("ad_session_report", params);

        clearData();
    }

    /**
     * Xóa dữ liệu báo cáo
     * Chuẩn bị cho phiên tiếp theo
     */
    private void clearData() {
        adRevenueData.clear();
        adImpressionData.clear();
        adClickData.clear();
    }

    /**
     * Gửi sự kiện ROAS tùy chỉnh cho Google Ads
     * Đặc biệt quan trọng cho việc tối ưu hóa ROAS trong Google Ads
     *
     * @param revenue Doanh thu từ quảng cáo
     * @param adType Loại quảng cáo
     * @param campaign Chiến dịch quảng cáo (nếu biết)
     */
    public void sendROASEvent(double revenue, String adType, String campaign) {
        Bundle params = new Bundle();
        params.putDouble(FirebaseAnalytics.Param.VALUE, revenue);
        params.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
        params.putString(FirebaseAnalytics.Param.CONTENT_TYPE, adType);
        params.putString(FirebaseAnalytics.Param.CAMPAIGN, campaign);

        // Sử dụng sự kiện ECOMMERCE_PURCHASE để Google Ads có thể theo dõi ROAS
        // Đây là mẹo quan trọng: Google Ads hiểu sự kiện này như một chuyển đổi có giá trị

        analyticsManager.logEvent("ECOMMERCE_PURCHASE", params);
    }
}
