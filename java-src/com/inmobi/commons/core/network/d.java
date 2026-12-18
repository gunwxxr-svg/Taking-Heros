package com.inmobi.commons.core.network;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NetworkResponse.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static final String e = null;
    public byte[] a;
    public NetworkError b;
    public int c;
    public Map<String, List<String>> d;
    private c f;
    private String g;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/d;-><clinit>()V");
            safedk_d_clinit_12cd8230b3edaedc1567d708a2d05423();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_12cd8230b3edaedc1567d708a2d05423() {
        e = d.class.getSimpleName();
    }

    public d(c cVar) {
        this.f = cVar;
    }

    public d() {
    }

    public final boolean a() {
        return this.b != null;
    }

    public final String b() {
        if (this.g == null) {
            if (this.a == null || this.a.length == 0) {
                this.g = "";
            } else {
                try {
                    this.g = new String(this.a, "UTF-8");
                } catch (UnsupportedEncodingException e2) {
                    this.g = "";
                }
            }
        }
        return this.g;
    }

    public final long c() {
        try {
            if (this.g != null) {
                return 0 + ((long) this.g.length());
            }
            return 0L;
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in computing response size; ").append(e2.getMessage());
            return 0L;
        }
    }
}
