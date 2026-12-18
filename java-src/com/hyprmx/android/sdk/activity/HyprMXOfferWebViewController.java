package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXOfferWebViewController extends HyprMXBaseWebViewController {
    private boolean A;
    private BroadcastReceiver y;
    private IntentFilter z;

    HyprMXOfferWebViewController(Activity activity, Bundle savedInstanceState, Offer offer, HyprMXBaseViewController.a hyprMXBaseViewControllerListener, ApiHelper apiHelper, HyprMXWebView webView, OfferViewerHandler handler, OfferJSInterface offerJSInterface, HyprMXWebViewClient hyprMXWebViewClient) {
        super(activity, savedInstanceState, offer, hyprMXBaseViewControllerListener, apiHelper, webView, handler, offerJSInterface, hyprMXWebViewClient);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void a() {
        super.a();
        if (this.l == null && !this.f) {
            this.z = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            this.y = new AnonymousClass1(this);
        }
    }

    /* JADX INFO: renamed from: com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    final class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ HyprMXOfferWebViewController a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(HyprMXOfferWebViewController hyprMXOfferWebViewController) {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;-><init>(Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(hyprMXOfferWebViewController, startTimeStats);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;-><init>(Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController;)V");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_HyprMXOfferWebViewController$1_onReceive_15c90f54d8ebddeccf1145aa32c076ed(context, intent);
                startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(HyprMXOfferWebViewController p1, StartTimeStats p2) {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;-><init>(Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController$1;-><init>(Lcom/hyprmx/android/sdk/activity/HyprMXOfferWebViewController;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        public void safedk_HyprMXOfferWebViewController$1_onReceive_15c90f54d8ebddeccf1145aa32c076ed(Context p0, Intent p1) {
            HyprMXOfferWebViewController hyprMXOfferWebViewController = this.a;
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = HyprMXNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) hyprMXOfferWebViewController.a.getSystemService("connectivity"));
            if (networkInfoConnectivityManagerGetActiveNetworkInfo != null && HyprMXNetworkBridge.networkInfoIsConnectedOrConnecting(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
                return;
            }
            HyprMXLog.d("No internet connection detected.");
            hyprMXOfferWebViewController.r = true;
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void b() {
        super.b();
        Utils.assertRunningOnMainThread();
        if (this.y == null || this.f) {
            return;
        }
        this.A = true;
        this.a.registerReceiver(this.y, this.z);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void d() {
        Utils.assertRunningOnMainThread();
        if (this.y != null && this.A) {
            this.a.unregisterReceiver(this.y);
            this.A = false;
        }
        super.d();
    }
}
