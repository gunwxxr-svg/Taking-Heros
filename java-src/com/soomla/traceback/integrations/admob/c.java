package com.soomla.traceback.integrations.admob;

import android.support.v4.view.PointerIconCompat;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.ads.AdListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SafeRunnable;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
abstract class c extends ConnectorAdListener {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1778;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f1779;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f1780;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static final List<String> f1781 = null;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f1782;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Map<String, JSONObject> f1783;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Set<String> f1784;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/c;-><clinit>()V");
            safedk_c_clinit_6a6e41385032c438d9b36135a2e2ede7();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/c;-><clinit>()V");
        }
    }

    c(f fVar) {
        super(fVar);
        this.f1784 = new HashSet();
        this.f1783 = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r8 == null) goto L6;
     */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final org.json.JSONObject m1460(org.json.JSONObject r8) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.c.m1460(org.json.JSONObject):org.json.JSONObject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:22:0x006e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static java.lang.String m1453(java.lang.String r5) {
        /*
            r1 = 5
            android.net.UrlQuerySanitizer r2 = new android.net.UrlQuerySanitizer     // Catch: java.lang.Exception -> L6e
            r2.<init>(r5)     // Catch: java.lang.Exception -> L6e
            r0 = 127(0x7f, float:1.78E-43)
            r3 = 5
            r4 = 37857(0x93e1, float:5.3049E-41)
            java.lang.String r0 = m1455(r0, r3, r4)     // Catch: java.lang.Exception -> L6e
            java.lang.String r0 = r0.intern()     // Catch: java.lang.Exception -> L6e
            boolean r0 = r2.hasParameter(r0)     // Catch: java.lang.Exception -> L6e
            if (r0 == 0) goto L69
            r0 = 0
        L1b:
            switch(r0) {
                case 0: goto L44;
                default: goto L1e;
            }
        L1e:
            r0 = 0
            int r2 = com.soomla.traceback.integrations.admob.c.f1782
            int r2 = r2 + 107
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.c.f1778 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L6b
        L2b:
            switch(r1) {
                case 5: goto L63;
                default: goto L2f;
            }
        L2f:
            return r0
        L30:
            r0 = 127(0x7f, float:1.78E-43)
            r3 = 5
            r4 = 37857(0x93e1, float:5.3049E-41)
            java.lang.String r0 = m1455(r0, r3, r4)     // Catch: java.lang.Exception -> L6e
            java.lang.String r0 = r0.intern()     // Catch: java.lang.Exception -> L6e
            java.lang.String r0 = r2.getValue(r0)     // Catch: java.lang.Exception -> L6e
        L42:
            goto L2f
        L44:
            int r0 = com.soomla.traceback.integrations.admob.c.f1778
            int r0 = r0 + 13
            int r3 = r0 % 128
            com.soomla.traceback.integrations.admob.c.f1782 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L30
            r0 = 126(0x7e, float:1.77E-43)
            r3 = 4
            r4 = 37857(0x93e1, float:5.3049E-41)
            java.lang.String r0 = m1455(r0, r3, r4)     // Catch: java.lang.Exception -> L6e
            java.lang.String r0 = r0.intern()     // Catch: java.lang.Exception -> L6e
            java.lang.String r0 = r2.getValue(r0)     // Catch: java.lang.Exception -> L6e
            goto L42
        L63:
            r1 = 79
            int r1 = r1 / 0
            goto L2f
        L69:
            r0 = 1
            goto L1b
        L6b:
            r1 = 52
            goto L2b
        L6e:
            r0 = move-exception
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.c.m1453(java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1463(JSONObject jSONObject, Advertising.AdType adType, String str, JSONObject jSONObject2, JSONObject jSONObject3, boolean z) {
        switch (z ? '5' : '^') {
            case '^':
                break;
            default:
                int i = f1778 + 69;
                f1782 = i % 128;
                switch (i % 2 != 0 ? 'M' : (char) 29) {
                    case 29:
                        this.f1784.add(jSONObject.optString(this.EVENT_KEY_AD_HASH));
                        break;
                    default:
                        this.f1784.add(jSONObject.optString(this.EVENT_KEY_AD_HASH));
                        int i2 = 41 / 0;
                        break;
                }
                int i3 = f1778 + 43;
                f1782 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                break;
        }
        m1462(jSONObject, adType, str, jSONObject2, jSONObject3);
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
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1462(org.json.JSONObject r8, com.soomla.traceback.Advertising.AdType r9, java.lang.String r10, org.json.JSONObject r11, org.json.JSONObject r12) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.c.m1462(org.json.JSONObject, com.soomla.traceback.Advertising$AdType, java.lang.String, org.json.JSONObject, org.json.JSONObject):void");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected final JSONObject m1459(JSONObject jSONObject, Advertising.AdType adType, String str, JSONObject jSONObject2) {
        int i = f1778 + 121;
        f1782 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Object[] objArr = null;
                int length = objArr.length;
                if (jSONObject2 != null) {
                    getAgent().copyJSONEntries(jSONObject, jSONObject2);
                }
                break;
            default:
                switch (jSONObject2 == null ? (char) 0 : (char) 1) {
                    case 0:
                        break;
                    default:
                        getAgent().copyJSONEntries(jSONObject, jSONObject2);
                        break;
                }
                break;
        }
        String strM1447 = m1447(str);
        if (!strM1447.equals(m1455(754, 3, (char) 21282).intern())) {
            int i2 = f1782 + 85;
            f1778 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            getAgent().copyJSONEntries(jSONObject, m1454(strM1447, str, adType));
            switch (strM1447.equals(m1455(757, 3, (char) 0).intern()) ? (char) 17 : (char) 11) {
                case 17:
                    int i3 = f1782 + 67;
                    f1778 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    if (jSONObject2 != null) {
                        int i4 = f1782 + 111;
                        f1778 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        if (jSONObject2.length() != 0) {
                            strM1447 = m1455(754, 3, (char) 21282).intern();
                        }
                    }
                    break;
            }
        }
        getAgent().copyJSONEntries(jSONObject, m1448(adType, str, strM1447));
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1454(String str, String str2, Advertising.AdType adType) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM1448 = m1448(adType, str2, str);
        try {
            jSONObjectM1448.put(this.EVENT_KEY_INTG, jSONObjectM1448.remove(this.EVENT_KEY_INTEGRATION));
            jSONObject.put(this.EVENT_KEY_MEDIATION, jSONObjectM1448);
        } catch (JSONException e) {
            LogUtils.LogError(m1455(65, 22, (char) 23726).intern(), m1455(760, 29, (char) 41911).intern(), e);
        }
        int i = f1778 + 87;
        f1782 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i2 = 16 / 0;
            case 1:
                return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m1448(Advertising.AdType adType, String str, String str2) {
        int i;
        Integer numValueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            String strM1451 = m1451(str);
            jSONObject.put(m1455(789, 6, (char) 18256).intern(), strM1451);
            switch (strM1451 != null ? (char) 1 : (char) 0) {
                case 1:
                    int i2 = f1778 + 103;
                    f1782 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 1:
                            switch (strM1451.equals(str) ? (char) 1 : (char) 0) {
                                case 1:
                                    break;
                                default:
                                    i = f1782 + 43;
                                    f1778 = i % 128;
                                    if (i % 2 == 0) {
                                    }
                                    jSONObject.put(m1455(795, 7, (char) 32263).intern(), str);
                                    break;
                            }
                            break;
                        default:
                            boolean zEquals = strM1451.equals(str);
                            Object[] objArr = null;
                            int length = objArr.length;
                            if (!zEquals) {
                                i = f1782 + 43;
                                f1778 = i % 128;
                                if (i % 2 == 0) {
                                }
                                jSONObject.put(m1455(795, 7, (char) 32263).intern(), str);
                            }
                            break;
                    }
                    break;
            }
            String str3 = this.EVENT_KEY_AD_TYPE;
            if (adType != null) {
                numValueOf = Integer.valueOf(adType.getValue());
            } else {
                int i3 = f1778 + 65;
                f1782 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                numValueOf = null;
            }
            jSONObject.put(str3, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, str2);
            jSONObject.put(this.EVENT_KEY_IV, m1455(802, 5, (char) 0).intern());
            jSONObject.put(this.EVENT_KEY_SIV, ((f) getConnector()).m1477());
        } catch (JSONException e) {
            LogUtils.LogError(m1455(65, 22, (char) 23726).intern(), new StringBuilder().append(m1455(807, 27, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1447(String str) {
        String strIntern;
        int i;
        switch (!TextUtils.isEmpty(str) ? '+' : '#') {
            case '+':
                int i2 = f1778 + 109;
                f1782 = i2 % 128;
                if (i2 % 2 != 0) {
                    switch (str.startsWith(m1455(28401, 89, (char) 0).intern()) ? (char) 0 : (char) 1) {
                        case 1:
                            if (!str.startsWith(m1455(847, 3, (char) 0).intern())) {
                                strIntern = m1455(757, 3, (char) 0).intern();
                                i = f1778 + 111;
                                f1782 = i % 128;
                                if (i % 2 != 0) {
                                    return strIntern;
                                }
                                Object[] objArr = null;
                                int length = objArr.length;
                                return strIntern;
                            }
                            break;
                        default:
                            return m1455(754, 3, (char) 21282).intern();
                    }
                } else {
                    switch (str.startsWith(m1455(834, 13, (char) 0).intern()) ? (char) 0 : (char) 1) {
                        case 1:
                            if (!str.startsWith(m1455(847, 3, (char) 0).intern())) {
                                strIntern = m1455(757, 3, (char) 0).intern();
                                i = f1778 + 111;
                                f1782 = i % 128;
                                if (i % 2 != 0) {
                                    return strIntern;
                                }
                                Object[] objArr2 = null;
                                int length2 = objArr2.length;
                                return strIntern;
                            }
                            break;
                        default:
                            return m1455(754, 3, (char) 21282).intern();
                    }
                }
                break;
        }
        return m1455(850, 5, (char) 35745).intern();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static boolean m1450(String str) {
        int i;
        int i2 = f1782 + 69;
        f1778 = i2 % 128;
        switch (i2 % 2 == 0 ? ']' : '\r') {
            case ']':
                String strM1451 = m1451(str);
                Object[] objArr = null;
                int length = objArr.length;
                switch (strM1451 != null ? (char) 4 : 'L') {
                    case 4:
                        i = f1782 + 105;
                        f1778 = i % 128;
                        if (i % 2 == 0) {
                        }
                        return true;
                    default:
                        return false;
                }
            default:
                switch (m1451(str) != null ? 'H' : 'G') {
                    case 'H':
                        i = f1782 + 105;
                        f1778 = i % 128;
                        if (i % 2 == 0) {
                        }
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1451(String str) {
        Matcher matcher;
        Matcher matcher2;
        Object[] objArr = null;
        int i = f1778 + 49;
        f1782 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i2 = 82 / 0;
                if (str != null) {
                    matcher = Pattern.compile(m1455(855, 30, (char) 0).intern()).matcher(str);
                    if (matcher.matches()) {
                        return matcher.group(1);
                    }
                    matcher2 = Pattern.compile(m1455(885, 10, (char) 0).intern()).matcher(str);
                    if (matcher2.matches()) {
                        return matcher2.group(1);
                    }
                }
                break;
            default:
                switch (str != null ? (char) 21 : (char) 26) {
                    case 26:
                        break;
                    default:
                        matcher = Pattern.compile(m1455(855, 30, (char) 0).intern()).matcher(str);
                        if (matcher.matches()) {
                            return matcher.group(1);
                        }
                        matcher2 = Pattern.compile(m1455(885, 10, (char) 0).intern()).matcher(str);
                        if (matcher2.matches()) {
                            return matcher2.group(1);
                        }
                        break;
                }
                break;
        }
        int i3 = f1778 + 91;
        f1782 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                int length = objArr.length;
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final JSONObject m1457(Object obj) {
        String strDecode;
        if (obj == null) {
            int i = f1778 + 35;
            f1782 = i % 128;
            if (i % 2 != 0) {
            }
            int i2 = f1782 + 111;
            f1778 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    Object obj2 = null;
                    super.hashCode();
                    return null;
                default:
                    return null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        String str = null;
        String firstString = getAgent().getFirstString(obj, m1455(895, 25, (char) 22186).intern());
        if (TextUtils.isEmpty(firstString)) {
            int i3 = f1782 + 65;
            f1778 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            firstString = getAgent().getFirstString(obj, m1455(920, 17, (char) 0).intern());
            int i4 = f1778 + 45;
            f1782 = i4 % 128;
            if (i4 % 2 != 0) {
            }
        }
        String firstString2 = TextUtils.isEmpty(firstString) ? getAgent().getFirstString(obj, m1455(937, 28, (char) 27278).intern()) : firstString;
        switch (firstString2 != null ? (char) 0 : (char) 1) {
            case 0:
                switch (firstString2.charAt(0) != '{' ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        String[] strArrSplit = firstString2.split(m1455(965, 1, (char) 3004).intern());
                        int i5 = 0;
                        String strExtractPackageNameFromString = null;
                        while (true) {
                            switch (i5 < strArrSplit.length ? 'G' : (char) 2) {
                                case 'G':
                                    try {
                                        String str2 = strArrSplit[i5];
                                        try {
                                            strDecode = URLDecoder.decode(strArrSplit[i5], m1455(966, 5, (char) 0).intern());
                                        } catch (Exception e) {
                                            getAgent().sendErrorForIntegration(m1455(65, 22, (char) 23726).intern(), m1455(971, 28, (char) 26941).intern(), m1455(999, 5, (char) 64960).intern(), e);
                                            strDecode = str2;
                                        }
                                        String[] strArrSplit2 = strDecode.split(m1455(PointerIconCompat.TYPE_WAIT, 1, (char) 7302).intern());
                                        if (m1456(strArrSplit2[0])) {
                                            String string = new StringBuilder().append(m1455(1005, 5, (char) 14593).intern()).append(strArrSplit2[0].replace(m1455(PointerIconCompat.TYPE_ALIAS, 1, (char) 0).intern(), "")).toString();
                                            String strSubstring = strDecode.substring(strDecode.indexOf(m1455(PointerIconCompat.TYPE_WAIT, 1, (char) 7302).intern()) + 1);
                                            jSONObject.put(string, strSubstring);
                                            if (strExtractPackageNameFromString == null && string.startsWith(m1455(PointerIconCompat.TYPE_COPY, 13, (char) 8173).intern()) && (strExtractPackageNameFromString = getAgent().extractPackageNameFromString(strSubstring)) == null) {
                                                strExtractPackageNameFromString = getAgent().extractPackageNameFromString(getAgent().getFirstString(obj, m1455(1024, 11, (char) 0).intern()));
                                            }
                                        }
                                    } catch (Exception e2) {
                                        getAgent().sendErrorForIntegration(m1455(65, 22, (char) 23726).intern(), m1455(1035, 26, (char) 0).intern(), m1455(999, 5, (char) 64960).intern(), e2);
                                    }
                                    i5++;
                                    break;
                                default:
                                    str = strExtractPackageNameFromString;
                                    break;
                            }
                        }
                        break;
                }
                break;
        }
        try {
            jSONObject.put(this.EVENT_KEY_AD_PACKAGE, str);
        } catch (JSONException e3) {
            LogUtils.LogError(m1455(65, 22, (char) 23726).intern(), new StringBuilder().append(m1455(1061, 35, (char) 11646).intern()).append(e3.getLocalizedMessage()).toString());
        }
        switch (jSONObject.length() > 0 ? (char) 1 : (char) 0) {
            case 1:
                return jSONObject;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean m1456(String str) {
        Iterator<String> it;
        int i;
        Object obj = null;
        int i2 = f1782 + 97;
        f1778 = i2 % 128;
        if (i2 % 2 == 0) {
            Iterator<String> it2 = f1781.iterator();
            super.hashCode();
            it = it2;
        } else {
            it = f1781.iterator();
        }
        while (it.hasNext()) {
            int i3 = f1782 + 53;
            f1778 = i3 % 128;
            if (i3 % 2 == 0) {
                boolean zStartsWith = str.startsWith(it.next());
                super.hashCode();
                switch (zStartsWith ? (char) 1 : (char) 0) {
                    case 1:
                        i = f1782 + 91;
                        f1778 = i % 128;
                        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                            case 0:
                                super.hashCode();
                                return true;
                            default:
                                return true;
                        }
                }
            }
            switch (str.startsWith(it.next()) ? '$' : '-') {
                case '-':
                    break;
                default:
                    i = f1782 + 91;
                    f1778 = i % 128;
                    switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            super.hashCode();
                            return true;
                        default:
                            return true;
                    }
            }
        }
        return false;
    }

    /* JADX WARN: Switch 'out' block B:12:0x0035 for B:14:0x0039 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:17:0x0049 for B:19:0x004c already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m1461(Object obj) {
        int i = 0;
        int i2 = f1782 + 107;
        f1778 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        switch (((f) getConnector()).m1477() == null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                if (obj != null) {
                    Field[] declaredFields = obj.getClass().getDeclaredFields();
                    int length = declaredFields.length;
                    int i3 = f1778 + 67;
                    f1782 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    int i4 = 0;
                    while (true) {
                        switch (i4 < length ? 'X' : (char) 23) {
                            case 'X':
                                Field field = declaredFields[i4];
                                switch (field.getType().getName().contains(m1455(1096, 17, (char) 60922).intern()) ? (char) 15 : '[') {
                                    case 15:
                                        ((f) getConnector()).m1478(m1452(field, obj));
                                        if (((f) getConnector()).m1477() == null) {
                                        }
                                        break;
                                }
                                i4++;
                                break;
                            default:
                                int length2 = declaredFields.length;
                                int i5 = f1778 + 15;
                                f1782 = i5 % 128;
                                if (i5 % 2 != 0) {
                                }
                                while (true) {
                                    switch (i < length2 ? (char) 2 : '%') {
                                        case 2:
                                            ((f) getConnector()).m1478(m1452(declaredFields[i], obj));
                                            if (((f) getConnector()).m1477() == null) {
                                                i++;
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                }
                                break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static List<String> m1449() {
        List<String> listAsList;
        int i = f1778 + 69;
        f1782 = i % 128;
        switch (i % 2 != 0 ? (char) 11 : 'M') {
            case 11:
                String[] strArr = new String[4];
                strArr[1] = m1455(14182, 80, (char) 37280).intern();
                strArr[0] = m1455(31005, 5, (char) 5780).intern();
                listAsList = Arrays.asList(strArr);
                break;
            default:
                listAsList = Arrays.asList(m1455(1113, 11, (char) 37280).intern(), m1455(1124, 5, (char) 5780).intern());
                break;
        }
        int i2 = f1778 + 71;
        f1782 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return listAsList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m1452(java.lang.reflect.Field r7, java.lang.Object r8) {
        /*
            r6 = this;
            r0 = 0
            r2 = 1
            int r1 = com.soomla.traceback.integrations.admob.c.f1782
            int r1 = r1 + 61
            int r3 = r1 % 128
            com.soomla.traceback.integrations.admob.c.f1778 = r3
            int r1 = r1 % 2
            if (r1 != 0) goto L64
            r1 = r2
        Lf:
            switch(r1) {
                case 0: goto L41;
                default: goto L12;
            }
        L12:
            r7.setAccessible(r2)
            java.lang.Object r1 = r7.get(r8)     // Catch: java.lang.IllegalAccessException -> L66
            if (r1 == 0) goto L54
        L1b:
            com.soomla.traceback.IAgent r2 = r6.getAgent()     // Catch: java.lang.IllegalAccessException -> L66
            r3 = 1129(0x469, float:1.582E-42)
            r4 = 10
            r5 = 26393(0x6719, float:3.6984E-41)
            java.lang.String r3 = m1455(r3, r4, r5)     // Catch: java.lang.IllegalAccessException -> L66
            java.lang.String r3 = r3.intern()     // Catch: java.lang.IllegalAccessException -> L66
            java.lang.String r1 = r2.getFirstString(r1, r3)     // Catch: java.lang.IllegalAccessException -> L66
            int r2 = com.soomla.traceback.integrations.admob.c.f1778
            int r2 = r2 + 97
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.c.f1782 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L51
        L3e:
            int r0 = r0.length
            r0 = r1
        L40:
            return r0
        L41:
            r7.setAccessible(r2)
            java.lang.Object r2 = r7.get(r8)     // Catch: java.lang.IllegalAccessException -> L66
            if (r2 == 0) goto L61
            r1 = 8
        L4c:
            switch(r1) {
                case 79: goto L54;
                default: goto L4f;
            }
        L4f:
            r1 = r2
            goto L1b
        L51:
            r0 = r1
            goto L40
        L54:
            int r1 = com.soomla.traceback.integrations.admob.c.f1782
            int r1 = r1 + 67
            int r2 = r1 % 128
            com.soomla.traceback.integrations.admob.c.f1778 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L40
            goto L40
        L61:
            r1 = 79
            goto L4c
        L64:
            r1 = 0
            goto Lf
        L66:
            r1 = move-exception
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.c.m1452(java.lang.reflect.Field, java.lang.Object):java.lang.String");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final JSONObject m1458(Object obj) {
        ObjectField objectField = getAgent().getObjectField(obj, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.c.1
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                return c.this.m1457(objectField2.getValue()) != null;
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.c.5
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj2) {
                return c.this.getAgent().getFields(obj2, true);
            }
        }, m1449(), 7);
        switch (objectField != null ? (char) 16 : '3') {
            case 16:
                int i = f1778 + 97;
                f1782 = i % 128;
                if (i % 2 != 0) {
                }
                return m1457(objectField.getValue());
            default:
                int i2 = f1782 + 89;
                f1778 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.admob.c$c, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    class C0223c extends AdListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Advertising.AdType f1787;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private String f1788;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private AdListener f1789;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private JSONObject f1791;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private WebView f1792;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        private boolean f1793 = false;

        public static void safedk_AdListener_onAdClosed_f199b595dc8074e75a5ef389549db80b(AdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdClosed()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdClosed()V");
                p0.onAdClosed();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdClosed()V");
            }
        }

        public static void safedk_AdListener_onAdFailedToLoad_222c11ec449d3adcac882848f6693773(AdListener p0, int p1) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                p0.onAdFailedToLoad(p1);
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
            }
        }

        public static void safedk_AdListener_onAdLeftApplication_89f07012f0899106576bfaf795953345(AdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdLeftApplication()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdLeftApplication()V");
                p0.onAdLeftApplication();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdLeftApplication()V");
            }
        }

        public static void safedk_AdListener_onAdLoaded_a6d84ae72fb8d7650b7108fd02c78fd1(AdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdLoaded()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdLoaded()V");
                p0.onAdLoaded();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdLoaded()V");
            }
        }

        public static void safedk_AdListener_onAdOpened_844e8acbbb157d8f02b1e8f4ce11ddd0(AdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                p0.onAdOpened();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
            }
        }

        C0223c(WebView webView, JSONObject jSONObject, AdListener adListener, String str, Advertising.AdType adType) {
            this.f1792 = webView;
            this.f1791 = jSONObject;
            this.f1789 = adListener;
            this.f1788 = str;
            this.f1787 = adType;
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final AdListener m1469() {
            return this.f1789;
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdClosed() {
            if (this.f1789 != null) {
                safedk_AdListener_onAdClosed_f199b595dc8074e75a5ef389549db80b(this.f1789);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdFailedToLoad(int i) {
            if (this.f1789 != null) {
                safedk_AdListener_onAdFailedToLoad_222c11ec449d3adcac882848f6693773(this.f1789, i);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLeftApplication() {
            c.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.admob.c.c.5
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    if (!C0223c.this.f1793 && C0223c.this.f1792 != null) {
                        c.this.getAgent().getConnectorHandler().postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.c.c.5.1
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                if (!c.this.f1784.contains(C0223c.this.f1791.optString(c.this.EVENT_KEY_AD_HASH))) {
                                    c.this.m1463(C0223c.this.f1791, C0223c.this.f1787, C0223c.this.f1788, c.this.m1458(C0223c.this.f1792), c.this.f1783.get(C0223c.this.f1791.optString(c.this.EVENT_KEY_AD_HASH)), false);
                                }
                            }
                        }, 250L);
                    }
                }
            });
            if (this.f1789 != null) {
                safedk_AdListener_onAdLeftApplication_89f07012f0899106576bfaf795953345(this.f1789);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdOpened() {
            if (this.f1789 != null) {
                safedk_AdListener_onAdOpened_844e8acbbb157d8f02b1e8f4ce11ddd0(this.f1789);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLoaded() {
            this.f1793 = true;
            if (this.f1789 != null) {
                safedk_AdListener_onAdLoaded_a6d84ae72fb8d7650b7108fd02c78fd1(this.f1789);
            }
        }
    }

    static void safedk_c_clinit_6a6e41385032c438d9b36135a2e2ede7() {
        f1782 = 0;
        f1778 = 1;
        f1780 = -2988514699784103625L;
        char[] cArr = new char[1211];
        ByteBuffer.wrap("ý\u0003$1OAv¨\u0099ÜÃ2êD\r\u008a4¹_æ\u0081\u0011¨mÓºú\u0099'gþT\u0095\u0001¬ÁC±\u0019i0'\u0000aÙS²#\u008bÊd¾>_\u0017+ðïÉÜ¢\u0086|HU:.Ä\u0007ªáeº\\\u0093@\u0005÷ÜÎ·\u009e\u008eTa0;è\u0012\u008bõkÌN§\u0018yËP\u009c+n\u00020äï¿Ó\u0096\u0087iW@!\u001aÿý»Ôr¯J\u0086AXÕ3®\ne\\ý\u0085Öî\u008f×F8>büKÄ¬n\u0095rþ\f ç\t\u0091r{[\u0001½àæþÏ\u00ad0}\u0019\u0015CÕ¤\u0087\u008d_Ãf\u001afq?Hé§\u008dý\u0010Ô\u000e3Ç\nïa¸¿l\u0096\u0010íÐÄÈ\"HywP#¯Á\u0086\u0085ÜB;\u001d\u0012Ái¹@´\u009eyõ\u0013ÌØ+Î\u0001DXy·<\u008eúå¢Ã]\u001a\nqÈHÖ§¾ýoÔ-\u0093\u0080J²!ú\u00186÷Q\u0015ZÌl§'\u009e\u0092\u0000hÙC²\u001a\u008bÕd¯>)\u0017eð®ÉÏ¢\u0098|QUs.ó\u0007¤ámº^\u0093\u001clÂEð\u001fvø#Ñîª\u0095\u0083\u0090]L6,\u000f¹è½Âv\u009b^t\u0014MÌ&\u0092\u0000rÙ ²æ\u008bÙd\u0080>\u0005\u0000hÙC²\u001a\u008bÕdæ><\u0017eðöÉÏ¢\u0098|\bU:.û\u0007¤áeºU\u0093\u0015l\u0089E½\u001fzø!Ñ¬ªÛ\u0083\u0095][6p\u000fæè¿Âa\u009b]t\u0017MÛ&\u0085\u0000yÙ-²à\u008bÏdÜ\u0000hÙC²\u001a\u008bÕdæ><\u0017eðòÉÍ¢\u009f|VU2.æ\u0007¿á,º^\u0093\u001flÈE¹\u001fyø)Ñ\u00adªÙ\u0083\u009e]E6p\u000f÷è©Âw\u009b^t\u001cMÚ&\u0085\u00008´gmL\u0006\u0015?ÚÐ \u008a&£jD¡}Ä\u0016\u0095ÈYá\"\u009aô³¶Uy\u000e\u0018'\u0018ØÇñ¾«}L/eé\u001e\u009b7\u009déH\u0082=»¶\\£vo/GÀ\u0018ùÈ\u0092\u009c´}mn\u0000gÙZ²\u001d\u008bÂdæ><\u0017eðìÉ×¢\u008d|OU1.ñ\u0007ªáfºJ\u0093^lÀE±\u001fzø+Ñïªß\u0083ß]K60\u000fûèâÂk\u009bKt\u0017MÇ&ß\u0000vÙs²ä\u008bÌd\u0083>\f\u0017\u0014ð¥É§£r|IU\u0004.Ø\u0007Øá6º\u007f\u0093ðlÉE\u0082\u001f\u0002ø\u0004Ñõª¾\u0084o]S6\u0013\u000f\u0083è\u0087Ât\u009b?t¦M¡&\u0093\u0000]ÙJ²ì\u008b¡eo>'\u0017\u001dðÝÉ\u0083£s|7Uî.±\u0007ÖáXº\u0013\u0093ól¹F#\u001f.ø\u0015ÑÓª\u0081\u0084s]36 \u000f¥è\u0099Â]\u009b\u001ctÔMù'f\u00001Ù\u0011²ßçæ>ÛU\u009clC\u0083gÙ½ðä\u0017m.VE\f\u009bÎ²°Épà+\u0006ç]Ëtß\u008bA¢0øû\u001fª6nM^d^ºÊÑ±èz\u000fc%ê|Ê\u0093\u0096ªFÁ^ç÷>òUelM\u0083\u0002Ù\u008dð\u0095\u0017$.&Dó\u009bÈ²\u0085É\u0010àL\u0006·]¦tq\u008bH¢ZøÊ\u001f\u008d6tM7cåºÛÑÙèO\u000f\n%÷|ü\u0093iª%Á\u0005ç\u0080>\u0094Uol7\u0082íÙ¥ð\u008b\u0017K.\tDÿ\u009b°²yÉlà\u0010\u0006Å]\u008bts\u008b{¡àø\u00ad\u001f\u00996YM\u0005cûºúÑmè'\u000f\u0015%Æ|\u009c\u0093\u000fª>Àûç©>\u0091=µä\u0088\u008fÏ¶\u0010Y4\u0003î*·Í>ô\u0005\u009f_A\u009dhã\u0013#:xÜ´\u0087\u0098®\u008cQ\u0012xc\"¨Åùì=\u0097\r¾\r`\u0099\u000bâ2)Õ0ÿ¹¦\u0099IÅp\u0015\u001b\r=¤ä¡\u008f6¶\u001eYQ\u0003Þ*ÆÍwôu\u009e A\u009bhÖ\u0013\n:\nÜä\u0087\u00ad®4Q\bxT\"\u008dÅÔì<\u0097w¹³`\u0083\u000bÃ2\fÕ\u0018ÿ®¦ïI4pu\u001bI=\u0099ä\u0099\u008f-¶nXµ\u0003¼*ÝÍ\u0015ôM\u009e»Aîh0\u0013c:JÜ\u0086\u0000hÙC²\u001a\u008bÕdæ><\u0017eðöÉÏ¢\u0098|\bU:.û\u0007¤áeºU\u0093\u0015l\u0089E½\u001fzø!Ñ¬ªÛ\u0083\u0095][6p\u000fæè¿Âa\u009b]t\u0017MÛ&\u0085\u0000yÙ-²à\u008bÏdÜ>]\u0017\tðáÉ»£n|TU\u0007.Ê\u0007\u0086\u0082ö[Ý0\u0084\tKæ1¼·\u0095ûr0KQ \u0006þÏ×í¬m\u0085:có8À\u0011\u0082î\\Çn\u009dèz½Sp(\u000b\u0001\u000eßÒ´²\u008d'j#@è\u0019Àö\u008aÏR¤\f\u0082ì[¾0x\tGæ\u001e¼\u009b\u0095\u0088rnK(!ìþË×\u0083¬F\u0085\u001dcã\u0000gÙZ²\u001d\u008bÂdæ><\u0017eðìÉ×¢\u008d|OU1.ñ\u0007ªáfºJ\u0093^lÀE±\u001fzø+Ñïªß\u0083ß]K60\u000fûèâÂg\u009bWt\u001bMÊ&\u008b\u0000gÙZ²\u001d\u008bÂdæ><\u0017eðìÉ×¢\u008d|OU1.ñ\u0007ªáfºJ\u0093^lÀE±\u001fzø+Ñïªß\u0083ß]K60\u000fûèâÂk\u009bKt\u0017MÇ\u0000gÙZ²\u001d\u008bÂdæ><\u0017eðìÉ×¢\u008d|OU1.ñ\u0007ªáfºJ\u0093^lÀE±\u001fzø+Ñïªß\u0083ß]K60\u000fûèâSC\u008aqá4\u0000dÙQ²\u001e£òzò\u0011«(}Ç\u0019\u009d\u0084´\u009eSDjj\u00019ßåö\u0083\u008dM¤\u001bB\u0095\u0019ê0¦Ïdæ\b¼\u0082[\u008fr[\t- #þç\u0095\u0098¬@K\u0014a×G1\u009e\u0003õkÌ\u009b#åy7~f§TÌ<õÌ\u001a²@`i\u001f\u00003Ù\u0019²_\u008b\u008bdî\u0000EÙE²\u001c\u008bÊd®>3\u0017)ðóÉÝ¢\u008e|RU4.ú\u0007¬á\"º\\\u0093\u0006lÂE°\u001faølÑéªÉ\u0083\u009e]F6e\u000f¶\u0000cÙV²C\u008bÈd¾>>\u0017+ðñÉÈ¢Â|VU(.ö\u0000cÙV²C\u008bÀRò9¢\u0000kï\u001f\u0000^Ù\u001f²\r\u008bÄdñ>=\u0017`ðàÉÈ¢\u009f|\u000bU-.á\u0007©á/ºe\u0093\u0014l\u008cEñ\u001fIø(Ñ¨ª\u0095\u0083Î]t6;\u000f½èäÂ*\u009b\u0011\u0000^Ù\u001f²A\u008bùd¸>8\u0017eð¯É\u0092¢ÆVë\u008fùä\u0083Ý}2\u0019hÌA\u0090¦p\u009f9ô\u0018*Ï\u0003\u0085x[Q\u0000·ÜìúÅ¬:h\u0013/I\u0094®»\u0087`üTÕu\u000b¨\u0000[ÙV²C\u008bßd\u009d>>\u0017\u0010ðªÉå¢Ä|\u0016U`.º\u0007áá$º\u0017\u0093ZjÐ³\u0097ØÊáj\u000e6TÚ}¶\u009a`£CÈ\u0011\u0016ó?øDGm\u0006\u008bþÐÒù\u009f\u0006]/9uí\u0092§»VÀ\u001fé\"7ï\\\u0095e6\u0082i\u000b\u009a\u0000UÙc²(\u008b\u0088däix°xÛ!â÷\r\u0093W\u000e~\u0013\u0099Ù æË½\u0015\u007f<\tGÇn\u0091\u0088\u001fÓgú,\u0005÷,\u0093vI\u0091\u0018¸ÙÃéêì4|_\ffÍ\u0081\u009fý\u0081$\u0093Oãv\n\u0099~\u001c»9`àR\u008b\"²Ë]¿\u0000 \u001f\u008cÆ¾\u00adÎ\u0094'{S!½\bËï\u0005Ö6½ic\u009eJâ15\u0000^Ù\u0019²D\u008b\u0099d´>g\u0017'ðíÉ\u0086¢Á|\f\u0000EÙE²\u001c\u008bÊd®>3\u0017+ðåÉÜ¢\u0086|HU:.´\u0007¨ácºT\u0093\u0000lÆE·\u001frø\"Ñ£ªÓ\u0083\u009f]N60-;ô;\u009fb¦´IÐ\u0013M:UÝ\u009bä¢\u008føQ6xD\u0003Ê*ÅÌ\u001d\u0097$¾eA¸hÇ2\u000eÕ\u0012ü\u0093\u0087¥®âp3\u001b\u0001\"\u009cÅÜïZ¶/Y\u007f`¸\u000bð-Sô\u0010í¬4¨_æf,\u0089OÓ\u0086úÞ\u001d2$,Os\u0091³¸÷Ã\u000fêC\f\u009bW¦~æ\u0091ÃHø#£\u001a+õ\u001b¯Ü\u0086\u0085aFXt3*í¨\u0016ùÏÂ¤\u008a\u009dBrfgG¾\u0006Õ\u0016ìÚ\u0003¨Ykp~\u0097±®\u008fÅÜÙ\u0098\u0000\u0082kÔR\u0015½aç©Îù)u\u0010<{Z¥\u0095\u008cì«RrS\u0019\f ÀÏ¢\u0095o¼>[âb\u0089\t·×s$7ý%\u0096_¯¡@Å\u001a\u00103LÔ×í\u0087\u0086Ý\u0000CÙE²\u000b\u008bÄd¨>z\u0017<ðäÉ\u0098¢¦|b\u0000AÙS²)\u008b×d³>f\u0017:ð¡Éû¢\u009d|CU<.à\u0007¢átº\\\u0093PlîE\u009a\u0014?Í'¦{\u009fºpË*O\u0003cä¯Ý\u0088".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1211);
        f1779 = cArr;
        f1781 = Arrays.asList(m1455(1139, 12, (char) 55764).intern(), m1455(1151, 11, (char) 43793).intern(), m1455(1162, 10, (char) 9334).intern(), m1455(1172, 11, (char) 0).intern(), m1455(1183, 19, (char) 0).intern(), m1455(1202, 9, (char) 5244).intern());
        int i = f1782 + 117;
        f1778 = i % 128;
        switch (i % 2 == 0 ? 'a' : (char) 28) {
            case 28:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010 A[DONT_INVERT, LOOP_START, PHI: r1
      0x0010: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:4:0x000c, B:13:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static java.lang.String m1455(int r10, int r11, char r12) {
        /*
            int r0 = com.soomla.traceback.integrations.admob.c.f1782
            int r0 = r0 + 87
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.c.f1778 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto Lc
        Lc:
            char[] r2 = new char[r11]
            r0 = 0
            r1 = r0
        L10:
            if (r1 >= r11) goto L46
            r0 = 25
        L14:
            switch(r0) {
                case 25: goto L1d;
                default: goto L17;
            }
        L17:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            return r0
        L1d:
            char[] r0 = com.soomla.traceback.integrations.admob.c.f1779
            int r3 = r10 + r1
            char r0 = r0[r3]
            long r4 = (long) r0
            long r6 = (long) r1
            long r8 = com.soomla.traceback.integrations.admob.c.f1780
            long r6 = r6 * r8
            long r4 = r4 ^ r6
            long r6 = (long) r12
            long r4 = r4 ^ r6
            int r0 = (int) r4
            char r0 = (char) r0
            r2[r1] = r0
            int r1 = r1 + 1
            int r0 = com.soomla.traceback.integrations.admob.c.f1778
            int r0 = r0 + 73
            int r3 = r0 % 128
            com.soomla.traceback.integrations.admob.c.f1782 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L43
            r0 = 64
        L3f:
            switch(r0) {
                case 91: goto L10;
                default: goto L42;
            }
        L42:
            goto L10
        L43:
            r0 = 91
            goto L3f
        L46:
            r0 = 66
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.c.m1455(int, int, char):java.lang.String");
    }
}
