package com.ironsource.sdk.handlers;

import android.app.Activity;
import com.ironsource.sdk.agent.IronSourceAdsPublisherAgent;
import com.ironsource.sdk.controller.IronSourceWebView;
import com.ironsource.sdk.data.SSAEnums;
import com.ironsource.sdk.utils.IronSourceSharedPrefHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public class BackButtonHandler {
    public static BackButtonHandler mInstance;

    public static BackButtonHandler getInstance() {
        return mInstance == null ? new BackButtonHandler() : mInstance;
    }

    public boolean handleBackButton(Activity activity) {
        SSAEnums.BackButtonState state = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getBackButtonState();
        switch (AnonymousClass1.$SwitchMap$com$ironsource$sdk$data$SSAEnums$BackButtonState[state.ordinal()]) {
            case 1:
            case 2:
            default:
                return false;
            case 3:
                try {
                    IronSourceAdsPublisherAgent ssaPubAgt = IronSourceAdsPublisherAgent.getInstance(activity);
                    IronSourceWebView webViewController = ssaPubAgt.getWebViewController();
                    if (webViewController != null) {
                        webViewController.nativeNavigationPressed("back");
                        break;
                    }
                    return true;
                } catch (Exception ex) {
                    ex.printStackTrace();
                    return false;
                }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.handlers.BackButtonHandler$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$sdk$data$SSAEnums$BackButtonState = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/handlers/BackButtonHandler$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(b.e)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/handlers/BackButtonHandler$1;-><clinit>()V");
                safedk_BackButtonHandler$1_clinit_c3c95b1dd1d99f98566186f62b2214ae();
                startTimeStats.stopMeasure("Lcom/ironsource/sdk/handlers/BackButtonHandler$1;-><clinit>()V");
            }
        }

        static void safedk_BackButtonHandler$1_clinit_c3c95b1dd1d99f98566186f62b2214ae() {
            $SwitchMap$com$ironsource$sdk$data$SSAEnums$BackButtonState = new int[SSAEnums.BackButtonState.values().length];
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$BackButtonState[SSAEnums.BackButtonState.None.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$BackButtonState[SSAEnums.BackButtonState.Device.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$BackButtonState[SSAEnums.BackButtonState.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }
}
