//
//  Copyright (C) 2023 Google LLC
//
//  Licensed under the Apache License, Version 2.0 (the "License");
//  you may not use this file except in compliance with the License.
//  You may obtain a copy of the License at
//
//      http://www.apache.org/licenses/LICENSE-2.0
//
//  Unless required by applicable law or agreed to in writing, software
//  distributed under the License is distributed on an "AS IS" BASIS,
//  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
//  See the License for the specific language governing permissions and
//  limitations under the License.
//

package com.slideshow.maker.ads.natip;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MediaAspectRatio;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.triple.photo.video.maker.R;

/**
 * A simple implementation of cache for preloaded native ads, this is not supposed to be used in any
 * production use case.
 */
public class NativeAdsPool {
    private static final String ADMOB_AD_UNIT_ID = "ca-app-pub-6149662257274808/8324318703";

    private final Context context;
    private NativeAd nativeAd = null;
    private AdLoader adLoader;

    private OnPoolRefreshedListener onPoolRefreshedListener;

    /**
     * Listen to the refresh event from pool to handle new feeds.
     */

    public interface OnPoolRefreshedListener {
        public void onPoolRefreshed();
    }

    public NativeAdsPool(Context context) {
        this.context = context;
//        nativeAdsPool = new LinkedBlockingQueue<>();
    }

    public void init(final OnPoolRefreshedListener listener) {
        System.out.println("NativeAdsPool" + 1);
        if (!FbRemoteConfig_v2.INSTANCE.findKeyConfig(context.getString(R.string.key_native_onboard_full_src_1))) {

            if(!FbRemoteConfig_v2.INSTANCE.findKeyConfig(context.getString(R.string.key_native_onboard_full_src_2))){
                init3(listener);
                System.out.println("NativeAdsPool" + 3);

                return;
            }

            System.out.println("NativeAdsPool" + 2);

            init2(listener);
            return;
        }
        AdLoader.Builder builder = new AdLoader.Builder(this.context, context.getString(R.string.key_native_onboard_full_src_1));
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).setCustomControlsRequested(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setMediaAspectRatio(MediaAspectRatio.PORTRAIT).setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(final NativeAd nativeAd) {
                System.out.println("NativeAdsPool" + nativeAd);
                push(nativeAd);
                listener.onPoolRefreshed();
                if (onPoolRefreshedListener != null) {
                    onPoolRefreshedListener.onPoolRefreshed();
                }
                nativeAd.setOnPaidEventListener(v->{
                    Log.d("NativeAds full", "onPaidEvent");
                });
            }
        });
        builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.d("NativeAdsPool", loadAdError.toString());
                init2(listener);

            }
        });
        adLoader = builder.build();
    }

    public void init2(final OnPoolRefreshedListener listener) {

            if(!FbRemoteConfig_v2.INSTANCE.findKeyConfig(context.getString(R.string.key_native_onboard_full_src_2))){
                init3(listener);
                return;
            }

        AdLoader.Builder builder = new AdLoader.Builder(this.context, context.getString(R.string.key_native_onboard_full_src_2));
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).setCustomControlsRequested(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setMediaAspectRatio(MediaAspectRatio.PORTRAIT).setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(final NativeAd nativeAd) {
                System.out.println("NativeAdsPool" + nativeAd);
                push(nativeAd);
                listener.onPoolRefreshed();
                if (onPoolRefreshedListener != null) {
                    onPoolRefreshedListener.onPoolRefreshed();
                }
            }
        });
        builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.d("NativeAdsPool", loadAdError.toString());
                init3(listener);

            }
        });
        adLoader = builder.build();
    }

    public void init3(final OnPoolRefreshedListener listener) {
        if(!FbRemoteConfig_v2.INSTANCE.findKeyConfig(context.getString(R.string.key_native_onboard_full_src_3))){
            return;
        }
        AdLoader.Builder builder = new AdLoader.Builder(this.context, context.getString(R.string.key_native_onboard_full_src_3));
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).setCustomControlsRequested(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setMediaAspectRatio(MediaAspectRatio.PORTRAIT).setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(final NativeAd nativeAd) {
                System.out.println("NativeAdsPool" + nativeAd);
                push(nativeAd);
                listener.onPoolRefreshed();
                if (onPoolRefreshedListener != null) {
                    onPoolRefreshedListener.onPoolRefreshed();
                }
            }
        });
        builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.d("NativeAdsPool", loadAdError.toString());

            }
        });
        adLoader = builder.build();
    }


    public void push(NativeAd ad) {
        this.nativeAd = ad;
    }

    public NativeAd pop() {
        return nativeAd;
    }

    public void refresh(int numberOfAds) {
        System.out.println("NativeAdsPool" + "refresh");
        if (this.adLoader != null) {
            this.adLoader.loadAds(new AdRequest.Builder().build(), numberOfAds);
        }
    }


    public void setOnPoolRefreshedListener(OnPoolRefreshedListener onPoolRefreshedListener) {
        if (pop() != null) {
            onPoolRefreshedListener.onPoolRefreshed();
        }
        this.onPoolRefreshedListener = onPoolRefreshedListener;
    }
}
