package com.mopub.mobileads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.mopub.common.AdReport;
import com.mopub.common.CloseableLayout;
import com.mopub.common.DataKeys;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseInterstitialActivity extends Activity {

    @Nullable
    protected AdReport mAdReport;

    @Nullable
    private Long mBroadcastIdentifier;

    @Nullable
    private CloseableLayout mCloseableLayout;

    /* JADX WARN: Illegal instructions before constructor call */
    BaseInterstitialActivity() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseInterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseInterstitialActivity;-><init>()V");
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static Serializable safedk_Intent_getSerializableExtra_85ea3b0e66c8372b366609192d01401c(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    public abstract View getAdView();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_BaseInterstitialActivity_onCreate_da54d672011086febd8b81cd700aece3(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseInterstitialActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseInterstitialActivity;->onDestroy()V");
        safedk_BaseInterstitialActivity_onDestroy_f707dc948da88dd85515b0dc0afe0937();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseInterstitialActivity;->onDestroy()V");
    }

    private BaseInterstitialActivity(StartTimeStats p1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseInterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/BaseInterstitialActivity;-><init>()V")) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    static final class JavaScriptWebViewCallbacks {
        private static final /* synthetic */ JavaScriptWebViewCallbacks[] $VALUES = null;
        public static final JavaScriptWebViewCallbacks WEB_VIEW_DID_APPEAR = null;
        public static final JavaScriptWebViewCallbacks WEB_VIEW_DID_CLOSE = null;
        private String mJavascript;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseInterstitialActivity$JavaScriptWebViewCallbacks;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseInterstitialActivity$JavaScriptWebViewCallbacks;-><clinit>()V");
            safedk_BaseInterstitialActivity$JavaScriptWebViewCallbacks_clinit_7a37650f257454d16b54d69fc0ee8937();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseInterstitialActivity$JavaScriptWebViewCallbacks;-><clinit>()V");
        }

        public static JavaScriptWebViewCallbacks valueOf(String name) {
            return (JavaScriptWebViewCallbacks) Enum.valueOf(JavaScriptWebViewCallbacks.class, name);
        }

        public static JavaScriptWebViewCallbacks[] values() {
            return (JavaScriptWebViewCallbacks[]) $VALUES.clone();
        }

        static void safedk_BaseInterstitialActivity$JavaScriptWebViewCallbacks_clinit_7a37650f257454d16b54d69fc0ee8937() {
            WEB_VIEW_DID_APPEAR = new JavaScriptWebViewCallbacks("WEB_VIEW_DID_APPEAR", 0, "webviewDidAppear();");
            WEB_VIEW_DID_CLOSE = new JavaScriptWebViewCallbacks("WEB_VIEW_DID_CLOSE", 1, "webviewDidClose();");
            $VALUES = new JavaScriptWebViewCallbacks[]{WEB_VIEW_DID_APPEAR, WEB_VIEW_DID_CLOSE};
        }

        private JavaScriptWebViewCallbacks(String str, int i, String javascript) {
            super(str, i);
            this.mJavascript = javascript;
        }

        protected String getJavascript() {
            return this.mJavascript;
        }

        protected String getUrl() {
            return "javascript:" + this.mJavascript;
        }
    }

    protected void safedk_BaseInterstitialActivity_onCreate_da54d672011086febd8b81cd700aece3(Bundle p0) {
        super.onCreate(p0);
        Intent intent = getIntent();
        this.mBroadcastIdentifier = getBroadcastIdentifierFromIntent(intent);
        this.mAdReport = getAdReportFromIntent(intent);
        requestWindowFeature(1);
        getWindow().addFlags(1024);
        View adView = getAdView();
        this.mCloseableLayout = new CloseableLayout(this);
        this.mCloseableLayout.setOnCloseListener(new CloseableLayout.OnCloseListener() { // from class: com.mopub.mobileads.BaseInterstitialActivity.1
            @Override // com.mopub.common.CloseableLayout.OnCloseListener
            public void onClose() {
                BaseInterstitialActivity.this.finish();
            }
        });
        CloseableLayout closeableLayout = this.mCloseableLayout;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (adView != null) {
            closeableLayout.addView(adView, layoutParams);
        }
        setContentView(this.mCloseableLayout);
    }

    protected void safedk_BaseInterstitialActivity_onDestroy_f707dc948da88dd85515b0dc0afe0937() {
        if (this.mCloseableLayout != null) {
            this.mCloseableLayout.removeAllViews();
        }
        super.onDestroy();
    }

    @Nullable
    protected CloseableLayout getCloseableLayout() {
        return this.mCloseableLayout;
    }

    @Nullable
    Long getBroadcastIdentifier() {
        return this.mBroadcastIdentifier;
    }

    protected void showInterstitialCloseButton() {
        if (this.mCloseableLayout != null) {
            this.mCloseableLayout.setCloseVisible(true);
        }
    }

    protected void hideInterstitialCloseButton() {
        if (this.mCloseableLayout != null) {
            this.mCloseableLayout.setCloseVisible(false);
        }
    }

    protected static Long getBroadcastIdentifierFromIntent(Intent intent) {
        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, DataKeys.BROADCAST_IDENTIFIER_KEY)) {
            return Long.valueOf(safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, DataKeys.BROADCAST_IDENTIFIER_KEY, -1L));
        }
        return null;
    }

    @Nullable
    protected static AdReport getAdReportFromIntent(Intent intent) {
        try {
            return (AdReport) safedk_Intent_getSerializableExtra_85ea3b0e66c8372b366609192d01401c(intent, DataKeys.AD_REPORT_KEY);
        } catch (ClassCastException e) {
            return null;
        }
    }
}
