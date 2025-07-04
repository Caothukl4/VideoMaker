package com.slideshow.maker.remotev2.analyticsManager;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;

import com.google.firebase.analytics.FirebaseAnalytics;

/**
 * Lớp quản lý theo dõi sự kiện quảng cáo
 * Chịu trách nhiệm ghi lại các sự kiện liên quan đến quảng cáo để đo lường ROAS
 */
public class AdEventTracker {
    private static final String TAG = "AdEventTracker";

    // Định nghĩa các sự kiện quảng cáo
    public static final String EVENT_AD_IMPRESSION = "ad_impression";
    public static final String EVENT_AD_CLICK = "ad_click";
    public static final String EVENT_AD_REVENUE_IMPRESSION = "ad_revenue_impression";
    public static final String EVENT_AD_REVENUE = "ad_revenue";
    public static final String EVENT_AD_COMPLETED = "ad_completed";
    public static final String EVENT_AD_EARN_REWARD = "ad_earn_reward";
    public static final String EVENT_AD_SKIPPED = "ad_skipped";
    public static final String EVENT_AD_FAILED = "ad_failed";
    public static final String EVENT_AD_SHOW_FAILED = "ad_show_failed";
    public static final String EVENT_AD_REQUESTED = "ad_requested";
    public static final String EVENT_AD_LOADED = "ad_loaded";

    // Các tham số sự kiện
    public static final String PARAM_AD_PLATFORM = "ad_platform";
    public static final String PARAM_AD_SOURCE = "ad_source";
    public static final String PARAM_AD_FORMAT = "ad_format";
    public static final String PARAM_AD_UNIT_ID = "ad_unit_id";
    public static final String PARAM_AD_VALUE = "ad_value";
    public static final String PARAM_AD_CURRENCY = "ad_currency";
    public static final String PARAM_AD_ERROR_CODE = "ad_error_code";
    public static final String PARAM_AD_ERROR_MESSAGE = "ad_error_message";
    public static final String PARAM_SCREEN_NAME = "screen_name";
    public static final String PARAM_PLACEMENT = "placement";


    // Các định nghĩa format quảng cáo
    public enum Ad_Format {
        BANNER("banner"),
        INTERSTITIAL("interstitial"),
        REWARDED("rewarded"),
        REWARDED_INTERSTITIAL("rewarded_interstitial"),
        NATIVE("native");
        private final String value;

        Ad_Format(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public static FirebaseAnalytics firebaseAnalytics;
    public static ROASReportingManager ROASReportingManager;
    public static UserSegmentationManager UserSegmentationManager;

    private static void logErrorInit() {
        Log.e(TAG, "FirebaseAnalytics chưa được init cần init vào Application và gọi AdEventTracker(FirebaseAnalytics,context) ");
    }

//    /**
//     * Constructor nhận FirebaseAnalytics từ FirebaseAnalyticsManager
//     */
//    public AdEventTracker(FirebaseAnalytics firebaseAnalytics, Context context,String UserIdHex) {
//        AdEventTracker.firebaseAnalytics = firebaseAnalytics;
//        AdEventTracker.ROASReportingManager = new ROASReportingManager(context);
//        AdEventTracker.UserSegmentationManager = new UserSegmentationManager(context);
//        FirebaseAnalyticsManager.getInstance(context).setUserId(UserIdHex);;
//    }

    /**
     * Ghi lại sự kiện hiển thị quảng cáo
     * Sự kiện này quan trọng cho việc đo lường ROAS
     *
     * @param adUnitId  ID của đơn vị quảng cáo
     * @param adFormat  Định dạng của quảng cáo (banner, interstitial, rewarded)
     * @param adValue   Giá trị ước tính của lần hiển thị (revenue)
     * @param currency  Đơn vị tiền tệ của giá trị
     * @param adSource  Nguồn quảng cáo (AdMob, Facebook, v.v.)
     * @param placement Vị trí đặt quảng cáo trong ứng dụng
     */
    public static void logAdImpression(String adUnitId, Ad_Format adFormat, double adValue,
                                       String currency, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putDouble(PARAM_AD_VALUE, adValue);
        params.putString(PARAM_AD_CURRENCY, currency);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);
        // Ghi lại sự kiện impression trong Firebase Analytics
        firebaseAnalytics.logEvent(EVENT_AD_IMPRESSION, params);

        // Ghi lại sự kiện revenue để Google Analytics tích hợp với Google Ads
        // Đây là sự kiện chính để theo dõi ROAS
        Bundle revenueParams = new Bundle();
        revenueParams.putString(FirebaseAnalytics.Param.CURRENCY, currency);
        revenueParams.putDouble(FirebaseAnalytics.Param.VALUE, adValue);
        revenueParams.putString(PARAM_AD_UNIT_ID, adUnitId);
        revenueParams.putString(PARAM_AD_FORMAT, adFormat.value);
        revenueParams.putString(PARAM_AD_SOURCE, adSource);

        AdEventTracker.UserSegmentationManager.trackAdInteraction("impression");
        AdEventTracker.ROASReportingManager.addAdImpression(adFormat.value);
        firebaseAnalytics.logEvent(EVENT_AD_REVENUE_IMPRESSION, revenueParams);
    }


    /**
     * Ghi lại sự kiện onPaidEvent khi có doanh thu từ quảng cáo.
     *
     * @param adUnitId ID của đơn vị quảng cáo
     * @param adFormat Định dạng quảng cáo (banner, interstitial, rewarded, native)
     * @param adValue  Giá trị doanh thu nhận được
     * @param currency Đơn vị tiền tệ của giá trị
     * @param adSource Nguồn quảng cáo (AdMob, Facebook, v.v.)
     */
    public static void logOnPaidEvent(String adUnitId, Ad_Format adFormat, double adValue, String currency, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }

