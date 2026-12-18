package com.soomla.traceback.integrations.admob;

import android.webkit.WebView;
import com.google.android.gms.ads.AdListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SafeRunnable;
import java.lang.reflect.Field;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
abstract class a extends c {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1760;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f1761;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1762;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f1763;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/a;-><clinit>()V");
            safedk_a_clinit_b60cc6a11caa2b262b637f9c7068ef42();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_b60cc6a11caa2b262b637f9c7068ef42() {
        f1762 = 0;
        f1760 = 1;
        f1763 = -6622712855395604837L;
        f1761 = new char[]{':', 'a', 26367, 52576, 13240, 39433, 368, 26593, 52817, 13497, 39680, 637, 26855, 53029, 13746, 39967, 4310, 30280, 56791, 8975, 35518, 4551, 30533, 57067, 9228, 35759, 4824, 30841, 57238, 'c', 26356, 52571, 13311, 39435, 360, 26573, 52826, 13492, 39702, 544, 26824, 53034, 13755, 39944, 890, 27097, 53295, 48549, 56121, 28814, 36472, 10183, 48313, 55823, 29573, 35197, 9936, 49068, 54574, 29421, 34922, 43543, 52373, 26399, 39363, 12376, 43796, 52661, 25637, 40646, 12666, 3323, 27238, 49629, 16136, 38535, 3563, 27514, 49882, 14387, 38794, 3779, 25675, 50083, 14644, 37018, 4079, 38196, 62360, 22581, 42703, 3951, 37974, 62128, 23358, 41420, 3683, 38667, 64945, 23131, 41161, 2347, 38423, 64676, 17742, 41954, 2176, 37197, 65462, 17474, 41710, 2968, 36927, 65212, 18194, 44453, ' ', 26294, 52502, 'a', 26358, 52599, 13237, 39487, 366, 26584, 52824, 'E', 26345, 52548, 13246, 39454, 295, 26577, 52824, 13484, 39687, 615, 26823, 53027, 13823, 39963, 881, 27024, 53304, 13967, 40443, 1145, 21979, 13110, 39151, 26160, 53186, 21754, 12923, 39900, 24950, 52905, 22452, 15728, 39606, 24688, 51670, 38108, 62032, 23037, 42759, 3751};
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    abstract Object mo1435(WebView webView);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    abstract AdListener mo1436(Object obj);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    abstract String mo1437();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    abstract String mo1439();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    abstract String mo1440(WebView webView);

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    abstract void mo1441(Object obj, AdListener adListener);

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    abstract Advertising.AdType mo1443();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1429(a aVar, JSONObject jSONObject, WebView webView) {
        int i = f1762 + 123;
        f1760 = i % 128;
        if (i % 2 == 0) {
        }
        aVar.m1430(jSONObject, webView);
        int i2 = f1762 + 107;
        f1760 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ String m1432(a aVar, WebView webView) {
        int i = f1760 + 25;
        f1762 = i % 128;
        if (i % 2 != 0) {
        }
        String strM1428 = aVar.m1428(webView);
        int i2 = f1760 + 65;
        f1762 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strM1428;
    }

    a(f fVar) {
        super(fVar);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1438(String str) {
        int i = f1762 + 7;
        f1760 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupViewListeners(m1434(str));
        int i2 = f1762 + 123;
        f1760 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m1442(String str) {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1426(0, 1, (char) 0).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.a.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1431(a.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1426(0, 1, (char) 0).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.a.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1433(a.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        int i = f1762 + 89;
        f1760 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1444(String str) {
        int i = f1762 + 19;
        f1760 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().removeViewListeners(m1434(str));
        int i2 = f1762 + 53;
        f1760 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0080. Please report as an issue. */
    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private JSONObject m1434(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1426(1, 15, (char) 0).intern(), mo1437());
            jSONObject.put(m1426(16, 13, (char) 4279).intern(), m1426(29, 18, (char) 0).intern());
            jSONObject.put(m1426(47, 14, (char) 48588).intern(), str);
            jSONObject.put(m1426(61, 10, (char) 43645).intern(), getWebViewJs());
            jSONObject.put(m1426(71, 16, (char) 3214).intern(), true);
            int i = f1760 + 3;
            f1762 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(mo1439(), new StringBuilder().append(m1426(87, 29, (char) 38257).intern()).append(e).append(m1426(116, 3, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1430(JSONObject jSONObject, WebView webView) {
        String str;
        try {
            String strIntern = m1426(119, 8, (char) 0).intern();
            ObjectField objectField = getAgent().getObjectField(webView, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.a.1
                @Override // com.soomla.traceback.ObjectFieldChecker
                public final boolean check(ObjectField objectField2) {
                    return (!objectField2.getField().getType().equals(String.class) || objectField2.getValue() == null || a.m1427((String) objectField2.getValue()) == null) ? false : true;
                }
            }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.a.2
                @Override // com.soomla.traceback.FieldGetter
                public final Field[] get(Object obj) {
                    return a.this.getAgent().getFields(obj, true);
                }
            }, m1449(), 4);
            switch (objectField != null ? 'V' : '\n') {
                case 'V':
                    int i = f1762 + 51;
                    f1760 = i % 128;
                    switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                        case 1:
                            str = (String) objectField.getValue();
                            Object obj = null;
                            super.hashCode();
                            break;
                        default:
                            str = (String) objectField.getValue();
                            break;
                    }
                    break;
                default:
                    str = null;
                    break;
            }
            jSONObject.put(strIntern, str);
            int i2 = f1760 + 37;
            f1762 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(mo1439(), m1426(127, 21, (char) 0).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String m1428(WebView webView) {
        int i = f1762 + 31;
        f1760 = i % 128;
        if (i % 2 == 0) {
        }
        m1461((Object) webView);
        String strMo1440 = mo1440(webView);
        switch (strMo1440 != null ? (char) 1 : (char) 0) {
            case 0:
                return m1426(163, 5, (char) 38073).intern();
            default:
                switch (m1450(strMo1440) ? (char) 14 : 'P') {
                    case 14:
                        int i2 = f1760 + 29;
                        f1762 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        return strMo1440;
                    default:
                        return strMo1440;
                }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1431(a aVar, final JSONObject jSONObject, final WebView webView) {
        aVar.f1784.remove(jSONObject.optString(aVar.EVENT_KEY_AD_HASH));
        aVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.a.5

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private static int f1768;

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static int f1769;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static long f1770;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/a$5;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/a$5;-><clinit>()V");
                    safedk_a$5_clinit_b766e106e3ac2d4bd1f02519577e1930();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/a$5;-><clinit>()V");
                }
            }

            static void safedk_a$5_clinit_b766e106e3ac2d4bd1f02519577e1930() {
                f1769 = 0;
                f1768 = 1;
                f1770 = -1935731281356963866L;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006d  */
            /* JADX WARN: Code duplicated, block: B:21:0x0071  */
            /* JADX WARN: Code duplicated, block: B:24:0x0096  */
            /* JADX WARN: Code duplicated, block: B:28:0x009f  */
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                Object obj;
                AdListener adListenerMo1436;
                char c;
                AdListener adListenerM1469;
                int i;
                int i2 = f1768 + 81;
                f1769 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 4 : '_') {
                    case '_':
                        Object objMo1435 = a.this.mo1435(webView);
                        if (objMo1435 != null) {
                            obj = objMo1435;
                            JSONObject jSONObjectCopyJSONObject = a.this.getAgent().copyJSONObject(jSONObject);
                            jSONObjectCopyJSONObject.remove(a.this.EVENT_KEY_TIMESTAMP);
                            try {
                                jSONObjectCopyJSONObject.put(a.this.EVENT_KEY_CLICK_SOURCE, m1445("䁝翘뼳ﺕ㻷縚붩ﴁ").intern());
                                break;
                            } catch (JSONException e) {
                            }
                            a.m1429(a.this, jSONObjectCopyJSONObject, webView);
                            adListenerMo1436 = a.this.mo1436(obj);
                            if (adListenerMo1436 instanceof c.C0223c) {
                                c = 2;
                            } else {
                                c = 'W';
                            }
                            switch (c) {
                                case 'W':
                                    adListenerM1469 = adListenerMo1436;
                                    break;
                                default:
                                    adListenerM1469 = ((c.C0223c) adListenerMo1436).m1469();
                                    break;
                            }
                            a.this.mo1441(obj, new c.C0223c(webView, jSONObjectCopyJSONObject, adListenerM1469, a.m1432(a.this, webView), a.this.mo1443()));
                        }
                        i = f1768 + 49;
                        f1769 = i % 128;
                        if (i % 2 != 0) {
                        }
                        break;
                    default:
                        Object objMo1436 = a.this.mo1435(webView);
                        Object obj2 = null;
                        super.hashCode();
                        if (objMo1436 != null) {
                            obj = objMo1436;
                            JSONObject jSONObjectCopyJSONObject2 = a.this.getAgent().copyJSONObject(jSONObject);
                            jSONObjectCopyJSONObject2.remove(a.this.EVENT_KEY_TIMESTAMP);
                            jSONObjectCopyJSONObject2.put(a.this.EVENT_KEY_CLICK_SOURCE, m1445("䁝翘뼳ﺕ㻷縚붩ﴁ").intern());
                            a.m1429(a.this, jSONObjectCopyJSONObject2, webView);
                            adListenerMo1436 = a.this.mo1436(obj);
                            if (adListenerMo1436 instanceof c.C0223c) {
                                c = 2;
                            } else {
                                c = 'W';
                            }
                            switch (c) {
                                case 'W':
                                    adListenerM1469 = adListenerMo1436;
                                    break;
                                default:
                                    adListenerM1469 = ((c.C0223c) adListenerMo1436).m1469();
                                    break;
                            }
                            a.this.mo1441(obj, new c.C0223c(webView, jSONObjectCopyJSONObject2, adListenerM1469, a.m1432(a.this, webView), a.this.mo1443()));
                        }
                        i = f1768 + 49;
                        f1769 = i % 128;
                        if (i % 2 != 0) {
                        }
                        break;
                }
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0027  */
            /* JADX WARN: Code duplicated, block: B:15:0x003a  */
            /* JADX WARN: Code duplicated, block: B:23:0x0059  */
            /* JADX WARN: Code duplicated, block: B:24:0x005e  */
            /* JADX WARN: Code duplicated, block: B:36:0x008e  */
            /* JADX WARN: Code duplicated, block: B:38:0x0093  */
            /* JADX WARN: Code duplicated, block: B:7:0x0016  */
            /* JADX WARN: Code duplicated, block: B:9:0x0022  */
            /* JADX WARN: Switch 'out' block B:13:0x0037 for B:16:0x003c already processed. Defaulting to fallback option. */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static java.lang.String m1445(java.lang.String r11) {
                /*
                    r1 = 1
                    r10 = 0
                    r3 = 0
                    int r0 = com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1768
                    int r0 = r0 + 91
                    int r2 = r0 % 128
                    com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1769 = r2
                    int r0 = r0 % 2
                    if (r0 == 0) goto L89
                    r0 = 36
                L11:
                    switch(r0) {
                        case 36: goto L7f;
                        default: goto L14;
                    }
                L14:
                    if (r11 == 0) goto L57
                L16:
                    int r0 = com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1769
                    int r0 = r0 + 57
                    int r2 = r0 % 128
                    com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1768 = r2
                    int r0 = r0 % 2
                    if (r0 != 0) goto L8e
                    r0 = 33
                L24:
                    switch(r0) {
                        case 59: goto L59;
                        default: goto L27;
                    }
                L27:
                    char[] r0 = r11.toCharArray()
                    super.hashCode()
                L2e:
                    char[] r0 = (char[]) r0
                    char r4 = r0[r3]
                    int r2 = r0.length
                    int r2 = r2 + (-1)
                    char[] r5 = new char[r2]
                L37:
                    int r2 = r0.length
                    if (r1 >= r2) goto L93
                    r2 = 60
                L3c:
                    switch(r2) {
                        case 60: goto L5e;
                        default: goto L3f;
                    }
                L3f:
                    java.lang.String r0 = new java.lang.String
                    r0.<init>(r5)
                    int r1 = com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1768
                    int r1 = r1 + 37
                    int r2 = r1 % 128
                    com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1769 = r2
                    int r1 = r1 % 2
                    if (r1 == 0) goto L91
                    r1 = 58
                L52:
                    switch(r1) {
                        case 58: goto L7c;
                        default: goto L56;
                    }
                L56:
                    return r0
                L57:
                    r0 = r11
                    goto L2e
                L59:
                    char[] r0 = r11.toCharArray()
                    goto L2e
                L5e:
                    int r2 = r1 + (-1)
                    char r6 = r0[r1]
                    int r7 = r1 * r4
                    r6 = r6 ^ r7
                    long r6 = (long) r6
                    long r8 = com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1770
                    long r6 = r6 ^ r8
                    int r6 = (int) r6
                    char r6 = (char) r6
                    r5[r2] = r6
                    int r1 = r1 + 1
                    int r2 = com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1769
                    int r2 = r2 + 121
                    int r6 = r2 % 128
                    com.soomla.traceback.integrations.admob.a.AnonymousClass5.f1768 = r6
                    int r2 = r2 % 2
                    if (r2 != 0) goto L37
                    goto L37
                L7c:
                    int r1 = r10.length
                    goto L56
                L7f:
                    int r0 = r10.length
                    if (r11 == 0) goto L8c
                    r0 = r1
                L83:
                    switch(r0) {
                        case 0: goto L87;
                        default: goto L86;
                    }
                L86:
                    goto L16
                L87:
                    r0 = r11
                    goto L2e
                L89:
                    r0 = 71
                    goto L11
                L8c:
                    r0 = r3
                    goto L83
                L8e:
                    r0 = 59
                    goto L24
                L91:
                    r1 = r3
                    goto L52
                L93:
                    r2 = 66
                    goto L3c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.a.AnonymousClass5.m1445(java.lang.String):java.lang.String");
            }
        });
        JSONObject jSONObject2 = aVar.m1458((Object) webView);
        ((c) aVar).f1783.remove(jSONObject.optString(aVar.EVENT_KEY_AD_HASH));
        switch (!jSONObject.has(aVar.EVENT_KEY_FINAL_URL) ? 'T' : '8') {
            case 'T':
                if (!jSONObject.has(aVar.EVENT_KEY_DESTINATION_URL)) {
                    switch (jSONObject.has(aVar.EVENT_KEY_ADVERTISER_ID) ? 'G' : 'O') {
                        case 'O':
                            JSONObject jSONObject3 = aVar.m1460(jSONObject2);
                            if (jSONObject3 != null) {
                                int i = f1760 + 111;
                                f1762 = i % 128;
                                if (i % 2 != 0) {
                                }
                                aVar.getAgent().copyJSONEntries(jSONObject3, jSONObject, true);
                                aVar.getAgent().copyJSONEntries(jSONObject3, jSONObject2);
                                ((c) aVar).f1783.put(jSONObject.optString(aVar.EVENT_KEY_AD_HASH), jSONObject3);
                            }
                            break;
                    }
                }
            default:
                JSONObject jSONObjectCopyJSONObject = aVar.getAgent().copyJSONObject(jSONObject, true);
                aVar.getAgent().copyJSONEntries(jSONObjectCopyJSONObject, jSONObject2);
                ((c) aVar).f1783.put(jSONObject.optString(aVar.EVENT_KEY_AD_HASH), jSONObjectCopyJSONObject);
                break;
        }
        JSONObject jSONObject4 = aVar.m1459(aVar.getAgent().copyJSONObject(jSONObject), aVar.mo1443(), aVar.m1428(webView), jSONObject2);
        JSONObject jSONObject5 = ((c) aVar).f1783.get(jSONObject.optString(aVar.EVENT_KEY_AD_HASH));
        switch (jSONObject5 != null ? 'N' : (char) 0) {
            case 'N':
                aVar.getAgent().copyJSONEntries(jSONObject4, jSONObject5);
                break;
        }
        aVar.m1430(jSONObject4, webView);
        aVar.sendEvent(aVar.EVENT_AD_DISPLAYED, jSONObject4);
        int i2 = f1760 + 79;
        f1762 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1433(a aVar, JSONObject jSONObject, WebView webView) {
        int i = f1760 + 39;
        f1762 = i % 128;
        switch (i % 2 != 0 ? (char) 14 : 'S') {
            case 'S':
                aVar.m1430(jSONObject, webView);
                aVar.m1463(jSONObject, aVar.mo1443(), aVar.m1428(webView), aVar.m1458((Object) webView), ((c) aVar).f1783.get(jSONObject.optString(aVar.EVENT_KEY_AD_HASH)), true);
                break;
            default:
                aVar.m1430(jSONObject, webView);
                aVar.m1463(jSONObject, aVar.mo1443(), aVar.m1428(webView), aVar.m1458((Object) webView), ((c) aVar).f1783.get(jSONObject.optString(aVar.EVENT_KEY_AD_HASH)), false);
                break;
        }
        int i2 = f1762 + 107;
        f1760 = i2 % 128;
        switch (i2 % 2 == 0 ? 'b' : '1') {
            case '1':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ String m1427(String str) {
        Matcher matcher = Pattern.compile(m1426(148, 15, (char) 21893).intern()).matcher(str);
        switch (matcher.matches() ? (char) 0 : (char) 1) {
            case 1:
                return null;
            default:
                int i = f1762 + 75;
                f1760 = i % 128;
                if (i % 2 == 0) {
                }
                String strGroup = matcher.group(1);
                int i2 = f1762 + 15;
                f1760 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                return strGroup;
        }
    }

    /* JADX WARN: Switch 'out' block B:8:0x001f for B:10:0x0023 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1426(int i, int i2, char c) {
        int i3 = 0;
        int i4 = f1760 + 21;
        f1762 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i5 = f1760 + 109;
        f1762 = i5 % 128;
        switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
        }
        while (true) {
            switch (i3 < i2 ? ':' : 'C') {
                case 'C':
                    break;
                default:
                    int i6 = f1760 + 65;
                    f1762 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    cArr[i3] = (char) ((((long) f1761[i + i3]) ^ (((long) i3) * f1763)) ^ ((long) c));
                    i3++;
                    break;
            }
            return new String(cArr);
        }
    }
}
