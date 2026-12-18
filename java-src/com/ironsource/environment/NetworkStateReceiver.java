package com.ironsource.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkStateReceiver extends BroadcastReceiver {
    private boolean mConnected;
    private NetworkStateReceiverListener mListener;
    private ConnectivityManager mManager;

    /* JADX INFO: loaded from: classes4.dex */
    public interface NetworkStateReceiverListener {
        void onNetworkAvailabilityChanged(boolean z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkStateReceiver(Context context, NetworkStateReceiverListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/environment/NetworkStateReceiver;-><init>(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiver$NetworkStateReceiverListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, listener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/environment/NetworkStateReceiver;-><init>(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiver$NetworkStateReceiverListener;)V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/environment/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/environment/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_NetworkStateReceiver_onReceive_3db8d87dad7261887215522bb519f353(context, intent);
            startTimeStats.stopMeasure("Lcom/ironsource/environment/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private NetworkStateReceiver(Context p1, NetworkStateReceiverListener p2, StartTimeStats p3) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/environment/NetworkStateReceiver;-><init>(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiver$NetworkStateReceiverListener;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/environment/NetworkStateReceiver;-><init>(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiver$NetworkStateReceiverListener;)V")) {
            this.mListener = p2;
            this.mManager = (ConnectivityManager) p1.getSystemService("connectivity");
            checkAndSetState();
        }
    }

    public void safedk_NetworkStateReceiver_onReceive_3db8d87dad7261887215522bb519f353(Context p0, Intent p1) {
        if (p1 != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1) != null && checkAndSetState()) {
            notifyState();
        }
    }

    private boolean checkAndSetState() {
        boolean prev = this.mConnected;
        NetworkInfo activeNetwork = ironSourceNetworkBridge.connectivityManagerGetActiveNetworkInfo(this.mManager);
        this.mConnected = activeNetwork != null && ironSourceNetworkBridge.networkInfoIsConnectedOrConnecting(activeNetwork);
        return prev != this.mConnected;
    }

    private void notifyState() {
        if (this.mListener != null) {
            if (this.mConnected) {
                this.mListener.onNetworkAvailabilityChanged(true);
            } else {
                this.mListener.onNetworkAvailabilityChanged(false);
            }
        }
    }
}
