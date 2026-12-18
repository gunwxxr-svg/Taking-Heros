package com.my.target;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AnyThread;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes4.dex */
public class ck {

    @NonNull
    private static final Handler handler = null;

    @NonNull
    public static final ck km = null;
    private final int kn;

    @NonNull
    private final WeakHashMap<Runnable, Boolean> ko = new WeakHashMap<>();

    @NonNull
    private final Runnable kp = new Runnable() { // from class: com.my.target.ck.1
        @Override // java.lang.Runnable
        public void run() {
            ck.this.bC();
        }
    };

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ck;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ck;-><clinit>()V");
            safedk_ck_clinit_2190a7fc0de9b55ac1521361a2a4de1e();
            startTimeStats.stopMeasure("Lcom/my/target/ck;-><clinit>()V");
        }
    }

    static void safedk_ck_clinit_2190a7fc0de9b55ac1521361a2a4de1e() {
        km = new ck(1000);
        handler = new Handler(Looper.getMainLooper());
    }

    @NonNull
    public static final ck k(int i) {
        return new ck(i);
    }

    private ck(int i) {
        this.kn = i;
    }

    @AnyThread
    public void d(@NonNull Runnable runnable) {
        synchronized (this) {
            int size = this.ko.size();
            if (this.ko.put(runnable, true) == null && size == 0) {
                bD();
            }
        }
    }

    @AnyThread
    public void e(@NonNull Runnable runnable) {
        synchronized (this) {
            this.ko.remove(runnable);
            if (this.ko.size() == 0) {
                handler.removeCallbacks(this.kp);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bC() {
        synchronized (this) {
            Iterator it = new HashSet(this.ko.keySet()).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (this.ko.keySet().size() > 0) {
                bD();
            }
        }
    }

    private void bD() {
        handler.postDelayed(this.kp, this.kn);
    }
}
