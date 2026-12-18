package com.mopub.mobileads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import com.mopub.common.DataKeys;
import com.mopub.common.FullAdType;
import com.mopub.common.IntentActions;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Intents;
import com.mopub.common.util.Reflection;
import com.mopub.mraid.MraidVideoViewController;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubCameraBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes.dex */
public class MraidVideoPlayerActivity extends BaseVideoPlayerActivity implements BaseVideoViewController.BaseVideoViewControllerListener {
    private static final String NATIVE_VIDEO_VIEW_CONTROLLER = "com.mopub.nativeads.NativeVideoViewController";

    @Nullable
    private BaseVideoViewController mBaseVideoController;
    private long mBroadcastIdentifier;

    /* JADX WARN: Illegal instructions before constructor call */
    public MraidVideoPlayerActivity() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MraidVideoPlayerActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MraidVideoPlayerActivity;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static void safedk_MraidVideoPlayerActivity_startActivityForResult_4b2dc07601f147c17f3b7db3cb396729(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/mopub/mobileads/MraidVideoPlayerActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mopub");
        MoPubCameraBridge.activityStartActivityForResult(p0, p1, p2);
    }

    @Override // com.mopub.mobileads.BaseVideoPlayerActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MraidVideoPlayerActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MraidVideoPlayerActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MraidVideoPlayerActivity_onCreate_4c14ba0852877155103360c2652be2c2(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MraidVideoPlayerActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.mopub.mobileads.BaseVideoPlayerActivity, android.app.Activity
    protected void onDestroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MraidVideoPlayerActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MraidVideoPlayerActivity;->onDestroy()V");
        safedk_MraidVideoPlayerActivity_onDestroy_59b61143f61e57141da9691ee9f1372a();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MraidVideoPlayerActivity;->onDestroy()V");
    }

    private MraidVideoPlayerActivity(StartTimeStats p1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MraidVideoPlayerActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/MraidVideoPlayerActivity;-><init>()V")) {
        }
    }

    protected void safedk_MraidVideoPlayerActivity_onCreate_4c14ba0852877155103360c2652be2c2(Bundle p0) {
        super.onCreate(p0);
        requestWindowFeature(1);
        getWindow().addFlags(1024);
        this.mBroadcastIdentifier = getBroadcastIdentifierFromIntent(getIntent());
        try {
            this.mBaseVideoController = createVideoViewController(p0);
            this.mBaseVideoController.onCreate();
        } catch (IllegalStateException e) {
            BaseBroadcastReceiver.broadcastAction(this, this.mBroadcastIdentifier, IntentActions.ACTION_INTERSTITIAL_FAIL);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        if (this.mBaseVideoController != null) {
            this.mBaseVideoController.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.mBaseVideoController != null) {
            this.mBaseVideoController.onResume();
        }
    }

    protected void safedk_MraidVideoPlayerActivity_onDestroy_59b61143f61e57141da9691ee9f1372a() {
        if (this.mBaseVideoController != null) {
            this.mBaseVideoController.onDestroy();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (this.mBaseVideoController != null) {
            this.mBaseVideoController.onSaveInstanceState(outState);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (this.mBaseVideoController != null) {
            this.mBaseVideoController.onConfigurationChanged(newConfig);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.mBaseVideoController != null && this.mBaseVideoController.backButtonEnabled()) {
            super.onBackPressed();
            this.mBaseVideoController.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.mBaseVideoController != null) {
            this.mBaseVideoController.onActivityResult(requestCode, resultCode, data);
        }
    }

    private BaseVideoViewController createVideoViewController(Bundle savedInstanceState) throws IllegalStateException {
        String clazz = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), BaseVideoPlayerActivity.VIDEO_CLASS_EXTRAS_KEY);
        if (FullAdType.VAST.equals(clazz)) {
            return new VastVideoViewController(this, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()), savedInstanceState, this.mBroadcastIdentifier, this);
        }
        if ("mraid".equals(clazz)) {
            return new MraidVideoViewController(this, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()), savedInstanceState, this);
        }
        if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(clazz)) {
            Class[] constructorParameterClasses = {Context.class, Bundle.class, Bundle.class, BaseVideoViewController.BaseVideoViewControllerListener.class};
            Object[] constructorParameterValues = {this, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()), savedInstanceState, this};
            if (!Reflection.classFound(NATIVE_VIDEO_VIEW_CONTROLLER)) {
                throw new IllegalStateException("Missing native video module");
            }
            try {
                return (BaseVideoViewController) Reflection.instantiateClassWithConstructor(NATIVE_VIDEO_VIEW_CONTROLLER, BaseVideoViewController.class, constructorParameterClasses, constructorParameterValues);
            } catch (Exception e) {
                throw new IllegalStateException("Missing native video module");
            }
        }
        throw new IllegalStateException("Unsupported video type: " + clazz);
    }

    @Override // com.mopub.mobileads.BaseVideoViewController.BaseVideoViewControllerListener
    public void onSetContentView(View view) {
        setContentView(view);
    }

    @Override // com.mopub.mobileads.BaseVideoViewController.BaseVideoViewControllerListener
    public void onSetRequestedOrientation(int requestedOrientation) {
        setRequestedOrientation(requestedOrientation);
    }

    @Override // com.mopub.mobileads.BaseVideoViewController.BaseVideoViewControllerListener
    public void onFinish() {
        finish();
    }

    @Override // com.mopub.mobileads.BaseVideoViewController.BaseVideoViewControllerListener
    public void onStartActivityForResult(Class<? extends Activity> clazz, int requestCode, Bundle extras) {
        if (clazz != null) {
            Intent intent = Intents.getStartActivityIntent(this, clazz, extras);
            try {
                safedk_MraidVideoPlayerActivity_startActivityForResult_4b2dc07601f147c17f3b7db3cb396729(this, intent, requestCode);
            } catch (ActivityNotFoundException e) {
                MoPubLog.d("Activity " + clazz.getName() + " not found. Did you declare it in your AndroidManifest.xml?");
            }
        }
    }

    protected static long getBroadcastIdentifierFromIntent(Intent intent) {
        return safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, DataKeys.BROADCAST_IDENTIFIER_KEY, -1L);
    }

    @Deprecated
    BaseVideoViewController getBaseVideoViewController() {
        return this.mBaseVideoController;
    }

    @Deprecated
    void setBaseVideoViewController(BaseVideoViewController baseVideoViewController) {
        this.mBaseVideoController = baseVideoViewController;
    }
}
