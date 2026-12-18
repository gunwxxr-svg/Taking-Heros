package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class eg<T> implements Comparable {
    private static int a;
    private final int b;
    private final String c;
    private final T d;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/eg;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/eg;-><clinit>()V");
            safedk_eg_clinit_a8b563331c01a5fb02a7fd9a5cf440eb();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/eg;-><clinit>()V");
        }
    }

    private eg(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified");
        }
        if (t == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        this.c = str;
        this.d = t;
        this.b = a;
        a++;
    }

    static void safedk_eg_clinit_a8b563331c01a5fb02a7fd9a5cf440eb() {
        a = 0;
    }

    public int a() {
        return this.b;
    }

    T a(Object obj) {
        return (T) this.d.getClass().cast(obj);
    }

    public String b() {
        return this.c;
    }

    public T c() {
        return this.d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null || !(obj instanceof eg)) {
            return 0;
        }
        return this.c.compareTo(((eg) obj).b());
    }
}
