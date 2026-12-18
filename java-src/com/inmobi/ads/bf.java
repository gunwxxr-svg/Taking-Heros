package com.inmobi.ads;

import android.content.ContentValues;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: compiled from: Placement.java */
/* JADX INFO: loaded from: classes.dex */
public class bf {
    private static final String g = null;
    long a;
    String b;
    Map<String, String> c;
    String d;
    String e;
    InMobiAdRequest.MonetizationContext f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bf;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bf;-><clinit>()V");
            safedk_bf_clinit_a8253f4caeafa498271d225c6c79c6c3();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bf;-><clinit>()V");
        }
    }

    static void safedk_bf_clinit_a8253f4caeafa498271d225c6c79c6c3() {
        g = bf.class.getSimpleName();
    }

    public static bf a(long j, Map<String, String> map, String str, String str2) {
        bf bfVar = new bf(j, g.a(map), str);
        bfVar.d = str2;
        bfVar.c = map;
        return bfVar;
    }

    private bf(long j, String str, String str2) {
        this.f = InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY;
        this.a = j;
        this.b = str;
        this.e = str2;
        if (this.b == null) {
            this.b = "";
        }
    }

    public bf(ContentValues contentValues) {
        this.f = InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY;
        this.a = contentValues.getAsLong("placement_id").longValue();
        this.b = contentValues.getAsString("tp_key");
        this.e = contentValues.getAsString("ad_type");
        this.f = InMobiAdRequest.MonetizationContext.fromValue(contentValues.getAsString("m10_context"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        bf bfVar = (bf) obj;
        return this.a == bfVar.a && this.f == bfVar.f && this.b.equals(bfVar.b) && this.e.equals(bfVar.e);
    }

    public int hashCode() {
        return (((((int) (this.a ^ (this.a >>> 32))) * 31) + this.e.hashCode()) * 30) + this.f.hashCode();
    }
}
