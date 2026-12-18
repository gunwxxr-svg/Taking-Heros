package com.mopub.mobileads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.view.MotionEvent;
import com.mopub.common.Constants;
import com.mopub.common.DataKeys;
import com.mopub.common.FullAdType;
import com.mopub.common.logging.MoPubLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubCameraBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class BaseVideoPlayerActivity extends Activity {
    public static final String VIDEO_CLASS_EXTRAS_KEY = "video_view_class_name";
    public static final String VIDEO_URL = "video_url";

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseVideoPlayerActivity() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseVideoPlayerActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseVideoPlayerActivity;-><init>()V");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mopub");
        MoPubCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseVideoPlayerActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseVideoPlayerActivity;->onDestroy()V");
        safedk_BaseVideoPlayerActivity_onDestroy_b47205b2c616a73cecc7401ab9dd0418();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseVideoPlayerActivity;->onDestroy()V");
    }

    private BaseVideoPlayerActivity(StartTimeStats p1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseVideoPlayerActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/BaseVideoPlayerActivity;-><init>()V")) {
        }
    }

    public static void startMraid(Context context, String videoUrl) {
        Intent intentVideoPlayerActivity = createIntentMraid(context, videoUrl);
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentVideoPlayerActivity);
        } catch (ActivityNotFoundException e) {
            MoPubLog.d("Activity MraidVideoPlayerActivity not found. Did you declare it in your AndroidManifest.xml?");
        }
    }

    static Intent createIntentMraid(Context context, String videoUrl) {
        Intent intentVideoPlayerActivity = new Intent(context, (Class<?>) MraidVideoPlayerActivity.class);
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intentVideoPlayerActivity, 268435456);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentVideoPlayerActivity, VIDEO_CLASS_EXTRAS_KEY, "mraid");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentVideoPlayerActivity, "video_url", videoUrl);
        return intentVideoPlayerActivity;
    }

    static void startVast(Context context, VastVideoConfig vastVideoConfig, long broadcastIdentifier) {
        Intent intentVideoPlayerActivity = createIntentVast(context, vastVideoConfig, broadcastIdentifier);
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentVideoPlayerActivity);
        } catch (ActivityNotFoundException e) {
            MoPubLog.d("Activity MraidVideoPlayerActivity not found. Did you declare it in your AndroidManifest.xml?");
        }
    }

    static Intent createIntentVast(Context context, VastVideoConfig vastVideoConfig, long broadcastIdentifier) {
        Intent intentVideoPlayerActivity = new Intent(context, (Class<?>) MraidVideoPlayerActivity.class);
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intentVideoPlayerActivity, 268435456);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentVideoPlayerActivity, VIDEO_CLASS_EXTRAS_KEY, FullAdType.VAST);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intentVideoPlayerActivity, "vast_video_config", vastVideoConfig);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intentVideoPlayerActivity, DataKeys.BROADCAST_IDENTIFIER_KEY, broadcastIdentifier);
        return intentVideoPlayerActivity;
    }

    public static void startNativeVideo(Context context, long nativeVideoId, VastVideoConfig vastVideoConfig) {
        Intent intentVideoPlayerActivity = createIntentNativeVideo(context, nativeVideoId, vastVideoConfig);
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentVideoPlayerActivity);
        } catch (ActivityNotFoundException e) {
            MoPubLog.d("Activity MraidVideoPlayerActivity not found. Did you declare it in your AndroidManifest.xml?");
        }
    }

    public static Intent createIntentNativeVideo(Context context, long nativeVideoId, VastVideoConfig vastVideoConfig) {
        Intent intentVideoPlayerActivity = new Intent(context, (Class<?>) MraidVideoPlayerActivity.class);
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intentVideoPlayerActivity, 268435456);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentVideoPlayerActivity, VIDEO_CLASS_EXTRAS_KEY, TapjoyConstants.TJC_PLUGIN_NATIVE);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intentVideoPlayerActivity, Constants.NATIVE_VIDEO_ID, nativeVideoId);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intentVideoPlayerActivity, Constants.NATIVE_VAST_VIDEO_CONFIG, vastVideoConfig);
        return intentVideoPlayerActivity;
    }

    protected void safedk_BaseVideoPlayerActivity_onDestroy_b47205b2c616a73cecc7401ab9dd0418() {
        super.onDestroy();
        AudioManager am = (AudioManager) getSystemService("audio");
        if (am != null) {
            am.abandonAudioFocus(null);
        }
    }
}
