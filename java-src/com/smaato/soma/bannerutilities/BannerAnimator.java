package com.smaato.soma.bannerutilities;

import android.R;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.BannerStateListener;
import com.smaato.soma.BannerView;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ExpandController;
import com.smaato.soma.ExpandedBannerActivity;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.interstitial.InterstitialBannerView;
import com.smaato.soma.toaster.CloseButtonView;
import com.smaato.soma.toaster.ToasterLayout;

/* JADX INFO: loaded from: classes2.dex */
public class BannerAnimator {
    private static BannerAnimator instance;
    private CloseButtonView mCloseButton;
    private final String TAG = "BannerAnimator";
    private final int ANIMATION_DURATION = 250;
    private boolean isUnity = false;
    private boolean googlePlayBanner = false;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/bannerutilities/BannerAnimator;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/bannerutilities/BannerAnimator;-><clinit>()V");
            safedk_BannerAnimator_clinit_cf3a9d5a172bdbb2d88efb2df44594d3();
            startTimeStats.stopMeasure("Lcom/smaato/soma/bannerutilities/BannerAnimator;-><clinit>()V");
        }
    }

    static void safedk_BannerAnimator_clinit_cf3a9d5a172bdbb2d88efb2df44594d3() {
        instance = null;
    }

    protected BannerAnimator() {
    }

    public static synchronized BannerAnimator getInstance() {
        if (instance == null) {
            instance = new BannerAnimator();
        }
        return instance;
    }

    public final void expandViewWithNoAnimation(final AbstractBannerPackage currentPackage, final BaseView bannerView) {
        WebView temp;
        ExpandController.getInstance().setLastExpandTimeStamp(System.currentTimeMillis());
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.1
        });
        if (bannerView == null || currentPackage == null) {
            Debugger.showLog(new LogMessage("BannerAnimator", "Unable to expand the view ...", 1, DebugCategory.WARNING));
            return;
        }
        BannerStateListener mStateListenerReference = bannerView.getBannerStateListener();
        if (mStateListenerReference != null) {
            mStateListenerReference.onWillOpenLandingPage(bannerView);
        }
        View rootView = bannerView.getRootView();
        Debugger.showLog(new LogMessage("BannerAnimator", "RootViewName: " + rootView.getClass().getCanonicalName(), 1, DebugCategory.DEBUG));
        if ((rootView.findViewById(R.id.content) != null || (bannerView instanceof InterstitialBannerView)) && currentPackage != null && (temp = currentPackage.getView()) != null) {
            synchronized (temp) {
                temp.bringToFront();
                temp.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                temp.setOnKeyListener(new View.OnKeyListener() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.2
                    @Override // android.view.View.OnKeyListener
                    public boolean onKey(final View v, final int keyCode, final KeyEvent event) {
                        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.2.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Boolean process() throws Exception {
                                if (v == null) {
                                    return false;
                                }
                                if (keyCode == 4 && event.getAction() == 1 && currentPackage != null) {
                                    Debugger.showLog(new LogMessage("BannerAnimator", "Back pressed", 1, DebugCategory.DEBUG));
                                    Message msg = bannerView.getBannerAnimatorHandler().obtainMessage(102);
                                    bannerView.getBannerAnimatorHandler().sendMessage(msg);
                                    BannerAnimator.this.closeView(currentPackage, bannerView);
                                    return true;
                                }
                                return false;
                            }
                        }.execute().booleanValue();
                    }
                });
                new AnonymousClass3(temp, bannerView, currentPackage).execute();
            }
        }
    }

    /* JADX INFO: renamed from: com.smaato.soma.bannerutilities.BannerAnimator$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass3 extends CrashReportTemplate<Void> {
        final /* synthetic */ BaseView val$bannerView;
        final /* synthetic */ AbstractBannerPackage val$currentPackage;
        final /* synthetic */ WebView val$temp;

        AnonymousClass3(WebView webView, BaseView baseView, AbstractBannerPackage abstractBannerPackage) {
            this.val$temp = webView;
            this.val$bannerView = baseView;
            this.val$currentPackage = abstractBannerPackage;
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            if (BannerAnimator.this.isUnity()) {
                BannerAnimator.this.mCloseButton = new CloseButtonView(this.val$temp.getContext());
                BannerAnimator.this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.3.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.3.1.1
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Void process() throws Exception {
                                Message msg = AnonymousClass3.this.val$bannerView.getBannerAnimatorHandler().obtainMessage(102);
                                AnonymousClass3.this.val$bannerView.getBannerAnimatorHandler().sendMessage(msg);
                                BannerAnimator.this.closeView(AnonymousClass3.this.val$currentPackage, AnonymousClass3.this.val$bannerView);
                                return null;
                            }
                        }.execute();
                    }
                });
            }
            if (this.val$currentPackage != null && this.val$currentPackage.getOrmmaConnector() != null && (this.val$currentPackage instanceof RichMediaBanner)) {
                this.val$currentPackage.getOrmmaConnector().notifySizeChanged("expanded");
                return null;
            }
            return null;
        }
    }

    public void closeView(final AbstractBannerPackage mCurrentPackage, final BaseView tempBannerView) {
        View rootView;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.4
        });
        if (tempBannerView != null && (rootView = tempBannerView.getRootView()) != null && rootView.findViewById(R.id.content) != null && mCurrentPackage != null) {
            WebView tempViewToClose = mCurrentPackage.getView();
            if (tempViewToClose != null) {
                if (mCurrentPackage.isOrmma()) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.5
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            WebView temp = mCurrentPackage.getView();
                            ((ViewGroup) temp.getParent()).removeView(temp);
                            temp.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
                            BaseView baseView = tempBannerView;
                            if (temp != null) {
                                baseView.addView(temp);
                            }
                            temp.setOnKeyListener(null);
                            mCurrentPackage.getOrmmaConnector().notifySizeChanged("default");
                            return null;
                        }
                    }.execute();
                }
                if (!mCurrentPackage.isOrmma()) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.BannerAnimator.6
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            if (mCurrentPackage != null) {
                                synchronized (mCurrentPackage) {
                                    WebView temp = mCurrentPackage.getView();
                                    if (temp != null) {
                                        synchronized (temp) {
                                            if (temp.getParent() != null) {
                                                ((ViewGroup) temp.getParent()).removeView(temp);
                                                if (mCurrentPackage.getBrowserContext() != null && (mCurrentPackage.getBrowserContext() instanceof ExpandedBannerActivity)) {
                                                    ((ExpandedBannerActivity) mCurrentPackage.getBrowserContext()).exitCurrentActivity();
                                                }
                                                if (!(tempBannerView instanceof ToasterLayout)) {
                                                    if (!BannerAnimator.this.googlePlayBanner && (!(tempBannerView instanceof BannerView) || ((BannerView) tempBannerView).isAutoReloadEnabled())) {
                                                        tempBannerView.asyncLoadNewBanner();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                    }.execute();
                }
            }
        }
    }

    public final boolean isGooglePlayBanner() {
        return this.googlePlayBanner;
    }

    public final void setGooglePlayBanner(boolean googlePlayBanner) {
        this.googlePlayBanner = googlePlayBanner;
    }

    public boolean isUnity() {
        return this.isUnity;
    }

    public void setUnity(boolean isUnity) {
        this.isUnity = isUnity;
    }
}
