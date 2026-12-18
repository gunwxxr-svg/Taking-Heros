package com.smaato.soma.interstitial;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ExpandedBannerActivity;
import com.smaato.soma.bannerutilities.AbstractBannerPackage;
import com.smaato.soma.bannerutilities.BannerAnimator;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.measurements.BannerMeasurements;
import com.smaato.soma.mediation.MediationEventInterstitial;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialBannerView extends BaseView {
    private static final String TAG = "InterstitialBannerView";

    @Deprecated
    private WeakReference<MediationEventInterstitial> mCustomEventInterstitialReference;
    private BannerHandler mHandler;

    @Deprecated
    private WeakReference<MediationEventInterstitial> mMediationEventInterstitialReference;
    private Interstitial mParent;
    private boolean shouldNotifyIdle;

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialBannerView(Context context) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ AbstractBannerPackage access$100(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$100(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$100(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$100(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$1000(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$1000(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$1000(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$1000(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ void access$201(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$201(Lcom/smaato/soma/interstitial/InterstitialBannerView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$201(Lcom/smaato/soma/interstitial/InterstitialBannerView;)V");
            super.registerImpression();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$201(Lcom/smaato/soma/interstitial/InterstitialBannerView;)V");
        }
    }

    static /* synthetic */ void access$300(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$300(Lcom/smaato/soma/interstitial/InterstitialBannerView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$300(Lcom/smaato/soma/interstitial/InterstitialBannerView;)V");
            x0.pauseAutoReload();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$300(Lcom/smaato/soma/interstitial/InterstitialBannerView;)V");
        }
    }

    static /* synthetic */ AbstractBannerPackage access$400(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$400(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$400(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$400(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$500(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$500(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$500(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$500(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$600(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$600(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$600(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$600(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$700(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$700(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$700(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$700(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$800(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$800(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$800(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$800(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$900(InterstitialBannerView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$900(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$900(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->access$900(Lcom/smaato/soma/interstitial/InterstitialBannerView;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    @Override // com.smaato.soma.BaseView
    public void destroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->destroy()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->destroy()V");
        safedk_InterstitialBannerView_destroy_dbb9ad82394536be4bbbb0cb1aa6b84b();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->destroy()V");
    }

    public final Context getActivityContext() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->getActivityContext()Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->getActivityContext()Landroid/content/Context;");
        Context contextSafedk_InterstitialBannerView_getActivityContext_65ee4f718def1dca9536b3f7f921f991 = safedk_InterstitialBannerView_getActivityContext_65ee4f718def1dca9536b3f7f921f991();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->getActivityContext()Landroid/content/Context;");
        return contextSafedk_InterstitialBannerView_getActivityContext_65ee4f718def1dca9536b3f7f921f991;
    }

    @Override // com.smaato.soma.BaseView
    public Handler getBannerAnimatorHandler() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->getBannerAnimatorHandler()Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->getBannerAnimatorHandler()Landroid/os/Handler;");
        Handler handlerSafedk_InterstitialBannerView_getBannerAnimatorHandler_338f05d0ac7a43b97223d795852b1883 = safedk_InterstitialBannerView_getBannerAnimatorHandler_338f05d0ac7a43b97223d795852b1883();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->getBannerAnimatorHandler()Landroid/os/Handler;");
        return handlerSafedk_InterstitialBannerView_getBannerAnimatorHandler_338f05d0ac7a43b97223d795852b1883;
    }

    public Interstitial getInterstitialParent() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->getInterstitialParent()Lcom/smaato/soma/interstitial/Interstitial;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->getInterstitialParent()Lcom/smaato/soma/interstitial/Interstitial;");
        Interstitial interstitialSafedk_InterstitialBannerView_getInterstitialParent_32ab9e7c9759d40b2446fa574acc3be7 = safedk_InterstitialBannerView_getInterstitialParent_32ab9e7c9759d40b2446fa574acc3be7();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->getInterstitialParent()Lcom/smaato/soma/interstitial/Interstitial;");
        return interstitialSafedk_InterstitialBannerView_getInterstitialParent_32ab9e7c9759d40b2446fa574acc3be7;
    }

    @Override // com.smaato.soma.BaseView
    protected void isBannerIdle() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->isBannerIdle()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.isBannerIdle();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->isBannerIdle()V");
        safedk_InterstitialBannerView_isBannerIdle_13f25944f53d668a32c227e3b1cd6874();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->isBannerIdle()V");
    }

    protected final boolean isShouldNotifyIdle() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->isShouldNotifyIdle()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->isShouldNotifyIdle()Z");
        boolean zSafedk_InterstitialBannerView_isShouldNotifyIdle_3def4d72d7536d43fd8b073bef6dea8c = safedk_InterstitialBannerView_isShouldNotifyIdle_3def4d72d7536d43fd8b073bef6dea8c();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->isShouldNotifyIdle()Z");
        return zSafedk_InterstitialBannerView_isShouldNotifyIdle_3def4d72d7536d43fd8b073bef6dea8c;
    }

    @Override // com.smaato.soma.BaseView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->onAttachedToWindow()V");
        safedk_InterstitialBannerView_onAttachedToWindow_db8c3bd81f19960bc5aededc5689c719();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->onAttachedToWindow()V");
    }

    @Override // com.smaato.soma.BaseView, android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->onDetachedFromWindow()V");
        safedk_InterstitialBannerView_onDetachedFromWindow_eb8226248e1b28c7f2b5e7d091f6e409();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->onDetachedFromWindow()V");
    }

    @Override // com.smaato.soma.BaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.smaato.soma.BaseView
    public void registerImpression() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->registerImpression()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.registerImpression();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->registerImpression()V");
        safedk_InterstitialBannerView_registerImpression_c450c49468061e0ebf15865c0a98aa21();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->registerImpression()V");
    }

    protected void setContext(Activity context) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->setContext(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->setContext(Landroid/app/Activity;)V");
            safedk_InterstitialBannerView_setContext_9897d34ca07d668af4e6a4e78f587cba(context);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->setContext(Landroid/app/Activity;)V");
        }
    }

    @Deprecated
    public void setCustomMediationReference(WeakReference<MediationEventInterstitial> weakReference) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->setCustomMediationReference(Ljava/lang/ref/WeakReference;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->setCustomMediationReference(Ljava/lang/ref/WeakReference;)V");
            safedk_InterstitialBannerView_setCustomMediationReference_c785ce7823ff931f0eb995697f2337fd(weakReference);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->setCustomMediationReference(Ljava/lang/ref/WeakReference;)V");
        }
    }

    public void setInterstitialParent(Interstitial parent) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->setInterstitialParent(Lcom/smaato/soma/interstitial/Interstitial;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->setInterstitialParent(Lcom/smaato/soma/interstitial/Interstitial;)V");
            safedk_InterstitialBannerView_setInterstitialParent_7c6122823f4f67fe607deadec309feda(parent);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->setInterstitialParent(Lcom/smaato/soma/interstitial/Interstitial;)V");
        }
    }

    @Deprecated
    public void setMediationReference(WeakReference<MediationEventInterstitial> weakReference) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->setMediationReference(Ljava/lang/ref/WeakReference;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->setMediationReference(Ljava/lang/ref/WeakReference;)V");
            safedk_InterstitialBannerView_setMediationReference_b9084124220b3c451a9b9a5630321b84(weakReference);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->setMediationReference(Ljava/lang/ref/WeakReference;)V");
        }
    }

    protected final void setShouldNotifyIdle(boolean shouldNotifyIdle) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;->setShouldNotifyIdle(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialBannerView;->setShouldNotifyIdle(Z)V");
            safedk_InterstitialBannerView_setShouldNotifyIdle_928377db71db2f41209786ef614ef139(shouldNotifyIdle);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialBannerView;->setShouldNotifyIdle(Z)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private InterstitialBannerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialBannerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/interstitial/InterstitialBannerView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.shouldNotifyIdle = false;
        }
    }

    public void safedk_InterstitialBannerView_setInterstitialParent_7c6122823f4f67fe607deadec309feda(Interstitial p0) {
        this.mParent = p0;
    }

    public Interstitial safedk_InterstitialBannerView_getInterstitialParent_32ab9e7c9759d40b2446fa574acc3be7() {
        return this.mParent;
    }

    @Deprecated
    public void safedk_InterstitialBannerView_setMediationReference_b9084124220b3c451a9b9a5630321b84(WeakReference<MediationEventInterstitial> mediationEventInterstitialReference) {
        this.mMediationEventInterstitialReference = mediationEventInterstitialReference;
    }

    @Deprecated
    public void safedk_InterstitialBannerView_setCustomMediationReference_c785ce7823ff931f0eb995697f2337fd(WeakReference<MediationEventInterstitial> customEventInterstitialReference) {
        this.mCustomEventInterstitialReference = customEventInterstitialReference;
    }

    public Handler safedk_InterstitialBannerView_getBannerAnimatorHandler_338f05d0ac7a43b97223d795852b1883() {
        if (this.mHandler == null) {
            this.mHandler = new BannerHandler(this);
        }
        return this.mHandler;
    }

    public void safedk_InterstitialBannerView_destroy_dbb9ad82394536be4bbbb0cb1aa6b84b() {
        try {
            super.destroy();
            if (this.mHandler != null) {
                this.mHandler.removeCallbacksAndMessages(null);
            }
            setBannerStateListener(null);
            this.mCurrentPackage.setContext(null);
        } catch (Exception e) {
        }
    }

    protected void safedk_InterstitialBannerView_setContext_9897d34ca07d668af4e6a4e78f587cba(final Activity p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.InterstitialBannerView.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (p0 != null) {
                    InterstitialBannerView.access$100(InterstitialBannerView.this).setContext(new WeakReference<>(p0));
                    return null;
                }
                return null;
            }
        }.execute();
    }

    public Context safedk_InterstitialBannerView_getActivityContext_65ee4f718def1dca9536b3f7f921f991() {
        return this.mCurrentPackage.getContext();
    }

    protected void safedk_InterstitialBannerView_isBannerIdle_13f25944f53d668a32c227e3b1cd6874() {
        if (this.shouldNotifyIdle) {
            this.mParent.setStateToReady();
            Interstitial.getInterstitialAdDispatcher().dispatchOnReadyToShow();
            this.shouldNotifyIdle = false;
        }
        super.isBannerIdle();
    }

    protected boolean safedk_InterstitialBannerView_isShouldNotifyIdle_3def4d72d7536d43fd8b073bef6dea8c() {
        return this.shouldNotifyIdle;
    }

    protected void safedk_InterstitialBannerView_setShouldNotifyIdle_928377db71db2f41209786ef614ef139(boolean p0) {
        this.shouldNotifyIdle = p0;
    }

    protected void safedk_InterstitialBannerView_registerImpression_c450c49468061e0ebf15865c0a98aa21() {
    }

    protected void safedk_InterstitialBannerView_onAttachedToWindow_db8c3bd81f19960bc5aededc5689c719() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.InterstitialBannerView.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                InterstitialBannerView.access$201(InterstitialBannerView.this);
                return null;
            }
        }.execute();
        super.onAttachedToWindow();
    }

    protected void safedk_InterstitialBannerView_onDetachedFromWindow_eb8226248e1b28c7f2b5e7d091f6e409() {
        try {
            if (this.mMediationEventInterstitialReference != null && this.mMediationEventInterstitialReference.get() != null) {
                this.mMediationEventInterstitialReference.get().onInvalidate();
            }
        } catch (RuntimeException e) {
        } catch (Exception e2) {
            Debugger.showLog(new LogMessage(TAG, "Exception during clearing mMediationEventInterstitialReference", 1, DebugCategory.DEBUG));
        } catch (NoClassDefFoundError e3) {
        }
        try {
            if (this.mCustomEventInterstitialReference != null && this.mCustomEventInterstitialReference.get() != null) {
                this.mCustomEventInterstitialReference.get().onInvalidate();
            }
        } catch (NoClassDefFoundError e4) {
        } catch (RuntimeException e5) {
        } catch (Exception e6) {
            Debugger.showLog(new LogMessage(TAG, "Exception during clearing mCustomEventInterstitialReference", 1, DebugCategory.DEBUG));
        }
        stopMoatTracking();
        super.onDetachedFromWindow();
    }

    /* JADX INFO: loaded from: classes3.dex */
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
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.InterstitialBannerView.BannerHandler.1
                public static void safedk_InterstitialActivity_startActivityForResult_18c464f69310cd11ff8b0e6d2d1808c5(Activity p0, Intent p1, int p2) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Lcom/smaato/soma/interstitial/InterstitialActivity;->startActivityForResult(Landroid/content/Intent;I)V");
                    if (p1 == null) {
                        return;
                    }
                    BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                    SmaatoSOMASDKCameraBridge.activityStartActivityForResult(p0, p1, p2);
                }

                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    BaseView tempBannerView = BannerHandler.this.getParentRef().get();
                    if (tempBannerView != null) {
                        if (msg.what == 101) {
                            ((ViewGroup) tempBannerView.getParent()).removeView(tempBannerView);
                            tempBannerView.clearAnimation();
                            tempBannerView.clearFocus();
                            tempBannerView.destroyDrawingCache();
                            tempBannerView.getBannerState().transitionExpandBanner();
                            BannerAnimator.getInstance().expandViewWithNoAnimation(InterstitialBannerView.this.getCurrentPackage(), tempBannerView);
                            BannerMeasurements.getInstance().didClick();
                            InterstitialBannerView.access$300(InterstitialBannerView.this);
                            try {
                                ExpandedBannerActivity.currentPackageRef = new WeakReference<>(InterstitialBannerView.this.getCurrentPackage());
                                Intent i = new Intent(InterstitialBannerView.this.getActivityContext(), (Class<?>) ExpandedBannerActivity.class);
                                InterstitialBannerView.access$400(InterstitialBannerView.this).setIsOrmmaCloseMsgSent(false);
                                safedk_InterstitialActivity_startActivityForResult_18c464f69310cd11ff8b0e6d2d1808c5((InterstitialActivity) InterstitialBannerView.this.getActivityContext(), i, 1);
                                if (InterstitialBannerView.access$500(InterstitialBannerView.this).isOrmma()) {
                                    SmaatoSOMASDKNetworkBridge.webviewLoadUrl(InterstitialBannerView.access$600(InterstitialBannerView.this).getView(), "javascript:smaato_bridge.legacyExpand();");
                                }
                            } catch (ActivityNotFoundException e) {
                                Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "Please declare com.smaato.soma.ExpandedBannerActivity in your AndroidManifest.xml. android.content.ActivityNotFoundException occured", 0, DebugCategory.ERROR));
                            } catch (Exception e2) {
                                Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "Exception inside Internal Browser", 0, DebugCategory.ERROR));
                            }
                        } else if (msg.what == 102 || msg.what == 107) {
                            if (!InterstitialBannerView.access$700(InterstitialBannerView.this).isOrmmaCloseMsgSent()) {
                                tempBannerView.getBannerState().transitionCloseOrmma();
                                InterstitialBannerView.access$800(InterstitialBannerView.this).setIsOrmmaCloseMsgSent(true);
                                try {
                                    if (InterstitialBannerView.this.getCurrentPackage().getContext() instanceof InterstitialActivity) {
                                        ((InterstitialActivity) InterstitialBannerView.this.getCurrentPackage().getContext()).finishActivity(1);
                                        ((InterstitialActivity) InterstitialBannerView.this.getCurrentPackage().getContext()).finish();
                                    }
                                    if (InterstitialBannerView.this.getCurrentPackage().getContext() instanceof ExpandedBannerActivity) {
                                        ((ExpandedBannerActivity) InterstitialBannerView.this.getCurrentPackage().getContext()).finish();
                                    }
                                    if (InterstitialBannerView.this.getCurrentPackage().isOrmma() && InterstitialBannerView.this.getCurrentPackage().getBrowserContext() != null && !((ExpandedBannerActivity) InterstitialBannerView.access$900(InterstitialBannerView.this).getBrowserContext()).isClosing()) {
                                        Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "ExpandedBannerActivity being finished with handle(Values.MESSAGE_CLOSE)", 1, DebugCategory.DEBUG));
                                        ((ExpandedBannerActivity) InterstitialBannerView.this.getCurrentPackage().getBrowserContext()).finish();
                                        InterstitialBannerView.access$1000(InterstitialBannerView.this).setIsOrmmaCloseMsgSent(true);
                                    }
                                } catch (ActivityNotFoundException e3) {
                                    Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "Please declare com.smaato.soma.ExpandedBannerActivity in your AndroidManifest.xml. ActivityNotFoundException occured", 2, DebugCategory.ERROR));
                                } catch (Exception e4) {
                                    Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "Exception inside Internal Browser", 2, DebugCategory.ERROR));
                                }
                            }
                        } else if (msg.what == 108) {
                            try {
                                String url = InterstitialBannerView.this.getCurrentPackage().getView().getUrl();
                                tempBannerView.getBannerState().transitionCloseNoOrmma();
                                ((ExpandedBannerActivity) InterstitialBannerView.this.getCurrentPackage().getBrowserContext()).finish();
                                ActivityIntentHandler.openBrowserApp(url, InterstitialBannerView.this.getContext());
                            } catch (ActivityNotFoundException e5) {
                                Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "Please declare com.smaato.soma.ExpandedBannerActivity in your AndroidManifest.xml", 2, DebugCategory.ERROR));
                            } catch (Exception e6) {
                                Debugger.showLog(new LogMessage(InterstitialBannerView.TAG, "Exception inside Internal Browser", 2, DebugCategory.ERROR));
                            }
                        }
                    }
                    return null;
                }
            }.execute();
        }
    }
}
