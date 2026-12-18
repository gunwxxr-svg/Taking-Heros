package com.mopub.mobileads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import com.mopub.common.DataKeys;
import com.mopub.common.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseBroadcastReceiver extends BroadcastReceiver {
    private final long mBroadcastIdentifier;

    @Nullable
    private Context mContext;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseBroadcastReceiver(long broadcastIdentifier) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseBroadcastReceiver;-><init>(J)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(broadcastIdentifier, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseBroadcastReceiver;-><init>(J)V");
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
        if (p1 == null) {
            return false;
        }
        return p0.sendBroadcast(p1);
    }

    @NonNull
    public abstract IntentFilter getIntentFilter();

    private BaseBroadcastReceiver(long p1, StartTimeStats p3) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseBroadcastReceiver;-><init>(J)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/BaseBroadcastReceiver;-><init>(J)V")) {
            this.mBroadcastIdentifier = p1;
        }
    }

    public static void broadcastAction(@NonNull Context context, long broadcastIdentifier, @NonNull String action) {
        Preconditions.checkNotNull(context, "context cannot be null");
        Preconditions.checkNotNull(action, "action cannot be null");
        Intent intent = new Intent(action);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, DataKeys.BROADCAST_IDENTIFIER_KEY, broadcastIdentifier);
        safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager.getInstance(context.getApplicationContext()), intent);
    }

    public void register(@NonNull BroadcastReceiver broadcastReceiver, Context context) {
        this.mContext = context;
        LocalBroadcastManager.getInstance(this.mContext).registerReceiver(broadcastReceiver, getIntentFilter());
    }

    public void unregister(@Nullable BroadcastReceiver broadcastReceiver) {
        if (this.mContext != null && broadcastReceiver != null) {
            LocalBroadcastManager.getInstance(this.mContext).unregisterReceiver(broadcastReceiver);
            this.mContext = null;
        }
    }

    public boolean shouldConsumeBroadcast(@NonNull Intent intent) {
        Preconditions.checkNotNull(intent, "intent cannot be null");
        long receivedIdentifier = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, DataKeys.BROADCAST_IDENTIFIER_KEY, -1L);
        return this.mBroadcastIdentifier == receivedIdentifier;
    }
}
