package com.smaato.soma;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.BannerAnimator;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.debug.Debugger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FullScreenBanner extends AbstractAlertView<BaseViewInterface> implements BannerStateListener {
    private AlertDialog.Builder builder;
    private BannerStatus mCurrentBannerStatus;
    private ReceivedBannerInterface mReceivedBanner;

    public FullScreenBanner(Context context) {
        super(context);
        this.mCurrentBannerStatus = BannerStatus.ERROR;
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.FullScreenBanner.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                FullScreenBanner.this.builder = new AlertDialog.Builder(FullScreenBanner.this.getContext());
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.AbstractAlertView
    protected void init() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.FullScreenBanner.2
        });
        AdSettings adSettings = null;
        if (this.mAlertContent != 0) {
            adSettings = ((BaseViewInterface) this.mAlertContent).getAdSettings();
        }
        this.mAlertContent = new FullScreenView(this, getContext());
        ((BaseViewInterface) this.mAlertContent).addAdListener(createAdListener());
        ((BaseViewInterface) this.mAlertContent).setBannerStateListener(this);
        if (adSettings != null) {
            ((BaseViewInterface) this.mAlertContent).setAdSettings(adSettings);
        }
        ((BaseViewInterface) this.mAlertContent).getAdSettings().setAdType(AdType.IMAGE);
        ((BaseViewInterface) this.mAlertContent).getAdSettings().setAdDimension(AdDimension.MEDIUMRECTANGLE);
    }

    public void setBackgroundColor(final int color) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.FullScreenBanner.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                ((BaseViewInterface) FullScreenBanner.this.mAlertContent).setBackgroundColor(color);
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.AbstractAlertView
    protected AdListenerInterface createAdListener() {
        return new AdListenerImpl();
    }

    @Override // com.smaato.soma.AbstractAlertView
    public void dismiss() {
        super.dismiss();
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.FullScreenBanner.4
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (((BaseView) FullScreenBanner.this.mAlertContent).getParent() != null) {
                    ((ViewGroup) ((BaseView) FullScreenBanner.this.mAlertContent).getParent()).removeView((BaseView) FullScreenBanner.this.mAlertContent);
                    return null;
                }
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillOpenLandingPage(BaseView sender) {
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillCloseLandingPage(BaseView sender) {
        dismiss();
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class AdListenerImpl implements AdListenerInterface {
        private AdListenerImpl() {
        }

        @Override // com.smaato.soma.AdListenerInterface
        public final void onReceiveAd(AdDownloaderInterface sender, ReceivedBannerInterface receivedBanner) {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.FullScreenBanner.AdListenerImpl.1
            });
            if (receivedBanner.getStatus() == BannerStatus.ERROR) {
                FullScreenBanner.this.mCurrentBannerStatus = receivedBanner.getStatus();
                FullScreenBanner.this.mReceivedBanner = null;
            } else {
                FullScreenBanner.this.mCurrentBannerStatus = receivedBanner.getStatus();
                FullScreenBanner.this.mReceivedBanner = receivedBanner;
            }
        }
    }

    @Deprecated
    public class FullScreenView extends BaseView {
        final /* synthetic */ FullScreenBanner this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        protected FullScreenView(FullScreenBanner this$0, Context context) {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        protected FullScreenView(FullScreenBanner this$0, Context context, AttributeSet attrs) {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, attrs, startTimeStats);
            startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        protected FullScreenView(FullScreenBanner this$0, Context context, AttributeSet attrs, int defStyle) {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;I)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, attrs, defStyle, startTimeStats);
            startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        }

        @Override // com.smaato.soma.BaseView
        public Handler getBannerAnimatorHandler() {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;->getBannerAnimatorHandler()Landroid/os/Handler;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/FullScreenBanner$FullScreenView;->getBannerAnimatorHandler()Landroid/os/Handler;");
            Handler handlerSafedk_FullScreenBanner$FullScreenView_getBannerAnimatorHandler_3f12489b25bbfbd9bb7b8b62dc26e561 = safedk_FullScreenBanner$FullScreenView_getBannerAnimatorHandler_3f12489b25bbfbd9bb7b8b62dc26e561();
            startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner$FullScreenView;->getBannerAnimatorHandler()Landroid/os/Handler;");
            return handlerSafedk_FullScreenBanner$FullScreenView_getBannerAnimatorHandler_3f12489b25bbfbd9bb7b8b62dc26e561;
        }

        @Override // com.smaato.soma.BaseView
        protected void isBannerIdle() {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;->isBannerIdle()V");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                super.isBannerIdle();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/FullScreenBanner$FullScreenView;->isBannerIdle()V");
            safedk_FullScreenBanner$FullScreenView_isBannerIdle_460c612edaace078e4f57561c1477488();
            startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner$FullScreenView;->isBannerIdle()V");
        }

        @Override // com.smaato.soma.BaseView, android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.smaato")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private FullScreenView(FullScreenBanner p1, Context p2, AttributeSet p3, int p4, StartTimeStats p5) {
            super(p2, p3, p4);
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;I)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
                this.this$0 = p1;
                super(p2, p3, p4);
            } else {
                this.this$0 = p1;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private FullScreenView(FullScreenBanner p1, Context p2, AttributeSet p3, StartTimeStats p4) {
            super(p2, p3);
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
                this.this$0 = p1;
                super(p2, p3);
            } else {
                this.this$0 = p1;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private FullScreenView(FullScreenBanner p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/FullScreenBanner$FullScreenView;-><init>(Lcom/smaato/soma/FullScreenBanner;Landroid/content/Context;)V")) {
                this.this$0 = p1;
                super(p2);
            } else {
                this.this$0 = p1;
            }
        }

        protected void safedk_FullScreenBanner$FullScreenView_isBannerIdle_460c612edaace078e4f57561c1477488() {
            if (this.this$0.mCurrentBannerStatus != BannerStatus.ERROR && this.this$0.mReceivedBanner != null && this.this$0.getAlertDialog() == null) {
                super.isBannerIdle();
                this.this$0.builder = new AlertDialog.Builder(getContext());
                this.this$0.builder.setCancelable(false);
                this.this$0.builder.setView((FullScreenView) this.this$0.mAlertContent);
                this.this$0.builder.setNegativeButton("Skip", new DialogInterface.OnClickListener() { // from class: com.smaato.soma.FullScreenBanner.FullScreenView.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int id) {
                        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.FullScreenBanner.FullScreenView.1.1
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Void process() throws Exception {
                                if (FullScreenView.this.this$0.mAlertBannerStateListener != null) {
                                    FullScreenView.this.this$0.mAlertBannerStateListener.onWillCancelAlert();
                                }
                                FullScreenView.this.this$0.dismiss();
                                return null;
                            }
                        }.execute();
                    }
                });
                if (this.this$0.mReceivedBanner.getAdType() != null && this.this$0.mReceivedBanner.getAdType() == AdType.IMAGE) {
                    this.this$0.builder.setPositiveButton("More Info", new DialogInterface.OnClickListener() { // from class: com.smaato.soma.FullScreenBanner.FullScreenView.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(final DialogInterface dialog, int id) {
                            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.FullScreenBanner.FullScreenView.2.1
                                @Override // com.smaato.soma.CrashReportTemplate
                                public Void process() throws Exception {
                                    if (FullScreenView.this.this$0.mAlertBannerStateListener != null) {
                                        FullScreenView.this.this$0.mAlertBannerStateListener.onWillLeaveActivity();
                                    }
                                    ActivityIntentHandler.openBrowserApp(FullScreenView.this.this$0.mReceivedBanner.getClickUrl(), FullScreenView.this.getContext());
                                    dialog.dismiss();
                                    return null;
                                }
                            }.execute();
                        }
                    });
                }
                if (this.this$0.mAlertBannerStateListener != null) {
                    this.this$0.mAlertBannerStateListener.onWillShowBanner();
                }
                this.this$0.setAlertDialog(this.this$0.builder.show());
                registerImpression();
                this.this$0.mCurrentBannerStatus = BannerStatus.ERROR;
            }
        }

        public Handler safedk_FullScreenBanner$FullScreenView_getBannerAnimatorHandler_3f12489b25bbfbd9bb7b8b62dc26e561() {
            if (this.handler == null) {
                setBannerAnimatorHandler(new BannerHandler(this));
            }
            return this.handler;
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
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.FullScreenBanner.FullScreenView.BannerHandler.1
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
                                BannerAnimator.getInstance().expandViewWithNoAnimation(FullScreenView.this.getCurrentPackage(), tempBannerView);
                                FullScreenView.this.openInternalBrowser();
                            } else if (msg.what == 102 || msg.what == 107) {
                                tempBannerView.getBannerState().transitionCloseNoOrmma();
                            }
                        }
                        return null;
                    }
                }.execute();
            }
        }
    }
}
