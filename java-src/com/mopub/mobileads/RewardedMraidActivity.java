package com.mopub.mobileads;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.mopub.common.AdReport;
import com.mopub.common.DataKeys;
import com.mopub.common.IntentActions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Intents;
import com.mopub.exceptions.IntentNotResolvableException;
import com.mopub.mraid.MraidController;
import com.mopub.mraid.MraidWebViewDebugListener;
import com.mopub.mraid.PlacementType;
import com.mopub.mraid.RewardedMraidController;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class RewardedMraidActivity extends MraidActivity {

    @Nullable
    private MraidWebViewDebugListener mDebugListener;

    @Nullable
    private RewardedMraidController mRewardedMraidController;

    /* JADX WARN: Illegal instructions before constructor call */
    public RewardedMraidActivity() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedMraidActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/RewardedMraidActivity;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void safedk_Intents_startActivity_6c8a6612709868348b64f087847eff15(Context p0, Intent p1) throws IntentNotResolvableException {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/mopub/common/util/Intents;->startActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mopub");
        Intents.startActivity(p0, p1);
    }

    @Override // com.mopub.mobileads.MraidActivity, com.mopub.mobileads.BaseInterstitialActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.mopub.mobileads.MraidActivity, com.mopub.mobileads.BaseInterstitialActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedMraidActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/RewardedMraidActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_RewardedMraidActivity_onCreate_649134dcbace8df2f76ba1d9911f0652(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/RewardedMraidActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.mopub.mobileads.MraidActivity, com.mopub.mobileads.BaseInterstitialActivity, android.app.Activity
    protected void onDestroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedMraidActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/RewardedMraidActivity;->onDestroy()V");
        safedk_RewardedMraidActivity_onDestroy_d821d65114617dc40882837184ee4300();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/RewardedMraidActivity;->onDestroy()V");
    }

    private RewardedMraidActivity(StartTimeStats p1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedMraidActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/RewardedMraidActivity;-><init>()V")) {
        }
    }

    public static void start(@NonNull Context context, @Nullable AdReport adreport, @Nullable String htmlData, long broadcastIdentifier, int rewardedDuration, boolean shouldRewardOnClick) {
        Intent intent = createIntent(context, adreport, htmlData, broadcastIdentifier, rewardedDuration, shouldRewardOnClick);
        try {
            safedk_Intents_startActivity_6c8a6612709868348b64f087847eff15(context, intent);
        } catch (IntentNotResolvableException e) {
            Log.d("RewardedMraidActivity", "RewardedMraidActivity.class not found. Did you declare RewardedMraidActivity in your manifest?");
        }
    }

    @VisibleForTesting
    protected static Intent createIntent(@NonNull Context context, @Nullable AdReport adReport, @Nullable String htmlData, long broadcastIdentifier, int rewardedDuration, boolean shouldRewardOnClick) {
        Intent intent = new Intent(context, (Class<?>) RewardedMraidActivity.class);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, DataKeys.HTML_RESPONSE_BODY_KEY, htmlData);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, DataKeys.BROADCAST_IDENTIFIER_KEY, broadcastIdentifier);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, DataKeys.AD_REPORT_KEY, adReport);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, DataKeys.REWARDED_AD_DURATION_KEY, rewardedDuration);
        safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, DataKeys.SHOULD_REWARD_ON_CLICK_KEY, shouldRewardOnClick);
        return intent;
    }

    @Override // com.mopub.mobileads.MraidActivity, com.mopub.mobileads.BaseInterstitialActivity
    public View getAdView() {
        Intent intent = getIntent();
        String htmlData = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, DataKeys.HTML_RESPONSE_BODY_KEY);
        if (TextUtils.isEmpty(htmlData)) {
            MoPubLog.w("RewardedMraidActivity received a null HTML body. Finishing the activity.");
            finish();
            return new View(this);
        }
        if (getBroadcastIdentifier() == null) {
            MoPubLog.w("RewardedMraidActivity received a null broadcast id. Finishing the activity.");
            finish();
            return new View(this);
        }
        int rewardedDurationInSeconds = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, DataKeys.REWARDED_AD_DURATION_KEY, 30);
        final boolean shouldRewardOnClick = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, DataKeys.SHOULD_REWARD_ON_CLICK_KEY, false);
        this.mRewardedMraidController = new RewardedMraidController(this, this.mAdReport, PlacementType.INTERSTITIAL, rewardedDurationInSeconds, getBroadcastIdentifier().longValue());
        this.mRewardedMraidController.setDebugListener(this.mDebugListener);
        this.mRewardedMraidController.setMraidListener(new MraidController.MraidListener() { // from class: com.mopub.mobileads.RewardedMraidActivity.1
            @Override // com.mopub.mraid.MraidController.MraidListener
            public void onLoaded(View view) {
                RewardedMraidActivity.this.mRewardedMraidController.loadJavascript(BaseInterstitialActivity.JavaScriptWebViewCallbacks.WEB_VIEW_DID_APPEAR.getJavascript());
            }

            @Override // com.mopub.mraid.MraidController.MraidListener
            public void onFailedToLoad() {
                MoPubLog.d("RewardedMraidActivity failed to load. Finishing the activity");
                EventForwardingBroadcastReceiver.broadcastAction(RewardedMraidActivity.this, RewardedMraidActivity.this.getBroadcastIdentifier().longValue(), IntentActions.ACTION_INTERSTITIAL_FAIL);
                RewardedMraidActivity.this.finish();
            }

            @Override // com.mopub.mraid.MraidController.MraidListener
            public void onClose() {
                RewardedMraidActivity.this.mRewardedMraidController.loadJavascript(BaseInterstitialActivity.JavaScriptWebViewCallbacks.WEB_VIEW_DID_CLOSE.getJavascript());
                RewardedMraidActivity.this.finish();
            }

            @Override // com.mopub.mraid.MraidController.MraidListener
            public void onExpand() {
            }

            @Override // com.mopub.mraid.MraidController.MraidListener
            public void onOpen() {
                if (shouldRewardOnClick) {
                    RewardedMraidActivity.this.mRewardedMraidController.showPlayableCloseButton();
                }
                EventForwardingBroadcastReceiver.broadcastAction(RewardedMraidActivity.this, RewardedMraidActivity.this.getBroadcastIdentifier().longValue(), IntentActions.ACTION_INTERSTITIAL_CLICK);
            }
        });
        this.mRewardedMraidController.loadContent(htmlData);
        return this.mRewardedMraidController.getAdContainer();
    }

    public void safedk_RewardedMraidActivity_onCreate_649134dcbace8df2f76ba1d9911f0652(Bundle p0) {
        super.onCreate(p0);
        if (this.mRewardedMraidController != null) {
            this.mRewardedMraidController.create(this, getCloseableLayout());
        }
    }

    @Override // com.mopub.mobileads.MraidActivity, android.app.Activity
    protected void onPause() {
        if (this.mRewardedMraidController != null) {
            this.mRewardedMraidController.pause();
        }
        super.onPause();
    }

    @Override // com.mopub.mobileads.MraidActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.mRewardedMraidController != null) {
            this.mRewardedMraidController.resume();
        }
    }

    protected void safedk_RewardedMraidActivity_onDestroy_d821d65114617dc40882837184ee4300() {
        if (this.mRewardedMraidController != null) {
            this.mRewardedMraidController.destroy();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.mRewardedMraidController == null || this.mRewardedMraidController.backButtonEnabled()) {
            super.onBackPressed();
        }
    }

    @Override // com.mopub.mobileads.MraidActivity
    @VisibleForTesting
    public void setDebugListener(@Nullable MraidWebViewDebugListener debugListener) {
        this.mDebugListener = debugListener;
        if (this.mRewardedMraidController != null) {
            this.mRewardedMraidController.setDebugListener(debugListener);
        }
    }

    @Nullable
    @VisibleForTesting
    @Deprecated
    public RewardedMraidController getRewardedMraidController() {
        return this.mRewardedMraidController;
    }
}