        String cleanAdSource = adSource.replaceAll("[^A-Za-z0-9]", "");

        Log.i(TAG, "Bid won by " + cleanAdSource + " at " + adValue + " " + currency);
        Log.i(TAG, "bidder_winner_" + cleanAdSource);

        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putDouble(PARAM_AD_VALUE, adValue);


        params.putString(PARAM_AD_CURRENCY, currency);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_PLACEMENT, placement);
        params.putString(PARAM_AD_PLATFORM, "Android");
        AdEventTracker.ROASReportingManager.addAdRevenue(adFormat.value, adValue);

//logbidderwinner
        Bundle bidderparams = new Bundle();
        bidderparams.putDouble("bid_value", adValue);
        bidderparams.putString("bid_currency", currency);
        logCustomEvent("bidder_winner_" + cleanAdSource, bidderparams);

        // Ghi nhận sự kiện doanh thu quảng cáo
        firebaseAnalytics.logEvent(EVENT_AD_REVENUE, params);


    }


    /**
     * Ghi lại sự kiện khi người dùng nhấp vào quảng cáo
     */
    public static void logAdClick(String adUnitId, Ad_Format adFormat, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }

        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);
        AdEventTracker.ROASReportingManager.addAdClick(adFormat.value);
        AdEventTracker.UserSegmentationManager.trackAdInteraction("click");

        firebaseAnalytics.logEvent(EVENT_AD_CLICK, params);
    }

    /**
     * Ghi lại sự kiện khi quảng cáo được xem đến hoàn thành (quan trọng cho rewarded ads)
     */
    public static void logAdCompleted(String adUnitId, Ad_Format adFormat, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }

        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);

        firebaseAnalytics.logEvent(EVENT_AD_COMPLETED, params);
    }

    /**
     * Ghi lại sự kiện khi quảng cáo reward được xem đến nhận thưởng (quan trọng cho rewarded ads)
     */
    public static void logAdEarnReward(String adUnitId, Ad_Format adFormat, String adSource, String placement) {

        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);
        AdEventTracker.UserSegmentationManager.trackAdInteraction("conversion");

        firebaseAnalytics.logEvent(EVENT_AD_EARN_REWARD, params);
    }

    /**
     * Ghi lại sự kiện khi quảng cáo bị bỏ qua
     */
    public static void logAdSkipped(String adUnitId, Ad_Format adFormat, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);
        firebaseAnalytics.logEvent(EVENT_AD_SKIPPED, params);
    }

    /**
     * Log ad show failure event
     *
     * @param adSource Name of the failed to show
     */
    public static void logAdShowFailure(String adUnitId, Ad_Format adFormat, String adSource,
                                        String placement, int errorCode, String errorMessage) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);
        params.putInt(PARAM_AD_ERROR_CODE, errorCode);
        params.putString(PARAM_AD_ERROR_MESSAGE, errorMessage);

        firebaseAnalytics.logEvent(EVENT_AD_SHOW_FAILED, params);

    }

    /**
     * Ghi lại sự kiện khi quảng cáo không thể hiển thị (failed)
     */
    public static void logAdFailed(String adUnitId, Ad_Format adFormat, String adSource,
                                   String placement, int errorCode, String errorMessage) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);
        params.putInt(PARAM_AD_ERROR_CODE, errorCode);
        params.putString(PARAM_AD_ERROR_MESSAGE, errorMessage);
        firebaseAnalytics.logEvent(EVENT_AD_FAILED, params);
    }

    /**
     * Ghi lại sự kiện khi quảng cáo được yêu cầu
     */
    public static void logAdRequested(String adUnitId, Ad_Format adFormat, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);

        firebaseAnalytics.logEvent(EVENT_AD_REQUESTED, params);
    }

    /**
     * Ghi lại sự kiện khi quảng cáo được tải thành công
     */
    public static void logAdLoaded(String adUnitId, Ad_Format adFormat, String adSource, String placement) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(PARAM_AD_UNIT_ID, adUnitId);
        params.putString(PARAM_AD_FORMAT, adFormat.value);
        params.putString(PARAM_AD_SOURCE, adSource);
        params.putString(PARAM_AD_PLATFORM, "Android");
        params.putString(PARAM_PLACEMENT, placement);

        firebaseAnalytics.logEvent(EVENT_AD_LOADED, params);
    }

    /**
     * Ghi lại hành vi người dùng trên màn hình chứa quảng cáo
     */
    public static void logScreenView(String screenName) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName);
        params.putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenName);

        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, params);
    }

    /**
     * Log a button click event
     *
     * @param buttonId   ID of the button
     * @param buttonName Name of the button
     * @param screenName Name of the screen where button was clicked
     */
    public static void logButtonClick(String buttonId, String buttonName, String screenName) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        Bundle params = new Bundle();
        params.putString("button_id", buttonId);
        params.putString("button_name", buttonName);
        params.putString("screen_name", screenName);
        firebaseAnalytics.logEvent("button_click", params);
    }

    /**
     * Gửi báo cáo tóm tắt quảng cáo cho phiên
     * Nên được gọi khi người dùng kết thúc phiên (onPause hoặc onStop)
     */
    public static void sendSessionReportROAS() {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }

        AdEventTracker.ROASReportingManager.sendSessionReport();
    }

    /**
     * Log custom event with parameters
     *
     * @param eventName Name of the custom event
     * @param params    Bundle of parameters for the event
     */
    public static void logCustomEvent(String eventName, @Nullable Bundle params) {
        if (firebaseAnalytics == null) {
            logErrorInit();
            return;
        }
        firebaseAnalytics.logEvent(eventName, params);
    }


}