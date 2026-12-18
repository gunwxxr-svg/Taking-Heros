package com.smaato.soma;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.internal.utilities.Controller;
import com.smaato.soma.internal.utilities.Converter;
import com.smaato.soma.toaster.CloseButtonView;
import com.smaato.soma.toaster.ToasterLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ToasterBanner extends RelativeLayout implements BaseViewInterface {
    private CloseButtonView mCloseButton;
    private Context mContext;
    private final View mParentView;
    private boolean mScalingEnabled;
    private ToasterLayout mToasterLayout;

    /* JADX WARN: Illegal instructions before constructor call */
    public ToasterBanner(Context context, View mParentView) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;-><init>(Landroid/content/Context;Landroid/view/View;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, mParentView, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;-><init>(Landroid/content/Context;Landroid/view/View;)V");
    }

    static /* synthetic */ void access$000(ToasterBanner x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->access$000(Lcom/smaato/soma/ToasterBanner;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->access$000(Lcom/smaato/soma/ToasterBanner;)V");
            x0.init();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->access$000(Lcom/smaato/soma/ToasterBanner;)V");
        }
    }

    static /* synthetic */ ToasterLayout access$100(ToasterBanner x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->access$100(Lcom/smaato/soma/ToasterBanner;)Lcom/smaato/soma/toaster/ToasterLayout;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (ToasterLayout) DexBridge.generateEmptyObject("Lcom/smaato/soma/toaster/ToasterLayout;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->access$100(Lcom/smaato/soma/ToasterBanner;)Lcom/smaato/soma/toaster/ToasterLayout;");
        ToasterLayout toasterLayout = x0.mToasterLayout;
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->access$100(Lcom/smaato/soma/ToasterBanner;)Lcom/smaato/soma/toaster/ToasterLayout;");
        return toasterLayout;
    }

    static /* synthetic */ CloseButtonView access$200(ToasterBanner x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->access$200(Lcom/smaato/soma/ToasterBanner;)Lcom/smaato/soma/toaster/CloseButtonView;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (CloseButtonView) DexBridge.generateEmptyObject("Lcom/smaato/soma/toaster/CloseButtonView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->access$200(Lcom/smaato/soma/ToasterBanner;)Lcom/smaato/soma/toaster/CloseButtonView;");
        CloseButtonView closeButtonView = x0.mCloseButton;
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->access$200(Lcom/smaato/soma/ToasterBanner;)Lcom/smaato/soma/toaster/CloseButtonView;");
        return closeButtonView;
    }

    static /* synthetic */ View access$300(ToasterBanner x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->access$300(Lcom/smaato/soma/ToasterBanner;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->access$300(Lcom/smaato/soma/ToasterBanner;)Landroid/view/View;");
        View view = x0.mParentView;
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->access$300(Lcom/smaato/soma/ToasterBanner;)Landroid/view/View;");
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->init()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->init()V");
            safedk_ToasterBanner_init_0aa16bb63d44d19cdd0e52624fedef00();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->init()V");
        }
    }

    @Override // com.smaato.soma.StandardPublisherMethods
    public void addAdListener(AdListenerInterface adListener) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
            safedk_ToasterBanner_addAdListener_697382347dfca36217a9d1f86c6ada43(adListener);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
        }
    }

    public void appear() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->appear()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->appear()V");
            safedk_ToasterBanner_appear_f7dd7581f635e1552820eb4426d45899();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->appear()V");
        }
    }

    @Override // com.smaato.soma.BaseInterface
    public void asyncLoadNewBanner() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->asyncLoadNewBanner()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->asyncLoadNewBanner()V");
            safedk_ToasterBanner_asyncLoadNewBanner_240023f5250016ecd53626cad6473d69();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->asyncLoadNewBanner()V");
        }
    }

    public void disappear() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->disappear()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->disappear()V");
            safedk_ToasterBanner_disappear_2f5bda30f69cfef38b42fd62f7811c86();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->disappear()V");
        }
    }

    public void disappearAndDestroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->disappearAndDestroy()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->disappearAndDestroy()V");
            safedk_ToasterBanner_disappearAndDestroy_63efe8e216b637dd0e71873414dcfd9d();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->disappearAndDestroy()V");
        }
    }

    @Override // com.smaato.soma.BaseInterface
    public AdSettings getAdSettings() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        AdSettings adSettingsSafedk_ToasterBanner_getAdSettings_1c0e151e3493d2bf37613ab276fa1bd0 = safedk_ToasterBanner_getAdSettings_1c0e151e3493d2bf37613ab276fa1bd0();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        return adSettingsSafedk_ToasterBanner_getAdSettings_1c0e151e3493d2bf37613ab276fa1bd0;
    }

    @Override // com.smaato.soma.BaseViewInterface
    public int getBackgroundColor() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->getBackgroundColor()I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->getBackgroundColor()I");
        int iSafedk_ToasterBanner_getBackgroundColor_53f5680df730c8cec8233c04e2b4cd30 = safedk_ToasterBanner_getBackgroundColor_53f5680df730c8cec8233c04e2b4cd30();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->getBackgroundColor()I");
        return iSafedk_ToasterBanner_getBackgroundColor_53f5680df730c8cec8233c04e2b4cd30;
    }

    @Override // com.smaato.soma.BaseInterface
    public UserSettings getUserSettings() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        UserSettings userSettingsSafedk_ToasterBanner_getUserSettings_8c78b0234dbcafac475cca909211340a = safedk_ToasterBanner_getUserSettings_8c78b0234dbcafac475cca909211340a();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        return userSettingsSafedk_ToasterBanner_getUserSettings_8c78b0234dbcafac475cca909211340a;
    }

    @Override // com.smaato.soma.BaseInterface
    public boolean isLocationUpdateEnabled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->isLocationUpdateEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->isLocationUpdateEnabled()Z");
        boolean zSafedk_ToasterBanner_isLocationUpdateEnabled_99e22b141fbd85a738721279fc5a1dc4 = safedk_ToasterBanner_isLocationUpdateEnabled_99e22b141fbd85a738721279fc5a1dc4();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->isLocationUpdateEnabled()Z");
        return zSafedk_ToasterBanner_isLocationUpdateEnabled_99e22b141fbd85a738721279fc5a1dc4;
    }

    @Override // com.smaato.soma.BaseViewInterface
    public final boolean isScalingEnabled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->isScalingEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->isScalingEnabled()Z");
        boolean zSafedk_ToasterBanner_isScalingEnabled_8450d99595ddf681c6f639ccc7ab88b9 = safedk_ToasterBanner_isScalingEnabled_8450d99595ddf681c6f639ccc7ab88b9();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->isScalingEnabled()Z");
        return zSafedk_ToasterBanner_isScalingEnabled_8450d99595ddf681c6f639ccc7ab88b9;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.smaato.soma.StandardPublisherMethods
    public boolean removeAdListener(AdListenerInterface adListener) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->removeAdListener(Lcom/smaato/soma/AdListenerInterface;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->removeAdListener(Lcom/smaato/soma/AdListenerInterface;)Z");
        boolean zSafedk_ToasterBanner_removeAdListener_f77ecbdb8215b6c14f9c97bb72c17132 = safedk_ToasterBanner_removeAdListener_f77ecbdb8215b6c14f9c97bb72c17132(adListener);
        startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->removeAdListener(Lcom/smaato/soma/AdListenerInterface;)Z");
        return zSafedk_ToasterBanner_removeAdListener_f77ecbdb8215b6c14f9c97bb72c17132;
    }

    @Override // com.smaato.soma.BaseInterface
    public void setAdSettings(AdSettings adSettings) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->setAdSettings(Lcom/smaato/soma/AdSettings;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->setAdSettings(Lcom/smaato/soma/AdSettings;)V");
            safedk_ToasterBanner_setAdSettings_9560bd0e2276381600544d6406f64eb3(adSettings);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->setAdSettings(Lcom/smaato/soma/AdSettings;)V");
        }
    }

    @Override // com.smaato.soma.BaseViewInterface
    public void setBannerStateListener(BannerStateListener listener) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
            safedk_ToasterBanner_setBannerStateListener_895c45d735a974afa171bf783db3b56e(listener);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
        }
    }

    public void setContext(Context context) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->setContext(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->setContext(Landroid/content/Context;)V");
            safedk_ToasterBanner_setContext_a226b413e13bf0002cfbf25b52247a90(context);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->setContext(Landroid/content/Context;)V");
        }
    }

    @Override // com.smaato.soma.BaseInterface
    public void setLocationUpdateEnabled(boolean updateEnabled) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->setLocationUpdateEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->setLocationUpdateEnabled(Z)V");
            safedk_ToasterBanner_setLocationUpdateEnabled_911f9a0ed7b33578c26b27094f4803a0(updateEnabled);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->setLocationUpdateEnabled(Z)V");
        }
    }

    @Override // com.smaato.soma.BaseViewInterface
    public final void setScalingEnabled(boolean scalingEnabled) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->setScalingEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->setScalingEnabled(Z)V");
            safedk_ToasterBanner_setScalingEnabled_d496f3f1bff2f6b290bb01402fa8f951(scalingEnabled);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->setScalingEnabled(Z)V");
        }
    }

    @Override // com.smaato.soma.BaseInterface
    public void setUserSettings(UserSettings userSettings) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;->setUserSettings(Lcom/smaato/soma/internal/requests/settings/UserSettings;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ToasterBanner;->setUserSettings(Lcom/smaato/soma/internal/requests/settings/UserSettings;)V");
            safedk_ToasterBanner_setUserSettings_d3724c46a11fbb13bc9dff9b05fbd900(userSettings);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ToasterBanner;->setUserSettings(Lcom/smaato/soma/internal/requests/settings/UserSettings;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ToasterBanner(Context p1, View p2, StartTimeStats p3) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ToasterBanner;-><init>(Landroid/content/Context;Landroid/view/View;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/ToasterBanner;-><init>(Landroid/content/Context;Landroid/view/View;)V")) {
            return;
        }
        super(p1);
        this.mContext = p1;
        this.mParentView = p2;
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.access$000(ToasterBanner.this);
                return null;
            }
        }.execute();
    }

    public void safedk_ToasterBanner_setContext_a226b413e13bf0002cfbf25b52247a90(Context p0) {
        this.mContext = p0;
    }

    private void safedk_ToasterBanner_init_0aa16bb63d44d19cdd0e52624fedef00() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.ToasterBanner.2
        });
        removeAllViews();
        this.mCloseButton = new CloseButtonView(this.mContext);
        this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.ToasterBanner.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.3.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        ToasterBanner.this.disappear();
                        return null;
                    }
                }.execute();
            }
        });
        UserSettings t = null;
        AdSettings t1 = null;
        if (this.mToasterLayout != null) {
            t = this.mToasterLayout.getUserSettings();
            t1 = this.mToasterLayout.getAdSettings();
        }
        this.mToasterLayout = new ToasterLayout(this.mContext, this);
        if (t1 != null && t != null) {
            this.mToasterLayout.setAdSettings(t1);
            this.mToasterLayout.setUserSettings(t);
        }
        setBackgroundColor(0);
        this.mCloseButton.setVisibility(8);
        this.mToasterLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, Converter.getInstance().getMinimalHeight(getContext())));
        setLayoutParams(new RelativeLayout.LayoutParams(-1, Converter.getInstance().getMinimalHeight(getContext()) + 20));
        CloseButtonView closeButtonView = this.mCloseButton;
        if (closeButtonView != null) {
            addView(closeButtonView);
        }
        ToasterLayout toasterLayout = this.mToasterLayout;
        if (toasterLayout != null) {
            addView(toasterLayout);
        }
        this.mCloseButton.bringToFront();
        if (this.mParentView != null && getParent() == null) {
            ViewGroup viewGroup = (ViewGroup) this.mParentView;
            if (this != null) {
                viewGroup.addView(this);
            }
        }
    }

    public void safedk_ToasterBanner_addAdListener_697382347dfca36217a9d1f86c6ada43(final AdListenerInterface p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.4
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.access$100(ToasterBanner.this).addAdListener(p0);
                return null;
            }
        }.execute();
    }

    public boolean safedk_ToasterBanner_removeAdListener_f77ecbdb8215b6c14f9c97bb72c17132(final AdListenerInterface p0) {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.ToasterBanner.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                return Boolean.valueOf(ToasterBanner.access$100(ToasterBanner.this).removeAdListener(p0));
            }
        }.execute().booleanValue();
    }

    public void safedk_ToasterBanner_setLocationUpdateEnabled_911f9a0ed7b33578c26b27094f4803a0(final boolean p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.6
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.access$100(ToasterBanner.this).setLocationUpdateEnabled(p0);
                return null;
            }
        }.execute();
    }

    public boolean safedk_ToasterBanner_isLocationUpdateEnabled_99e22b141fbd85a738721279fc5a1dc4() {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.ToasterBanner.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                return Boolean.valueOf(ToasterBanner.access$100(ToasterBanner.this).isLocationUpdateEnabled());
            }
        }.execute().booleanValue();
    }

    public UserSettings safedk_ToasterBanner_getUserSettings_8c78b0234dbcafac475cca909211340a() {
        return new CrashReportTemplate<UserSettings>() { // from class: com.smaato.soma.ToasterBanner.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public UserSettings process() throws Exception {
                return ToasterBanner.access$100(ToasterBanner.this).getUserSettings();
            }
        }.execute();
    }

    public void safedk_ToasterBanner_setUserSettings_d3724c46a11fbb13bc9dff9b05fbd900(final UserSettings p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.9
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.access$100(ToasterBanner.this).setUserSettings(p0);
                return null;
            }
        }.execute();
    }

    public int safedk_ToasterBanner_getBackgroundColor_53f5680df730c8cec8233c04e2b4cd30() {
        return new CrashReportTemplate<Integer>() { // from class: com.smaato.soma.ToasterBanner.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Integer process() throws Exception {
                return Integer.valueOf(ToasterBanner.access$100(ToasterBanner.this).getBackgroundColor());
            }
        }.execute().intValue();
    }

    public void safedk_ToasterBanner_setBannerStateListener_895c45d735a974afa171bf783db3b56e(final BannerStateListener p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.11
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.access$100(ToasterBanner.this).setBannerStateListener(p0);
                return null;
            }
        }.execute();
    }

    public AdSettings safedk_ToasterBanner_getAdSettings_1c0e151e3493d2bf37613ab276fa1bd0() {
        return new CrashReportTemplate<AdSettings>() { // from class: com.smaato.soma.ToasterBanner.12
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public AdSettings process() throws Exception {
                return ToasterBanner.access$100(ToasterBanner.this).getAdSettings();
            }
        }.execute();
    }

    public void safedk_ToasterBanner_setAdSettings_9560bd0e2276381600544d6406f64eb3(final AdSettings p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.13
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.access$100(ToasterBanner.this).setAdSettings(p0);
                return null;
            }
        }.execute();
    }

    public void safedk_ToasterBanner_disappearAndDestroy_63efe8e216b637dd0e71873414dcfd9d() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.14
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ToasterBanner.this.disappear();
                try {
                    ToasterBanner.this.removeAllViews();
                    ToasterBanner.this.addAdListener(null);
                    ToasterBanner.this.setContext(null);
                } catch (Exception e) {
                }
                return null;
            }
        }.execute();
    }

    public void safedk_ToasterBanner_asyncLoadNewBanner_240023f5250016ecd53626cad6473d69() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.15
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (Controller.getInstance().isShouldInit()) {
                    ToasterBanner.access$000(ToasterBanner.this);
                    Controller.getInstance().sdkInitSuccess();
                }
                ToasterBanner.this.disappear();
                ToasterBanner.access$100(ToasterBanner.this).asyncLoadNewBanner();
                System.gc();
                return null;
            }
        }.execute();
    }

    /* JADX INFO: renamed from: com.smaato.soma.ToasterBanner$17, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass17 extends CrashReportTemplate<Void> {
        AnonymousClass17() {
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            ((RelativeLayout.LayoutParams) ToasterBanner.access$100(ToasterBanner.this).getLayoutParams()).addRule(12);
            ToasterBanner.access$100(ToasterBanner.this).requestLayout();
            ToasterBanner.this.setVisibility(0);
            ToasterBanner.access$100(ToasterBanner.this).setVisibility(0);
            ToasterBanner.access$200(ToasterBanner.this).setVisibility(0);
            DisplayMetrics dm = new DisplayMetrics();
            ((WindowManager) ToasterBanner.this.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(dm);
            int statusBarOffset = dm.heightPixels - ToasterBanner.access$300(ToasterBanner.this).getMeasuredHeight();
            int[] originalPos = new int[2];
            ToasterBanner.this.getLocationOnScreen(originalPos);
            final int yDest = (dm.heightPixels - ToasterBanner.this.getMeasuredHeight()) - statusBarOffset;
            ObjectAnimator pullUp = ObjectAnimator.ofFloat(ToasterBanner.this, "translationY", ToasterBanner.access$300(ToasterBanner.this).getMeasuredHeight(), yDest - 20);
            pullUp.setDuration(300L);
            pullUp.start();
            pullUp.addListener(new Animator.AnimatorListener() { // from class: com.smaato.soma.ToasterBanner.17.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.17.1.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            ObjectAnimator pullUp2 = ObjectAnimator.ofFloat(ToasterBanner.this, "translationY", yDest - 20, yDest);
                            pullUp2.setDuration(100L);
                            pullUp2.start();
                            return null;
                        }
                    }.execute();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                }
            });
            return null;
        }
    }

    public void safedk_ToasterBanner_appear_f7dd7581f635e1552820eb4426d45899() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.ToasterBanner.16
        });
        new AnonymousClass17().execute();
    }

    /* JADX INFO: renamed from: com.smaato.soma.ToasterBanner$19, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass19 extends CrashReportTemplate<Void> {
        AnonymousClass19() {
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            try {
                DisplayMetrics dm = new DisplayMetrics();
                ((WindowManager) ToasterBanner.this.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(dm);
                int statusBarOffset = dm.heightPixels - ToasterBanner.access$300(ToasterBanner.this).getMeasuredHeight();
                int[] originalPos = new int[2];
                ToasterBanner.this.getLocationOnScreen(originalPos);
                int yDest = (dm.heightPixels - ToasterBanner.this.getMeasuredHeight()) - statusBarOffset;
                if (originalPos[1] < dm.heightPixels) {
                    ObjectAnimator pullUp = ObjectAnimator.ofFloat(ToasterBanner.this, "translationY", yDest, ToasterBanner.access$300(ToasterBanner.this).getMeasuredHeight());
                    pullUp.setDuration(300L);
                    pullUp.addListener(new Animator.AnimatorListener() { // from class: com.smaato.soma.ToasterBanner.19.1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animation) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animation) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ToasterBanner.19.1.1
                                @Override // com.smaato.soma.CrashReportTemplate
                                public Void process() throws Exception {
                                    ToasterBanner.this.setVisibility(8);
                                    ToasterBanner.access$100(ToasterBanner.this).setVisibility(8);
                                    ToasterBanner.access$200(ToasterBanner.this).setVisibility(8);
                                    return null;
                                }
                            }.execute();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animation) {
                        }
                    });
                    pullUp.start();
                    return null;
                }
                return null;
            } catch (Exception e) {
                return null;
            }
        }
    }

    public void safedk_ToasterBanner_disappear_2f5bda30f69cfef38b42fd62f7811c86() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.ToasterBanner.18
        });
        new AnonymousClass19().execute();
    }

    public boolean safedk_ToasterBanner_isScalingEnabled_8450d99595ddf681c6f639ccc7ab88b9() {
        return this.mScalingEnabled;
    }

    public void safedk_ToasterBanner_setScalingEnabled_d496f3f1bff2f6b290bb01402fa8f951(boolean p0) {
        this.mScalingEnabled = p0;
    }
}
