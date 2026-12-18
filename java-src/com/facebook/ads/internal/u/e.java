package com.facebook.ads.internal.u;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
class e {
    private final a a;
    private final com.facebook.ads.internal.m.c b;
    private final String c;
    private final String d;
    private final String e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/u/e$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/u/e$a;-><clinit>()V");
            safedk_e$a_clinit_63ef5985b65bd0347c03c71476164937();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/u/e$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_e$a_clinit_63ef5985b65bd0347c03c71476164937() {
            a = new a("UNKNOWN", 0);
            b = new a("ERROR", 1);
            c = new a("ADS", 2);
            d = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    e(a aVar) {
        this(aVar, null, null, null, null);
    }

    e(a aVar, com.facebook.ads.internal.m.c cVar, String str, String str2, String str3) {
        this.a = aVar;
        this.b = cVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public com.facebook.ads.internal.m.c a() {
        return this.b;
    }

    a b() {
        return this.a;
    }

    String c() {
        return this.c;
    }

    String d() {
        return this.d;
    }

    String e() {
        return this.e;
    }
}
