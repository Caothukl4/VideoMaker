package com.slideshow.maker.analyze;

import android.app.Activity;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.gms.ads.ResponseInfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.library.ads.code.admanager.AdData;

/**
 * Helper class for Firebase Analytics to track events in Android applications
 * with support for ad bidding and mediation networks
 */
public class AnalyticsHelper {

    private static AnalyticsHelper instance;
    private final FirebaseAnalytics firebaseAnalytics;

    private AnalyticsHelper(Activity activity) {
        firebaseAnalytics = FirebaseAnalytics.getInstance(activity);
    }

    /**
     * Get singleton instance of AnalyticsHelper
     *
     * @param activity Current activity
     * @return AnalyticsHelper instance
     */
    public static synchronized AnalyticsHelper getInstance(Activity activity) {
        if (instance == null) {
            instance = new AnalyticsHelper(activity);
        }
        return instance;
    }

    /**
     * Log a screen view event
     *
     * @param screenName  Name of the screen being viewed
     * @param screenClass Class name of the screen being viewed
     */
    public void logScreenView(String screenName, String screenClass) {
        Bundle params = new Bundle();
        params.putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName);
        params.putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenClass);
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, params);
    }

    /**
     * Log a button click event
     *
     * @param buttonId   ID of the button
     * @param buttonName Name of the button
     * @param screenName Name of the screen where button was clicked
     */
    public void logButtonClick(String buttonId, String buttonName, String screenName) {
        Bundle params = new Bundle();
        params.putString("button_id", buttonId);
        params.putString("button_name", buttonName);
        params.putString("screen_name", screenName);
        firebaseAnalytics.logEvent("button_click", params);
    }

    /**
     * Log ad request event with bidding information
     *
     * @param logAdRequested ad request
     */
    public void logAdRequested(AdData.LogAdRequested logAdRequested) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdRequested.getAdUnitId());
        params.putString("ad_format", logAdRequested.getAdType());
        params.putString("mediation_platform", logAdRequested.getMediationPlatform());

        if (logAdRequested.getBiddingType() != null) {
            params.putString("bidding_type", logAdRequested.getBiddingType());
        }
        params.putInt("bidder_count", (int) logAdRequested.getBidderCount());


        firebaseAnalytics.logEvent("ad_requested", params);
    }

    /**
     * Log ad load event with bidding information
     *
     * @param logAdLoaded ADlOADED
     */
    public void logAdLoaded(AdData.LogAdLoaded logAdLoaded) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdLoaded.getAdUnitId());
        params.putString("ad_format", logAdLoaded.getAdType());
        params.putLong("load_time_ms", logAdLoaded.getLoadtime());
        params.putBoolean("is_success", logAdLoaded.isSuccess());

        if (logAdLoaded.getWinningBidder() != null) {
            params.putString("winning_bidder", logAdLoaded.getWinningBidder());
        }

        if (logAdLoaded.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logAdLoaded.getWinningBidderNetwork());
        }

        if (logAdLoaded.getWinningCpm() != null) {
            params.putDouble("winning_cpm", logAdLoaded.getWinningCpm());
        }
        params.putLong("auction_duration_ms", logAdLoaded.getAuctionDuration());

        firebaseAnalytics.logEvent("ad_loaded", params);
    }

    /**
     * Log ad load failure event with detailed error information
     *
     * @param logAdLoadFailure    Adload false
     */
    public void logAdLoadFailure(AdData.LogAdLoadFailure logAdLoadFailure) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdLoadFailure.getAdUnitId());
        params.putString("ad_format", logAdLoadFailure.getAdType());
        params.putInt("error_code", logAdLoadFailure.getErrorCode());
        params.putString("error_message", logAdLoadFailure.getErrorMessage());
        params.putLong("load_time_ms", logAdLoadFailure.getLoadTime());

        if (logAdLoadFailure.getFailingBidder() != null) {
            params.putString("failing_bidder", logAdLoadFailure.getFailingBidder());
        }

        if (logAdLoadFailure.getFailingNetwork() != null) {
            params.putString("failing_network", logAdLoadFailure.getFailingNetwork());
        }

        if (logAdLoadFailure.getBiddingType() != null) {
            params.putString("bidding_type", logAdLoadFailure.getBiddingType());
        }

        firebaseAnalytics.logEvent("ad_load_failure", params);
    }

    /**
     * Log ad impression event with bidding details
     *
     * @param logAdImpression     logAdImpression
     */
    public void logAdImpression(AdData.LogAdImpression logAdImpression) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdImpression.getAdUnitId());
        params.putString("ad_format", logAdImpression.getAdType());

        if (logAdImpression.getWinningBidder() != null) {
            params.putString("winning_bidder", logAdImpression.getWinningBidder());
        }

        if (logAdImpression.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logAdImpression.getWinningBidderNetwork());
        }

        if (logAdImpression.getRevenue() != null) {
            params.putDouble("estimated_revenue", logAdImpression.getRevenue());

            if (logAdImpression.getCurrency() != null) {
                params.putString("currency", logAdImpression.getCurrency());
            }
        }

        if (logAdImpression.getWinningCpm() != null) {
            params.putDouble("winning_cpm", logAdImpression.getWinningCpm());
        }

        firebaseAnalytics.logEvent("ad_impression", params);
    }

    /**
     * Log ad click event
     *
     * @param logAdClick     logAdClick
     */
    public void logAdClick(AdData.LogAdClick logAdClick) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdClick.getAdUnitId());
        params.putString("ad_format", logAdClick.getAdType());

        if (logAdClick.getWinningBidder() != null) {
            params.putString("winning_bidder", logAdClick.getWinningBidder());
        }

        if (logAdClick.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logAdClick.getWinningBidderNetwork());
        }

        firebaseAnalytics.logEvent("ad_click", params);
    }

    /**
     * Log ad closed event
     *
     * @param logAdClosed    logAdClosed
     */
    public void logAdClosed(AdData.LogAdClosed logAdClosed) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdClosed.getAdUnitId());
        params.putString("ad_format", logAdClosed.getAdType());
        params.putLong("duration_ms", logAdClosed.getDuration());

        if (logAdClosed.getWinningBidder() != null) {
            params.putString("winning_bidder", logAdClosed.getWinningBidder());
        }

        if (logAdClosed.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logAdClosed.getWinningBidderNetwork());
        }

        firebaseAnalytics.logEvent("ad_closed", params);
    }

    /**
     * Log ad show failure event
     *
     * @param logAdShowFailure Name of the failed to show
     */
    public void logAdShowFailure(AdData.LogAdShowFailure logAdShowFailure) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdShowFailure.getAdUnitId());
        params.putString("ad_format", logAdShowFailure.getAdType());
        params.putInt("error_code", logAdShowFailure.getErrorCode());
        params.putString("error_message", logAdShowFailure.getErrorMessage());

        if (logAdShowFailure.getWinningBidder() != null) {
            params.putString("winning_bidder", logAdShowFailure.getWinningBidder());
        }

        if (logAdShowFailure.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logAdShowFailure.getWinningBidderNetwork());
        }

        firebaseAnalytics.logEvent("ad_show_failure", params);
    }

    /**
     * Log when rewarded ad is completed
     *
     * @param logRewardEarned reward sp
     */
    public void logRewardEarned(AdData.LogRewardEarned logRewardEarned) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logRewardEarned.getAdUnitId());
        params.putString("reward_type", logRewardEarned.getAdType());
        params.putInt("reward_amount", logRewardEarned.getRewardAmount());

        if (logRewardEarned.getWinningBidder() != null) {
            params.putString("winning_bidder", logRewardEarned.getWinningBidder());
        }

        if (logRewardEarned.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logRewardEarned.getWinningBidderNetwork());
        }

        firebaseAnalytics.logEvent("reward_earned", params);
    }


    // Helper method to determine network name from bidder name


    /**
     * Log ad revenue information with bidding details
     *
     * @param logAdRevenue the revenue (USD, EUR, etc.)
     */
    public void logAdRevenue(AdData.LogAdRevenue logAdRevenue) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logAdRevenue.getAdUnitId());
        params.putString("ad_format", logAdRevenue.getAdType());
        params.putDouble("revenue", logAdRevenue.getRevenue());
        params.putString("currency", logAdRevenue.getCurrency());
        params.putString("precision", logAdRevenue.getPrecision());

        if (logAdRevenue.getWinningBidderNetwork() != null) {
            params.putString("winning_bidder", logAdRevenue.getWinningBidder());
        }

        if (logAdRevenue.getWinningBidderNetwork() != null) {
            params.putString("winning_network", logAdRevenue.getWinningBidderNetwork());
        }

        if (logAdRevenue.getWinningCpm() != null) {
            params.putDouble("winning_cpm", logAdRevenue.getWinningCpm());
        }

        if (logAdRevenue.getAuctionId() != null) {
            params.putString("auction_id", logAdRevenue.getAuctionId());
        }

        firebaseAnalytics.logEvent("ad_revenue", params);
    }

    /**
     * Log bidding auction details
     *
     * @param logBiddingAuction logBiddingAuction
     */
    public void logBiddingAuction(AdData.LogBiddingAuction logBiddingAuction) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logBiddingAuction.getAdUnitId());
        params.putString("ad_format", logBiddingAuction.getAdType());

        if (logBiddingAuction.getAuctionId() != null) {
            params.putString("auction_id", logBiddingAuction.getAuctionId());
        }

        params.putString("winning_bidder", logBiddingAuction.getWinningBidder());
        params.putString("winning_network", logBiddingAuction.getWinningBidderNetwork());
        params.putDouble("winning_cpm", logBiddingAuction.getWinningCpm());

        if (logBiddingAuction.getSecondBidCpm() != null) {
            params.putDouble("second_bid_cpm", logBiddingAuction.getSecondBidCpm());
        }

        params.putInt("bidder_count", logBiddingAuction.getBidderCount());
        params.putLong("auction_duration_ms", logBiddingAuction.getAuctionDuration());

        firebaseAnalytics.logEvent("bidding_auction", params);
    }

    /**
     * Log individual bidder performance
     *
     * @param logBidderPerformance perform
     */
    public void logBidderPerformance(AdData.LogBidderPerformance logBidderPerformance) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", logBidderPerformance.getAdUnitId());
        params.putString("ad_format", logBidderPerformance.getAdType());

        if (logBidderPerformance.getAuctionId() != null) {
            params.putString("auction_id", logBidderPerformance.getAuctionId());
        }

        params.putString("bidder_name", logBidderPerformance.getBidderName());
        params.putString("bidder_network", logBidderPerformance.getBidderNetwork());
        params.putDouble("bid_amount", logBidderPerformance.getBidAmount());
        params.putLong("bid_latency_ms", logBidderPerformance.getBidLatency());
        params.putBoolean("is_winner", logBidderPerformance.isWinner());

        firebaseAnalytics.logEvent("bidder_performance", params);
    }

    /**
     * Log in-app purchase event
     *
     * @param itemId   Item identifier
     * @param itemName Item name
     * @param currency Currency of the purchase
     * @param price    Price of the item
     */
    public void logPurchase(String itemId, String itemName, String currency, double price) {
        Bundle params = new Bundle();
        params.putString(FirebaseAnalytics.Param.ITEM_ID, itemId);
        params.putString(FirebaseAnalytics.Param.ITEM_NAME, itemName);
        params.putString(FirebaseAnalytics.Param.CURRENCY, currency);
        params.putDouble(FirebaseAnalytics.Param.PRICE, price);
        params.putString(FirebaseAnalytics.Param.TRANSACTION_ID, "T" + System.currentTimeMillis());
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.PURCHASE, params);
    }

    /**
     * Log error event
     *
     * @param errorType    Type of error
     * @param errorMessage Error message
     * @param errorDetails Additional error details
     */
    public void logError(String errorType, String errorMessage, @Nullable String errorDetails) {
        Bundle params = new Bundle();
        params.putString("error_type", errorType);
        params.putString("error_message", errorMessage);
        if (errorDetails != null) {
            params.putString("error_details", errorDetails);
        }
        firebaseAnalytics.logEvent("app_error", params);
    }

    /**
     * Set user properties for segmentation
     *
     * @param userId   User identifier
     * @param userType Type of user (free, premium, etc.)
     */
    public void setUserProperties(String userId, String userType) {
        firebaseAnalytics.setUserId(userId);
        firebaseAnalytics.setUserProperty("user_type", userType);
    }


    /**
     * Log custom event with parameters
     *
     * @param eventName Name of the custom event
     * @param params    Bundle of parameters for the event
     */
    public void logCustomEvent(String eventName, @Nullable Bundle params) {
        firebaseAnalytics.logEvent(eventName, params);
    }
}