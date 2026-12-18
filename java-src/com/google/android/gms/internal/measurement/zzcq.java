package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
class zzcq extends BroadcastReceiver {

    @VisibleForTesting
    private static final String zzabi = zzcq.class.getName();
    private boolean zzabj;
    private boolean zzabk;
    private final zzaw zzvy;

    zzcq(zzaw zzawVar) {
        Preconditions.checkNotNull(zzawVar);
        this.zzvy = zzawVar;
    }

    public static void safedk_Context_sendOrderedBroadcast_ce059d0cd3e946a83c41f3fdc27051b8(Context p0, Intent p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendOrderedBroadcast(Landroid/content/Intent;Ljava/lang/String;)V");
        if (p1 == null) {
            return;
        }
        p0.sendOrderedBroadcast(p1, p2);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        zzez();
        String action = intent.getAction();
        this.zzvy.zzby().zza("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean zZzfb = zzfb();
            if (this.zzabk != zZzfb) {
                this.zzabk = zZzfb;
                zzal zzalVarZzcc = this.zzvy.zzcc();
                zzalVarZzcc.zza("Network connectivity status changed", Boolean.valueOf(zZzfb));
                zzalVarZzcc.zzca().zza(new zzan(zzalVarZzcc, zZzfb));
                return;
            }
            return;
        }
        if ("com.google.analytics.RADIO_POWERED".equals(action)) {
            if (!intent.hasExtra(zzabi)) {
                zzal zzalVarZzcc2 = this.zzvy.zzcc();
                zzalVarZzcc2.zzq("Radio powered up");
                zzalVarZzcc2.zzbs();
                return;
            }
            return;
        }
        this.zzvy.zzby().zzd("NetworkBroadcastReceiver received unknown action", action);
    }

    public final void zzey() {
        zzez();
        if (!this.zzabj) {
            Context context = this.zzvy.getContext();
            context.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            IntentFilter intentFilter = new IntentFilter("com.google.analytics.RADIO_POWERED");
            intentFilter.addCategory(context.getPackageName());
            context.registerReceiver(this, intentFilter);
            this.zzabk = zzfb();
            this.zzvy.zzby().zza("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.zzabk));
            this.zzabj = true;
        }
    }

    private final void zzez() {
        this.zzvy.zzby();
        this.zzvy.zzcc();
    }

    public final void unregister() {
        if (this.zzabj) {
            this.zzvy.zzby().zzq("Unregistering connectivity change receiver");
            this.zzabj = false;
            this.zzabk = false;
            try {
                this.zzvy.getContext().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.zzvy.zzby().zze("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @VisibleForTesting
    public final void zzfa() {
        Context context = this.zzvy.getContext();
        Intent intent = new Intent("com.google.analytics.RADIO_POWERED");
        intent.addCategory(context.getPackageName());
        intent.putExtra(zzabi, true);
        safedk_Context_sendOrderedBroadcast_ce059d0cd3e946a83c41f3fdc27051b8(context, intent, null);
    }

    public final boolean isConnected() {
        if (!this.zzabj) {
            this.zzvy.zzby().zzt("Connectivity unknown. Receiver not registered");
        }
        return this.zzabk;
    }

    @VisibleForTesting
    private final boolean zzfb() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zzvy.getContext().getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (SecurityException e) {
            return false;
        }
    }
}
