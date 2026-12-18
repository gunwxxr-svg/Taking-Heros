package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements ad {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f1725;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static long f1726;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char[] f1727;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f1728;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f1729 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f1731 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f1730 = 0;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/y;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/y;-><clinit>()V");
            safedk_y_clinit_7542aeec20ffab79f2f6b5c9e28d5e05();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/y;-><clinit>()V");
        }
    }

    static void safedk_y_clinit_7542aeec20ffab79f2f6b5c9e28d5e05() {
        f1728 = 0;
        f1725 = 1;
        f1726 = 6337852557989530838L;
        f1727 = new char[]{57542, 44055, 31102, 'S', 19609, 39395, 59087, 13076, 32879, 52516, 6555, 26304, 46070, '/', 19828, 39524, 59047, 13265, 33016, 52515, 6745, 26466, 45964, 221, 19949, 39440, 59221, 13410, 'E', 19620, 39390, 59117, 13098, 32782, 52599, 6591, 26308, 46066, '5', 19804, 39535, 59134, 13301, 33018, 52496, 6725, 26442, 45966, 193, 19947, 39446, 59162, 13413, 32911, 52696, 'E', 19620, 39390, 59117, 13098, 32782, 52579, 6591, 26308, 46066, '5', 19804, 39535, 59134, 13301, 33018, 52496, 6725, 26442, 45966, 193, 19947, 39446, 59162, 13413, 32911, 52696, 41053, 60602, 14784, 18157, 37634, 8286, 28001, 47523, 50910, 'a', 19622, 39388, 59121, 13118, 32834, 52605, 6591, 26306, 45995, '8', 19795, 39548, 59071, 'a', 19632, 39411, 59126, 13098, 32847, 52586, 6579, 26324, 'a', 19618, 39384, 59120, 13105, 32844, 52593, 6574, 26329, 46057, '2', 19835, 39532, 39021, 16952, 'c', 43733, 58881, 13175, 19524, 39311, 10993, 26581, 45826, 25947, 10644, 64739, 54544, 39374, 19637, 13206, 58948, 21772, 6154, 52424, 46008, 26249, 54594, 38954, 33321, 52984, 7099, 25786, 45410, 530, 13294, 32574, 43590, 54627, 180, 46040, 63313, 48000, 28391, 4558, 50177, 30586, 14928, 61117, 37372, 17623, 63241, 47727, 'y', 19631, 39381, 59131, 13173, 32867, 52553, 6647, 26324, 46050, '|', 19802, 39520, 59108, 13273, 32999, 52570, 6725, 26495, 23019, 5434, 49273, 49019, 27302, 55749, 38138, 16421, 16201, 22122, 6813, 53222, 45195, 25875, 54904, 39751, 20383, 12538, 58827, 22043, 38762, 56230, 3824, 29154, 42042, 5966, 23151, 36540, 'a', 19632, 17203, 4050, 55976, 42395, 28764, 50040, 36373, 23241, 9650, 61572, 17219, 3626, 55577, 42376, 28803, 50060, 36454, 22835, 9276, 61688, 17335, 3741, 55648, 42092, 30482, 50161, 36525, 22935};
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ int m1393(y yVar) {
        int i = f1725 + 107;
        f1728 = i % 128;
        if (i % 2 != 0) {
        }
        int i2 = yVar.f1730;
        yVar.f1730 = i2 + 1;
        int i3 = f1728 + 105;
        f1725 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return i2;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m1396(y yVar) {
        int i = f1725 + 93;
        f1728 = i % 128;
        if (i % 2 != 0) {
        }
        boolean z = yVar.f1731;
        int i2 = f1725 + 15;
        f1728 = i2 % 128;
        switch (i2 % 2 != 0 ? 'Q' : 'B') {
            default:
                Object obj = null;
                super.hashCode();
            case 'B':
                return z;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ int m1397(y yVar) {
        int i;
        int i2 = f1725 + 97;
        f1728 = i2 % 128;
        switch (i2 % 2 != 0 ? 'c' : (char) 3) {
            case 3:
                i = yVar.f1730;
                break;
            default:
                i = yVar.f1730;
                int i3 = 90 / 0;
                break;
        }
        int i4 = f1725 + 63;
        f1728 = i4 % 128;
        switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super.hashCode();
            default:
                return i;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ boolean m1402(y yVar) {
        int i = f1725 + 95;
        f1728 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                boolean z = yVar.f1729;
                Object[] objArr = null;
                int length = objArr.length;
                return z;
            default:
                return yVar.f1729;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static void m1403(Context context, JSONObject jSONObject) {
        int i = f1728 + 109;
        f1725 = i % 128;
        try {
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    jSONObject.put(m1398((char) 57511, 3, 0).intern(), m1401(context));
                    break;
                default:
                    jSONObject.put(m1398((char) 57511, 2, 1).intern(), m1401(context));
                    break;
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1398((char) 0, 25, 3).intern(), m1398((char) 0, 27, 28).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m1401(Context context) {
        String appsFlyerUID = null;
        int i = f1725 + 63;
        f1728 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(context);
            int i2 = f1725 + 121;
            f1728 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        } catch (Throwable th) {
            bo.m980(m1398((char) 0, 25, 3).intern(), m1398((char) 0, 27, 55).intern(), m1398((char) 40988, 9, 82).intern(), th, null);
        }
        return appsFlyerUID;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011b  */
    /* JADX WARN: Switch 'out' block B:3:0x001b for B:5:0x001f already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Map<String, String> m1394(Context context, String str) {
        String str2;
        int iIndexOf;
        String strIntern;
        String str3;
        String strSubstring;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] strArrSplit = str.split(m1398((char) 38987, 1, 127).intern());
        boolean z2 = false;
        int length = strArrSplit.length;
        int i = 0;
        while (true) {
            switch (i < length ? '(' : (char) 7) {
                case 7:
                    break;
                default:
                    int i2 = f1725 + 69;
                    f1728 = i2 % 128;
                    if (i2 % 2 == 0 ? (iIndexOf = (str2 = strArrSplit[i]).indexOf(m1398((char) 16901, 1, 128).intern())) > 0 : (iIndexOf = (str2 = strArrSplit[i]).indexOf(m1398((char) 16901, 0, 11347).intern())) > 0) {
                        strIntern = str2.substring(0, iIndexOf);
                        str3 = str2;
                    } else {
                        strIntern = str2;
                        str3 = str2;
                    }
                    if (!linkedHashMap.containsKey(strIntern)) {
                        if (!strIntern.equals(m1398((char) 0, 1, 129).intern())) {
                            if (!strIntern.equals(m1398((char) 25899, 3, TsExtractor.TS_STREAM_TYPE_DTS).intern())) {
                                switch (strIntern.equals(m1398((char) 33352, 6, 153).intern()) ? (char) 1 : (char) 0) {
                                    case 1:
                                        int i3 = f1725 + 107;
                                        f1728 = i3 % 128;
                                        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                                            case 0:
                                                z = true;
                                                strIntern = m1398((char) 13199, 6, 159).intern();
                                                break;
                                            default:
                                                z = false;
                                                strIntern = m1398((char) 13199, 81, 2985).intern();
                                                break;
                                        }
                                        break;
                                    default:
                                        z = z2;
                                        break;
                                }
                            } else {
                                strIntern = m1398((char) 54653, 12, 141).intern();
                                z = z2;
                            }
                        } else {
                            int i4 = f1728 + 65;
                            f1725 = i4 % 128;
                            if (i4 % 2 == 0) {
                                strIntern = m1398((char) 43702, 53, 18701).intern();
                                z = z2;
                            } else {
                                strIntern = m1398((char) 43702, 8, TsExtractor.TS_STREAM_TYPE_HDMV_DTS).intern();
                                z = z2;
                            }
                        }
                        linkedHashMap.put(strIntern, new String());
                        z2 = z;
                    }
                    if (iIndexOf > 0) {
                        switch (str3.length() > iIndexOf + 1 ? 'Q' : (char) 25) {
                            case 25:
                                strSubstring = null;
                                break;
                            default:
                                strSubstring = str3.substring(iIndexOf + 1);
                                break;
                        }
                    } else {
                        strSubstring = null;
                    }
                    linkedHashMap.put(strIntern, strSubstring);
                    i++;
                    break;
            }
            try {
                if (!linkedHashMap.containsKey(m1398((char) 63288, 12, 165).intern())) {
                    linkedHashMap.put(m1398((char) 63288, 12, 165).intern(), new SimpleDateFormat(m1398((char) 0, 19, 177).intern()).format(new Date(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime)));
                }
            } catch (Exception e) {
            }
            if (!linkedHashMap.containsKey(m1398((char) 22922, 9, 196).intern())) {
                linkedHashMap.put(m1398((char) 22922, 9, 196).intern(), m1398((char) 22052, 11, 205).intern());
            }
            if (z2) {
                linkedHashMap.remove(m1398((char) 54653, 12, 141).intern());
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Map<String, String> m1395(String str) {
        Object obj = null;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                switch (!Arrays.asList(m1398((char) 38659, 8, 216).intern()).contains(next) ? ':' : '\n') {
                    case ':':
                        map.put(next, jSONObject.getString(next));
                        break;
                }
            }
            int i = f1725 + 95;
            f1728 = i % 128;
            if (i % 2 != 0) {
            }
            int i2 = f1728 + 87;
            f1725 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    super.hashCode();
                    return map;
                default:
                    return map;
            }
        } catch (JSONException e) {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class a implements AppsFlyerConversionListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static int f1738;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static char f1739;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static int f1740;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private Context f1741;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private v f1742;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private AppsFlyerConversionListener f1744;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/y$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/y$a;-><clinit>()V");
                safedk_y$a_clinit_3ff0df02c29f25be5a91bc9f659feab2();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/y$a;-><clinit>()V");
            }
        }

        static void safedk_y$a_clinit_3ff0df02c29f25be5a91bc9f659feab2() {
            f1740 = 0;
            f1738 = 1;
            f1739 = (char) 33089;
        }

        a(Context context, AppsFlyerConversionListener appsFlyerConversionListener, v vVar) {
            this.f1741 = context.getApplicationContext();
            this.f1744 = appsFlyerConversionListener;
            this.f1742 = vVar;
        }

        public final void onInstallConversionDataLoaded(Map<String, String> map) {
            int i = f1738 + 81;
            f1740 = i % 128;
            try {
                switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        y.m1400(y.this, this.f1741, map, this.f1742);
                        break;
                    default:
                        y.m1400(y.this, this.f1741, map, this.f1742);
                        int i2 = 43 / 0;
                        break;
                }
            } catch (Throwable th) {
                bo.m976(m1405("얽\uee6f씣ႛ\udd8c\uf289ᆭ㸅\uf0aa꾑䬣冼\uda49❾믒㧊삎䘭辕\uf1ff\ue039욝ሸ䄅姦", "\u0000\u0000\u0000\u0000", "汰댼쯿⽏", -5030804, (char) 0).intern(), m1405("輰ꁍ툍쮪䡎濨⤋㊔Ӧ\ue09c띤茵\uf492숭샏埘\u07bf硫ᅦ骵\u0a79횊\ue4f8ퟩយቚ\ue1bbᆃ⦱齶턋ၩ\ueb9e儂\uf64b趫蛺\u1cc8", "\u0000\u0000\u0000\u0000", "\ud8ecጱ蛸꼻", 0, (char) 0).intern(), th, false);
            }
            switch (this.f1744 != null ? (char) 1 : (char) 0) {
                case 1:
                    this.f1744.onInstallConversionDataLoaded(map);
                    int i3 = f1740 + 35;
                    f1738 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    break;
            }
        }

        public final void onInstallConversionFailure(String str) {
            int i = f1738 + 9;
            f1740 = i % 128;
            if (i % 2 != 0) {
            }
            switch (this.f1744 != null ? 'B' : (char) 27) {
                case 'B':
                    this.f1744.onInstallConversionFailure(str);
                    break;
            }
            int i2 = f1738 + 91;
            f1740 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        }

        public final void onAppOpenAttribution(Map<String, String> map) {
            int i = f1738 + 47;
            f1740 = i % 128;
            if (i % 2 != 0) {
            }
            switch (this.f1744 != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i2 = f1740 + 117;
                    f1738 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    this.f1744.onAppOpenAttribution(map);
                    break;
            }
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0027. Please report as an issue. */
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
        public final void onAttributionFailure(java.lang.String r5) {
            /*
                r4 = this;
                r1 = 1
                r0 = 0
                com.appsflyer.AppsFlyerConversionListener r2 = r4.f1744
                if (r2 == 0) goto L2b
                r2 = r1
            L7:
                switch(r2) {
                    case 0: goto L2a;
                    default: goto La;
                }
            La:
                int r2 = com.soomla.traceback.i.y.a.f1738
                int r2 = r2 + 105
                int r3 = r2 % 128
                com.soomla.traceback.i.y.a.f1740 = r3
                int r2 = r2 % 2
                if (r2 == 0) goto L16
            L16:
                com.appsflyer.AppsFlyerConversionListener r2 = r4.f1744
                r2.onAttributionFailure(r5)
                int r2 = com.soomla.traceback.i.y.a.f1740
                int r2 = r2 + 115
                int r3 = r2 % 128
                com.soomla.traceback.i.y.a.f1738 = r3
                int r2 = r2 % 2
                if (r2 != 0) goto L2d
            L27:
                switch(r0) {
                    case 1: goto L2a;
                    default: goto L2a;
                }
            L2a:
                return
            L2b:
                r2 = r0
                goto L7
            L2d:
                r0 = r1
                goto L27
            */
            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.y.a.onAttributionFailure(java.lang.String):void");
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m1405(String str, String str2, String str3, int i, char c) {
            Object charArray;
            char[] charArray2;
            Object charArray3;
            switch (str3 != null ? (char) 1 : (char) 0) {
                case 1:
                    charArray = str3.toCharArray();
                    break;
                default:
                    charArray = str3;
                    break;
            }
            char[] cArr = (char[]) charArray;
            switch (str2 != null ? '%' : 'K') {
                case 'K':
                    charArray2 = str2;
                    break;
                default:
                    int i2 = f1740 + 93;
                    f1738 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    charArray2 = str2.toCharArray();
                    int i3 = f1738 + 47;
                    f1740 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    break;
            }
            char[] cArr2 = charArray2;
            switch (str != null ? '4' : ':') {
                case '4':
                    charArray3 = str.toCharArray();
                    break;
                default:
                    charArray3 = str;
                    break;
            }
            char[] cArr3 = (char[]) charArray3;
            char[] cArr4 = (char[]) cArr.clone();
            char[] cArr5 = (char[]) cArr2.clone();
            cArr4[0] = (char) (cArr4[0] ^ c);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr3.length;
            char[] cArr6 = new char[length];
            int i4 = 0;
            while (true) {
                switch (i4 < length ? (char) 0 : (char) 1) {
                    case 1:
                        return new String(cArr6);
                    default:
                        com.soomla.traceback.i.a.m575(cArr4, cArr5, i4);
                        cArr6[i4] = (char) (((long) (cArr3[i4] ^ cArr4[(i4 + 3) % 4])) ^ ((long) f1739));
                        i4++;
                        break;
                }
            }
        }
    }

    @Override // com.soomla.traceback.i.ad
    /* JADX INFO: renamed from: ˏ */
    public final void mo583(final Context context, final v vVar) {
        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.y.4
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                y.m1404(y.this, context, vVar);
            }
        });
        new Handler(Looper.getMainLooper()).postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.i.y.2
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                if (y.m1396(y.this) && !y.m1402(y.this)) {
                    try {
                        y.m1393(y.this);
                        y.m1400(y.this, context, y.m1399(context), vVar);
                    } catch (Exception e) {
                        if ((e instanceof RuntimeException) && y.m1397(y.this) < 20) {
                            new Handler().postDelayed(this, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        }
                    }
                }
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        int i = f1728 + 75;
        f1725 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002f A[Catch: Throwable -> 0x0051, PHI: r0
      0x002f: PHI (r0v14 com.appsflyer.AppsFlyerConversionListener) = (r0v6 com.appsflyer.AppsFlyerConversionListener), (r0v18 com.appsflyer.AppsFlyerConversionListener) binds: [B:18:0x0098, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Throwable -> 0x0051, blocks: (B:6:0x0013, B:8:0x002f, B:9:0x003b, B:17:0x007e), top: B:22:0x0010 }] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1404(y yVar, Context context, v vVar) {
        AppsFlyerConversionListener appsFlyerConversionListener;
        Object obj = null;
        int i = f1725 + 13;
        f1728 = i % 128;
        try {
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    Field fieldM1085 = bt.m1085(AppsFlyerLib.getInstance(), AppsFlyerConversionListener.class);
                    fieldM1085.setAccessible(true);
                    appsFlyerConversionListener = (AppsFlyerConversionListener) fieldM1085.get(AppsFlyerLib.getInstance());
                    if (!(appsFlyerConversionListener instanceof a)) {
                        AppsFlyerLib.getInstance().registerConversionListener(context, yVar.new a(context, appsFlyerConversionListener, vVar));
                    }
                    break;
                default:
                    Field fieldM1086 = bt.m1085(AppsFlyerLib.getInstance(), AppsFlyerConversionListener.class);
                    fieldM1086.setAccessible(true);
                    appsFlyerConversionListener = (AppsFlyerConversionListener) fieldM1086.get(AppsFlyerLib.getInstance());
                    if (!(appsFlyerConversionListener instanceof a)) {
                        AppsFlyerLib.getInstance().registerConversionListener(context, yVar.new a(context, appsFlyerConversionListener, vVar));
                    }
                    break;
            }
            yVar.f1731 = true;
            int i2 = f1725 + 103;
            f1728 = i2 % 128;
            switch (i2 % 2 != 0 ? '^' : (char) 22) {
                case '^':
                    super.hashCode();
                    break;
            }
        } catch (Throwable th) {
            bo.m980(m1398((char) 0, 25, 3).intern(), m1398((char) 17270, 28, 226).intern(), m1398((char) 40988, 9, 82).intern(), th, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
    
        if (r0.length() > 0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.util.Map m1399(android.content.Context r7) throws java.lang.RuntimeException {
        /*
            r2 = 1
            r6 = 0
            r1 = 0
            int r0 = com.soomla.traceback.i.y.f1728
            int r0 = r0 + 73
            int r3 = r0 % 128
            com.soomla.traceback.i.y.f1725 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto Lf
        Lf:
            r0 = 14
            r3 = 91
            java.lang.String r0 = m1398(r1, r0, r3)
            java.lang.String r0 = r0.intern()
            android.content.SharedPreferences r3 = r7.getSharedPreferences(r0, r1)
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r4 = r0.getReferrer(r7)
            if (r4 == 0) goto L51
            int r0 = r4.length()
            if (r0 <= 0) goto L51
            int r0 = com.soomla.traceback.i.y.f1725
            int r0 = r0 + 103
            int r5 = r0 % 128
            com.soomla.traceback.i.y.f1728 = r5
            int r0 = r0 % 2
            if (r0 == 0) goto L3b
        L3b:
            r0 = 9
            r5 = 105(0x69, float:1.47E-43)
            java.lang.String r0 = m1398(r1, r0, r5)
            java.lang.String r0 = r0.intern()
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto Lb3
            r0 = r1
        L4e:
            switch(r0) {
                case 0: goto L9f;
                default: goto L51;
            }
        L51:
            r0 = 13
            r4 = 114(0x72, float:1.6E-43)
            java.lang.String r0 = m1398(r1, r0, r4)
            java.lang.String r0 = r0.intern()
            java.lang.String r0 = r3.getString(r0, r6)
            if (r0 == 0) goto L7b
            int r3 = com.soomla.traceback.i.y.f1728
            int r3 = r3 + 99
            int r4 = r3 % 128
            com.soomla.traceback.i.y.f1725 = r4
            int r3 = r3 % 2
            if (r3 != 0) goto L87
            int r3 = r0.length()
            super.hashCode()
            if (r3 <= 0) goto Lb1
        L78:
            switch(r2) {
                case 1: goto L8d;
                default: goto L7b;
            }
        L7b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L81:
            java.util.Map r0 = m1394(r7, r4)
        L85:
        L86:
            return r0
        L87:
            int r1 = r0.length()
            if (r1 <= 0) goto L7b
        L8d:
            java.util.Map r0 = m1395(r0)
            int r1 = com.soomla.traceback.i.y.f1725
            int r1 = r1 + 45
            int r2 = r1 % 128
            com.soomla.traceback.i.y.f1728 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L9d
        L9d:
        L9e:
            goto L86
        L9f:
            int r0 = com.soomla.traceback.i.y.f1728
            int r0 = r0 + 11
            int r1 = r0 % 128
            com.soomla.traceback.i.y.f1725 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L81
            java.util.Map r0 = m1394(r7, r4)
            int r1 = r6.length
            goto L85
        Lb1:
            r2 = r1
            goto L78
        Lb3:
            r0 = r2
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.y.m1399(android.content.Context):java.util.Map");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1400(y yVar, Context context, Map map, v vVar) {
        int i = f1725 + 33;
        f1728 = i % 128;
        switch (i % 2 != 0 ? 'b' : '=') {
            case 'b':
                vVar.m1357(m1398((char) 0, 2, 28081).intern(), (Map<String, String>) map, m1401(context));
                yVar.f1729 = true;
                break;
            default:
                vVar.m1357(m1398((char) 0, 2, 224).intern(), (Map<String, String>) map, m1401(context));
                yVar.f1729 = true;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0012 for B:7:0x0015 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1398(char c, int i, int i2) {
        int i3;
        char[] cArr;
        int i4;
        int i5 = f1725 + 17;
        f1728 = i5 % 128;
        if (i5 % 2 != 0) {
            i3 = 1;
            cArr = new char[i];
        } else {
            i3 = 0;
            cArr = new char[i];
        }
        while (true) {
            switch (i3 < i ? (char) 4 : (char) 28) {
                case 28:
                    break;
                default:
                    int i6 = f1725 + 119;
                    f1728 = i6 % 128;
                    switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            cArr[i3] = (char) ((((long) f1727[i2 >> i3]) + (((long) i3) - f1726)) - ((long) c));
                            i4 = i3 + 120;
                            break;
                        default:
                            cArr[i3] = (char) ((((long) f1727[i2 + i3]) ^ (((long) i3) * f1726)) ^ ((long) c));
                            i4 = i3 + 1;
                            break;
                    }
                    i3 = i4;
                    break;
            }
            return new String(cArr);
        }
    }
}
