package com.inmobi.ads;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeDataModel.java */
/* JADX INFO: loaded from: classes.dex */
public class ak {
    private static final String l = null;
    int a;
    public boolean b;
    public boolean c;
    public ai d;
    JSONArray e;
    final ak f;

    @Nullable
    Map<String, String> g;
    Map<String, List<ag>> h;
    a i;
    boolean j;
    bc k;
    private JSONObject m;
    private JSONObject n;
    private Map<String, ag> o;
    private Map<String, String> p;

    @Nullable
    private bt q;
    private b r;
    private AdContainer.RenderingProperties.PlacementType s;
    private boolean t;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ak;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ak;-><clinit>()V");
            safedk_ak_clinit_693b415b51f784531198bda9e809e940();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ak;-><clinit>()V");
        }
    }

    static void safedk_ak_clinit_693b415b51f784531198bda9e809e940() {
        l = ak.class.getSimpleName();
    }

    /* JADX INFO: compiled from: NativeDataModel.java */
    /* JADX INFO: loaded from: classes4.dex */
    class a {
        JSONObject a;

        @NonNull
        C0092a b = new C0092a();
        ag c;

        a() {
        }

        /* JADX INFO: renamed from: com.inmobi.ads.ak$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativeDataModel.java */
        /* JADX INFO: loaded from: classes2.dex */
        class C0092a {
            public String a;
            public String b;
            public String c;
            public String d;
            public float e;
            public String f;
            public boolean g;

            C0092a() {
            }
        }
    }

    ak() {
        this.f = null;
    }

    public ak(@NonNull AdContainer.RenderingProperties.PlacementType placementType, @NonNull JSONObject jSONObject, @Nullable b bVar, @Nullable bt btVar) {
        this(placementType, jSONObject, null, false, bVar, btVar);
    }

    public ak(@NonNull AdContainer.RenderingProperties.PlacementType placementType, @NonNull JSONObject jSONObject, @Nullable ak akVar, boolean z, @Nullable b bVar, @Nullable bt btVar) {
        this(placementType, jSONObject, akVar, z, bVar, btVar, (byte) 0);
    }

    private ak(@NonNull AdContainer.RenderingProperties.PlacementType placementType, @NonNull JSONObject jSONObject, @Nullable ak akVar, boolean z, @Nullable b bVar, @Nullable bt btVar, byte b) {
        this.s = placementType;
        this.f = akVar;
        this.r = bVar == null ? new b() : bVar;
        this.m = jSONObject;
        this.a = 0;
        this.b = false;
        this.q = btVar;
        this.o = new HashMap();
        this.p = new HashMap();
        this.h = new HashMap();
        this.i = new a();
        this.t = z;
        f();
    }

    final JSONObject a() {
        try {
            return this.e.getJSONObject(0);
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return null;
        }
    }

    final int b() {
        if (this.d == null) {
            return 0;
        }
        for (ag agVar : this.d) {
            if (agVar.d.equalsIgnoreCase("card_scrollable")) {
                return ((ai) agVar).C;
            }
        }
        return 0;
    }

    final ai a(int i) {
        for (ag agVar : this.d) {
            if (agVar.d.equalsIgnoreCase("card_scrollable")) {
                if (i >= ((ai) agVar).C) {
                    return null;
                }
                return (ai) ((ai) agVar).a(i);
            }
        }
        return null;
    }

    static ai a(@NonNull ag agVar) {
        if ((agVar instanceof ai) && a((ai) agVar)) {
            return (ai) agVar;
        }
        for (ai aiVar = (ai) agVar.t; aiVar != null; aiVar = (ai) aiVar.t) {
            if (a(aiVar)) {
                return aiVar;
            }
        }
        return null;
    }

    private static boolean a(@NonNull ai aiVar) {
        return "card_scrollable".equalsIgnoreCase(aiVar.d);
    }

    private void d() {
        bp.a next;
        for (ag agVar : c("IMAGE")) {
            if (!URLUtil.isValidUrl((String) agVar.e)) {
                ag agVarA = a(this, agVar);
                if (agVarA == null) {
                    new StringBuilder("Could not find referenced asset for asset (").append(agVar.d).append(")");
                } else if (!agVarA.b.equals(agVar.b)) {
                    if ("VIDEO".equals(agVarA.b) && 1 != agVarA.m && 2 == agVarA.m) {
                        bb bbVar = (bb) agVarA;
                        bu buVarB = bbVar.b();
                        bp bpVarA = bo.a(bbVar, agVar);
                        List<bp.a> listA = bpVarA == null ? null : bpVarA.a(1);
                        if (listA == null) {
                            next = null;
                            break;
                        }
                        Iterator<bp.a> it = listA.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!URLUtil.isValidUrl(next.b));
                        if (bpVarA == null || next == null) {
                            a(bbVar);
                            a(bpVarA == null ? "NoBestFitCompanion" : "NoValidResource", "Static", "URL", (String) null, (String) null);
                        } else {
                            buVarB.a(bpVarA);
                            new StringBuilder("Setting image asset value: ").append(next.b);
                            agVar.e = next.b;
                            agVar.a(bpVarA.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW));
                            agVar.a(bbVar.u, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR);
                        }
                    }
                } else {
                    agVar.e = agVarA.e;
                }
            }
        }
    }

    private static void a(String str, String str2, String str3, String str4, String str5) {
        try {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.ERROR_CODE_KEY, str);
            map.put("type", str2);
            map.put("dataType", str3.toString());
            map.put("clientRequestId", null);
            map.put("impId", null);
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "EndCardCompanionFailure", map);
        } catch (Exception e) {
            new StringBuilder("Error in sendTelemetryEventForCompanionFailure : (").append(e.getMessage()).append(")");
        }
    }

    @Nullable
    private static String a(bp bpVar, bc bcVar) {
        if ("REF_HTML".equals(bcVar.z)) {
            List<bp.a> listA = bpVar.a(2);
            if (listA.size() > 0) {
                return listA.get(0).b;
            }
            List<bp.a> listA2 = bpVar.a(3);
            if (listA2.size() > 0) {
                String str = listA2.get(0).b;
                if (!URLUtil.isValidUrl(str)) {
                    a("MalformedURL", "Rich", "REF_HTML", (String) null, (String) null);
                } else {
                    bcVar.z = "REF_IFRAME";
                    return str;
                }
            }
        } else if ("REF_IFRAME".equals(bcVar.z)) {
            List<bp.a> listA3 = bpVar.a(3);
            if (listA3.size() > 0) {
                String str2 = listA3.get(0).b;
                if (!URLUtil.isValidUrl(str2)) {
                    a("MalformedURL", "Rich", "REF_IFRAME", (String) null, (String) null);
                } else {
                    bcVar.z = "REF_IFRAME";
                    return str2;
                }
            } else {
                List<bp.a> listA4 = bpVar.a(2);
                if (listA4.size() > 0) {
                    bcVar.z = "REF_HTML";
                    return listA4.get(0).b;
                }
            }
        }
        return null;
    }

    private void e() {
        for (ag agVar : c("WEBVIEW")) {
            bc bcVar = (bc) agVar;
            if (!"URL".equals(bcVar.z) && !"HTML".equals(bcVar.z)) {
                ag agVarA = a(this, agVar);
                if (agVarA == null) {
                    new StringBuilder("Could not find referenced asset for asset (").append(agVar.d).append(")");
                } else if (!agVarA.b.equals(agVar.b)) {
                    if ("VIDEO".equals(agVarA.b) && 2 == agVarA.m) {
                        bb bbVar = (bb) agVarA;
                        bu buVarB = bbVar.b();
                        bp bpVarA = bo.a(bbVar, agVar);
                        String strA = bpVarA == null ? null : a(bpVarA, bcVar);
                        boolean zEquals = "REF_IFRAME".equals(bcVar.z);
                        boolean zEquals2 = "REF_HTML".equals(bcVar.z);
                        if (bpVarA == null || ((zEquals && !URLUtil.isValidUrl(strA)) || (zEquals2 && strA == null))) {
                            a(bbVar);
                            a(bpVarA == null ? "NoBestFitCompanion" : "NoValidResource", "Rich", bcVar.z, (String) null, (String) null);
                            bcVar.z = "UNKNOWN";
                        } else {
                            buVarB.a(bpVarA);
                            agVar.e = strA;
                            agVar.a(bpVarA.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW));
                        }
                    }
                } else {
                    agVar.e = agVarA.e;
                }
            }
        }
    }

    private void f() {
        int i;
        JSONObject jSONObject;
        boolean z;
        JSONObject jSONObject2;
        int i2 = 2;
        try {
            this.n = this.m.optJSONObject("styleRefs");
            if (!this.m.isNull("orientation")) {
                switch (this.m.getString("orientation").toLowerCase(Locale.US).trim()) {
                    case "portrait":
                        i2 = 1;
                        break;
                    case "landscape":
                        break;
                    case "unspecified":
                    default:
                        i2 = 0;
                        break;
                }
            } else {
                i2 = 0;
            }
            this.a = i2;
            this.j = this.m.optBoolean("shouldAutoOpenLandingPage", true);
            this.b = this.m.optBoolean("disableBackButton", false);
            this.d = (ai) a(this.m.getJSONObject("rootContainer"), "CONTAINER", "/rootContainer");
            try {
                if (!this.m.isNull("passThroughJson")) {
                    this.i.a = this.m.getJSONObject("passThroughJson");
                }
                if (!this.m.isNull("adContent") && (jSONObject2 = this.m.getJSONObject("adContent")) != null) {
                    a aVar = this.i;
                    aVar.getClass();
                    a.C0092a c0092a = aVar.new C0092a();
                    c0092a.a = jSONObject2.optString("title", null);
                    c0092a.b = jSONObject2.optString("description", null);
                    c0092a.d = jSONObject2.optString(com.my.target.be.a.eR, null);
                    c0092a.c = jSONObject2.optString("iconUrl", null);
                    c0092a.e = jSONObject2.optLong("rating", 0L);
                    c0092a.f = jSONObject2.optString("landingPageUrl", null);
                    c0092a.g = jSONObject2.optBoolean("isApp");
                    this.i.b = c0092a;
                }
                ag agVar = new ag();
                if (!this.m.isNull("onClick")) {
                    JSONObject jSONObject3 = this.m.getJSONObject("onClick");
                    try {
                        String string = "";
                        String string2 = "";
                        if (jSONObject3.isNull("itemUrl")) {
                            z = false;
                        } else {
                            string = jSONObject3.getString("itemUrl");
                            z = true;
                        }
                        if (!jSONObject3.isNull("action")) {
                            string2 = jSONObject3.getString("action");
                            z = true;
                        }
                        agVar.a(string);
                        agVar.b(jSONObject3.optString("fallbackUrl"));
                        agVar.j = string2;
                        agVar.h = z;
                        agVar.w = jSONObject3.optString("appBundleId");
                    } catch (JSONException e) {
                    }
                    if (!jSONObject3.isNull("openMode")) {
                        agVar.i = d(jSONObject3.getString("openMode"));
                        agVar.b(jSONObject3.optString("fallbackUrl"));
                    }
                }
                if (!this.m.isNull("trackers")) {
                    agVar.a(b(this.m));
                }
                this.i.c = agVar;
            } catch (JSONException e2) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            }
            this.c = this.m.optBoolean("prefetchNextPage");
            if (this.m.has(ApiHelperImpl.PARAM_REWARDS)) {
                this.g = new HashMap();
            }
            if (!this.m.isNull(ApiHelperImpl.PARAM_REWARDS) && (jSONObject = this.m.getJSONObject(ApiHelperImpl.PARAM_REWARDS)) != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.g.put(next, jSONObject.getString(next));
                }
            }
            d();
            e();
            for (Map.Entry<String, String> entry : this.p.entrySet()) {
                String value = entry.getValue();
                ag agVar2 = this.o.get(entry.getKey());
                if (4 == agVar2.n) {
                    ag agVar3 = this.o.get(value);
                    if ("VIDEO".equals(agVar3.b)) {
                        String[] strArrSplit = ((bt) ((bb) agVar3).b()).b.split(":");
                        try {
                            i = Integer.parseInt(strArrSplit[2]) + (Integer.parseInt(strArrSplit[1]) * 60);
                        } catch (ArrayIndexOutOfBoundsException e3) {
                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
                            i = 0;
                        }
                        if (i == 0) {
                            agVar2.o = i / 4;
                        } else {
                            switch (agVar2.o) {
                                case 50:
                                    agVar2.o = i / 2;
                                    break;
                                case 75:
                                    agVar2.o = (i * 3) / 4;
                                    break;
                                case 100:
                                    agVar2.o = i;
                                    break;
                                default:
                                    agVar2.o = i / 4;
                                    break;
                            }
                        }
                        ((bb) agVar3).z.add(agVar2);
                    }
                }
            }
            if (this.m.isNull("pages")) {
                this.e = new JSONArray();
            } else {
                this.e = this.m.getJSONArray("pages");
            }
        } catch (JSONException e4) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e4));
        }
    }

    static int a(String str) {
        switch (str.toLowerCase(Locale.US).trim()) {
            case "":
            case "video":
                return 1;
            case "companion":
                return 2;
            default:
                return 0;
        }
    }

    final boolean c() {
        ai aiVar;
        if (this.d == null) {
            return false;
        }
        Iterator<ag> it = this.d.iterator();
        while (true) {
            if (it.hasNext()) {
                ag next = it.next();
                if (next.d.equalsIgnoreCase("card_scrollable")) {
                    aiVar = (ai) next;
                    break;
                }
            } else {
                aiVar = null;
                break;
            }
        }
        if (aiVar == null) {
            return g();
        }
        if (b() <= 0) {
            return false;
        }
        return g();
    }

    private boolean g() {
        List<ag> listC = c("VIDEO");
        if (listC == null || listC.size() <= 0) {
            return true;
        }
        for (ag agVar : listC) {
            agVar.a.length();
            bb bbVar = (bb) agVar;
            if (bbVar.b() == null) {
                return false;
            }
            List<br> listC2 = bbVar.b().c();
            if (listC2 == null || listC2.size() == 0) {
                return false;
            }
            String strB = bbVar.b().b();
            if (strB == null || strB.length() == 0) {
                HashMap map = new HashMap();
                map.put("[ERRORCODE]", "403");
                bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR, map);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:273:0x07be  */
    /* JADX WARN: Code duplicated, block: B:279:0x07e1 A[PHI: r8
      0x07e1: PHI (r8v9 int) = (r8v8 int), (r8v17 int) binds: [B:87:0x01c9, B:89:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc A[PHI: r11
      0x00cc: PHI (r11v23 ??) = (r11v0 ??), (r11v3 ??), (r11v3 ??), (r11v9 ??), (r11v12 ??) binds: [B:36:0x00c9, B:269:0x07a4, B:270:0x07a6, B:226:0x056a, B:211:0x04e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v12, types: [com.inmobi.ads.ag] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.inmobi.ads.ag] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.inmobi.ads.ag, com.inmobi.ads.bc] */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.inmobi.ads.ag] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.inmobi.ads.ag, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @TargetApi(15)
    private ag a(@NonNull JSONObject jSONObject, String str, String str2) {
        boolean z;
        String str3;
        ?? r5;
        String strOptString;
        String strOptString2;
        ax.a aVarQ;
        int i;
        String strOptString3;
        ai aiVar;
        String str4;
        int i2;
        JSONException jSONException;
        ag agVar;
        ag agVarB;
        String strD = d(jSONObject);
        String strE = e(jSONObject);
        JSONObject jSONObjectI = i(jSONObject);
        if (!a(jSONObjectI, str)) {
            new StringBuilder("Asset style JSON: ").append(jSONObjectI);
            return null;
        }
        Point pointJ = j(jSONObject);
        Point pointA = a(jSONObject, pointJ);
        Point pointK = k(jSONObject);
        Point pointB = b(jSONObject, pointK);
        List<NativeTracker> listB = b(jSONObject);
        int iL = l(jSONObject);
        int iA = a(jSONObject, true);
        int iA2 = a(jSONObject, false);
        String strM = m(jSONObject);
        ?? ajVar = 0;
        ag agVar2 = null;
        String string = "";
        switch (g(jSONObject).trim()) {
            case "reference":
                z = true;
                break;
            case "absolute":
            default:
                z = false;
                break;
        }
        JSONArray jSONArrayO = o(jSONObject);
        if (jSONArrayO == null || jSONArrayO.length() == 0) {
            str3 = "";
        } else {
            try {
                string = jSONArrayO.getString(0);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                if (!z) {
                    agVarB = null;
                } else {
                    agVarB = b(string);
                    if (agVarB == null) {
                        try {
                            if (this.f != null) {
                                agVarB = this.f.b(string);
                            }
                        } catch (JSONException e) {
                            jSONException = e;
                            agVar = agVarB;
                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(jSONException));
                            str3 = string;
                            agVar2 = agVar;
                        }
                    }
                }
                str3 = string;
                agVar2 = agVarB;
            } catch (JSONException e2) {
                jSONException = e2;
                agVar = null;
            }
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(jSONException));
            str3 = string;
            agVar2 = agVar;
        }
        try {
            switch (str) {
                case "CONTAINER":
                    ah ahVarA = a(pointJ, pointK, pointA, pointB, jSONObjectI);
                    int iD = 0;
                    if (!p(jSONObject)) {
                        strOptString3 = null;
                    } else {
                        iD = 2;
                        if (jSONObject.getJSONObject("assetOnclick").isNull("openMode")) {
                            strOptString3 = null;
                        } else {
                            iD = d(jSONObject.getJSONObject("assetOnclick").getString("openMode"));
                            strOptString3 = jSONObject.getJSONObject("assetOnclick").optString("fallbackUrl");
                        }
                    }
                    int i3 = 0;
                    if (jSONObjectI.has("transitionEffect")) {
                        switch (jSONObjectI.getString("transitionEffect").trim()) {
                            case "free":
                                i2 = 1;
                                break;
                            case "paged":
                            default:
                                i2 = 0;
                                break;
                        }
                        i3 = i2;
                    }
                    if (listB == null || listB.size() == 0) {
                        aiVar = new ai(strD, strE, ahVarA, iD, jSONObject, i3);
                    } else {
                        aiVar = new ai(strD, strE, ahVarA, listB, iD, jSONObject, i3);
                    }
                    aiVar.g = str2;
                    if (strOptString3 != null) {
                        aiVar.b(strOptString3);
                    }
                    a(aiVar, jSONObject);
                    JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                    for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                        String str5 = str2 + ".assetValue[" + i4 + Constants.RequestParameters.RIGHT_BRACKETS;
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                        switch (f(jSONObject2).toLowerCase(Locale.US).trim()) {
                            case "icon":
                                str4 = "ICON";
                                break;
                            case "image":
                                str4 = "IMAGE";
                                break;
                            case "video":
                                str4 = "VIDEO";
                                break;
                            case "text":
                                str4 = "TEXT";
                                break;
                            case "cta":
                                str4 = "CTA";
                                break;
                            case "rating":
                                str4 = "RATING";
                                break;
                            case "timer":
                                str4 = "TIMER";
                                break;
                            case "webview":
                                str4 = "WEBVIEW";
                                break;
                            case "gif":
                                str4 = "GIF";
                                break;
                            case "container":
                            default:
                                str4 = "CONTAINER";
                                break;
                        }
                        ag agVarA = a(jSONObject2, str4, str5);
                        if (agVarA == null) {
                            new StringBuilder("Cannot build asset from JSON: ").append(jSONObject2);
                        } else {
                            agVarA.g = str5;
                            agVarA.t = aiVar;
                            if (aiVar.C < 16) {
                                if (aiVar.C == aiVar.B.length) {
                                    ag[] agVarArr = new ag[aiVar.B.length * 2];
                                    System.arraycopy(aiVar.B, 0, agVarArr, 0, aiVar.C);
                                    aiVar.B = agVarArr;
                                }
                                ag[] agVarArr2 = aiVar.B;
                                int i5 = aiVar.C;
                                aiVar.C = i5 + 1;
                                agVarArr2[i5] = agVarA;
                            }
                        }
                    }
                    r5 = aiVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null && strM.length() != 0) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0 && !this.o.containsKey(strD)) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(r5);
                            this.h.put(str, arrayList);
                        }
                    }
                    return r5;
                case "TEXT":
                    aw awVar = new aw(strD, strE, b(pointJ, pointK, pointA, pointB, jSONObjectI), str3);
                    awVar.g = str2;
                    r5 = awVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(r5);
                            this.h.put(str, arrayList2);
                        }
                    }
                    return r5;
                case "ICON":
                    an anVar = new an(strD, strE, a(pointJ, pointK, pointA, pointB, jSONObjectI), c(jSONObject));
                    anVar.g = str2;
                    r5 = anVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(r5);
                            this.h.put(str, arrayList3);
                        }
                    }
                    return r5;
                case "TIMER":
                    ah ahVarA2 = a(pointJ, pointK, pointA, pointB, jSONObjectI);
                    if (!jSONObject.has("startOffset")) {
                        aVarQ = null;
                    } else {
                        aVarQ = q(jSONObject.getJSONObject("startOffset"));
                    }
                    ax.a aVarQ2 = null;
                    if (jSONObject.has("timerDuration")) {
                        aVarQ2 = q(jSONObject.getJSONObject("timerDuration"));
                    }
                    boolean zOptBoolean = jSONObject.optBoolean("displayTimer", true);
                    ay ayVar = new ay(strD, strE, ahVarA2, new ax(aVarQ, aVarQ2));
                    ayVar.z = zOptBoolean;
                    if (jSONObject.has("assetOnFinish")) {
                        JSONObject jSONObject3 = (JSONObject) jSONObject.get("assetOnFinish");
                        if (jSONObject3.has("action")) {
                            switch (jSONObject3.getString("action").toUpperCase(Locale.US).trim()) {
                                case "EXIT":
                                    i = 1;
                                    break;
                                case "NONE":
                                default:
                                    i = 0;
                                    break;
                            }
                            ayVar.k = i;
                        }
                    }
                    ayVar.g = str2;
                    r5 = ayVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(r5);
                            this.h.put(str, arrayList4);
                        }
                    }
                    return r5;
                case "IMAGE":
                case "GIF":
                    ah ahVarA3 = a(pointJ, pointK, pointA, pointB, jSONObjectI);
                    int iD2 = 0;
                    if (!p(jSONObject)) {
                        strOptString2 = null;
                    } else {
                        iD2 = 2;
                        if (!jSONObject.getJSONObject("assetOnclick").isNull("openMode")) {
                            iD2 = d(jSONObject.getJSONObject("assetOnclick").getString("openMode"));
                        }
                        strOptString2 = jSONObject.getJSONObject("assetOnclick").optString("fallbackUrl");
                    }
                    if (listB == null || listB.size() == 0) {
                        if ("IMAGE".equals(str)) {
                            ajVar = new ao(strD, strE, ahVarA3, c(jSONObject), iD2, jSONObject);
                        } else {
                            ajVar = new am(strD, strE, ahVarA3, c(jSONObject), iD2, jSONObject);
                        }
                    } else if ("IMAGE".equals(str)) {
                        ajVar = new ao(strD, strE, ahVarA3, c(jSONObject), listB, iD2, jSONObject);
                    } else {
                        ajVar = new am(strD, strE, ahVarA3, c(jSONObject), listB, iD2, jSONObject);
                    }
                    ajVar.g = str2;
                    a((ag) ajVar, jSONObject);
                    if (strOptString2 != null) {
                        ajVar.b(strOptString2);
                        r5 = ajVar;
                    } else {
                        r5 = ajVar;
                    }
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(r5);
                            this.h.put(str, arrayList5);
                        }
                    }
                    return r5;
                case "WEBVIEW":
                    if (str3 == null) {
                        return null;
                    }
                    String strC = bc.c(h(jSONObject));
                    if ("URL".equals(strC) && !URLUtil.isValidUrl(str3)) {
                        return null;
                    }
                    ajVar = new bc(strD, strE, a(pointJ, pointK, pointA, pointB, jSONObjectI), str3, jSONObject.optBoolean("isScrollable"));
                    ajVar.z = strC;
                    ajVar.g = str2;
                    if (jSONObject.optBoolean("preload", false)) {
                        ajVar.A = true;
                        this.k = ajVar;
                        r5 = ajVar;
                    } else {
                        r5 = ajVar;
                    }
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(r5);
                            this.h.put(str, arrayList6);
                        }
                    }
                    return r5;
                case "VIDEO":
                    this.h.get("VIDEO");
                    bb.a aVar = new bb.a(pointJ.x, pointJ.y, pointK.x, pointK.y, pointA.x, pointA.y, pointB.x, pointB.y, s(jSONObjectI));
                    bu buVarA = this.q == null ? a(jSONObject, str3, agVar2) : this.q;
                    boolean zOptBoolean2 = true;
                    boolean zOptBoolean3 = true;
                    boolean zOptBoolean4 = false;
                    boolean zOptBoolean5 = true;
                    boolean zOptBoolean6 = true;
                    int iOptInt = Integer.MAX_VALUE;
                    int iOptDouble = 0;
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == this.s) {
                        if (agVar2 != null) {
                            if (((Boolean) agVar2.v.get("didRequestFullScreen")).booleanValue() || this.t) {
                                zOptBoolean4 = jSONObject.optBoolean("loop", false);
                                zOptBoolean6 = jSONObject.optBoolean("showProgress", true);
                                zOptBoolean2 = jSONObject.optBoolean("soundOn", true);
                                zOptBoolean3 = jSONObject.optBoolean("showMute", true);
                                zOptBoolean5 = jSONObject.optBoolean("autoPlay", true);
                                iOptInt = ((bb) agVar2).E;
                                iOptDouble = (int) jSONObject.optDouble("pauseAfter", 0.0d);
                            }
                        } else {
                            zOptBoolean4 = jSONObject.optBoolean("loop", true);
                            zOptBoolean6 = jSONObject.optBoolean("showProgress", false);
                            zOptBoolean2 = jSONObject.optBoolean("soundOn", false);
                            zOptBoolean3 = jSONObject.optBoolean("showMute", false);
                            zOptBoolean5 = jSONObject.optBoolean("autoPlay", true);
                            iOptInt = jSONObject.optInt("completeAfter", Integer.MAX_VALUE);
                            iOptDouble = (int) jSONObject.optDouble("pauseAfter", 0.0d);
                        }
                    } else {
                        zOptBoolean4 = jSONObject.optBoolean("loop", false);
                        zOptBoolean6 = jSONObject.optBoolean("showProgress", true);
                        zOptBoolean2 = jSONObject.optBoolean("soundOn", true);
                        zOptBoolean3 = jSONObject.optBoolean("showMute", true);
                        zOptBoolean5 = jSONObject.optBoolean("autoPlay", true);
                        iOptInt = jSONObject.optInt("completeAfter", Integer.MAX_VALUE);
                        iOptDouble = (int) jSONObject.optDouble("pauseAfter", 0.0d);
                    }
                    HashMap map = new HashMap();
                    if (!jSONObject.isNull("videoViewabilityConfig")) {
                        JSONObject jSONObject4 = jSONObject.getJSONObject("videoViewabilityConfig");
                        Iterator<String> itKeys = jSONObject4.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject4.get(next));
                        }
                    }
                    bb bbVar = new bb(strD, strE, aVar, buVarA, zOptBoolean2, zOptBoolean3, zOptBoolean4, zOptBoolean6, zOptBoolean5, listB, jSONObject, this.r.m.l);
                    bbVar.G = new HashMap(map);
                    bb bbVar2 = bbVar;
                    if (iOptInt <= 0) {
                        iOptInt = Integer.MAX_VALUE;
                    }
                    bbVar2.E = iOptInt;
                    bbVar.g = str2;
                    bbVar.y = agVar2;
                    if (agVar2 != null) {
                        agVar2.y = bbVar;
                    }
                    if (iOptDouble != 0) {
                        bbVar.F = iOptDouble;
                    }
                    r5 = bbVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(r5);
                            this.h.put(str, arrayList7);
                        }
                    }
                    return r5;
                case "RATING":
                    r5 = 0;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(r5);
                            this.h.put(str, arrayList8);
                        }
                    }
                    return r5;
                case "CTA":
                    if (!p(jSONObject)) {
                        return null;
                    }
                    aw.a aVarC = c(pointJ, pointK, pointA, pointB, jSONObjectI);
                    int iD3 = 2;
                    if (jSONObject.getJSONObject("assetOnclick").isNull("openMode")) {
                        strOptString = null;
                    } else {
                        iD3 = d(jSONObject.getJSONObject("assetOnclick").getString("openMode"));
                        strOptString = jSONObject.getJSONObject("assetOnclick").optString("fallbackUrl");
                    }
                    if (listB == null || listB.size() == 0) {
                        ajVar = new aj(strD, strE, aVarC, str3, iD3, jSONObject);
                    } else {
                        ajVar = new aj(strD, strE, aVarC, str3, listB, iD3, jSONObject);
                    }
                    ajVar.g = str2;
                    a((ag) ajVar, jSONObject);
                    if (strOptString != null) {
                        ajVar.b(strOptString);
                    }
                    r5 = ajVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(r5);
                            this.h.put(str, arrayList9);
                        }
                    }
                    return r5;
                default:
                    r5 = ajVar;
                    if (r5 != 0) {
                        r5.n = iL;
                        r5.o = iA;
                        r5.p = iA2;
                        r5.q = strM;
                        if (strM != null) {
                            this.p.put(strD, strM);
                        }
                        if (strD.length() != 0) {
                            this.o.put(strD, (ag) r5);
                        }
                        if (this.h.containsKey(str)) {
                            this.h.get(str).add(r5);
                        } else {
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.add(r5);
                            this.h.put(str, arrayList10);
                        }
                    }
                    return r5;
            }
        } catch (JSONException e3) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
            r5 = 0;
        }
    }

    private static void a(@NonNull ag agVar, @NonNull JSONObject jSONObject) throws JSONException {
        String string = "";
        String string2 = "";
        boolean z = false;
        if (p(jSONObject)) {
            if (jSONObject.getJSONObject("assetOnclick").isNull("itemUrl")) {
                new StringBuilder("Missing itemUrl on asset ").append(jSONObject.toString());
            } else {
                string = jSONObject.getJSONObject("assetOnclick").getString("itemUrl");
                z = true;
            }
            if (!jSONObject.getJSONObject("assetOnclick").isNull("action")) {
                string2 = jSONObject.getJSONObject("assetOnclick").getString("action");
                z = true;
            }
        }
        agVar.a(string);
        agVar.j = string2;
        agVar.h = z;
    }

    @Nullable
    final ag b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (this.o.get(str) != null) {
            return this.o.get(str);
        }
        if (this.f != null) {
            return this.f.o.get(str);
        }
        return null;
    }

    final List<ag> c(String str) {
        return this.h.containsKey(str) ? this.h.get(str) : Collections.emptyList();
    }

    private static boolean a(JSONObject jSONObject, String str) {
        if (jSONObject.isNull("geometry")) {
            return false;
        }
        try {
            if (!a(jSONObject.getJSONArray("geometry"))) {
                return false;
            }
            switch (str) {
                case "CONTAINER":
                case "ICON":
                case "IMAGE":
                case "VIDEO":
                case "TIMER":
                case "WEBVIEW":
                case "GIF":
                    return true;
                case "TEXT":
                case "CTA":
                    if (jSONObject.isNull("text")) {
                        return false;
                    }
                    try {
                        return ((int) Double.parseDouble(jSONObject.getJSONObject("text").getString("size"))) > 0;
                    } catch (NumberFormatException e) {
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                        return false;
                    }
                default:
                    return false;
            }
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return false;
        } catch (JSONException e2) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            return false;
        }
    }

    private static boolean a(JSONArray jSONArray) {
        try {
            return jSONArray.getInt(2) > 0 && jSONArray.getInt(3) > 0;
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return false;
        }
    }

    private static NativeTracker a(int i, NativeTracker.TrackerEventType trackerEventType, JSONObject jSONObject) throws JSONException {
        String strTrim = jSONObject.isNull("url") ? "" : jSONObject.getString("url").trim();
        HashMap map = new HashMap();
        if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_VIDEO_RENDER == trackerEventType) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
            if ((strTrim.length() == 0 || ((strTrim.startsWith(com.mopub.common.Constants.HTTP) && !URLUtil.isValidUrl(strTrim)) || !strTrim.startsWith(com.mopub.common.Constants.HTTP))) && jSONArrayOptJSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    NativeTracker.TrackerEventType trackerEventTypeA = NativeTracker.a(jSONArrayOptJSONArray.getString(i2));
                    if (trackerEventTypeA == NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW || trackerEventTypeA == NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PLAY || trackerEventTypeA == NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER) {
                        arrayList.add(trackerEventTypeA);
                    }
                }
            }
            map.put("referencedEvents", arrayList);
        } else if (strTrim.length() == 0 || !URLUtil.isValidUrl(strTrim)) {
            return null;
        }
        HashMap map2 = new HashMap();
        try {
            if (!jSONObject.isNull("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject2.getString(next));
                }
            }
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        NativeTracker nativeTracker = new NativeTracker(strTrim, i, trackerEventType, map2);
        nativeTracker.d = new HashMap(map);
        return nativeTracker;
    }

    private static List<NativeTracker> a(JSONObject jSONObject) {
        LinkedList linkedList = new LinkedList();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("passThroughJson");
            HashMap map = new HashMap();
            if (!jSONObject2.isNull("macros")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("macros");
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject3.getString(next));
                }
            }
            if (!jSONObject2.isNull(com.mopub.common.Constants.VIDEO_TRACKING_URLS_KEY)) {
                JSONArray jSONArray = jSONObject2.getJSONArray(com.mopub.common.Constants.VIDEO_TRACKING_URLS_KEY);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    linkedList.add(new NativeTracker(jSONArray.getString(i), 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS, map));
                }
            }
            if (linkedList.isEmpty()) {
                linkedList.add(new NativeTracker("", 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS, map));
            }
        } catch (Exception e) {
            new StringBuilder("Failed to parse IAS tracker : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return linkedList;
    }

    private static List<NativeTracker> b(@NonNull JSONObject jSONObject) {
        String str;
        NativeTracker.TrackerEventType trackerEventType;
        if (jSONObject.isNull("trackers")) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("trackers");
            int length = jSONArray.length();
            if (length != 0) {
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (!jSONObject2.isNull("trackerType")) {
                        switch (jSONObject2.getString("trackerType").toUpperCase(Locale.US).trim()) {
                            case "URL_PING":
                                str = "url_ping";
                                break;
                            case "URL_WEBVIEW_PING":
                                str = "webview_ping";
                                break;
                            case "HTML_SCRIPT":
                                str = "html_script";
                                break;
                            default:
                                str = "unknown";
                                break;
                        }
                        if ("url_ping".equals(str)) {
                            int iOptInt = jSONObject2.optInt("eventId", 0);
                            if (!jSONObject2.isNull("uiEvent")) {
                                String string = jSONObject2.getString("uiEvent");
                                switch (string.toUpperCase(Locale.US).trim()) {
                                    case "LOAD":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_LOAD;
                                        break;
                                    case "CLIENT_FILL":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLIENT_FILL;
                                        break;
                                    case "RENDER":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER;
                                        break;
                                    case "VIEW":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PAGE_VIEW;
                                        break;
                                    case "CLICK":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK;
                                        break;
                                    case "VIDEO_VIEWABILITY":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_VIDEO_RENDER;
                                        break;
                                    case "IAS_VIEWABILITY":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS;
                                        break;
                                    case "FALLBACK_URL_CLICK":
                                        trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_FALLBACK_URL;
                                        break;
                                    default:
                                        switch (string.toUpperCase(Locale.US).trim()) {
                                            case "DOWNLOADER_INITIALIZED":
                                                trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_DOWNLOADER_INIT;
                                                break;
                                            case "DOWNLOADER_DOWNLOADING":
                                                trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING;
                                                break;
                                            case "DOWNLOADER_DOWNLOADED":
                                                trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED;
                                                break;
                                            case "DOWNLOADER_ERROR":
                                                trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_DOWNLOADER_ERROR;
                                                break;
                                            default:
                                                trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_UNKNOWN;
                                                break;
                                        }
                                        break;
                                }
                                if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_UNKNOWN != trackerEventType) {
                                    if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS != trackerEventType) {
                                        NativeTracker nativeTrackerA = a(iOptInt, trackerEventType, jSONObject2);
                                        if (nativeTrackerA != null) {
                                            linkedList.add(nativeTrackerA);
                                        }
                                    } else {
                                        linkedList.addAll(a(jSONObject2));
                                    }
                                }
                            }
                        }
                    }
                }
                return linkedList;
            }
            return linkedList;
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return linkedList;
        }
    }

    @Nullable
    private bu a(@NonNull JSONObject jSONObject, @NonNull String str, ag agVar) {
        bu buVarA;
        if (f(jSONObject).equalsIgnoreCase("VIDEO")) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                if (jSONArray == null || jSONArray.length() == 0) {
                    buVarA = null;
                } else if (agVar != null && (agVar instanceof bb)) {
                    buVarA = (bu) agVar.e;
                } else {
                    buVarA = new bq(this.r.q).a(str);
                }
                return buVarA;
            } catch (JSONException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
        }
        return null;
    }

    private static String c(@NonNull JSONObject jSONObject) {
        try {
            if ((f(jSONObject).equalsIgnoreCase("ICON") || f(jSONObject).equalsIgnoreCase("IMAGE") || f(jSONObject).equalsIgnoreCase("GIF")) && jSONObject.getJSONArray("assetValue").getString(0).length() != 0) {
                return jSONObject.getJSONArray("assetValue").getString(0);
            }
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return "";
    }

    private static String d(@NonNull JSONObject jSONObject) {
        try {
            return jSONObject.getString("assetId");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return Integer.toString(jSONObject.hashCode());
        }
    }

    private static String e(@NonNull JSONObject jSONObject) {
        try {
            return jSONObject.getString("assetName");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }

    private static String f(@NonNull JSONObject jSONObject) {
        try {
            return jSONObject.getString("assetType");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }

    private static String g(@NonNull JSONObject jSONObject) {
        try {
            return jSONObject.getString("valueType");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }

    private static String h(@NonNull JSONObject jSONObject) {
        try {
            return jSONObject.getString("dataType");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }

    @NonNull
    private JSONObject i(@NonNull JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.isNull("assetStyle") ? null : jSONObject.getJSONObject("assetStyle");
            if (jSONObject2 == null) {
                if (jSONObject.isNull("assetStyleRef")) {
                    return new JSONObject();
                }
                String string = jSONObject.getString("assetStyleRef");
                if (this.n == null) {
                    return new JSONObject();
                }
                return this.n.getJSONObject(string);
            }
            return jSONObject2;
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return new JSONObject();
        }
    }

    private Point j(@NonNull JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (!jSONObjectI.isNull("geometry")) {
                JSONArray jSONArray = jSONObjectI.getJSONArray("geometry");
                point.x = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(0));
                point.y = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(1));
            }
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return point;
    }

    private Point a(@NonNull JSONObject jSONObject, @NonNull Point point) {
        Point point2;
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (!jSONObjectI.isNull("finalGeometry")) {
                point2 = new Point();
                try {
                    JSONArray jSONArray = jSONObjectI.getJSONArray("finalGeometry");
                    point2.x = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(0));
                    point2.y = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(1));
                } catch (JSONException e) {
                }
            } else {
                return point;
            }
        } catch (JSONException e2) {
            point2 = null;
        }
        return point2;
    }

    private Point k(@NonNull JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (!jSONObjectI.isNull("geometry")) {
                JSONArray jSONArray = jSONObjectI.getJSONArray("geometry");
                point.x = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(2));
                point.y = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(3));
            }
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return point;
    }

    private Point b(@NonNull JSONObject jSONObject, @NonNull Point point) {
        Point point2;
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (!jSONObjectI.isNull("finalGeometry")) {
                point2 = new Point();
                try {
                    JSONArray jSONArray = jSONObjectI.getJSONArray("finalGeometry");
                    point2.x = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(2));
                    point2.y = com.inmobi.commons.core.utilities.b.c.a(jSONArray.getInt(3));
                } catch (JSONException e) {
                }
            } else {
                return point;
            }
        } catch (JSONException e2) {
            point2 = null;
        }
        return point2;
    }

    private static int l(@NonNull JSONObject jSONObject) {
        try {
            JSONObject jSONObjectN = n(jSONObject);
            if (jSONObjectN.isNull("type")) {
                return 2;
            }
            switch (jSONObjectN.getString("type").trim().toLowerCase(Locale.US)) {
                case "absolute":
                    return 3;
                case "percentage":
                    return 4;
                case "unknown":
                default:
                    return 1;
            }
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    private static int a(@NonNull JSONObject jSONObject, boolean z) {
        try {
            JSONObject jSONObjectN = n(jSONObject);
            if (jSONObjectN.isNull(z ? "delay" : "hideAfterDelay")) {
                return -1;
            }
            int i = jSONObjectN.getInt(z ? "delay" : "hideAfterDelay");
            if (3 == l(jSONObject)) {
                return i;
            }
            if (4 != l(jSONObject)) {
                return -1;
            }
            if (i <= 0 || i > 100) {
                return -1;
            }
            int[] iArr = {25, 50, 75, 100};
            double d = Double.MAX_VALUE;
            int i2 = 0;
            int i3 = -1;
            while (i2 < 4) {
                int i4 = iArr[i2];
                double d2 = (i - i4) * (i - i4);
                if (d2 < d) {
                    i3 = i2;
                } else {
                    d2 = d;
                }
                i2++;
                d = d2;
            }
            return iArr[i3];
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return -1;
        }
    }

    private static String m(@NonNull JSONObject jSONObject) {
        try {
            JSONObject jSONObjectN = n(jSONObject);
            return jSONObjectN.isNull("reference") ? "" : jSONObjectN.getString("reference");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }

    private static JSONObject n(@NonNull JSONObject jSONObject) {
        if (jSONObject.isNull("display")) {
            return new JSONObject();
        }
        try {
            return jSONObject.getJSONObject("display");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return new JSONObject();
        }
    }

    private static JSONArray o(@NonNull JSONObject jSONObject) {
        try {
            return jSONObject.getJSONArray("assetValue");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return new JSONArray();
        }
    }

    private static boolean p(@NonNull JSONObject jSONObject) {
        return !jSONObject.isNull("assetOnclick");
    }

    private static int d(@NonNull String str) {
        switch (str.toUpperCase(Locale.US).trim()) {
            case "INAPP":
                return 1;
            case "DEEPLINK":
                return 3;
            case "DOWNLOAD":
                return 4;
            case "EXTERNAL":
            default:
                return 2;
        }
    }

    private static String e(@NonNull String str) {
        switch (str.toLowerCase(Locale.US).trim()) {
            case "bold":
                return TtmlNode.BOLD;
            case "italic":
                return TtmlNode.ITALIC;
            case "strike":
                return "strike";
            case "underline":
                return TtmlNode.UNDERLINE;
            case "none":
            default:
                return "none";
        }
    }

    private static String f(@NonNull String str) {
        switch (str.toLowerCase(Locale.US).trim()) {
            case "line":
                return "line";
            case "none":
            default:
                return "none";
        }
    }

    private static String g(@NonNull String str) {
        switch (str.toLowerCase(Locale.US).trim()) {
            case "curved":
                return "curved";
            case "straight":
            default:
                return "straight";
        }
    }

    private ax.a q(JSONObject jSONObject) {
        return new ax.a(jSONObject.optLong("absolute"), jSONObject.optLong("percentage"), jSONObject.optString("reference"), this);
    }

    private ax.a r(JSONObject jSONObject) {
        return new ax.a(jSONObject.optLong("absolute"), jSONObject.optLong("percentage"), jSONObject.optString("reference"), this);
    }

    private ah a(@NonNull Point point, @NonNull Point point2, @NonNull Point point3, @NonNull Point point4, @NonNull JSONObject jSONObject) throws JSONException {
        String strF;
        String strG;
        String strTrim;
        String str;
        String str2;
        if (jSONObject.isNull("border")) {
            strF = "none";
            strTrim = "#ff000000";
            str = "straight";
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("border");
            if (jSONObject2.isNull("style")) {
                strF = "none";
                strTrim = "#ff000000";
                str = "straight";
            } else {
                strF = f(jSONObject2.getString("style"));
                if (jSONObject2.isNull("corner")) {
                    strG = "straight";
                } else {
                    strG = g(jSONObject2.getString("corner"));
                }
                if (jSONObject2.isNull("color")) {
                    strTrim = "#ff000000";
                    str = strG;
                } else {
                    strTrim = jSONObject2.getString("color").trim();
                    str = strG;
                }
            }
        }
        String strTrim2 = jSONObject.isNull("backgroundColor") ? "#00000000" : jSONObject.getString("backgroundColor").trim();
        String str3 = "fill";
        if (!jSONObject.isNull("contentMode")) {
            switch (jSONObject.getString("contentMode").trim()) {
                case "fill":
                    str2 = "fill";
                    break;
                case "aspectFill":
                    str2 = "aspectFill";
                    break;
                case "aspectFit":
                    str2 = "aspectFit";
                    break;
                case "unspecified":
                default:
                    str2 = "unspecified";
                    break;
            }
            str3 = str2;
        }
        return new ah(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str3, strF, str, strTrim, strTrim2, s(jSONObject));
    }

    private ax s(JSONObject jSONObject) throws JSONException {
        return new ax(!jSONObject.isNull("startOffset") ? r(jSONObject.getJSONObject("startOffset")) : null, jSONObject.isNull("timerDuration") ? null : r(jSONObject.getJSONObject("timerDuration")));
    }

    private aw.a b(@NonNull Point point, @NonNull Point point2, @NonNull Point point3, @NonNull Point point4, @NonNull JSONObject jSONObject) throws JSONException {
        String strF;
        String strG;
        String strTrim;
        String str;
        int length;
        String[] strArr;
        int i;
        if (jSONObject.isNull("border")) {
            strF = "none";
            strTrim = "#ff000000";
            str = "straight";
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("border");
            if (jSONObject2.isNull("style")) {
                strF = "none";
                strTrim = "#ff000000";
                str = "straight";
            } else {
                strF = f(jSONObject2.getString("style"));
                if (jSONObject2.isNull("corner")) {
                    strG = "straight";
                } else {
                    strG = g(jSONObject2.getString("corner"));
                }
                if (jSONObject2.isNull("color")) {
                    strTrim = "#ff000000";
                    str = strG;
                } else {
                    strTrim = jSONObject2.getString("color").trim();
                    str = strG;
                }
            }
        }
        String strTrim2 = jSONObject.isNull("backgroundColor") ? "#00000000" : jSONObject.getString("backgroundColor").trim();
        JSONObject jSONObject3 = jSONObject.getJSONObject("text");
        try {
            int i2 = (int) Double.parseDouble(jSONObject3.getString("size"));
            int i3 = jSONObject3.isNull("length") ? Integer.MAX_VALUE : Integer.parseInt(jSONObject3.getString("length"));
            String strTrim3 = jSONObject3.isNull("color") ? "#ff000000" : jSONObject3.getString("color").trim();
            if (jSONObject3.isNull("style") || (length = jSONObject3.getJSONArray("style").length()) == 0) {
                strArr = new String[]{"none"};
            } else {
                strArr = new String[length];
                for (int i4 = 0; i4 < length; i4++) {
                    strArr[i4] = e(jSONObject3.getJSONArray("style").getString(i4));
                }
            }
            int i5 = 0;
            if (!jSONObject3.isNull("align")) {
                switch (jSONObject3.getString("align").trim()) {
                    case "right":
                        i = 1;
                        break;
                    case "centre":
                        i = 2;
                        break;
                    case "left":
                    default:
                        i = 0;
                        break;
                }
                i5 = i;
            }
            return new aw.a(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, strF, str, strTrim, strTrim2, i2, i5, i3, strTrim3, strArr, s(jSONObject));
        } catch (NumberFormatException e) {
            JSONException jSONException = new JSONException(e.getMessage());
            jSONException.initCause(e);
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            throw jSONException;
        }
    }

    private aw.a c(@NonNull Point point, @NonNull Point point2, @NonNull Point point3, @NonNull Point point4, @NonNull JSONObject jSONObject) throws JSONException {
        String strF;
        String strG;
        String strTrim;
        String str;
        int length;
        String[] strArr;
        if (jSONObject.isNull("border")) {
            strF = "none";
            strTrim = "#ff000000";
            str = "straight";
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("border");
            if (jSONObject2.isNull("style")) {
                strF = "none";
                strTrim = "#ff000000";
                str = "straight";
            } else {
                strF = f(jSONObject2.getString("style"));
                if (jSONObject2.isNull("corner")) {
                    strG = "straight";
                } else {
                    strG = g(jSONObject2.getString("corner"));
                }
                if (jSONObject2.isNull("color")) {
                    strTrim = "#ff000000";
                    str = strG;
                } else {
                    strTrim = jSONObject2.getString("color").trim();
                    str = strG;
                }
            }
        }
        String strTrim2 = jSONObject.isNull("backgroundColor") ? "#00000000" : jSONObject.getString("backgroundColor").trim();
        JSONObject jSONObject3 = jSONObject.getJSONObject("text");
        try {
            int i = (int) Double.parseDouble(jSONObject3.getString("size"));
            String strTrim3 = jSONObject3.isNull("color") ? "#ff000000" : jSONObject3.getString("color").trim();
            if (jSONObject3.isNull("style") || (length = jSONObject3.getJSONArray("style").length()) == 0) {
                strArr = new String[]{"none"};
            } else {
                strArr = new String[length];
                for (int i2 = 0; i2 < length; i2++) {
                    strArr[i2] = e(jSONObject3.getJSONArray("style").getString(i2));
                }
            }
            return new aj.a(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, strF, str, strTrim, strTrim2, i, strTrim3, strArr, s(jSONObject));
        } catch (NumberFormatException e) {
            JSONException jSONException = new JSONException(e.getMessage());
            jSONException.initCause(e);
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            throw jSONException;
        }
    }

    private static void a(bb bbVar) {
        bbVar.x = 8;
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", "601");
        bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR, map);
    }

    private static ag a(@NonNull ak akVar, @NonNull ag agVar) {
        while (true) {
            String str = (String) agVar.e;
            if (str == null || str.length() == 0) {
                break;
            }
            String[] strArrSplit = str.split("\\|");
            ag agVarB = akVar.b(strArrSplit[0]);
            if (agVarB != null) {
                if (agVarB.equals(agVar)) {
                    return null;
                }
                if (1 == strArrSplit.length) {
                    agVarB.m = 1;
                    return agVarB;
                }
                agVarB.m = a(strArrSplit[1]);
                new StringBuilder("Referenced asset (").append(agVarB.d).append(")");
                return agVarB;
            }
            akVar = akVar.f;
        }
        return null;
    }
}
