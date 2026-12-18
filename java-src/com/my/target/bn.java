package com.my.target;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: compiled from: FingerprintDataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class bn extends bm {

    @NonNull
    private static final bn hF = null;

    @NonNull
    private final bk hG = new bk();

    @NonNull
    private final bl hH = new bl();

    @NonNull
    private final bo hI = new bo();

    @NonNull
    private final bp hJ = new bp();

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bn;-><clinit>()V");
            safedk_bn_clinit_56e45afdb1cf4f7d013f9db0e7214d65();
            startTimeStats.stopMeasure("Lcom/my/target/bn;-><clinit>()V");
        }
    }

    static void safedk_bn_clinit_56e45afdb1cf4f7d013f9db0e7214d65() {
        hF = new bn();
    }

    @NonNull
    public static bn aN() {
        return hF;
    }

    @NonNull
    public bk aO() {
        return this.hG;
    }

    @NonNull
    public bl aP() {
        return this.hH;
    }

    @NonNull
    public bo aQ() {
        return this.hI;
    }

    @NonNull
    public bp aR() {
        return this.hJ;
    }

    private bn() {
    }

    @Override // com.my.target.bm
    @WorkerThread
    public synchronized void collectData(@NonNull Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            g.a("FingerprintDataProvider: You must not call collectData method from main thread");
        } else {
            removeAll();
            this.hG.collectData(context);
            this.hH.collectData(context);
            this.hI.collectData(context);
            this.hJ.collectData(context);
            Map<String, String> map = getMap();
            this.hG.putDataTo(map);
            this.hH.putDataTo(map);
            this.hI.putDataTo(map);
            this.hJ.putDataTo(map);
        }
    }
}
