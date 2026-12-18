package com.google.android.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class RequirementsWatcher {
    private static final String TAG = "RequirementsWatcher";
    private final Context context;
    private final Listener listener;
    private CapabilityValidatedCallback networkCallback;
    private DeviceStatusChangeReceiver receiver;
    private final Requirements requirements;
    private boolean requirementsWereMet;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Listener {
        void requirementsMet(RequirementsWatcher requirementsWatcher);

        void requirementsNotMet(RequirementsWatcher requirementsWatcher);
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public RequirementsWatcher(Context context, Listener listener, Requirements requirements) {
        this.requirements = requirements;
        this.listener = listener;
        this.context = context.getApplicationContext();
        logd(this + " created");
    }

    public void start() {
        AnonymousClass1 anonymousClass1 = null;
        Assertions.checkNotNull(Looper.myLooper());
        checkRequirements(true);
        IntentFilter filter = new IntentFilter();
        if (this.requirements.getRequiredNetworkType() != 0) {
            if (Util.SDK_INT >= 23) {
                registerNetworkCallbackV23();
            } else {
                safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.requirements.isChargingRequired()) {
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.intent.action.ACTION_POWER_CONNECTED");
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.requirements.isIdleRequired()) {
            if (Util.SDK_INT >= 23) {
                safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.intent.action.SCREEN_ON");
                safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.intent.action.SCREEN_OFF");
            }
        }
        this.receiver = new DeviceStatusChangeReceiver(this, anonymousClass1);
        this.context.registerReceiver(this.receiver, filter, null, new Handler());
        logd(this + " started");
    }

    public void stop() {
        this.context.unregisterReceiver(this.receiver);
        this.receiver = null;
        if (this.networkCallback != null) {
            unregisterNetworkCallback();
        }
        logd(this + " stopped");
    }

    public Requirements getRequirements() {
        return this.requirements;
    }

    public String toString() {
        return super.toString();
    }

    @TargetApi(23)
    private void registerNetworkCallbackV23() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
        NetworkRequest request = new NetworkRequest.Builder().addCapability(16).build();
        this.networkCallback = new CapabilityValidatedCallback();
        connectivityManager.registerNetworkCallback(request, this.networkCallback);
    }

    private void unregisterNetworkCallback() {
        if (Util.SDK_INT >= 21) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
            connectivityManager.unregisterNetworkCallback(this.networkCallback);
            this.networkCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRequirements(boolean force) {
        boolean requirementsAreMet = this.requirements.checkRequirements(this.context);
        if (!force && requirementsAreMet == this.requirementsWereMet) {
            logd("requirementsAreMet is still " + requirementsAreMet);
            return;
        }
        this.requirementsWereMet = requirementsAreMet;
        if (requirementsAreMet) {
            logd("start job");
            this.listener.requirementsMet(this);
        } else {
            logd("stop job");
            this.listener.requirementsNotMet(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(String message) {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class DeviceStatusChangeReceiver extends BroadcastReceiver {
        final /* synthetic */ RequirementsWatcher this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        private DeviceStatusChangeReceiver(RequirementsWatcher requirementsWatcher) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(requirementsWatcher, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* synthetic */ DeviceStatusChangeReceiver(RequirementsWatcher x0, AnonymousClass1 x1) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$1;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(x0, x1, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$1;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_RequirementsWatcher$DeviceStatusChangeReceiver_onReceive_1461b81bbf4df4c8c04e7e8d69683a82(context, intent);
                startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private DeviceStatusChangeReceiver(RequirementsWatcher p1, AnonymousClass1 p2, StartTimeStats p3) {
            this(p1);
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$1;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$1;)V")) {
                this(p1);
            }
        }

        private DeviceStatusChangeReceiver(RequirementsWatcher p1, StartTimeStats p2) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$DeviceStatusChangeReceiver;-><init>(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_RequirementsWatcher$DeviceStatusChangeReceiver_onReceive_1461b81bbf4df4c8c04e7e8d69683a82(Context p0, Intent p1) {
            if (!isInitialStickyBroadcast()) {
                RequirementsWatcher.logd(this.this$0 + " received " + safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1));
                this.this$0.checkRequirements(false);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi(api = 21)
    private final class CapabilityValidatedCallback extends ConnectivityManager.NetworkCallback {
        private CapabilityValidatedCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            RequirementsWatcher.logd(RequirementsWatcher.this + " NetworkCallback.onAvailable");
            RequirementsWatcher.this.checkRequirements(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            RequirementsWatcher.logd(RequirementsWatcher.this + " NetworkCallback.onLost");
            RequirementsWatcher.this.checkRequirements(false);
        }
    }
}
