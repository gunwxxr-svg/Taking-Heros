package com.mopub.mobileads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.network.Networking;
import com.mopub.volley.DefaultRetryPolicy;
import com.mopub.volley.RequestQueue;
import com.mopub.volley.VolleyError;
import com.outfit7.talkingtom.food.buy.FoodBuyState;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class RewardedVideoCompletionRequestHandler implements RewardedVideoCompletionRequest.RewardedVideoCompletionRequestListener {
    private static final String API_VERSION_KEY = "&v=";
    private static final String CUSTOMER_ID_KEY = "&customer_id=";
    static final int MAX_RETRIES = 17;
    static final int REQUEST_TIMEOUT_DELAY = 1000;
    static final int[] RETRY_TIMES = null;
    private static final String REWARD_AMOUNT_KEY = "&rca=";
    private static final String REWARD_NAME_KEY = "&rcn=";
    private static final String SDK_VERSION_KEY = "&nv=";

    @NonNull
    private final Handler mHandler;

    @NonNull
    private final RequestQueue mRequestQueue;
    private int mRetryCount;
    private volatile boolean mShouldStop;

    @NonNull
    private final String mUrl;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedVideoCompletionRequestHandler;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/RewardedVideoCompletionRequestHandler;-><clinit>()V");
            safedk_RewardedVideoCompletionRequestHandler_clinit_2d719f1a8e5ce92ee90a3da840107a05();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/RewardedVideoCompletionRequestHandler;-><clinit>()V");
        }
    }

    static void safedk_RewardedVideoCompletionRequestHandler_clinit_2d719f1a8e5ce92ee90a3da840107a05() {
        RETRY_TIMES = new int[]{5000, 10000, FoodBuyState.LOADING_CLIP_TIMEOUT, 40000, 60000};
    }

    RewardedVideoCompletionRequestHandler(@NonNull Context context, @NonNull String url, @Nullable String customerId, @NonNull String rewardName, @NonNull String rewardAmount) {
        this(context, url, customerId, rewardName, rewardAmount, new Handler());
    }

    RewardedVideoCompletionRequestHandler(@NonNull Context context, @NonNull String url, @Nullable String customerId, @NonNull String rewardName, @NonNull String rewardAmount, @NonNull Handler handler) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(rewardName);
        Preconditions.checkNotNull(rewardAmount);
        Preconditions.checkNotNull(handler);
        this.mUrl = appendParameters(url, customerId, rewardName, rewardAmount);
        this.mRetryCount = 0;
        this.mHandler = handler;
        this.mRequestQueue = Networking.getRequestQueue(context);
    }

    void makeRewardedVideoCompletionRequest() {
        if (this.mShouldStop) {
            this.mRequestQueue.cancelAll(this.mUrl);
            return;
        }
        RewardedVideoCompletionRequest rewardedVideoCompletionRequest = new RewardedVideoCompletionRequest(this.mUrl, new DefaultRetryPolicy(getTimeout(this.mRetryCount) - 1000, 0, 0.0f), this);
        rewardedVideoCompletionRequest.setTag(this.mUrl);
        this.mRequestQueue.add(rewardedVideoCompletionRequest);
        if (this.mRetryCount >= 17) {
            MoPubLog.d("Exceeded number of retries for rewarded video completion request.");
        } else {
            this.mHandler.postDelayed(new Runnable() { // from class: com.mopub.mobileads.RewardedVideoCompletionRequestHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    RewardedVideoCompletionRequestHandler.this.makeRewardedVideoCompletionRequest();
                }
            }, getTimeout(this.mRetryCount));
            this.mRetryCount++;
        }
    }

    @Override // com.mopub.mobileads.RewardedVideoCompletionRequest.RewardedVideoCompletionRequestListener
    public void onResponse(Integer response) {
        if (response != null) {
            if (response.intValue() < 500 || response.intValue() >= 600) {
                this.mShouldStop = true;
            }
        }
    }

    @Override // com.mopub.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        if (volleyError == null || volleyError.networkResponse == null) {
            return;
        }
        if (volleyError.networkResponse.statusCode < 500 || volleyError.networkResponse.statusCode >= 600) {
            this.mShouldStop = true;
        }
    }

    public static void makeRewardedVideoCompletionRequest(@Nullable Context context, @Nullable String url, @Nullable String customerId, @NonNull String rewardName, @NonNull String rewardAmount) {
        if (context != null && !TextUtils.isEmpty(url) && rewardName != null && rewardAmount != null) {
            new RewardedVideoCompletionRequestHandler(context, url, customerId, rewardName, rewardAmount).makeRewardedVideoCompletionRequest();
        }
    }

    static int getTimeout(int retryCount) {
        return (retryCount < 0 || retryCount >= RETRY_TIMES.length) ? RETRY_TIMES[RETRY_TIMES.length - 1] : RETRY_TIMES[retryCount];
    }

    private static String appendParameters(@NonNull String url, @Nullable String customerId, @NonNull String rewardName, @NonNull String rewardAmount) {
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(rewardName);
        Preconditions.checkNotNull(rewardAmount);
        return url + CUSTOMER_ID_KEY + (customerId == null ? "" : Uri.encode(customerId)) + REWARD_NAME_KEY + Uri.encode(rewardName) + REWARD_AMOUNT_KEY + Uri.encode(rewardAmount) + SDK_VERSION_KEY + Uri.encode("4.15.0") + API_VERSION_KEY + 1;
    }

    @VisibleForTesting
    @Deprecated
    boolean getShouldStop() {
        return this.mShouldStop;
    }

    @VisibleForTesting
    @Deprecated
    int getRetryCount() {
        return this.mRetryCount;
    }

    @VisibleForTesting
    @Deprecated
    void setRetryCount(int retryCount) {
        this.mRetryCount = retryCount;
    }
}
