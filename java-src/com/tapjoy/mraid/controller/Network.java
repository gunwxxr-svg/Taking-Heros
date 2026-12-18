package com.tapjoy.mraid.controller;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.TapjoyLog;
import com.tapjoy.mraid.util.NetworkBroadcastReceiver;
import com.tapjoy.mraid.view.MraidView;

/* JADX INFO: loaded from: classes2.dex */
public class Network extends Abstract {
    private ConnectivityManager c;
    private int d;
    private NetworkBroadcastReceiver e;
    private IntentFilter f;

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public Network(MraidView adView, Context context) {
        super(adView, context);
        this.c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public String getNetwork() {
        String str;
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = null;
        try {
            networkInfoConnectivityManagerGetActiveNetworkInfo = TapJoyNetworkBridge.connectivityManagerGetActiveNetworkInfo(this.c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (networkInfoConnectivityManagerGetActiveNetworkInfo == null) {
            str = "offline";
        } else {
            switch (AnonymousClass1.a[networkInfoConnectivityManagerGetActiveNetworkInfo.getState().ordinal()]) {
                case 1:
                    str = "unknown";
                    break;
                case 2:
                    str = "offline";
                    break;
                default:
                    int type = networkInfoConnectivityManagerGetActiveNetworkInfo.getType();
                    if (type == 0) {
                        str = i.Y;
                    } else if (type != 1) {
                        str = "unknown";
                    } else {
                        str = "wifi";
                    }
                    break;
            }
        }
        TapjoyLog.d("MRAID Network", "getNetwork: " + str);
        return str;
    }

    /* JADX INFO: renamed from: com.tapjoy.mraid.controller.Network$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/controller/Network$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/controller/Network$1;-><clinit>()V");
                safedk_Network$1_clinit_edd9459046d2f98cfef31216a4eba9e6();
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/controller/Network$1;-><clinit>()V");
            }
        }

        static void safedk_Network$1_clinit_edd9459046d2f98cfef31216a4eba9e6() {
            a = new int[NetworkInfo.State.values().length];
            try {
                a[NetworkInfo.State.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[NetworkInfo.State.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public void startNetworkListener() {
        if (this.d == 0) {
            this.e = new NetworkBroadcastReceiver(this);
            this.f = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(this.f, "android.net.conn.CONNECTIVITY_CHANGE");
        }
        this.d++;
        this.b.registerReceiver(this.e, this.f);
    }

    public void stopNetworkListener() {
        this.d--;
        if (this.d == 0) {
            this.b.unregisterReceiver(this.e);
            this.e = null;
            this.f = null;
        }
    }

    public void onConnectionChanged() {
        String str = "window.mraidview.fireChangeEvent({ network: '" + getNetwork() + "'});";
        TapjoyLog.d("MRAID Network", str);
        this.a.injectMraidJavaScript(str);
    }

    @Override // com.tapjoy.mraid.controller.Abstract
    public void stopAllListeners() {
        this.d = 0;
        try {
            this.b.unregisterReceiver(this.e);
        } catch (Exception e) {
        }
    }
}
