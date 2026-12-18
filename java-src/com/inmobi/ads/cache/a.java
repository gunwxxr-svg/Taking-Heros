package com.inmobi.ads.cache;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: AdAsset.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String m = null;
    int b;
    int c;
    public String d;
    public String e;
    long f;
    long g;
    public long h;
    long i;
    public int l;
    public long a = 0;
    public boolean j = false;
    public String k = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/cache/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/cache/a;-><clinit>()V");
            safedk_a_clinit_c30e6a3d9c8bc4efbcdb199c5c1d1e06();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/cache/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_c30e6a3d9c8bc4efbcdb199c5c1d1e06() {
        m = a.class.getSimpleName();
    }

    /* JADX INFO: renamed from: com.inmobi.ads.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdAsset.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C0094a {
        int b;
        String c;
        String d;
        long g;
        long h;
        int a = new Random().nextInt() & Integer.MAX_VALUE;
        long e = System.currentTimeMillis();
        long f = System.currentTimeMillis();

        public final C0094a a(String str, int i, long j) {
            this.c = str;
            this.b = i;
            this.g = System.currentTimeMillis() + j;
            return this;
        }

        private static long a(String str) {
            try {
                return new SimpleDateFormat("EEE,dd MMM yyyy HH:mm:ss z", Locale.ENGLISH).parse(str).getTime();
            } catch (ParseException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return 0L;
            }
        }

        @NonNull
        public final a a() {
            return new a(this.a, this.c, this.d, this.b, this.e, this.f, this.g, this.h);
        }

        public final C0094a a(String str, String str2, com.inmobi.commons.core.network.d dVar, int i, long j) {
            long jA;
            long j2;
            long j3;
            String str3;
            String str4;
            String str5;
            String str6;
            Map<String, List<String>> map = dVar.d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA2 = 0;
            long j4 = 0;
            long j5 = 0;
            boolean z = false;
            boolean z2 = false;
            new ArrayList();
            List<String> list = map.get("Date");
            if (list != null && list.size() > 0 && (str6 = map.get("Date").get(0)) != null) {
                jA2 = a(str6);
            }
            List<String> list2 = map.get("Cache-Control");
            if (list2 != null && list2.size() > 0 && (str5 = map.get("Cache-Control").get(0)) != null) {
                String[] strArrSplit = str5.split(",");
                int i2 = 0;
                boolean z3 = false;
                while (i2 < strArrSplit.length) {
                    String strTrim = strArrSplit[i2].trim();
                    if (!strTrim.equals("no-cache") && !strTrim.equals("no-store")) {
                        if (strTrim.startsWith("max-age=")) {
                            try {
                                j4 = Long.parseLong(strTrim.substring(8));
                            } catch (Exception e) {
                                String unused = a.m;
                                e.getMessage();
                            }
                        } else if (strTrim.startsWith("stale-while-revalidate=")) {
                            try {
                                j5 = Long.parseLong(strTrim.substring(23));
                            } catch (Exception e2) {
                                String unused2 = a.m;
                                e2.getMessage();
                            }
                        } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                            z3 = true;
                        }
                    }
                    i2++;
                    j5 = j5;
                }
                z2 = z3;
                z = true;
            }
            List<String> list3 = map.get("Expires");
            if (list3 == null || list3.size() <= 0 || (str4 = map.get("Expires").get(0)) == null) {
                jA = 0;
            } else {
                jA = a(str4);
            }
            List<String> list4 = map.get("Last-Modified");
            if (list4 != null && list4.size() > 0 && (str3 = map.get("Last-Modified").get(0)) != null) {
                a(str3);
            }
            List<String> list5 = map.get("ETag");
            if (list5 != null && list5.size() > 0) {
                map.get("ETag").get(0);
            }
            if (z) {
                long j6 = jCurrentTimeMillis + (1000 * j4);
                j2 = z2 ? j6 : (1000 * j5) + j6;
                j3 = j6;
            } else if (jA2 <= 0 || jA < jA2) {
                j2 = 0;
                j3 = 0;
            } else {
                long j7 = jCurrentTimeMillis + (jA - jA2);
                j2 = j7;
                j3 = j7;
            }
            this.c = str;
            this.d = str2;
            this.b = i;
            this.g = (1000 * j) + jCurrentTimeMillis;
            this.h = j3;
            this.g = Math.min(this.g, j2);
            return this;
        }
    }

    a(int i, @NonNull String str, @Nullable String str2, int i2, long j, long j2, long j3, long j4) {
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = j4;
    }

    public final boolean a() {
        return (this.e == null || this.e.length() == 0 || !inMobiFilesBridge.fileExists(new File(this.e))) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.d.equals(((a) obj).d);
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String toString() {
        return "AdAsset{url='" + this.d + "'}";
    }
}
