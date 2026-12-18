package com.inmobi.ads;

import android.content.ContentValues;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Ad.java */
/* JADX INFO: loaded from: classes2.dex */
class a {
    private static final String i = null;
    final int a;
    final String b;
    final long c;
    long d;
    final String e;
    String f;
    String g;
    boolean h;
    private final String j;
    private final String k;
    private long l;
    private String m;
    private InMobiAdRequest.MonetizationContext n;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/a;-><clinit>()V");
            safedk_a_clinit_ad4205bfb0454ed8d33661318b57c780();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/a;-><clinit>()V");
        }
    }

    /* synthetic */ a(JSONObject jSONObject, long j, String str, String str2, String str3, String str4, InMobiAdRequest.MonetizationContext monetizationContext, long j2, byte b) {
        this(jSONObject, j, str, str2, str3, str4, monetizationContext, j2);
    }

    static void safedk_a_clinit_ad4205bfb0454ed8d33661318b57c780() {
        i = a.class.getSimpleName();
    }

    /* JADX INFO: renamed from: com.inmobi.ads.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ad.java */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C0091a {
        @Nullable
        static a a(JSONObject jSONObject, long j, String str, String str2, String str3, String str4, InMobiAdRequest.MonetizationContext monetizationContext) {
            try {
                String string = jSONObject.getString("markupType");
                long jOptLong = jSONObject.optLong("expiry", -1L);
                long millis = (-1 == jOptLong || jOptLong <= 0) ? -1L : TimeUnit.SECONDS.toMillis(jOptLong);
                switch (string) {
                    case "html":
                        return new a(jSONObject, j, str, str2, str3, str4, monetizationContext, millis, (byte) 0);
                    case "inmobiJson":
                        JSONObject jSONObject2 = new JSONObject(jSONObject.getString("pubContent"));
                        String unused = a.i;
                        jSONObject2.toString();
                        if (jSONObject2.isNull("rootContainer")) {
                            String unused2 = a.i;
                            try {
                                HashMap map = new HashMap();
                                map.put(IronSourceConstants.ERROR_CODE_KEY, "MISSING rootContainer");
                                map.put("reason", "Missing rootContainer ad markup");
                                com.inmobi.commons.core.e.b.a();
                                com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "ServerError", map);
                                break;
                            } catch (Exception e) {
                                String unused3 = a.i;
                                new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                            }
                            return null;
                        }
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("rootContainer");
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> it = c(jSONObject3).iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        Iterator<String> it2 = d(jSONObject3).iterator();
                        while (it2.hasNext()) {
                            jSONArray.put(it2.next());
                        }
                        String strA = a(jSONObject3);
                        boolean zB = b(jSONObject3);
                        if (strA.trim().length() == 0) {
                            String unused4 = a.i;
                            return new a(jSONObject, jSONArray.toString(), j, str, str2, str3, str4, monetizationContext, zB, millis);
                        }
                        b bVar = new b();
                        com.inmobi.commons.core.configs.b.a().a(bVar, (com.inmobi.commons.core.configs.b.c) null);
                        bt btVarA = new bq(bVar.q).a(strA);
                        if (btVarA == null || btVarA.f != 0) {
                            String unused5 = a.i;
                            HashMap map2 = new HashMap();
                            map2.put(IronSourceConstants.ERROR_CODE_KEY, String.valueOf(btVarA.f));
                            map2.put("reason", "Processing VAST XML to build a video descriptor failed");
                            map2.put(NetworkStatsEvent.b, "0");
                            com.inmobi.commons.core.e.b.a();
                            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "VastProcessingError", map2);
                            return null;
                        }
                        HashMap map3 = new HashMap();
                        map3.put("message", "VAST PROCESSING SUCCESS");
                        com.inmobi.commons.core.e.b.a();
                        com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "VastProcessingSuccess", map3);
                        List<NativeTracker> list = btVarA.d;
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<NativeTracker> it3 = list.iterator();
                        while (it3.hasNext()) {
                            jSONArray2.put(it3.next().toString());
                        }
                        List<bp> list2 = btVarA.e;
                        JSONArray jSONArray3 = new JSONArray();
                        Iterator<bp> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            jSONArray3.put(it4.next().toString());
                        }
                        String strB = btVarA.b();
                        if (strB == null || strB.isEmpty()) {
                            HashMap map4 = new HashMap();
                            map4.put(IronSourceConstants.ERROR_CODE_KEY, "ZERO LENGTH ASSET");
                            map4.put("reason", "Asset length is 0");
                            com.inmobi.commons.core.e.b.a();
                            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "ServerError", map4);
                            String unused6 = a.i;
                            return null;
                        }
                        jSONArray.put(strB);
                        List<String> listA = a(jSONObject2, bVar.q);
                        String unused7 = a.i;
                        new StringBuilder("Media size for pages").append(listA.size());
                        Iterator<String> it5 = listA.iterator();
                        while (it5.hasNext()) {
                            jSONArray.put(it5.next());
                        }
                        Iterator<String> it6 = a(jSONObject2, "pages").iterator();
                        while (it6.hasNext()) {
                            jSONArray.put(it6.next());
                        }
                        Iterator<String> it7 = b(jSONObject2, "pages").iterator();
                        while (it7.hasNext()) {
                            jSONArray.put(it7.next());
                        }
                        return new az(jSONObject, jSONArray.toString(), j, str, str2, str3, str4, btVarA.b(), btVarA.b, btVarA.c, jSONArray2.toString(), jSONArray3.toString(), monetizationContext, zB, millis);
                    default:
                        return null;
                }
            } catch (JSONException e2) {
                String unused8 = a.i;
                new StringBuilder("Error parsing ad markup; ").append(e2.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                return null;
            }
            String unused9 = a.i;
            new StringBuilder("Error parsing ad markup; ").append(e2.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            return null;
        }

        private static List<String> a(JSONObject jSONObject, b.j jVar) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("pages");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                        String strA = a(jSONArray.getJSONObject(i).getJSONObject("rootContainer"));
                        if (strA.trim().length() == 0) {
                            String unused = a.i;
                        } else {
                            bt btVarA = new bq(jVar).a(strA);
                            if (btVarA == null || btVarA.f != 0) {
                                String unused2 = a.i;
                            } else {
                                String strB = btVarA.b();
                                if (strB != null && !strB.isEmpty()) {
                                    arrayList.add(strB);
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                String unused3 = a.i;
            }
            return arrayList;
        }

        private static List<String> a(JSONObject jSONObject, String str) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                        arrayList.addAll(c(jSONArray.getJSONObject(i).getJSONObject("rootContainer")));
                    }
                }
            } catch (JSONException e) {
                String unused = a.i;
            }
            return arrayList;
        }

        private static List<String> b(JSONObject jSONObject, String str) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                        arrayList.addAll(d(jSONArray.getJSONObject(i).getJSONObject("rootContainer")));
                    }
                }
            } catch (JSONException e) {
                String unused = a.i;
            }
            return arrayList;
        }

        static a a(ContentValues contentValues) {
            return (!contentValues.containsKey("video_url") || contentValues.getAsString("video_url") == null || contentValues.getAsString("video_url").isEmpty()) ? new a(contentValues) : new az(contentValues);
        }

        @NonNull
        private static String a(@NonNull JSONObject jSONObject) {
            String strA;
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                if (jSONArray.length() == 0) {
                    strA = "";
                    break;
                }
                String string = jSONObject.getString("assetType");
                if (string.equalsIgnoreCase("video")) {
                    strA = jSONArray.getString(0);
                    break;
                }
                if (string.equalsIgnoreCase("container")) {
                    strA = "";
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strA = a(jSONArray.getJSONObject(i));
                        if (strA.trim().length() != 0) {
                            break;
                        }
                    }
                } else {
                    strA = "";
                    break;
                }
                return strA;
            } catch (JSONException e) {
                String unused = a.i;
                new StringBuilder("Error getting VAST video XML (").append(e.getMessage()).append(")");
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return "";
            }
        }

        private static boolean b(@NonNull JSONObject jSONObject) {
            boolean zB;
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                if (jSONArray.length() == 0) {
                    zB = false;
                } else {
                    String string = jSONObject.getString("assetType");
                    if (string.equalsIgnoreCase(Constants.ParametersKeys.WEB_VIEW)) {
                        zB = !jSONObject.isNull("preload") && jSONObject.getBoolean("preload");
                    } else if (string.equalsIgnoreCase("container")) {
                        zB = false;
                        for (int i = 0; i < jSONArray.length() && !(zB = b(jSONArray.getJSONObject(i))); i++) {
                        }
                    } else {
                        zB = false;
                    }
                }
                return zB;
            } catch (JSONException e) {
                String unused = a.i;
                new StringBuilder("Error getting preload webview flag (").append(e.getMessage()).append(")");
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return false;
            }
        }

        @NonNull
        private static List<String> c(@NonNull JSONObject jSONObject) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                if (jSONArray.length() != 0) {
                    String string = jSONObject.getString("assetType");
                    if (string.equalsIgnoreCase("image")) {
                        if (!jSONObject.isNull("preload") && jSONObject.getBoolean("preload")) {
                            arrayList.add(jSONArray.getString(0));
                        }
                    } else if (string.equalsIgnoreCase("container")) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.addAll(c(jSONArray.getJSONObject(i)));
                        }
                    }
                }
            } catch (JSONException e) {
                String unused = a.i;
                new StringBuilder("Error getting getImageAssetUrls (").append(e.getMessage()).append(")");
            }
            return arrayList;
        }

        @NonNull
        private static List<String> d(@NonNull JSONObject jSONObject) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                if (jSONArray.length() != 0) {
                    String string = jSONObject.getString("assetType");
                    if (string.equalsIgnoreCase("gif")) {
                        arrayList.add(jSONArray.getString(0));
                    } else if (string.equalsIgnoreCase("container")) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.addAll(d(jSONArray.getJSONObject(i)));
                        }
                    }
                }
            } catch (JSONException e) {
                String unused = a.i;
                new StringBuilder("Error getting getGifAssetUrls (").append(e.getMessage()).append(")");
            }
            return arrayList;
        }
    }

    private a(JSONObject jSONObject, long j, String str, String str2, String str3, String str4, InMobiAdRequest.MonetizationContext monetizationContext, long j2) {
        this(jSONObject, null, j, str, str2, str3, str4, monetizationContext, false, j2);
    }

    a(JSONObject jSONObject, String str, long j, String str2, String str3, String str4, String str5, InMobiAdRequest.MonetizationContext monetizationContext, boolean z, long j2) {
        this.a = -1;
        this.b = jSONObject.toString();
        this.m = str;
        this.c = j;
        this.j = str2;
        this.k = str3;
        this.d = System.currentTimeMillis();
        this.e = str4;
        this.f = str5;
        this.n = monetizationContext;
        this.g = "";
        this.h = z;
        this.l = j2;
    }

    a(ContentValues contentValues) {
        this.a = contentValues.getAsInteger("id").intValue();
        this.j = contentValues.getAsString("ad_type");
        this.k = contentValues.getAsString("ad_size");
        this.m = contentValues.getAsString("asset_urls");
        this.b = contentValues.getAsString("ad_content");
        this.c = contentValues.getAsLong("placement_id").longValue();
        this.d = contentValues.getAsLong("insertion_ts").longValue();
        this.l = contentValues.getAsLong("expiry_duration").longValue();
        this.e = contentValues.getAsString("imp_id");
        this.f = contentValues.getAsString("client_request_id");
        this.n = InMobiAdRequest.MonetizationContext.fromValue(contentValues.getAsString("m10_context"));
        if (this.n == null) {
            this.n = InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY;
        }
        this.g = contentValues.getAsString("web_vast");
        this.h = contentValues.getAsInteger("preload_webView").intValue() != 0;
    }

    public ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ad_type", this.j);
        contentValues.put("ad_size", this.k);
        contentValues.put("asset_urls", this.m);
        contentValues.put("ad_content", this.b);
        contentValues.put("placement_id", Long.valueOf(this.c));
        contentValues.put("insertion_ts", Long.valueOf(this.d));
        contentValues.put("expiry_duration", Long.valueOf(this.l));
        contentValues.put("imp_id", this.e);
        contentValues.put("client_request_id", this.f);
        contentValues.put("m10_context", this.n.getValue());
        if (this.g != null) {
            contentValues.put("web_vast", this.g);
        }
        contentValues.put("preload_webView", Integer.valueOf(this.h ? 1 : 0));
        return contentValues;
    }

    final long b() {
        if (this.l == -1) {
            return -1L;
        }
        return this.d + this.l;
    }

    @NonNull
    public final Set<String> c() {
        HashSet hashSet = new HashSet();
        if (this.m != null && this.m.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(this.m);
                if (jSONArray.length() != 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        hashSet.add(jSONArray.getString(i2));
                    }
                }
            } catch (JSONException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
        }
        return hashSet;
    }

    @NonNull
    final String d() {
        try {
            JSONObject jSONObject = new JSONObject(this.b);
            return jSONObject.isNull("markupType") ? "" : jSONObject.getString("markupType");
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }
}
