package com.smaato.soma;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.BannerAnimator;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.measurements.BannerMeasurements;
import com.smaato.soma.mediation.MediationEventBanner;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class BannerView extends BaseView implements BannerViewInterface {
    private static final String TAG = "BannerView";
    protected boolean mAutoReloadEnabled;
    private int mAutoReloadFrequency;

    @Deprecated
    private WeakReference<MediationEventBanner> mCustomMediationEventBannerReference;

    @Deprecated
    private WeakReference<MediationEventBanner> mMediationEventBannerReference;
    private boolean publisherAutoReloadSetting;
    private Runnable updateTimer;

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerView(Context context) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerView(Context context, AttributeSet attrs) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerView(Context context, AttributeSet attrs, int defStyle) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ Runnable access$000(BannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->access$000(Lcom/smaato/soma/BannerView;)Ljava/lang/Runnable;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Runnable) DexBridge.generateEmptyObject("Ljava/lang/Runnable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->access$000(Lcom/smaato/soma/BannerView;)Ljava/lang/Runnable;");
        Runnable runnable = x0.updateTimer;
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->access$000(Lcom/smaato/soma/BannerView;)Ljava/lang/Runnable;");
        return runnable;
    }

    static /* synthetic */ int access$100(BannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->access$100(Lcom/smaato/soma/BannerView;)I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->access$100(Lcom/smaato/soma/BannerView;)I");
        int i = x0.mAutoReloadFrequency;
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->access$100(Lcom/smaato/soma/BannerView;)I");
        return i;
    }

    static /* synthetic */ int access$102(BannerView x0, int x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->access$102(Lcom/smaato/soma/BannerView;I)I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->access$102(Lcom/smaato/soma/BannerView;I)I");
        int i = x0.mAutoReloadFrequency = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->access$102(Lcom/smaato/soma/BannerView;I)I");
        return i;
    }

    static /* synthetic */ void access$200(BannerView x0, Context x1, AttributeSet x2) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->access$200(Lcom/smaato/soma/BannerView;Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->access$200(Lcom/smaato/soma/BannerView;Landroid/content/Context;Landroid/util/AttributeSet;)V");
            x0.loadAttributesFromLayout(x1, x2);
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->access$200(Lcom/smaato/soma/BannerView;Landroid/content/Context;Landroid/util/AttributeSet;)V");
        }
    }

    static /* synthetic */ boolean access$302(BannerView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->access$302(Lcom/smaato/soma/BannerView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->access$302(Lcom/smaato/soma/BannerView;Z)Z");
        boolean z = x0.publisherAutoReloadSetting = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->access$302(Lcom/smaato/soma/BannerView;Z)Z");
        return z;
    }

    static /* synthetic */ void access$400(BannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->access$400(Lcom/smaato/soma/BannerView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->access$400(Lcom/smaato/soma/BannerView;)V");
            x0.resumeAutoReload();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->access$400(Lcom/smaato/soma/BannerView;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAttributesFromLayout(Context context, AttributeSet attrs) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->loadAttributesFromLayout(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->loadAttributesFromLayout(Landroid/content/Context;Landroid/util/AttributeSet;)V");
            safedk_BannerView_loadAttributesFromLayout_f3797c9dd9afe1f67ef414132f9fe0a9(context, attrs);
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->loadAttributesFromLayout(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeAutoReload() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->resumeAutoReload()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->resumeAutoReload()V");
            safedk_BannerView_resumeAutoReload_c72f930556e1ac861ca15b6c255fd81e();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->resumeAutoReload()V");
        }
    }

    @Override // com.smaato.soma.BaseView
    public void destroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->destroy()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->destroy()V");
        safedk_BannerView_destroy_be5b2bb2c86843a811b2be60b13e9547();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->destroy()V");
    }

    public void destroyMediationListeners() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->destroyMediationListeners()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->destroyMediationListeners()V");
            safedk_BannerView_destroyMediationListeners_bfffe20aede128cb8609ddc7b99db12a();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->destroyMediationListeners()V");
        }
    }

    @Override // com.smaato.soma.BannerViewInterface
    public final int getAutoReloadFrequency() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->getAutoReloadFrequency()I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getAutoReloadFrequency()I");
        int iSafedk_BannerView_getAutoReloadFrequency_4a0967e2983e4770aeef847904d900bb = safedk_BannerView_getAutoReloadFrequency_4a0967e2983e4770aeef847904d900bb();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getAutoReloadFrequency()I");
        return iSafedk_BannerView_getAutoReloadFrequency_4a0967e2983e4770aeef847904d900bb;
    }

    @Override // com.smaato.soma.BaseView
    public Handler getBannerAnimatorHandler() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->getBannerAnimatorHandler()Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getBannerAnimatorHandler()Landroid/os/Handler;");
        Handler handlerSafedk_BannerView_getBannerAnimatorHandler_629e80771e755a5537ede9cf33bd274f = safedk_BannerView_getBannerAnimatorHandler_629e80771e755a5537ede9cf33bd274f();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getBannerAnimatorHandler()Landroid/os/Handler;");
        return handlerSafedk_BannerView_getBannerAnimatorHandler_629e80771e755a5537ede9cf33bd274f;
    }

    @Override // com.smaato.soma.BaseView
    protected void initBannerView() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->initBannerView()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.initBannerView();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->initBannerView()V");
        safedk_BannerView_initBannerView_518768a29e4386f635f14425e2ef8e13();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->initBannerView()V");
    }

    public boolean isAutoReloadEnabled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->isAutoReloadEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->isAutoReloadEnabled()Z");
        boolean zSafedk_BannerView_isAutoReloadEnabled_a45fe84ee56b7ec970ce3a8443b1808e = safedk_BannerView_isAutoReloadEnabled_a45fe84ee56b7ec970ce3a8443b1808e();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->isAutoReloadEnabled()Z");
        return zSafedk_BannerView_isAutoReloadEnabled_a45fe84ee56b7ec970ce3a8443b1808e;
    }

    @Deprecated
    public void notifyOnPause() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->notifyOnPause()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->notifyOnPause()V");
            safedk_BannerView_notifyOnPause_f2c5735801318afedbd13319d5eb3601();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->notifyOnPause()V");
        }
    }

    @Deprecated
    public void notifyOnResume() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->notifyOnResume()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->notifyOnResume()V");
            safedk_BannerView_notifyOnResume_6c9ac8fb0fd8a94da987e9cf6702bcee();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->notifyOnResume()V");
        }
    }

    @Override // com.smaato.soma.BaseView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->onAttachedToWindow()V");
        safedk_BannerView_onAttachedToWindow_d40bb9f4f8bd64158a27ea6e13a034c4();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->onAttachedToWindow()V");
    }

    @Override // com.smaato.soma.BaseView, android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->onDetachedFromWindow()V");
        safedk_BannerView_onDetachedFromWindow_7e5eee2a1cf58bed9845390767a41d13();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->onDetachedFromWindow()V");
    }

    @Override // com.smaato.soma.BaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean hasWindowFocus) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onWindowFocusChanged(hasWindowFocus);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->onWindowFocusChanged(Z)V");
        safedk_BannerView_onWindowFocusChanged_abe28e7000e7717fcad257f6b799b33b(hasWindowFocus);
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->onWindowFocusChanged(Z)V");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.smaato.soma.BaseView
    public void pauseAutoReload() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->pauseAutoReload()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.pauseAutoReload();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->pauseAutoReload()V");
        safedk_BannerView_pauseAutoReload_aac8289b52a88deb79c58b28b663c179();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->pauseAutoReload()V");
    }

    public void setAutoReloadEnabled(boolean autoReloadEnabled) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
            safedk_BannerView_setAutoReloadEnabled_57a9f8e3adc5e7f20516ff7f1dd99fa5(autoReloadEnabled);
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
        }
    }

    @Override // com.smaato.soma.BannerViewInterface
    public final void setAutoReloadFrequency(int autoReloadFrequency) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->setAutoReloadFrequency(I)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setAutoReloadFrequency(I)V");
            safedk_BannerView_setAutoReloadFrequency_043a0ab43b1a006368cb5701d2368212(autoReloadFrequency);
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setAutoReloadFrequency(I)V");
        }
    }

    @Deprecated
    public void setCustomMediationReference(WeakReference<MediationEventBanner> weakReference) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->setCustomMediationReference(Ljava/lang/ref/WeakReference;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setCustomMediationReference(Ljava/lang/ref/WeakReference;)V");
            safedk_BannerView_setCustomMediationReference_4dcfc71cc756f426ee791a04cf4388ba(weakReference);
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setCustomMediationReference(Ljava/lang/ref/WeakReference;)V");
        }
    }

    @Deprecated
    public void setMediationReference(WeakReference<MediationEventBanner> weakReference) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;->setMediationReference(Ljava/lang/ref/WeakReference;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setMediationReference(Ljava/lang/ref/WeakReference;)V");
            safedk_BannerView_setMediationReference_0e48914b5c269eba7c09893da4f9d950(weakReference);
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setMediationReference(Ljava/lang/ref/WeakReference;)V");
        }
    }

    @Deprecated
    public void safedk_BannerView_setMediationReference_0e48914b5c269eba7c09893da4f9d950(WeakReference<MediationEventBanner> mediationEventBannerReference) {
        this.mMediationEventBannerReference = mediationEventBannerReference;
    }

    @Deprecated
    public void safedk_BannerView_setCustomMediationReference_4dcfc71cc756f426ee791a04cf4388ba(WeakReference<MediationEventBanner> customMediationReference) {
        this.mCustomMediationEventBannerReference = customMediationReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BannerView(final Context p1, final AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.mAutoReloadEnabled = true;
        this.publisherAutoReloadSetting = true;
        this.mAutoReloadFrequency = 60;
        this.updateTimer = new Runnable() { // from class: com.smaato.soma.BannerView.1
            @Override // java.lang.Runnable
            public void run() {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.1.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        BannerView.this.getBannerAnimatorHandler().removeCallbacks(BannerView.access$000(BannerView.this));
                        if (BannerView.this.isAutoReloadEnabled()) {
                            BannerView.this.asyncLoadNewBanner();
                            BannerView.this.postDelayed(BannerView.access$000(BannerView.this), BannerView.access$100(BannerView.this) * 1000);
                            return null;
                        }
                        return null;
                    }
                }.execute();
            }
        };
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                BannerView.access$200(BannerView.this, p1, p2);
                return null;
            }
        }.execute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BannerView(final Context p1, final AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.mAutoReloadEnabled = true;
        this.publisherAutoReloadSetting = true;
        this.mAutoReloadFrequency = 60;
        this.updateTimer = new Runnable() { // from class: com.smaato.soma.BannerView.1
            @Override // java.lang.Runnable
            public void run() {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.1.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        BannerView.this.getBannerAnimatorHandler().removeCallbacks(BannerView.access$000(BannerView.this));
                        if (BannerView.this.isAutoReloadEnabled()) {
                            BannerView.this.asyncLoadNewBanner();
                            BannerView.this.postDelayed(BannerView.access$000(BannerView.this), BannerView.access$100(BannerView.this) * 1000);
                            return null;
                        }
                        return null;
                    }
                }.execute();
            }
        };
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                BannerView.access$200(BannerView.this, p1, p2);
                return null;
            }
        }.execute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BannerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/BannerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.mAutoReloadEnabled = true;
        this.publisherAutoReloadSetting = true;
        this.mAutoReloadFrequency = 60;
        this.updateTimer = new Runnable() { // from class: com.smaato.soma.BannerView.1
            @Override // java.lang.Runnable
            public void run() {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.1.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        BannerView.this.getBannerAnimatorHandler().removeCallbacks(BannerView.access$000(BannerView.this));
                        if (BannerView.this.isAutoReloadEnabled()) {
                            BannerView.this.asyncLoadNewBanner();
                            BannerView.this.postDelayed(BannerView.access$000(BannerView.this), BannerView.access$100(BannerView.this) * 1000);
                            return null;
                        }
                        return null;
                    }
                }.execute();
            }
        };
    }

    protected void safedk_BannerView_initBannerView_518768a29e4386f635f14425e2ef8e13() {
        setBackgroundColor(0);
        super.initBannerView();
    }

    public boolean safedk_BannerView_isAutoReloadEnabled_a45fe84ee56b7ec970ce3a8443b1808e() {
        return this.mAutoReloadEnabled;
    }

    protected void safedk_BannerView_pauseAutoReload_aac8289b52a88deb79c58b28b663c179() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerView.4
        });
        this.mAutoReloadEnabled = false;
        getBannerAnimatorHandler().removeCallbacksAndMessages(null);
    }

    private void safedk_BannerView_resumeAutoReload_c72f930556e1ac861ca15b6c255fd81e() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerView.5
        });
        getBannerAnimatorHandler().removeCallbacksAndMessages(null);
        this.mAutoReloadEnabled = this.publisherAutoReloadSetting;
        if (isAutoReloadEnabled()) {
            getBannerAnimatorHandler().postDelayed(this.updateTimer, this.mAutoReloadFrequency * 1000);
        }
    }

    @Deprecated
    public void safedk_BannerView_notifyOnPause_f2c5735801318afedbd13319d5eb3601() {
    }

    @Deprecated
    public void safedk_BannerView_notifyOnResume_6c9ac8fb0fd8a94da987e9cf6702bcee() {
    }

    public void safedk_BannerView_setAutoReloadEnabled_57a9f8e3adc5e7f20516ff7f1dd99fa5(final boolean p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.6
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerView.6.1
                });
                BannerView.this.mAutoReloadEnabled = p0;
                BannerView.access$302(BannerView.this, p0);
                if (BannerView.this.mAutoReloadEnabled) {
                    BannerView.access$400(BannerView.this);
                    return null;
                }
                RequestsBuilder.getInstance().setAutoReloadFrequency(0);
                BannerView.this.pauseAutoReload();
                return null;
            }
        }.execute();
    }

    public int safedk_BannerView_getAutoReloadFrequency_4a0967e2983e4770aeef847904d900bb() {
        return this.mAutoReloadFrequency;
    }

    public void safedk_BannerView_setAutoReloadFrequency_043a0ab43b1a006368cb5701d2368212(final int p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.7
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (p0 >= 10 && p0 <= 600) {
                    BannerView.access$102(BannerView.this, p0);
                } else {
                    BannerView.access$102(BannerView.this, 60);
                }
                RequestsBuilder.getInstance().setAutoReloadFrequency(BannerView.access$100(BannerView.this));
                BannerView.access$400(BannerView.this);
                return null;
            }
        }.execute();
    }

    public void safedk_BannerView_onWindowFocusChanged_abe28e7000e7717fcad257f6b799b33b(final boolean p0) {
        super.onWindowFocusChanged(p0);
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.8
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (p0) {
                    DeviceDataCollector.getInstance().doGoogleAdvertisingId();
                    BannerView.access$400(BannerView.this);
                    if (BannerView.this.mAttachedToWindow) {
                        BannerView.this.mAttachedToWindow = false;
                        return null;
                    }
                    if (BannerView.this.mAutoReloadEnabled) {
                        BannerView.this.asyncLoadNewBanner();
                        return null;
                    }
                    return null;
                }
                try {
                    if (BannerView.this.mCurrentPackage != null && BannerView.this.mCurrentPackage.getView() != null && BannerView.this.mCurrentPackage.isOrmma()) {
                        SmaatoSOMASDKNetworkBridge.webviewLoadUrl(BannerView.this.mCurrentPackage.getView(), "javascript:mraid.viewableChange(false);");
                    }
                } catch (Exception e) {
                }
                BannerView.this.pauseAutoReload();
                return null;
            }
        }.execute();
    }

    protected void safedk_BannerView_onAttachedToWindow_d40bb9f4f8bd64158a27ea6e13a034c4() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.9
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (BannerView.this.mAutoReloadEnabled) {
                    BannerView.this.mAttachedToWindow = true;
                    return null;
                }
                return null;
            }
        }.execute();
        super.onAttachedToWindow();
    }

    private void safedk_BannerView_loadAttributesFromLayout_f3797c9dd9afe1f67ef414132f9fe0a9(Context p0, AttributeSet p1) {
        TypedArray a = p0.obtainStyledAttributes(p1, R.styleable.com_smaato_soma_BannerView);
        AdSettings as = getAdSettings();
        as.setPublisherId(a.getInt(R.styleable.com_smaato_soma_BannerView_publisherId, 0));
        as.setAdspaceId(a.getInt(R.styleable.com_smaato_soma_BannerView_adSpaceId, 0));
        AdDimension adDimension = AdDimension.getValueForString(a.getString(R.styleable.com_smaato_soma_BannerView_adDimension));
        if (adDimension == null) {
            adDimension = AdDimension.DEFAULT;
        }
        as.setAdDimension(adDimension);
        as.setBannerWidth(a.getInt(R.styleable.com_smaato_soma_BannerView_bannerWidth, 0));
        as.setBannerHeight(a.getInt(R.styleable.com_smaato_soma_BannerView_bannerHeight, 0));
        AdType adType = AdType.getValueForString(a.getString(R.styleable.com_smaato_soma_BannerView_AdType));
        if (adType == null) {
            adType = AdType.ALL;
        }
        as.setAdType(adType);
        UserSettings us = getUserSettings();
        us.setRegion(a.getString(R.styleable.com_smaato_soma_BannerView_region));
        us.setCity(a.getString(R.styleable.com_smaato_soma_BannerView_city));
        us.setLatitude(a.getFloat(R.styleable.com_smaato_soma_BannerView_latitude, 0.0f));
        us.setLongitude(a.getFloat(R.styleable.com_smaato_soma_BannerView_longitude, 0.0f));
        us.setAge(a.getInt(R.styleable.com_smaato_soma_BannerView_age, 0));
        UserSettings.Gender gender = UserSettings.Gender.getValueForString(a.getString(R.styleable.com_smaato_soma_BannerView_gender));
        if (gender == null) {
            gender = UserSettings.Gender.UNSET;
        }
        us.setUserGender(gender);
        us.setuserProfileEnabled(a.getBoolean(R.styleable.com_smaato_soma_BannerView_userProfileEnabled, true));
        us.setKeywordList(a.getString(R.styleable.com_smaato_soma_BannerView_keywordList));
        us.setSearchQuery(a.getString(R.styleable.com_smaato_soma_BannerView_searchQuery));
        boolean autoReloadEnabled = a.getBoolean(R.styleable.com_smaato_soma_BannerView_autoReloadEnabled, true);
        if (this.mAutoReloadEnabled != autoReloadEnabled) {
            setAutoReloadEnabled(autoReloadEnabled);
        }
        int autoReloadFrequency = a.getInt(R.styleable.com_smaato_soma_BannerView_autoReloadFrequency, 60);
        if (this.mAutoReloadFrequency != autoReloadFrequency) {
            setAutoReloadFrequency(autoReloadFrequency);
        }
        boolean locationUpdate = a.getBoolean(R.styleable.com_smaato_soma_BannerView_locationUpdateEnabled, false);
        if (this.mAdDownloader.isLocationUpdateEnabled() != locationUpdate) {
            this.mAdDownloader.setLocationUpdateEnabled(locationUpdate);
        }
        setBackgroundColor(a.getColor(R.styleable.com_smaato_soma_BannerView_backgroundColor, 0));
        if (a.getBoolean(R.styleable.com_smaato_soma_BannerView_loadNewBanner, false)) {
            asyncLoadNewBanner();
        }
        a.recycle();
    }

    protected void safedk_BannerView_onDetachedFromWindow_7e5eee2a1cf58bed9845390767a41d13() {
        super.onDetachedFromWindow();
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.10
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                BannerView.this.pauseAutoReload();
                BannerView.this.destroyMediationListeners();
                return null;
            }
        }.execute();
    }

    public Handler safedk_BannerView_getBannerAnimatorHandler_629e80771e755a5537ede9cf33bd274f() {
        if (this.handler == null) {
            setBannerAnimatorHandler(new BannerHandler(this));
        }
        return this.handler;
    }

    public void safedk_BannerView_destroy_be5b2bb2c86843a811b2be60b13e9547() {
        super.destroy();
        destroyMediationListeners();
        try {
            if (getBannerAnimatorHandler() != null) {
                getBannerAnimatorHandler().removeCallbacksAndMessages(null);
                setBannerAnimatorHandler(null);
            }
            removeAllViews();
            destroyDrawingCache();
            Runtime.getRuntime().gc();
        } catch (Exception e) {
        }
    }

    public void safedk_BannerView_destroyMediationListeners_bfffe20aede128cb8609ddc7b99db12a() {
        try {
            if (this.mMediationEventBannerReference != null && this.mMediationEventBannerReference.get() != null) {
                this.mMediationEventBannerReference.get().onInvalidate();
            }
        } catch (NoClassDefFoundError e) {
        } catch (RuntimeException e2) {
        } catch (Exception e3) {
            Debugger.showLog(new LogMessage("BannerView:onDetachedFromWindow()", "Exception during clearing MoPubMediationBannerReference", 1, DebugCategory.DEBUG));
        }
        try {
            if (this.mCustomMediationEventBannerReference != null && this.mCustomMediationEventBannerReference.get() != null) {
                this.mCustomMediationEventBannerReference.get().onInvalidate();
            }
        } catch (RuntimeException e4) {
        } catch (Exception e5) {
            Debugger.showLog(new LogMessage("BannerView:onDetachedFromWindow()", "Exception during clearing CustomBannerReference", 1, DebugCategory.DEBUG));
        } catch (NoClassDefFoundError e6) {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class BannerHandler extends Handler {
        private WeakReference<BaseView> mParentRef;
        private BaseView parent;

        private BannerHandler(BaseView baseView) {
            super(Looper.getMainLooper());
            this.mParentRef = null;
            this.parent = baseView;
        }

        protected WeakReference<BaseView> getParentRef() {
            if (this.mParentRef == null) {
                this.mParentRef = new WeakReference<>(this.parent);
            }
            return this.mParentRef;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message msg) {
            super.handleMessage(msg);
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.BannerView.BannerHandler.1
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    BaseView tempBannerView = BannerHandler.this.getParentRef().get();
                    if (tempBannerView != null) {
                        Debugger.showLog(new LogMessage(BannerView.TAG, "handleMessage() with" + msg.what, 1, DebugCategory.DEBUG));
                        if (msg.what == 101) {
                            tempBannerView.getBannerState().transitionExpandBanner();
                            BannerAnimator.getInstance().expandViewWithNoAnimation(BannerView.this.getCurrentPackage(), tempBannerView);
                            BannerView.this.pauseAutoReload();
                            BannerMeasurements.getInstance().didClick();
                            BannerView.this.mCurrentPackage.setIsOrmmaCloseMsgSent(false);
                            BannerView.this.openInternalBrowser();
                        } else if (msg.what == 102) {
                            if (tempBannerView != null && tempBannerView.getCurrentPackage() != null) {
                                if (tempBannerView.getCurrentPackage().isOrmma() && !BannerView.this.mCurrentPackage.isOrmmaCloseMsgSent()) {
                                    tempBannerView.getBannerState().transitionCloseOrmma();
                                    BannerView.this.closeInternalBrowser();
                                    BannerView.this.mCurrentPackage.setIsOrmmaCloseMsgSent(true);
                                } else {
                                    tempBannerView.getBannerState().transitionCloseNoOrmma();
                                    if (BannerView.this.isAutoReloadEnabled()) {
                                        BannerView.this.asyncLoadNewBanner();
                                    }
                                }
                                BannerView.access$400(BannerView.this);
                            }
                        } else if (msg.what == 107) {
                            try {
                                BannerAnimator.getInstance().setGooglePlayBanner(true);
                                tempBannerView.getBannerState().transitionCloseOrmma();
                                BannerView.this.closeInternalBrowser();
                                BannerView.this.mCurrentPackage.setIsOrmmaCloseMsgSent(true);
                            } catch (Exception e) {
                            }
                        } else if (msg.what == 108) {
                            try {
                                String url = BannerView.this.getCurrentPackage().getView().getUrl();
                                tempBannerView.getBannerState().transitionCloseNoOrmma();
                                ((ExpandedBannerActivity) BannerView.this.getCurrentPackage().getBrowserContext()).finish();
                                ActivityIntentHandler.openBrowserApp(url, BannerView.this.getContext());
                            } catch (ActivityNotFoundException e2) {
                                Debugger.showLog(new LogMessage(BannerView.TAG, "Please declare com.smaato.soma.ExpandedBannerActivity in your AndroidManifest.xml", 0, DebugCategory.ERROR));
                            } catch (Exception e3) {
                                Debugger.showLog(new LogMessage(BannerView.TAG, "Exception inside Internal Browser", 0, DebugCategory.ERROR));
                            }
                        }
                    }
                    return null;
                }
            }.execute();
        }
    }
}
