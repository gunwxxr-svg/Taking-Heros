package com.applovin.impl.a;

import com.applovin.impl.sdk.ad;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinSdk;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    private String a;
    private String b;
    private String c;
    private long d = -1;
    private int e = -1;

    private l() {
    }

    private static int a(String str, g gVar) {
        if ("start".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if ("midpoint".equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!"complete".equalsIgnoreCase(str)) {
            return -1;
        }
        if (gVar != null) {
            return gVar.i();
        }
        return 95;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    public static l a(gj gjVar, g gVar, AppLovinSdk appLovinSdk) {
        long seconds;
        if (gjVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strC = gjVar.c();
            if (!gh.isValidString(strC)) {
                appLovinSdk.getLogger().e("VastTracker", "Unable to create tracker. Could not find URL.");
                return null;
            }
            l lVar = new l();
            lVar.c = strC;
            lVar.a = gjVar.b().get("id");
            lVar.b = gjVar.b().get("event");
            lVar.e = a(lVar.a(), gVar);
            String str = gjVar.b().get("offset");
            if (gh.isValidString(str)) {
                String strTrim = str.trim();
                if (strTrim.contains("%")) {
                    lVar.e = gh.e(strTrim.substring(0, strTrim.length() - 1));
                } else if (strTrim.contains(":")) {
                    List<String> listA = ad.a(strTrim, ":");
                    int size = listA.size();
                    if (size > 0) {
                        long j = 0;
                        int i = size - 1;
                        while (i >= 0) {
                            String str2 = listA.get(i);
                            if (gh.d(str2)) {
                                int i2 = Integer.parseInt(str2);
                                if (i == size - 1) {
                                    seconds = ((long) i2) + j;
                                } else if (i == size - 2) {
                                    seconds = TimeUnit.MINUTES.toSeconds(i2) + j;
                                } else if (i == size - 3) {
                                    seconds = TimeUnit.HOURS.toSeconds(i2) + j;
                                } else {
                                    seconds = j;
                                }
                            } else {
                                seconds = j;
                            }
                            i--;
                            j = seconds;
                        }
                        lVar.d = j;
                        lVar.e = -1;
                    }
                } else {
                    appLovinSdk.getLogger().e("VastTracker", "Unable to parse time offset from rawOffsetString = " + strTrim);
                }
            }
            return lVar;
        } catch (Throwable th) {
            appLovinSdk.getLogger().e("VastTracker", "Error occurred while initializing", th);
        }
    }

    public String a() {
        return this.b;
    }

    public boolean a(long j, int i) {
        boolean z = this.d >= 0;
        boolean z2 = j >= this.d;
        boolean z3 = this.e >= 0;
        boolean z4 = i >= this.e;
        if (z && z2) {
            return true;
        }
        return z3 && z4;
    }

    public String b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.d != lVar.d || this.e != lVar.e) {
            return false;
        }
        if (this.a != null) {
            if (!this.a.equals(lVar.a)) {
                return false;
            }
        } else if (lVar.a != null) {
            return false;
        }
        if (this.b != null) {
            if (!this.b.equals(lVar.b)) {
                return false;
            }
        } else if (lVar.b != null) {
            return false;
        }
        return this.c.equals(lVar.c);
    }

    public int hashCode() {
        return ((((((((this.a != null ? this.a.hashCode() : 0) * 31) + (this.b != null ? this.b.hashCode() : 0)) * 31) + this.c.hashCode()) * 31) + ((int) (this.d ^ (this.d >>> 32)))) * 31) + this.e;
    }

    public String toString() {
        return "VastTracker{identifier='" + this.a + "', event='" + this.b + "', uriString='" + this.c + "', offsetSeconds=" + this.d + ", offsetPercent=" + this.e + '}';
    }
}
