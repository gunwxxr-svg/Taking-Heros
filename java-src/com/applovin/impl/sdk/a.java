package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
class a {
    static final a a = null;
    static final a b = null;
    static final a c = null;
    static final a d = null;
    static final a e = null;
    static final a f = null;
    static final a g = null;
    static final a h = null;
    static final a i = null;
    static final a j = null;
    static final a k = null;
    static final a l = null;
    static final a m = null;
    static final a n = null;
    static final a o = null;
    static final a p = null;
    static final a q = null;
    static final a r = null;
    static final a s = null;
    static final a t = null;
    static final a u = null;
    static final a v = null;
    private static final Collection<String> x = null;
    private final String w;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/a;-><clinit>()V");
            safedk_a_clinit_23cb3b0c21a319e2bbb2ba7a60a30fc6();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/a;-><clinit>()V");
        }
    }

    private a(String str) {
        this.w = str;
    }

    private static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No key name specified");
        }
        if (x.contains(str)) {
            throw new IllegalArgumentException("Key has already been used: " + str);
        }
        x.add(str);
        return new a(str);
    }

    static void safedk_a_clinit_23cb3b0c21a319e2bbb2ba7a60a30fc6() {
        x = new HashSet(27);
        a("sasw");
        a("sisw");
        a("surw");
        a("surp");
        a("swhp");
        a = a("sas");
        b = a("srt");
        c = a("sft");
        d = a("sfs");
        e = a("sadb");
        f = a("sacb");
        g = a("stdl");
        h = a("stdi");
        i = a("snas");
        j = a("snat");
        k = a("stah");
        l = a("stas");
        m = a("stac");
        n = a("stbe");
        o = a("stbc");
        p = a("saan");
        q = a("suvs");
        r = a("svpv");
        s = a("stpd");
        t = a("sspe");
        u = a("shsc");
        v = a("shfc");
    }

    public String a() {
        return this.w;
    }
}
