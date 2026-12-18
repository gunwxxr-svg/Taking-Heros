package com.moat.analytics.mobile.cha;

import android.os.Build;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f65;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f66;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f67;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static int f68;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private static int f69;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static byte[] f70;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f74 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f73 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f71 = false;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private int f75 = 200;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f72 = 10;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/g;-><clinit>()V");
            safedk_g_clinit_f895107c7b51c05998ce97e3c23db6ba();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/g;-><clinit>()V");
        }
    }

    g(String str) {
        m76(str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x0202  */
    /* JADX WARN: Code duplicated, block: B:106:0x020c  */
    /* JADX WARN: Code duplicated, block: B:107:0x020e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0211  */
    /* JADX WARN: Code duplicated, block: B:11:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c7 A[Catch: Exception -> 0x0131, TryCatch #0 {Exception -> 0x0131, blocks: (B:5:0x0005, B:8:0x0066, B:9:0x0069, B:12:0x0071, B:13:0x0074, B:22:0x00ab, B:25:0x00bc, B:29:0x00c4, B:30:0x00c7, B:88:0x01ad, B:91:0x01c9, B:31:0x00c9, B:40:0x00ff, B:93:0x01ce, B:41:0x010d, B:48:0x0126, B:62:0x015b, B:65:0x0162, B:67:0x0167, B:76:0x0187, B:77:0x018b, B:83:0x01a1, B:86:0x01a9), top: B:111:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015b A[Catch: Exception -> 0x0131, TRY_ENTER, TryCatch #0 {Exception -> 0x0131, blocks: (B:5:0x0005, B:8:0x0066, B:9:0x0069, B:12:0x0071, B:13:0x0074, B:22:0x00ab, B:25:0x00bc, B:29:0x00c4, B:30:0x00c7, B:88:0x01ad, B:91:0x01c9, B:31:0x00c9, B:40:0x00ff, B:93:0x01ce, B:41:0x010d, B:48:0x0126, B:62:0x015b, B:65:0x0162, B:67:0x0167, B:76:0x0187, B:77:0x018b, B:83:0x01a1, B:86:0x01a9), top: B:111:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:67:0x0167 A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #0 {Exception -> 0x0131, blocks: (B:5:0x0005, B:8:0x0066, B:9:0x0069, B:12:0x0071, B:13:0x0074, B:22:0x00ab, B:25:0x00bc, B:29:0x00c4, B:30:0x00c7, B:88:0x01ad, B:91:0x01c9, B:31:0x00c9, B:40:0x00ff, B:93:0x01ce, B:41:0x010d, B:48:0x0126, B:62:0x015b, B:65:0x0162, B:67:0x0167, B:76:0x0187, B:77:0x018b, B:83:0x01a1, B:86:0x01a9), top: B:111:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0172  */
    /* JADX WARN: Code duplicated, block: B:71:0x0176  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:75:0x0186  */
    /* JADX WARN: Code duplicated, block: B:77:0x018b A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #0 {Exception -> 0x0131, blocks: (B:5:0x0005, B:8:0x0066, B:9:0x0069, B:12:0x0071, B:13:0x0074, B:22:0x00ab, B:25:0x00bc, B:29:0x00c4, B:30:0x00c7, B:88:0x01ad, B:91:0x01c9, B:31:0x00c9, B:40:0x00ff, B:93:0x01ce, B:41:0x010d, B:48:0x0126, B:62:0x015b, B:65:0x0162, B:67:0x0167, B:76:0x0187, B:77:0x018b, B:83:0x01a1, B:86:0x01a9), top: B:111:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0190  */
    /* JADX WARN: Code duplicated, block: B:81:0x019c  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1 A[Catch: Exception -> 0x0131, TRY_ENTER, TryCatch #0 {Exception -> 0x0131, blocks: (B:5:0x0005, B:8:0x0066, B:9:0x0069, B:12:0x0071, B:13:0x0074, B:22:0x00ab, B:25:0x00bc, B:29:0x00c4, B:30:0x00c7, B:88:0x01ad, B:91:0x01c9, B:31:0x00c9, B:40:0x00ff, B:93:0x01ce, B:41:0x010d, B:48:0x0126, B:62:0x015b, B:65:0x0162, B:67:0x0167, B:76:0x0187, B:77:0x018b, B:83:0x01a1, B:86:0x01a9), top: B:111:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:9:0x0069 A[Catch: Exception -> 0x0131, FALL_THROUGH, TryCatch #0 {Exception -> 0x0131, blocks: (B:5:0x0005, B:8:0x0066, B:9:0x0069, B:12:0x0071, B:13:0x0074, B:22:0x00ab, B:25:0x00bc, B:29:0x00c4, B:30:0x00c7, B:88:0x01ad, B:91:0x01c9, B:31:0x00c9, B:40:0x00ff, B:93:0x01ce, B:41:0x010d, B:48:0x0126, B:62:0x015b, B:65:0x0162, B:67:0x0167, B:76:0x0187, B:77:0x018b, B:83:0x01a1, B:86:0x01a9), top: B:111:0x0005 }] */
    /* JADX WARN: Switch 'out' block B:67:0x0167 for B:86:0x01a9 already processed. Defaulting to fallback option. */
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
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m76(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moat.analytics.mobile.cha.g.m76(java.lang.String):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m75(JSONObject jSONObject) {
        JSONArray jSONArray;
        int length;
        int i = 0;
        try {
            switch (16 > Build.VERSION.SDK_INT ? ':' : '$') {
                case '$':
                    switch (jSONObject.has(m73(-115, 1138247454, (byte) -93, -565428020).intern()) ? (char) 0 : (char) 1) {
                        default:
                            int i2 = f65 + 71;
                            f69 = i2 % 128;
                            switch (i2 % 2 == 0 ? '`' : '8') {
                                case '`':
                                    jSONArray = jSONObject.getJSONArray(m73(-115, 1138247454, (byte) -93, -565428020).intern());
                                    length = jSONArray.length();
                                    break;
                                default:
                                    jSONArray = jSONObject.getJSONArray(m73(-115, 1138247454, (byte) -93, -565428020).intern());
                                    length = jSONArray.length();
                                    break;
                            }
                            while (true) {
                                switch (i < length ? ')' : (char) 24) {
                                    case 24:
                                        break;
                                    default:
                                        switch (jSONArray.getInt(i) == Build.VERSION.SDK_INT ? (char) 0 : (char) 1) {
                                            case 1:
                                                i++;
                                                break;
                                            default:
                                                int i3 = f65 + 65;
                                                f69 = i3 % 128;
                                                if (i3 % 2 == 0) {
                                                }
                                                return true;
                                        }
                                        break;
                                }
                            }
                        case 1:
                            return false;
                    }
                    break;
                default:
                    int i4 = f69 + 43;
                    f65 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    return true;
            }
        } catch (Exception e) {
            return true;
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a4. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m74(JSONObject jSONObject) {
        String strM177;
        JSONArray jSONArray;
        int length;
        int i = 0;
        try {
            switch (jSONObject.has(m73(-115, 1138247440, (byte) -24, -565428019).intern()) ? (char) 14 : (char) 18) {
                default:
                    int i2 = f65 + 113;
                    f69 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            strM177 = r.m167().m177();
                            jSONArray = jSONObject.getJSONArray(m73(-115, 1138247440, (byte) -24, -565428019).intern());
                            length = jSONArray.length();
                            break;
                        default:
                            strM177 = r.m167().m177();
                            jSONArray = jSONObject.getJSONArray(m73(-115, 1138247440, (byte) -24, -565428019).intern());
                            length = jSONArray.length();
                            break;
                    }
                    while (true) {
                        switch (i < length ? (char) 0 : (char) 1) {
                            case 1:
                                break;
                            default:
                                switch (jSONArray.getString(i).contentEquals(strM177) ? (char) 23 : 'X') {
                                    case 23:
                                        int i3 = f69 + 71;
                                        f65 = i3 % 128;
                                        switch (i3 % 2 != 0 ? (char) 4 : 'O') {
                                        }
                                        return true;
                                    default:
                                        i++;
                                        break;
                                }
                                break;
                        }
                    }
                case 18:
                    return false;
            }
        } catch (Exception e) {
            o.m153(e);
        }
        o.m153(e);
        return false;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean m77(JSONObject jSONObject) {
        try {
            switch (jSONObject.has(m73(-115, 1138247440, (byte) 1, -565428018).intern()) ? '8' : (char) 19) {
                case '8':
                    int i = f65 + 99;
                    f69 = i % 128;
                    if (i % 2 == 0) {
                    }
                    String strM177 = r.m167().m177();
                    JSONArray jSONArray = jSONObject.getJSONArray(m73(-115, 1138247440, (byte) 1, -565428018).intern());
                    int length = jSONArray.length();
                    int i2 = 0;
                    while (true) {
                        switch (i2 < length ? (char) 0 : (char) 1) {
                            case 0:
                                int i3 = f65 + 49;
                                f69 = i3 % 128;
                                switch (i3 % 2 == 0 ? (char) 0 : 'X') {
                                    case 0:
                                        switch (jSONArray.getString(i2).contentEquals(strM177) ? '>' : 'I') {
                                            case '>':
                                                return true;
                                        }
                                    default:
                                        switch (jSONArray.getString(i2).contentEquals(strM177) ? (char) 11 : 'K') {
                                            case 'K':
                                                break;
                                            default:
                                                return true;
                                        }
                                        break;
                                }
                                i2++;
                                break;
                            default:
                                break;
                        }
                    }
                default:
                    return false;
            }
        } catch (Exception e) {
            o.m153(e);
        }
        o.m153(e);
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m78() {
        return this.f73;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final boolean m82() {
        return this.f71;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final int m81() {
        return this.f75;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final int m80() {
        return this.f72;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final int m79() {
        return this.f74 ? t.a.f196 : t.a.f197;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m73(int i, int i2, byte b, int i3) {
        boolean z;
        int i4;
        int i5;
        int i6;
        short[] sArr = null;
        int i7 = 0;
        StringBuilder sb = new StringBuilder();
        int i8 = i + f68;
        switch (i8 == -1 ? (char) 0 : (char) 1) {
            case 1:
                z = false;
                break;
            default:
                z = true;
                break;
        }
        switch (z ? (char) 1 : (char) 0) {
            case 0:
                i4 = i8;
                break;
            default:
                switch (f70 != null ? (char) 0 : (char) 1) {
                    case 0:
                        int i9 = f69 + 87;
                        f65 = i9 % 128;
                        switch (i9 % 2 != 0 ? (char) 0 : (char) 1) {
                            case 1:
                                i4 = (byte) (f70[f66 + i3] + f68);
                                break;
                            default:
                                i4 = (byte) (f70[f66 + i3] + f68);
                                break;
                        }
                        break;
                    default:
                        i4 = (short) (sArr[f66 + i3] + f68);
                        break;
                }
                break;
        }
        switch (i4 > 0 ? '=' : (char) 24) {
            case 24:
                break;
            default:
                int i10 = f66 + ((i3 + i4) - 2);
                switch (z ? 'Q' : 'V') {
                    case 'Q':
                        i7 = 1;
                        break;
                }
                int i11 = i10 + i7;
                char c = (char) (f67 + i2);
                sb.append(c);
                int i12 = 1;
                char c2 = c;
                while (true) {
                    switch (i12 < i4 ? 'U' : ',') {
                        case ',':
                            break;
                        default:
                            int i13 = f65 + 1;
                            f69 = i13 % 128;
                            if (i13 % 2 == 0) {
                            }
                            switch (f70 != null ? 'B' : 'E') {
                                case 'B':
                                    i5 = i11 - 1;
                                    i6 = f70[i11];
                                    break;
                                default:
                                    i5 = i11 - 1;
                                    i6 = sArr[i11];
                                    break;
                            }
                            char c3 = (char) ((i6 ^ b) + c2);
                            sb.append(c3);
                            i12++;
                            c2 = c3;
                            i11 = i5;
                            break;
                    }
                }
                break;
        }
        return sb.toString();
    }

    static void safedk_g_clinit_f895107c7b51c05998ce97e3c23db6ba() {
        f68 = 117;
        f67 = -1138247343;
        f66 = 565428102;
        f70 = new byte[]{-73, 79, -77, 127, -123, -125, -126, 73, 125, -81, 81, -77, 81, 127, -83, -121, 73, -78, 127, 85, -82, -128, 77, -79, 77, -80, -126, 123, -124, 77, -125, -87, -123, 117, -123, 120, -122, 82, -83, -128, -69, -66, 65, -78, 65, -66, 119, -120, -72, 70, 117, -116, 77, -66, -65, 112, -108, 105, -66, 69, 71, -118, 110, -118, 66, -78, 65, 71, -65, 68, 104, -120, 107, -109, -78, 118, -119, 113, -108, -91, -81, -5, 80, -25, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        f65 = 0;
        f69 = 1;
    }
}
