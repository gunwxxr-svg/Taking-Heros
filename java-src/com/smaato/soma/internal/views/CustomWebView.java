package com.smaato.soma.internal.views;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.support.annotation.CallSuper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdType;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.R;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.reports.FullReporterTask;
import com.smaato.soma.internal.statemachine.BannerState;
import com.smaato.soma.internal.utilities.Controller;
import com.smaato.soma.internal.utilities.Converter;
import com.smaato.soma.interstitial.InterstitialBannerView;
import com.smaato.soma.measurements.FraudesType;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class CustomWebView extends WebView {
    private ReceivedBannerInterface banner;
    private BaseView baseView;
    private boolean isButtonAttached;
    private ImageView reportAdImageView;
    private boolean reportedViolation;
    private boolean userClicked;

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomWebView(Context context, ReceivedBannerInterface banner, BaseView baseView) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;-><init>(Landroid/content/Context;Lcom/smaato/soma/ReceivedBannerInterface;Lcom/smaato/soma/BaseView;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, banner, baseView, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;-><init>(Landroid/content/Context;Lcom/smaato/soma/ReceivedBannerInterface;Lcom/smaato/soma/BaseView;)V");
    }

    static /* synthetic */ boolean access$000(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$000(Lcom/smaato/soma/internal/views/CustomWebView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$000(Lcom/smaato/soma/internal/views/CustomWebView;)Z");
        boolean z = x0.isButtonAttached;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$000(Lcom/smaato/soma/internal/views/CustomWebView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$002(CustomWebView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$002(Lcom/smaato/soma/internal/views/CustomWebView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$002(Lcom/smaato/soma/internal/views/CustomWebView;Z)Z");
        boolean z = x0.isButtonAttached = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$002(Lcom/smaato/soma/internal/views/CustomWebView;Z)Z");
        return z;
    }

    static /* synthetic */ ReceivedBannerInterface access$1000(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$1000(Lcom/smaato/soma/internal/views/CustomWebView;)Lcom/smaato/soma/ReceivedBannerInterface;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$1000(Lcom/smaato/soma/internal/views/CustomWebView;)Lcom/smaato/soma/ReceivedBannerInterface;");
        ReceivedBannerInterface receivedBannerInterface = x0.banner;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$1000(Lcom/smaato/soma/internal/views/CustomWebView;)Lcom/smaato/soma/ReceivedBannerInterface;");
        return receivedBannerInterface;
    }

    static /* synthetic */ void access$200(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$200(Lcom/smaato/soma/internal/views/CustomWebView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$200(Lcom/smaato/soma/internal/views/CustomWebView;)V");
            x0.expandBanner();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$200(Lcom/smaato/soma/internal/views/CustomWebView;)V");
        }
    }

    static /* synthetic */ void access$400(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$400(Lcom/smaato/soma/internal/views/CustomWebView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$400(Lcom/smaato/soma/internal/views/CustomWebView;)V");
            x0.addImageView();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$400(Lcom/smaato/soma/internal/views/CustomWebView;)V");
        }
    }

    static /* synthetic */ ImageView access$500(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$500(Lcom/smaato/soma/internal/views/CustomWebView;)Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$500(Lcom/smaato/soma/internal/views/CustomWebView;)Landroid/widget/ImageView;");
        ImageView imageView = x0.reportAdImageView;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$500(Lcom/smaato/soma/internal/views/CustomWebView;)Landroid/widget/ImageView;");
        return imageView;
    }

    static /* synthetic */ ImageView access$502(CustomWebView x0, ImageView x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$502(Lcom/smaato/soma/internal/views/CustomWebView;Landroid/widget/ImageView;)Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$502(Lcom/smaato/soma/internal/views/CustomWebView;Landroid/widget/ImageView;)Landroid/widget/ImageView;");
        ImageView imageView = x0.reportAdImageView = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$502(Lcom/smaato/soma/internal/views/CustomWebView;Landroid/widget/ImageView;)Landroid/widget/ImageView;");
        return imageView;
    }

    static /* synthetic */ void access$700(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$700(Lcom/smaato/soma/internal/views/CustomWebView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$700(Lcom/smaato/soma/internal/views/CustomWebView;)V");
            x0.sendExpandBannerMessage();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$700(Lcom/smaato/soma/internal/views/CustomWebView;)V");
        }
    }

    static /* synthetic */ BaseView access$800(CustomWebView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$800(Lcom/smaato/soma/internal/views/CustomWebView;)Lcom/smaato/soma/BaseView;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (BaseView) DexBridge.generateEmptyObject("Lcom/smaato/soma/BaseView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$800(Lcom/smaato/soma/internal/views/CustomWebView;)Lcom/smaato/soma/BaseView;");
        BaseView baseView = x0.baseView;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$800(Lcom/smaato/soma/internal/views/CustomWebView;)Lcom/smaato/soma/BaseView;");
        return baseView;
    }

    static /* synthetic */ void access$900(CustomWebView x0, Context x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->access$900(Lcom/smaato/soma/internal/views/CustomWebView;Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->access$900(Lcom/smaato/soma/internal/views/CustomWebView;Landroid/content/Context;)V");
            x0.showCauseDialog(x1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->access$900(Lcom/smaato/soma/internal/views/CustomWebView;Landroid/content/Context;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImageView() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->addImageView()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->addImageView()V");
            safedk_CustomWebView_addImageView_5440cdb11c84a4cf832b3cc2b859c756();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->addImageView()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void expandBanner() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->expandBanner()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->expandBanner()V");
            safedk_CustomWebView_expandBanner_48861382752d1dd508f26e57d213f152();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->expandBanner()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendExpandBannerMessage() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->sendExpandBannerMessage()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->sendExpandBannerMessage()V");
            safedk_CustomWebView_sendExpandBannerMessage_ca6f4be895f5f81aa7d3b3f52fb63ad0();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->sendExpandBannerMessage()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCauseDialog(Context context) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->showCauseDialog(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->showCauseDialog(Landroid/content/Context;)V");
            safedk_CustomWebView_showCauseDialog_4c57c90a1bcf6f4da5c0f7a7f3c06712(context);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->showCauseDialog(Landroid/content/Context;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.smaato");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    protected void emailCauseDialog(Context context, String cause) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->emailCauseDialog(Landroid/content/Context;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->emailCauseDialog(Landroid/content/Context;Ljava/lang/String;)V");
            safedk_CustomWebView_emailCauseDialog_18e44da31d6ffe1b38911f5540030f90(context, cause);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->emailCauseDialog(Landroid/content/Context;Ljava/lang/String;)V");
        }
    }

    protected Uri getScreenShotUri() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->getScreenShotUri()Landroid/net/Uri;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->getScreenShotUri()Landroid/net/Uri;");
        Uri uriSafedk_CustomWebView_getScreenShotUri_764e72075161175740d4285eae1cb3f1 = safedk_CustomWebView_getScreenShotUri_764e72075161175740d4285eae1cb3f1();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->getScreenShotUri()Landroid/net/Uri;");
        return uriSafedk_CustomWebView_getScreenShotUri_764e72075161175740d4285eae1cb3f1;
    }

    public boolean isButtonAttached() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->isButtonAttached()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->isButtonAttached()Z");
        boolean zSafedk_CustomWebView_isButtonAttached_3e4e9ec49980cd3f7c07c5d024fa4854 = safedk_CustomWebView_isButtonAttached_3e4e9ec49980cd3f7c07c5d024fa4854();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->isButtonAttached()Z");
        return zSafedk_CustomWebView_isButtonAttached_3e4e9ec49980cd3f7c07c5d024fa4854;
    }

    public boolean isUserClicked() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->isUserClicked()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->isUserClicked()Z");
        boolean zSafedk_CustomWebView_isUserClicked_bafc70e7b578262e743cebb6f36141e6 = safedk_CustomWebView_isUserClicked_bafc70e7b578262e743cebb6f36141e6();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->isUserClicked()Z");
        return zSafedk_CustomWebView_isUserClicked_bafc70e7b578262e743cebb6f36141e6;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void reportViolation(FraudesType fraudesType, String redirectURL, List<String> list) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->reportViolation(Lcom/smaato/soma/measurements/FraudesType;Ljava/lang/String;Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->reportViolation(Lcom/smaato/soma/measurements/FraudesType;Ljava/lang/String;Ljava/util/List;)V");
            safedk_CustomWebView_reportViolation_c430758fe3ab534f1d5867270dd3aa76(fraudesType, redirectURL, list);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->reportViolation(Lcom/smaato/soma/measurements/FraudesType;Ljava/lang/String;Ljava/util/List;)V");
        }
    }

    public void setButtonAttached(boolean isButtonAttached) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->setButtonAttached(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->setButtonAttached(Z)V");
            safedk_CustomWebView_setButtonAttached_f91a1fd7cbeaa71db18c8a3fcbd64b83(isButtonAttached);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->setButtonAttached(Z)V");
        }
    }

    public void setUserClicked(boolean userClicked) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->setUserClicked(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->setUserClicked(Z)V");
            safedk_CustomWebView_setUserClicked_29673216cb827293514a659de335282c(userClicked);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->setUserClicked(Z)V");
        }
    }

    protected void showConfirmationDialog(Context context) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;->showConfirmationDialog(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView;->showConfirmationDialog(Landroid/content/Context;)V");
            safedk_CustomWebView_showConfirmationDialog_ebf3910a44540f70a84ebf4b92e641fe(context);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView;->showConfirmationDialog(Landroid/content/Context;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CustomWebView(Context p1, ReceivedBannerInterface p2, final BaseView p3, StartTimeStats p4) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView;-><init>(Landroid/content/Context;Lcom/smaato/soma/ReceivedBannerInterface;Lcom/smaato/soma/BaseView;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/internal/views/CustomWebView;-><init>(Landroid/content/Context;Lcom/smaato/soma/ReceivedBannerInterface;Lcom/smaato/soma/BaseView;)V")) {
            return;
        }
        super(p1);
        this.isButtonAttached = false;
        this.userClicked = false;
        this.baseView = p3;
        this.banner = p2;
        if (this.isButtonAttached) {
            addImageView();
        }
        setOnTouchListener(new OnSwipeTouchListener(p1) { // from class: com.smaato.soma.internal.views.CustomWebView.1
            private int swipeNumber = 0;
            private long lastSwipe = 0;

            @Override // com.smaato.soma.internal.views.CustomWebView.OnSwipeTouchListener
            public void onSwipeRight() {
                if (CustomWebView.access$000(CustomWebView.this)) {
                    this.swipeNumber--;
                } else {
                    this.swipeNumber++;
                }
                checkSwipes();
            }

            @Override // com.smaato.soma.internal.views.CustomWebView.OnSwipeTouchListener
            public void onSwipeLeft() {
                if (CustomWebView.access$000(CustomWebView.this)) {
                    this.swipeNumber--;
                } else {
                    this.swipeNumber++;
                }
                checkSwipes();
            }

            @Override // com.smaato.soma.internal.views.CustomWebView.OnSwipeTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(final View v, final MotionEvent event) {
                super.onTouch(v, event);
                if (p3.getBannerState().getCurrentState() == BannerState.State.STATE_BANNEREXPANDED) {
                    return false;
                }
                return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.internal.views.CustomWebView.1.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Boolean process() throws Exception {
                        if (event.getAction() == 1 && !wasSwiping()) {
                            if (Controller.getInstance().isClickInsideView(v, event.getX(), event.getY())) {
                                ((CustomWebView) v).setUserClicked(true);
                                v.setVerticalScrollBarEnabled(true);
                                v.setHorizontalScrollBarEnabled(true);
                                if (!p3.getCurrentPackage().isOrmma()) {
                                    CustomWebView.access$200(CustomWebView.this);
                                }
                            } else {
                                Debugger.showLog(new LogMessage("SOMA", "Click was outside the banner view, skipping expand ...", 1, DebugCategory.WARNING));
                                return true;
                            }
                        }
                        return Boolean.valueOf(event.getAction() == 2);
                    }
                }.execute().booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean wasSwiping() {
                return this.lastSwipe != 0 && System.currentTimeMillis() - this.lastSwipe <= 2000;
            }

            private void checkSwipes() {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.views.CustomWebView.1.2
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        if (AnonymousClass1.this.swipeNumber < 10 || CustomWebView.access$000(CustomWebView.this)) {
                            if (AnonymousClass1.this.swipeNumber <= 0 && CustomWebView.access$000(CustomWebView.this)) {
                                CustomWebView.access$002(CustomWebView.this, false);
                                ((ViewGroup) CustomWebView.access$500(CustomWebView.this).getParent()).removeView(CustomWebView.access$500(CustomWebView.this));
                            }
                        } else {
                            CustomWebView.access$400(CustomWebView.this);
                        }
                        AnonymousClass1.this.lastSwipe = System.currentTimeMillis();
                        return null;
                    }
                }.execute();
            }
        });
    }

    private void safedk_CustomWebView_expandBanner_48861382752d1dd508f26e57d213f152() {
        if (Build.VERSION.SDK_INT <= 19) {
            postDelayed(new Runnable() { // from class: com.smaato.soma.internal.views.CustomWebView.2
                @Override // java.lang.Runnable
                public void run() {
                    CustomWebView.access$700(CustomWebView.this);
                }
            }, 500L);
        } else {
            sendExpandBannerMessage();
        }
    }

    private void safedk_CustomWebView_sendExpandBannerMessage_ca6f4be895f5f81aa7d3b3f52fb63ad0() {
        Message msg = this.baseView.getBannerAnimatorHandler().obtainMessage(101);
        this.baseView.getBannerAnimatorHandler().sendMessage(msg);
    }

    public boolean safedk_CustomWebView_isButtonAttached_3e4e9ec49980cd3f7c07c5d024fa4854() {
        return this.isButtonAttached;
    }

    public void safedk_CustomWebView_setButtonAttached_f91a1fd7cbeaa71db18c8a3fcbd64b83(boolean p0) {
        this.isButtonAttached = p0;
    }

    private void safedk_CustomWebView_addImageView_5440cdb11c84a4cf832b3cc2b859c756() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.views.CustomWebView.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Context context = CustomWebView.this.getContext();
                int size = Converter.getInstance().dpToPixels(20);
                if (CustomWebView.access$500(CustomWebView.this) == null) {
                    CustomWebView.access$502(CustomWebView.this, new ImageView(context));
                    CustomWebView.access$500(CustomWebView.this).setImageResource(R.drawable.ic_report_ad_20dp);
                }
                RelativeLayout layout = new RelativeLayout(context);
                RelativeLayout.LayoutParams ll = new RelativeLayout.LayoutParams(size, size);
                ll.addRule(12);
                ll.addRule(11);
                View viewAccess$500 = CustomWebView.access$500(CustomWebView.this);
                if (viewAccess$500 != null) {
                    layout.addView(viewAccess$500, ll);
                }
                CustomWebView.access$500(CustomWebView.this).setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.internal.views.CustomWebView.3.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        Context ctx = v.getContext();
                        if (CustomWebView.access$800(CustomWebView.this) instanceof InterstitialBannerView) {
                            ctx = ((InterstitialBannerView) CustomWebView.access$800(CustomWebView.this)).getActivityContext();
                        }
                        CustomWebView.this.showConfirmationDialog(ctx);
                    }
                });
                CustomWebView customWebView = CustomWebView.this;
                if (layout != null) {
                    customWebView.addView(layout);
                }
                CustomWebView.access$002(CustomWebView.this, true);
                return null;
            }
        }.execute();
    }

    protected Uri safedk_CustomWebView_getScreenShotUri_764e72075161175740d4285eae1cb3f1() {
        return new CrashReportTemplate<Uri>() { // from class: com.smaato.soma.internal.views.CustomWebView.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Uri process() throws Exception {
                float scale = CustomWebView.this.getScale();
                int webViewHeight = (int) (CustomWebView.this.getContentHeight() * scale);
                Bitmap image = Bitmap.createBitmap(CustomWebView.this.getWidth(), webViewHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(image);
                CustomWebView.this.draw(canvas);
                String path = MediaStore.Images.Media.insertImage(CustomWebView.this.getContext().getContentResolver(), image, "sBitmapDrawableBitmapDrawablecreenshot" + System.currentTimeMillis(), (String) null);
                return Uri.parse(path);
            }
        }.execute();
    }

    public boolean safedk_CustomWebView_isUserClicked_bafc70e7b578262e743cebb6f36141e6() {
        return this.userClicked;
    }

    public void safedk_CustomWebView_setUserClicked_29673216cb827293514a659de335282c(boolean p0) {
        this.userClicked = p0;
    }

    protected void safedk_CustomWebView_showConfirmationDialog_ebf3910a44540f70a84ebf4b92e641fe(final Context p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.views.CustomWebView.5
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AlertDialog.Builder alertBuilder = new AlertDialog.Builder(p0);
                alertBuilder.setMessage(R.string.report_ad_message);
                alertBuilder.setCancelable(true);
                alertBuilder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.smaato.soma.internal.views.CustomWebView.5.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        CustomWebView.access$900(CustomWebView.this, p0);
                    }
                });
                alertBuilder.setNegativeButton(R.string.no, (DialogInterface.OnClickListener) null);
                alertBuilder.show();
                return null;
            }
        }.execute();
    }

    /* JADX INFO: renamed from: com.smaato.soma.internal.views.CustomWebView$6, reason: invalid class name */
    class AnonymousClass6 extends CrashReportTemplate<Void> {
        final /* synthetic */ Context val$context;

        AnonymousClass6(Context context) {
            this.val$context = context;
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            AlertDialog.Builder alertBuilder = new AlertDialog.Builder(this.val$context);
            alertBuilder.setTitle(R.string.report_ad_title_reason);
            final RadioGroup rg = (RadioGroup) LayoutInflater.from(this.val$context).inflate(R.layout.report_ad_radios, (ViewGroup) null);
            alertBuilder.setView(rg);
            alertBuilder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.smaato.soma.internal.views.CustomWebView.6.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int whichButton) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.views.CustomWebView.6.1.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            String cause;
                            int checkedId = rg.getCheckedRadioButtonId();
                            if (checkedId == -1) {
                                cause = CustomWebView.this.getContext().getString(R.string.report_ad_reason_not_specified);
                            } else {
                                cause = ((RadioButton) rg.findViewById(checkedId)).getText().toString();
                            }
                            CustomWebView.this.emailCauseDialog(AnonymousClass6.this.val$context, cause);
                            return null;
                        }
                    }.execute();
                }
            });
            alertBuilder.setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null);
            alertBuilder.show();
            return null;
        }
    }

    private void safedk_CustomWebView_showCauseDialog_4c57c90a1bcf6f4da5c0f7a7f3c06712(Context p0) {
        new AnonymousClass6(p0).execute();
    }

    protected void safedk_CustomWebView_emailCauseDialog_18e44da31d6ffe1b38911f5540030f90(final Context p0, final String p1) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.views.CustomWebView.7
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p2, Intent p3) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p3 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p3, "com.smaato");
                SmaatoSOMASDKCameraBridge.activityStartActivity(p2, p3);
            }

            public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p2, String p3, String p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                return p2 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p2.putExtra(p3, p4);
            }

            public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p2, String p3, Parcelable p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
                return p2 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p2.putExtra(p3, p4);
            }

            public static Intent safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(Intent p2, String p3, String[] p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;");
                return p2 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p2.putExtra(p3, p4);
            }

            public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p2, int p3) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                return p2 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p2.setFlags(p3);
            }

            public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p2, String p3) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
                return p2 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p2.setType(p3);
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                String text;
                Intent i = new Intent("android.intent.action.SEND");
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(i, 268435456);
                safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(i, "android.intent.extra.EMAIL", new String[]{Values.REPORTING_MAIL});
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(i, "android.intent.extra.SUBJECT", Values.REPORTING_SUBJECT);
                DateFormat df = DateFormat.getTimeInstance();
                df.setTimeZone(TimeZone.getTimeZone("gmt"));
                String gmtTime = df.format(new Date());
                String text2 = "Publisher Id : " + CustomWebView.access$800(CustomWebView.this).getAdSettings().getPublisherId() + "\nAdSpace Id : " + CustomWebView.access$800(CustomWebView.this).getAdSettings().getAdspaceId() + "\nSession Id : " + CustomWebView.access$1000(CustomWebView.this).getSessionId() + "\nTime : " + gmtTime + "\n" + Values.REPORTING_TEXT.replace("@REASON", p1);
                switch (AnonymousClass8.$SwitchMap$com$smaato$soma$AdType[CustomWebView.access$1000(CustomWebView.this).getAdType().ordinal()]) {
                    case 1:
                        text = text2 + "Rich Media Tag : " + CustomWebView.access$1000(CustomWebView.this).getRichMediaData();
                        break;
                    default:
                        text = text2 + "Text Ad Click Url : " + CustomWebView.access$1000(CustomWebView.this).getClickUrl();
                        break;
                }
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(i, "android.intent.extra.TEXT", text);
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(i, "android.intent.extra.STREAM", CustomWebView.this.getScreenShotUri());
                safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(i, "plain/text");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(p0, i);
                return null;
            }
        }.execute();
    }

    /* JADX INFO: renamed from: com.smaato.soma.internal.views.CustomWebView$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$AdType = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/views/CustomWebView$8;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/views/CustomWebView$8;-><clinit>()V");
                safedk_CustomWebView$8_clinit_4efbfa795303f0c01734e1c362f4f74e();
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/views/CustomWebView$8;-><clinit>()V");
            }
        }

        static void safedk_CustomWebView$8_clinit_4efbfa795303f0c01734e1c362f4f74e() {
            $SwitchMap$com$smaato$soma$AdType = new int[AdType.values().length];
            try {
                $SwitchMap$com$smaato$soma$AdType[AdType.RICHMEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    public void safedk_CustomWebView_reportViolation_c430758fe3ab534f1d5867270dd3aa76(FraudesType p0, String p1, List<String> urlTraces) {
        try {
            if (this.banner != null && !this.reportedViolation) {
                this.reportedViolation = true;
                HashMap<String, Object> reportData = new HashMap<>();
                reportData.put(Values.ADSPACE, String.valueOf(this.baseView.getAdSettings().getAdspaceId()));
                reportData.put(Values.PUB, String.valueOf(this.baseView.getAdSettings().getPublisherId()));
                reportData.put("sdk", Values.SOMA_SDK_VERSION);
                reportData.put("admarkup", this.banner.getRichMediaData() != null ? this.banner.getRichMediaData() : "");
                if (p1 != null) {
                    reportData.put("redirecturl", p1);
                } else {
                    reportData.put("redirecturl", this.banner.getImageUrl() != null ? this.banner.getImageUrl() : "");
                }
                reportData.put("clickurl", this.banner.getClickUrl() != null ? this.banner.getClickUrl() : "");
                reportData.put("type", p0.toString());
                if (urlTraces != null) {
                    reportData.put("traces", urlTraces);
                } else if (reportData.get("redirecturl") != null) {
                    List<String> urlTraces2 = new ArrayList<>();
                    try {
                        urlTraces2.add((String) reportData.get("redirecturl"));
                        reportData.put("traces", urlTraces2);
                    } catch (Exception e) {
                        return;
                    }
                }
                reportData.put(Values.SCI, this.banner.getSci() != null ? this.banner.getSci() : "");
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new FullReporterTask(this.banner.getSessionId()), reportData);
            }
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class OnSwipeTouchListener implements View.OnTouchListener {
        private GestureDetector gestureDetector;

        public abstract void onSwipeLeft();

        public abstract void onSwipeRight();

        public OnSwipeTouchListener(Context ctx) {
            this.gestureDetector = new GestureDetector(ctx, new GestureListener());
        }

        @Override // android.view.View.OnTouchListener
        @CallSuper
        public boolean onTouch(View v, MotionEvent event) {
            this.gestureDetector.onTouchEvent(event);
            return false;
        }

        /* JADX INFO: loaded from: classes3.dex */
        private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
            int lastDirection;

            private GestureListener() {
                this.lastDirection = 0;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent e) {
                return true;
            }

            /* JADX WARN: Code duplicated, block: B:8:0x0014  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                if (distanceX > 50.0f) {
                    try {
                        if (this.lastDirection <= 0) {
                            OnSwipeTouchListener.this.onSwipeRight();
                            this.lastDirection = 1;
                        } else if (distanceX < -50.0f && this.lastDirection >= 0) {
                            OnSwipeTouchListener.this.onSwipeLeft();
                            this.lastDirection = -1;
                        }
                    } catch (Exception e) {
                        return false;
                    }
                } else if (distanceX < -50.0f) {
                    OnSwipeTouchListener.this.onSwipeLeft();
                    this.lastDirection = -1;
                }
                return true;
            }
        }
    }
}
