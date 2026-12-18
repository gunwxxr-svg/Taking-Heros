package com.smaato.soma.toaster;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ExpandedBannerActivity;
import com.smaato.soma.ToasterBanner;
import com.smaato.soma.bannerutilities.AbstractBannerPackage;
import com.smaato.soma.bannerutilities.BannerAnimator;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class ToasterLayout extends BaseView {
    private static final String TAG = "Toaster_Layout";
    ToasterBanner mToasterBanner;

    /* JADX WARN: Illegal instructions before constructor call */
    public ToasterLayout(Context mContext, ToasterBanner toasterBanner) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;-><init>(Landroid/content/Context;Lcom/smaato/soma/ToasterBanner;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(mContext, toasterBanner, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;-><init>(Landroid/content/Context;Lcom/smaato/soma/ToasterBanner;)V");
    }

    static /* synthetic */ AbstractBannerPackage access$100(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$100(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$100(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$100(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ void access$200(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$200(Lcom/smaato/soma/toaster/ToasterLayout;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$200(Lcom/smaato/soma/toaster/ToasterLayout;)V");
            x0.openInternalBrowser();
            startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$200(Lcom/smaato/soma/toaster/ToasterLayout;)V");
        }
    }

    static /* synthetic */ AbstractBannerPackage access$300(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$300(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$300(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$300(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ void access$400(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$400(Lcom/smaato/soma/toaster/ToasterLayout;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$400(Lcom/smaato/soma/toaster/ToasterLayout;)V");
            x0.closeInternalBrowser();
            startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$400(Lcom/smaato/soma/toaster/ToasterLayout;)V");
        }
    }

    static /* synthetic */ AbstractBannerPackage access$500(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$500(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$500(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$500(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ AbstractBannerPackage access$600(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$600(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$600(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        AbstractBannerPackage abstractBannerPackage = x0.mCurrentPackage;
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$600(Lcom/smaato/soma/toaster/ToasterLayout;)Lcom/smaato/soma/bannerutilities/AbstractBannerPackage;");
        return abstractBannerPackage;
    }

    static /* synthetic */ void access$700(ToasterLayout x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->access$700(Lcom/smaato/soma/toaster/ToasterLayout;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->access$700(Lcom/smaato/soma/toaster/ToasterLayout;)V");
            x0.closeInternalBrowser();
            startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->access$700(Lcom/smaato/soma/toaster/ToasterLayout;)V");
        }
    }

    @Override // com.smaato.soma.BaseView
    public Handler getBannerAnimatorHandler() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->getBannerAnimatorHandler()Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->getBannerAnimatorHandler()Landroid/os/Handler;");
        Handler handlerSafedk_ToasterLayout_getBannerAnimatorHandler_765aa0a21edc0c71791aab191d73051c = safedk_ToasterLayout_getBannerAnimatorHandler_765aa0a21edc0c71791aab191d73051c();
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->getBannerAnimatorHandler()Landroid/os/Handler;");
        return handlerSafedk_ToasterLayout_getBannerAnimatorHandler_765aa0a21edc0c71791aab191d73051c;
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
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onWindowFocusChanged(hasWindowFocus);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->onWindowFocusChanged(Z)V");
        safedk_ToasterLayout_onWindowFocusChanged_7a8bf09c1103a524e47c47b9535f270b(hasWindowFocus);
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->onWindowFocusChanged(Z)V");
    }

    @Override // com.smaato.soma.BaseView
    public boolean switchViews() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;->switchViews()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.switchViews();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/ToasterLayout;->switchViews()Z");
        boolean zSafedk_ToasterLayout_switchViews_a284e3b9a7fd285ed7f76718c0b90961 = safedk_ToasterLayout_switchViews_a284e3b9a7fd285ed7f76718c0b90961();
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/ToasterLayout;->switchViews()Z");
        return zSafedk_ToasterLayout_switchViews_a284e3b9a7fd285ed7f76718c0b90961;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ToasterLayout(Context p1, ToasterBanner p2, StartTimeStats p3) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/ToasterLayout;-><init>(Landroid/content/Context;Lcom/smaato/soma/ToasterBanner;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/toaster/ToasterLayout;-><init>(Landroid/content/Context;Lcom/smaato/soma/ToasterBanner;)V")) {
        } else {
            super(p1);
            this.mToasterBanner = p2;
        }
    }

    public Handler safedk_ToasterLayout_getBannerAnimatorHandler_765aa0a21edc0c71791aab191d73051c() {
        if (this.handler == null) {
            setBannerAnimatorHandler(new BannerHandler(this));
        }
        return this.handler;
    }

    public boolean safedk_ToasterLayout_switchViews_a284e3b9a7fd285ed7f76718c0b90961() {
        boolean result = super.switchViews();
        this.mToasterBanner.appear();
        return result;
    }

    public void safedk_ToasterLayout_onWindowFocusChanged_7a8bf09c1103a524e47c47b9535f270b(final boolean p0) {
        super.onWindowFocusChanged(p0);
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.toaster.ToasterLayout.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (p0) {
                    DeviceDataCollector.getInstance().doGoogleAdvertisingId();
                    return null;
                }
                return null;
            }
        }.execute();
    }

    /* JADX INFO: loaded from: classes2.dex */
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
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.toaster.ToasterLayout.BannerHandler.1
            });
            super.handleMessage(msg);
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.toaster.ToasterLayout.BannerHandler.2
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    BaseView tempBannerView = BannerHandler.this.getParentRef().get();
                    if (tempBannerView != null) {
                        Debugger.showLog(new LogMessage(ToasterLayout.TAG, "handleMessage() with" + msg.what, 1, DebugCategory.DEBUG));
                        if (msg.what == 101) {
                            tempBannerView.getBannerState().transitionExpandBanner();
                            BannerAnimator.getInstance().expandViewWithNoAnimation(ToasterLayout.this.getCurrentPackage(), tempBannerView);
                            ToasterLayout.this.mToasterBanner.disappear();
                            ToasterLayout.access$100(ToasterLayout.this).setIsOrmmaCloseMsgSent(false);
                            ToasterLayout.access$200(ToasterLayout.this);
                        } else if (msg.what == 107) {
                            try {
                                BannerAnimator.getInstance().setGooglePlayBanner(true);
                                if (!ToasterLayout.access$300(ToasterLayout.this).isOrmmaCloseMsgSent()) {
                                    tempBannerView.getBannerState().transitionCloseOrmma();
                                } else {
                                    tempBannerView.getBannerState().transitionCloseNoOrmma();
                                }
                                ToasterLayout.access$400(ToasterLayout.this);
                                ToasterLayout.access$500(ToasterLayout.this).setIsOrmmaCloseMsgSent(true);
                            } catch (Exception e) {
                            }
                        } else if (msg.what == 102) {
                            if (!ToasterLayout.access$600(ToasterLayout.this).isOrmmaCloseMsgSent()) {
                                tempBannerView.getBannerState().transitionCloseOrmma();
                            } else {
                                tempBannerView.getBannerState().transitionCloseNoOrmma();
                            }
                            ToasterLayout.access$700(ToasterLayout.this);
                        } else if (msg.what == 108) {
                            try {
                                String url = ToasterLayout.this.getCurrentPackage().getView().getUrl();
                                tempBannerView.getBannerState().transitionCloseNoOrmma();
                                ((ExpandedBannerActivity) ToasterLayout.this.getCurrentPackage().getBrowserContext()).finish();
                                ActivityIntentHandler.openBrowserApp(url, ToasterLayout.this.getContext());
                            } catch (ActivityNotFoundException e2) {
                                Debugger.showLog(new LogMessage(ToasterLayout.TAG, "Please declare com.smaato.soma.ExpandedBannerActivity in your AndroidManifest.xml", 0, DebugCategory.ERROR));
                            } catch (Exception e3) {
                                Debugger.showLog(new LogMessage(ToasterLayout.TAG, "Exception inside Internal Browser", 0, DebugCategory.ERROR));
                            }
                        }
                    }
                    return null;
                }
            }.execute();
        }
    }
}
