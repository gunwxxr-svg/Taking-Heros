package com.soomla.traceback.integrations.unityads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.unity3d.ads2.configuration.Configuration;
import com.unity3d.ads2.request.WebRequestEvent;
import com.unity3d.ads2.webview.WebView;
import com.unity3d.ads2.webview.WebViewApp;
import com.unity3d.ads2.webview.WebViewEventCategory;
import com.unity3d.ads2.webview.bridge.Invocation;
import com.unity3d.ads2.webview.bridge.NativeCallback;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class a extends WebViewApp {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static long f2492;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2493;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2494;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private WeakReference<h> f2495;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private WebViewApp f2496;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/a;-><clinit>()V");
            safedk_a_clinit_e2b8015e827d78822405478acf84dba0();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_e2b8015e827d78822405478acf84dba0() {
        f2493 = 0;
        f2494 = 1;
        f2492 = 7069471160535305045L;
    }

    a(h hVar, WebViewApp webViewApp) {
        this.f2495 = new WeakReference<>(hVar);
        this.f2496 = webViewApp;
    }

    public final void setWebAppLoaded(boolean z) {
        int i = f2493 + 123;
        f2494 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2496.setWebAppLoaded(z);
        int i2 = f2494 + 69;
        f2493 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super/*java.lang.Object*/.hashCode();
                break;
        }
    }

    public final boolean isWebAppLoaded() {
        int i = f2494 + 71;
        f2493 = i % 128;
        if (i % 2 != 0) {
        }
        boolean zIsWebAppLoaded = this.f2496.isWebAppLoaded();
        int i2 = f2493 + 73;
        f2494 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return zIsWebAppLoaded;
    }

    public final void setWebAppInitialized(boolean z) {
        int i = f2493 + 71;
        f2494 = i % 128;
        switch (i % 2 == 0 ? ' ' : 'D') {
            case 'D':
                this.f2496.setWebAppInitialized(z);
                break;
            default:
                this.f2496.setWebAppInitialized(z);
                int i2 = 17 / 0;
                break;
        }
        int i3 = f2493 + 29;
        f2494 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    public final boolean isWebAppInitialized() {
        int i = f2494 + 119;
        f2493 = i % 128;
        switch (i % 2 != 0 ? (char) 18 : (char) 23) {
            case 23:
                break;
            default:
                int i2 = 99 / 0;
                break;
        }
        return this.f2496.isWebAppInitialized();
    }

    public final WebView getWebView() {
        int i = f2494 + 99;
        f2493 = i % 128;
        switch (i % 2 != 0 ? (char) 14 : 'K') {
            case 'K':
                return this.f2496.getWebView();
            default:
                WebView webView = this.f2496.getWebView();
                Object[] objArr = null;
                int length = objArr.length;
                return webView;
        }
    }

    public final void setWebView(WebView webView) {
        int i = f2493 + 105;
        f2494 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2496.setWebView(webView);
        int i2 = f2493 + 79;
        f2494 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    public final Configuration getConfiguration() {
        int i = f2493 + 43;
        f2494 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 83 / 0;
                break;
        }
        return this.f2496.getConfiguration();
    }

    public final void setConfiguration(Configuration configuration) {
        int i = f2494 + 79;
        f2493 = i % 128;
        if (i % 2 != 0) {
        }
        this.f2496.setConfiguration(configuration);
        int i2 = f2493 + 49;
        f2494 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    public final boolean sendEvent(Enum r5, Enum r6, Object... objArr) {
        char c;
        Object obj;
        int i = f2493 + 113;
        f2494 = i % 128;
        if (i % 2 == 0) {
        }
        final h hVar = this.f2495.get();
        if (hVar != null) {
            int i2 = f2494 + 13;
            f2493 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            if (r5 == WebViewEventCategory.REQUEST && r6 == WebRequestEvent.COMPLETE) {
                int i3 = f2494 + 21;
                f2493 = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    super/*java.lang.Object*/.hashCode();
                    switch (objArr != null ? '6' : 'Z') {
                        case '6':
                            if (objArr.length > 2) {
                                c = 1;
                            } else {
                                c = 0;
                            }
                            switch (c) {
                                case 1:
                                    obj = objArr[2];
                                    if (obj instanceof String) {
                                        try {
                                            final JSONObject jSONObject = new JSONObject((String) obj);
                                            hVar.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.unityads.h.9

                                                /* JADX INFO: renamed from: ˊ */
                                                private static char[] f2572;

                                                /* JADX INFO: renamed from: ˋ */
                                                private static long f2573;

                                                /* JADX INFO: renamed from: ˏ */
                                                private static int f2574;

                                                /* JADX INFO: renamed from: ॱॱ */
                                                private static int f2575;

                                                /* JADX INFO: renamed from: ˎ */
                                                private /* synthetic */ JSONObject f2576;

                                                static {
                                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/h$9;-><clinit>()V");
                                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/h$9;-><clinit>()V");
                                                        safedk_h$9_clinit_280df03102bc38cecfb481ae5292cefb();
                                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/h$9;-><clinit>()V");
                                                    }
                                                }

                                                static void safedk_h$9_clinit_280df03102bc38cecfb481ae5292cefb() {
                                                    f2574 = 0;
                                                    f2575 = 1;
                                                    f2573 = 3294924867801213863L;
                                                    f2572 = new char[]{'p', 27595, 55087, 17046, 44793, 6702, 34191, 61951, 23884, 51372, 24228, 13582, 27881, 1859, 48042, 11794, 49763, 30360, 59657, 40304, 12736, 4733, 31192, 50493, 20635, 48355, 2100, 38803, 58337, 21157, 14611, 34298, 4194, 64556, 18664, 55132, 41776, 4021, 39551, 'm', 27586, 55082, 17052, 44797, 3720, 25912, 55754, 19579, 40986, 5324, 35657, 65311, 6995, 28913, 52234, 22915, 46529, 284, 40633, 60106, 18020, 32947, 60184, 22512, 49745, 11817, 39677, 1358, 'S', 27624, 55041, 17080, 44752, 6658, 34250, 61893, 23882, 51390, 13541, 41032, 2998, 30490, 58177, 20130, 47653, 9849, 37335, 64785, 26997, 54514, 16446, 44146, 6121, 33599, 61074, 23281, 6441, 29369, 52816, 23542, 46978, 783, 40161, 59544, 17440, 53703, 11651, 47407, 4831, 28215, 64062, 22473, 41853, 16152, 34999, 58468, 28677, 52657, 22850, 46402, 3751, 39490, 63479, 17281, 57161, 10478, 33945, 4155, 28076, 63874, 21804, 44767, 14975, 38511, 58304, 32623, 51995, 9406, 45098, 3083, 39339, 62808, 16640, 56063, 13852};
                                                }

                                                AnonymousClass9() {
                                                    jSONObject = jSONObject;
                                                }

                                                /* JADX WARN: Switch 'out' block B:8:0x0025 for B:11:0x002d already processed. Defaulting to fallback option. */
                                                @Override // com.soomla.traceback.i.w
                                                public final void safeRun() {
                                                    JSONObject jSONObject2;
                                                    JSONObject jSONObject3;
                                                    Iterator<String> itKeys;
                                                    Advertising.AdType adType;
                                                    String strIntern = m1954(0, (char) 0, 10).intern();
                                                    try {
                                                        if (jSONObject.has(strIntern) && (jSONObject.get(strIntern) instanceof JSONArray)) {
                                                            JSONArray jSONArray = jSONObject.getJSONArray(strIntern);
                                                            int i4 = 0;
                                                            while (true) {
                                                                switch (i4 < jSONArray.length() ? '_' : '3') {
                                                                    case '3':
                                                                        break;
                                                                    default:
                                                                        JSONObject jSONObject4 = jSONArray.getJSONObject(i4);
                                                                        Map mapM1948 = h.m1948(h.this);
                                                                        String string = jSONObject4.getString(m1954(10, (char) 24269, 2).intern());
                                                                        if (jSONObject4.optBoolean(m1954(12, (char) 27784, 9).intern())) {
                                                                            int i5 = f2574 + 41;
                                                                            f2575 = i5 % 128;
                                                                            if (i5 % 2 == 0) {
                                                                                adType = Advertising.AdType.VIDEO;
                                                                                Object[] objArr2 = null;
                                                                                int length = objArr2.length;
                                                                            } else {
                                                                                adType = Advertising.AdType.VIDEO;
                                                                            }
                                                                        } else {
                                                                            adType = Advertising.AdType.REWARDED_VIDEO;
                                                                        }
                                                                        mapM1948.put(string, adType);
                                                                        i4++;
                                                                        break;
                                                                }
                                                                return;
                                                            }
                                                        }
                                                        switch (jSONObject.has(m1954(21, (char) 4638, 8).intern()) ? (char) 1 : (char) 0) {
                                                            case 0:
                                                                switch (jSONObject.has(m1954(39, (char) 0, 5).intern()) ? (char) 0 : (char) 1) {
                                                                    case 0:
                                                                        if (jSONObject.has(strIntern)) {
                                                                            int i6 = f2574 + 109;
                                                                            f2575 = i6 % 128;
                                                                            if (i6 % 2 == 0) {
                                                                                h.m1941(h.this, (String) null);
                                                                                jSONObject2 = jSONObject.getJSONObject(strIntern);
                                                                                jSONObject3 = jSONObject.getJSONObject(m1954(64, (char) 0, 3).intern());
                                                                                itKeys = jSONObject2.keys();
                                                                            } else {
                                                                                h.m1941(h.this, (String) null);
                                                                                jSONObject2 = jSONObject.getJSONObject(strIntern);
                                                                                jSONObject3 = jSONObject.getJSONObject(m1954(39, (char) 0, 5).intern());
                                                                                itKeys = jSONObject2.keys();
                                                                            }
                                                                            while (itKeys.hasNext()) {
                                                                                String next = itKeys.next();
                                                                                JSONObject jSONObject5 = jSONObject3.getJSONObject(jSONObject2.getString(next));
                                                                                JSONObject jSONObject6 = new JSONObject();
                                                                                if (jSONObject5.has(m1954(44, (char) 3818, 8).intern())) {
                                                                                    int i7 = f2575 + 121;
                                                                                    f2574 = i7 % 128;
                                                                                    switch (i7 % 2 != 0 ? '`' : (char) 26) {
                                                                                        case '`':
                                                                                            jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1954(38, (char) 3818, 92).intern()));
                                                                                            jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                            break;
                                                                                        default:
                                                                                            jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1954(44, (char) 3818, 8).intern()));
                                                                                            jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    switch (jSONObject5.has(m1954(52, (char) 6962, 9).intern()) ? '%' : '1') {
                                                                                        case '1':
                                                                                            if (jSONObject5.has(m1954(61, (char) 32976, 7).intern())) {
                                                                                                JSONObject jSONObject7 = new JSONObject(jSONObject5.getString(m1954(61, (char) 32976, 7).intern()));
                                                                                                switch (jSONObject7.has(m1954(29, (char) 21188, 10).intern()) ? (char) 1 : (char) 0) {
                                                                                                    case 0:
                                                                                                        break;
                                                                                                    default:
                                                                                                        jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject7.getString(m1954(29, (char) 21188, 10).intern()));
                                                                                                        jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        default:
                                                                                            int i8 = f2574 + 9;
                                                                                            f2575 = i8 % 128;
                                                                                            switch (i8 % 2 == 0 ? (char) 24 : '8') {
                                                                                                case '8':
                                                                                                    jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1954(52, (char) 6962, 9).intern()));
                                                                                                    jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.DOMAIN.getValue());
                                                                                                    break;
                                                                                                default:
                                                                                                    jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1954(98, (char) 6962, 104).intern()));
                                                                                                    jSONObject6.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.DOMAIN.getValue());
                                                                                                    break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                }
                                                                                h.m1951(h.this).put(next, jSONObject6);
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                            default:
                                                                h.m1941(h.this, jSONObject.getJSONObject(m1954(21, (char) 4638, 8).intern()).getString(m1954(29, (char) 21188, 10).intern()));
                                                                break;
                                                        }
                                                    } catch (Exception e) {
                                                        h.this.getAgent().sendErrorForIntegration(m1954(68, (char) 0, 28).intern(), new StringBuilder().append(m1954(96, (char) 6508, 49).intern()).append(e.getLocalizedMessage()).toString(), h.this.getConnector().getConnectorDisplayName(), e);
                                                    }
                                                }

                                                /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
                                                /* JADX INFO: renamed from: ˎ */
                                                private static String m1954(int i4, char c2, int i5) {
                                                    char[] cArr = new char[i5];
                                                    int i6 = f2575 + 43;
                                                    f2574 = i6 % 128;
                                                    if (i6 % 2 != 0) {
                                                    }
                                                    int i7 = 0;
                                                    while (true) {
                                                        switch (i7 < i5 ? 'Z' : '\r') {
                                                            case '\r':
                                                                break;
                                                            default:
                                                                int i8 = f2575 + 69;
                                                                f2574 = i8 % 128;
                                                                if (i8 % 2 != 0) {
                                                                }
                                                                cArr[i7] = (char) ((((long) f2572[i4 + i7]) ^ (((long) i7) * f2573)) ^ ((long) c2));
                                                                i7++;
                                                                break;
                                                        }
                                                        return new String(cArr);
                                                    }
                                                }
                                            });
                                        } catch (JSONException e) {
                                            LogUtils.LogDebug(m1907("硓㍕뮼⏣꩔ኆ髦İ覙燼\uf83c悡\ue8d3圴\udfb6䟭츒뚗㻳ꔌ\u2d68闪ᰓ葌").intern(), new StringBuilder().append(m1907("謇쀗崩\uea32朦ﰄय़蘔ጌꠘ╠뉱콯䑩턗湌שּ灃赈᪵鞴ⲣ릡㚀䏝\ud890喐\ue287翿\uf4a4Ƨ").intern()).append(e.getLocalizedMessage()).toString());
                                        }
                                    }
                                    break;
                            }
                            break;
                    }
                } else if (objArr != null) {
                    if (objArr.length > 2) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    switch (c) {
                        case 1:
                            obj = objArr[2];
                            if (obj instanceof String) {
                                final JSONObject jSONObject2 = new JSONObject((String) obj);
                                hVar.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.unityads.h.9

                                    /* JADX INFO: renamed from: ˊ */
                                    private static char[] f2572;

                                    /* JADX INFO: renamed from: ˋ */
                                    private static long f2573;

                                    /* JADX INFO: renamed from: ˏ */
                                    private static int f2574;

                                    /* JADX INFO: renamed from: ॱॱ */
                                    private static int f2575;

                                    /* JADX INFO: renamed from: ˎ */
                                    private /* synthetic */ JSONObject f2576;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/h$9;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/h$9;-><clinit>()V");
                                            safedk_h$9_clinit_280df03102bc38cecfb481ae5292cefb();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/h$9;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_h$9_clinit_280df03102bc38cecfb481ae5292cefb() {
                                        f2574 = 0;
                                        f2575 = 1;
                                        f2573 = 3294924867801213863L;
                                        f2572 = new char[]{'p', 27595, 55087, 17046, 44793, 6702, 34191, 61951, 23884, 51372, 24228, 13582, 27881, 1859, 48042, 11794, 49763, 30360, 59657, 40304, 12736, 4733, 31192, 50493, 20635, 48355, 2100, 38803, 58337, 21157, 14611, 34298, 4194, 64556, 18664, 55132, 41776, 4021, 39551, 'm', 27586, 55082, 17052, 44797, 3720, 25912, 55754, 19579, 40986, 5324, 35657, 65311, 6995, 28913, 52234, 22915, 46529, 284, 40633, 60106, 18020, 32947, 60184, 22512, 49745, 11817, 39677, 1358, 'S', 27624, 55041, 17080, 44752, 6658, 34250, 61893, 23882, 51390, 13541, 41032, 2998, 30490, 58177, 20130, 47653, 9849, 37335, 64785, 26997, 54514, 16446, 44146, 6121, 33599, 61074, 23281, 6441, 29369, 52816, 23542, 46978, 783, 40161, 59544, 17440, 53703, 11651, 47407, 4831, 28215, 64062, 22473, 41853, 16152, 34999, 58468, 28677, 52657, 22850, 46402, 3751, 39490, 63479, 17281, 57161, 10478, 33945, 4155, 28076, 63874, 21804, 44767, 14975, 38511, 58304, 32623, 51995, 9406, 45098, 3083, 39339, 62808, 16640, 56063, 13852};
                                    }

                                    AnonymousClass9() {
                                        jSONObject = jSONObject2;
                                    }

                                    /* JADX WARN: Switch 'out' block B:8:0x0025 for B:11:0x002d already processed. Defaulting to fallback option. */
                                    @Override // com.soomla.traceback.i.w
                                    public final void safeRun() {
                                        JSONObject jSONObject3;
                                        JSONObject jSONObject4;
                                        Iterator<String> itKeys;
                                        Advertising.AdType adType;
                                        String strIntern = m1954(0, (char) 0, 10).intern();
                                        try {
                                            if (jSONObject.has(strIntern) && (jSONObject.get(strIntern) instanceof JSONArray)) {
                                                JSONArray jSONArray = jSONObject.getJSONArray(strIntern);
                                                int i4 = 0;
                                                while (true) {
                                                    switch (i4 < jSONArray.length() ? '_' : '3') {
                                                        case '3':
                                                            break;
                                                        default:
                                                            JSONObject jSONObject5 = jSONArray.getJSONObject(i4);
                                                            Map mapM1948 = h.m1948(h.this);
                                                            String string = jSONObject5.getString(m1954(10, (char) 24269, 2).intern());
                                                            if (jSONObject5.optBoolean(m1954(12, (char) 27784, 9).intern())) {
                                                                int i5 = f2574 + 41;
                                                                f2575 = i5 % 128;
                                                                if (i5 % 2 == 0) {
                                                                    adType = Advertising.AdType.VIDEO;
                                                                    Object[] objArr2 = null;
                                                                    int length = objArr2.length;
                                                                } else {
                                                                    adType = Advertising.AdType.VIDEO;
                                                                }
                                                            } else {
                                                                adType = Advertising.AdType.REWARDED_VIDEO;
                                                            }
                                                            mapM1948.put(string, adType);
                                                            i4++;
                                                            break;
                                                    }
                                                    return;
                                                }
                                            }
                                            switch (jSONObject.has(m1954(21, (char) 4638, 8).intern()) ? (char) 1 : (char) 0) {
                                                case 0:
                                                    switch (jSONObject.has(m1954(39, (char) 0, 5).intern()) ? (char) 0 : (char) 1) {
                                                        case 0:
                                                            if (jSONObject.has(strIntern)) {
                                                                int i6 = f2574 + 109;
                                                                f2575 = i6 % 128;
                                                                if (i6 % 2 == 0) {
                                                                    h.m1941(h.this, (String) null);
                                                                    jSONObject3 = jSONObject.getJSONObject(strIntern);
                                                                    jSONObject4 = jSONObject.getJSONObject(m1954(64, (char) 0, 3).intern());
                                                                    itKeys = jSONObject3.keys();
                                                                } else {
                                                                    h.m1941(h.this, (String) null);
                                                                    jSONObject3 = jSONObject.getJSONObject(strIntern);
                                                                    jSONObject4 = jSONObject.getJSONObject(m1954(39, (char) 0, 5).intern());
                                                                    itKeys = jSONObject3.keys();
                                                                }
                                                                while (itKeys.hasNext()) {
                                                                    String next = itKeys.next();
                                                                    JSONObject jSONObject6 = jSONObject4.getJSONObject(jSONObject3.getString(next));
                                                                    JSONObject jSONObject7 = new JSONObject();
                                                                    if (jSONObject6.has(m1954(44, (char) 3818, 8).intern())) {
                                                                        int i7 = f2575 + 121;
                                                                        f2574 = i7 % 128;
                                                                        switch (i7 % 2 != 0 ? '`' : (char) 26) {
                                                                            case '`':
                                                                                jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject6.getString(m1954(38, (char) 3818, 92).intern()));
                                                                                jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                break;
                                                                            default:
                                                                                jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject6.getString(m1954(44, (char) 3818, 8).intern()));
                                                                                jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        switch (jSONObject6.has(m1954(52, (char) 6962, 9).intern()) ? '%' : '1') {
                                                                            case '1':
                                                                                if (jSONObject6.has(m1954(61, (char) 32976, 7).intern())) {
                                                                                    JSONObject jSONObject8 = new JSONObject(jSONObject6.getString(m1954(61, (char) 32976, 7).intern()));
                                                                                    switch (jSONObject8.has(m1954(29, (char) 21188, 10).intern()) ? (char) 1 : (char) 0) {
                                                                                        case 0:
                                                                                            break;
                                                                                        default:
                                                                                            jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject8.getString(m1954(29, (char) 21188, 10).intern()));
                                                                                            jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                int i8 = f2574 + 9;
                                                                                f2575 = i8 % 128;
                                                                                switch (i8 % 2 == 0 ? (char) 24 : '8') {
                                                                                    case '8':
                                                                                        jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject6.getString(m1954(52, (char) 6962, 9).intern()));
                                                                                        jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.DOMAIN.getValue());
                                                                                        break;
                                                                                    default:
                                                                                        jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID, jSONObject6.getString(m1954(98, (char) 6962, 104).intern()));
                                                                                        jSONObject7.put(h.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.DOMAIN.getValue());
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                    h.m1951(h.this).put(next, jSONObject7);
                                                                }
                                                            }
                                                            break;
                                                    }
                                                    break;
                                                default:
                                                    h.m1941(h.this, jSONObject.getJSONObject(m1954(21, (char) 4638, 8).intern()).getString(m1954(29, (char) 21188, 10).intern()));
                                                    break;
                                            }
                                        } catch (Exception e2) {
                                            h.this.getAgent().sendErrorForIntegration(m1954(68, (char) 0, 28).intern(), new StringBuilder().append(m1954(96, (char) 6508, 49).intern()).append(e2.getLocalizedMessage()).toString(), h.this.getConnector().getConnectorDisplayName(), e2);
                                        }
                                    }

                                    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
                                    /* JADX INFO: renamed from: ˎ */
                                    private static String m1954(int i4, char c2, int i5) {
                                        char[] cArr = new char[i5];
                                        int i6 = f2575 + 43;
                                        f2574 = i6 % 128;
                                        if (i6 % 2 != 0) {
                                        }
                                        int i7 = 0;
                                        while (true) {
                                            switch (i7 < i5 ? 'Z' : '\r') {
                                                case '\r':
                                                    break;
                                                default:
                                                    int i8 = f2575 + 69;
                                                    f2574 = i8 % 128;
                                                    if (i8 % 2 != 0) {
                                                    }
                                                    cArr[i7] = (char) ((((long) f2572[i4 + i7]) ^ (((long) i7) * f2573)) ^ ((long) c2));
                                                    i7++;
                                                    break;
                                            }
                                            return new String(cArr);
                                        }
                                    }
                                });
                            }
                            break;
                    }
                }
            }
        }
        return this.f2496.sendEvent(r5, r6, objArr);
    }

    public final boolean invokeMethod(String str, String str2, Method method, Object... objArr) {
        int i = f2493 + 5;
        f2494 = i % 128;
        if (i % 2 == 0) {
        }
        boolean zInvokeMethod = this.f2496.invokeMethod(str, str2, method, objArr);
        int i2 = f2494 + 35;
        f2493 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 42 / 0;
            case 1:
                return zInvokeMethod;
        }
    }

    public final boolean invokeCallback(Invocation invocation) {
        boolean zInvokeCallback;
        int i = f2494 + 89;
        f2493 = i % 128;
        switch (i % 2 != 0 ? '\b' : '-') {
            case '-':
                zInvokeCallback = this.f2496.invokeCallback(invocation);
                break;
            default:
                zInvokeCallback = this.f2496.invokeCallback(invocation);
                int i2 = 26 / 0;
                break;
        }
        int i3 = f2494 + 77;
        f2493 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super/*java.lang.Object*/.hashCode();
            default:
                return zInvokeCallback;
        }
    }

    public final void addCallback(NativeCallback nativeCallback) {
        int i = f2494 + 67;
        f2493 = i % 128;
        if (i % 2 != 0) {
        }
        this.f2496.addCallback(nativeCallback);
        int i2 = f2494 + 31;
        f2493 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object obj = null;
                super/*java.lang.Object*/.hashCode();
                break;
        }
    }

    public final void removeCallback(NativeCallback nativeCallback) {
        int i = f2493 + 31;
        f2494 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2496.removeCallback(nativeCallback);
        int i2 = f2493 + 33;
        f2494 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super/*java.lang.Object*/.hashCode();
                break;
        }
    }

    public final NativeCallback getCallback(String str) {
        int i = f2494 + 43;
        f2493 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i2 = 4 / 0;
                break;
        }
        return this.f2496.getCallback(str);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1907(String str) {
        Object charArray;
        int i = f2493 + 51;
        f2494 = i % 128;
        if (i % 2 == 0) {
        }
        switch (str != null ? 'O' : (char) 15) {
            case 'O':
                int i2 = f2493 + 109;
                f2494 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                charArray = str.toCharArray();
                int i3 = f2493 + 37;
                f2494 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                break;
            default:
                charArray = str;
                break;
        }
        char[] cArr = (char[]) charArray;
        char c = cArr[0];
        char[] cArr2 = new char[cArr.length - 1];
        int i4 = 1;
        while (true) {
            switch (i4 < cArr.length ? '#' : '(') {
                case '(':
                    return new String(cArr2);
                default:
                    cArr2[i4 - 1] = (char) (((long) (cArr[i4] ^ (i4 * c))) ^ f2492);
                    i4++;
                    break;
            }
        }
    }
}
