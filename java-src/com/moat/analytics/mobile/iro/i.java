package com.moat.analytics.mobile.iro;

import android.os.Build;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static char[] f330;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static char f331;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static int f332;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f333;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f334 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f337 = false;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f338 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f336 = 200;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f335 = 10;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/i;-><clinit>()V");
            safedk_i_clinit_5a27b0d3ec34cff6e1f062ef8965b3a0();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/i;-><clinit>()V");
        }
    }

    i(String str) {
        m295(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:5:0x0005, B:8:0x0053, B:9:0x0056, B:12:0x005d, B:13:0x0060, B:16:0x0068, B:17:0x006b, B:24:0x0087, B:25:0x0089, B:28:0x009d, B:29:0x00a0, B:32:0x00b7, B:72:0x0165, B:33:0x00ba, B:40:0x00de, B:41:0x00f0, B:49:0x010c, B:73:0x0169), top: B:87:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    /* JADX WARN: Code duplicated, block: B:17:0x006b A[Catch: Exception -> 0x0117, TRY_LEAVE, TryCatch #0 {Exception -> 0x0117, blocks: (B:5:0x0005, B:8:0x0053, B:9:0x0056, B:12:0x005d, B:13:0x0060, B:16:0x0068, B:17:0x006b, B:24:0x0087, B:25:0x0089, B:28:0x009d, B:29:0x00a0, B:32:0x00b7, B:72:0x0165, B:33:0x00ba, B:40:0x00de, B:41:0x00f0, B:49:0x010c, B:73:0x0169), top: B:87:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:9:0x0056 A[Catch: Exception -> 0x0117, FALL_THROUGH, TryCatch #0 {Exception -> 0x0117, blocks: (B:5:0x0005, B:8:0x0053, B:9:0x0056, B:12:0x005d, B:13:0x0060, B:16:0x0068, B:17:0x006b, B:24:0x0087, B:25:0x0089, B:28:0x009d, B:29:0x00a0, B:32:0x00b7, B:72:0x0165, B:33:0x00ba, B:40:0x00de, B:41:0x00f0, B:49:0x010c, B:73:0x0169), top: B:87:0x0005 }] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m295(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moat.analytics.mobile.iro.i.m295(java.lang.String):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m296(JSONObject jSONObject) {
        try {
            switch (16 > Build.VERSION.SDK_INT ? (char) 1 : (char) 0) {
                case 0:
                    switch (jSONObject.has(m297(2, "\u0012\u0001", (byte) 62).intern()) ? 'M' : 'V') {
                        default:
                            JSONArray jSONArray = jSONObject.getJSONArray(m297(2, "\u0012\u0001", (byte) 62).intern());
                            int length = jSONArray.length();
                            int i = 0;
                            while (true) {
                                switch (i < length ? '<' : 'G') {
                                    case '<':
                                        switch (jSONArray.getInt(i) == Build.VERSION.SDK_INT ? (char) 14 : (char) 26) {
                                            case 14:
                                                return true;
                                            default:
                                                i++;
                                                break;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            }
                        case 'V':
                            return false;
                    }
                    break;
                default:
                    int i2 = f333 + 69;
                    f332 = i2 % 128;
                    switch (i2 % 2 == 0 ? '?' : '\'') {
                    }
                    return true;
            }
        } catch (Exception e) {
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static boolean m299(JSONObject jSONObject) {
        try {
            switch (jSONObject.has(m297(2, "\u0004\u0010", (byte) 47).intern()) ? (char) 1 : (char) 0) {
                case 1:
                    String strM351 = p.m344().m351();
                    JSONArray jSONArray = jSONObject.getJSONArray(m297(2, "\u0004\u0010", (byte) 47).intern());
                    int length = jSONArray.length();
                    int i = 0;
                    while (true) {
                        switch (i < length ? '\"' : '8') {
                            case '\"':
                                int i2 = f332 + 115;
                                f333 = i2 % 128;
                                if (i2 % 2 != 0) {
                                }
                                switch (jSONArray.getString(i).contentEquals(strM351) ? (char) 1 : (char) 0) {
                                    case 0:
                                        i++;
                                        break;
                                    default:
                                        int i3 = f332 + 47;
                                        f333 = i3 % 128;
                                        if (i3 % 2 != 0) {
                                        }
                                        return true;
                                }
                                break;
                            default:
                                break;
                        }
                    }
                default:
                    return false;
            }
        } catch (Exception e) {
            o.m337(e);
        }
        o.m337(e);
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m298(JSONObject jSONObject) {
        try {
            switch (jSONObject.has(m297(2, "\u0000\u0015", (byte) 3).intern()) ? (char) 23 : '7') {
                case 23:
                    int i = f333 + 73;
                    f332 = i % 128;
                    if (i % 2 == 0) {
                    }
                    String strM351 = p.m344().m351();
                    JSONArray jSONArray = jSONObject.getJSONArray(m297(2, "\u0000\u0015", (byte) 3).intern());
                    int length = jSONArray.length();
                    int i2 = 0;
                    while (true) {
                        switch (i2 < length ? (char) 0 : (char) 1) {
                            case 1:
                                break;
                            default:
                                switch (jSONArray.getString(i2).contentEquals(strM351) ? (char) 1 : (char) 0) {
                                    case 1:
                                        return true;
                                    default:
                                        i2++;
                                        break;
                                }
                                break;
                        }
                    }
                default:
                    return false;
            }
        } catch (Exception e) {
            o.m337(e);
        }
        o.m337(e);
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m300() {
        return this.f337;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final boolean m302() {
        return this.f338;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final int m301() {
        return this.f336;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final int m304() {
        return this.f335;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final int m303() {
        return this.f334 ? t.c.f421 : t.c.f420;
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static java.lang.String m297(int r12, java.lang.String r13, byte r14) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moat.analytics.mobile.iro.i.m297(int, java.lang.String, byte):java.lang.String");
    }

    static void safedk_i_clinit_5a27b0d3ec34cff6e1f062ef8965b3a0() {
        f331 = (char) 5;
        f330 = new char[]{'s', 'a', '2', 'b', 'c', '3', '4', '1', '8', '9', 'f', '0', '6', 'd', 'e', '5', 'o', 'n', 'i', 'p', 'l', 't', 'u', 'v', 'w'};
        f333 = 0;
        f332 = 1;
    }
}
