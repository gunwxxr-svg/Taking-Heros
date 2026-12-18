package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import com.appnext.appnextsdk.API.AppnextAPI;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VastCompanionAd.java */
/* JADX INFO: loaded from: classes.dex */
public class bp {
    static final ArrayList<String> f = null;
    private static final String h = null;
    int a;
    int b;
    List<a> c = new ArrayList();
    List<NativeTracker> d = new ArrayList();
    String e;
    boolean g;

    @Nullable
    private String i;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bp;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bp;-><clinit>()V");
            safedk_bp_clinit_7947b68285134d15028ab4445f3190fe();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bp;-><clinit>()V");
        }
    }

    static void safedk_bp_clinit_7947b68285134d15028ab4445f3190fe() {
        h = bp.class.getSimpleName();
        f = new ArrayList<>(Arrays.asList("image/jpeg", "image/png"));
    }

    /* JADX INFO: compiled from: VastCompanionAd.java */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a {
        int a;
        String b;

        a(int i, String str) {
            this.a = i;
            this.b = str;
        }

        static a a(JSONObject jSONObject) {
            int i = 1;
            try {
                String string = jSONObject.getString("type");
                if (string != null && string.trim().length() != 0) {
                    switch (string.toLowerCase(Locale.US)) {
                        case "static":
                            break;
                        case "html":
                            i = 2;
                            break;
                        case "iframe":
                            i = 3;
                            break;
                        case "unknown":
                        default:
                            i = 0;
                            break;
                    }
                } else {
                    i = 0;
                }
                return new a(i, jSONObject.getString(AppLovinEventTypes.USER_VIEWED_CONTENT));
            } catch (JSONException e) {
                String unused = bp.h;
                new StringBuilder("Error building resource from JSONObject; ").append(e.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return null;
            }
        }

        public final String toString() {
            String str;
            JSONObject jSONObject = new JSONObject();
            try {
                switch (this.a) {
                    case 1:
                        str = AppnextAPI.TYPE_STATIC;
                        break;
                    case 2:
                        str = "html";
                        break;
                    case 3:
                        str = "iframe";
                        break;
                    default:
                        str = "unknown";
                        break;
                }
                jSONObject.put("type", str);
                jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.b);
                return jSONObject.toString();
            } catch (JSONException e) {
                String unused = bp.h;
                new StringBuilder("Error serializing resource: ").append(e.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return "";
            }
        }
    }

    public bp(int i, int i2, String str, @Nullable String str2) {
        this.i = str2;
        this.a = i;
        this.b = i2;
        this.e = str;
    }

    @NonNull
    final List<a> a(int i) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : this.c) {
            if (aVar.a == i) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    final void a(@NonNull a aVar) {
        this.c.add(aVar);
    }

    @NonNull
    final List<NativeTracker> a(NativeTracker.TrackerEventType trackerEventType) {
        ArrayList arrayList = new ArrayList();
        for (NativeTracker nativeTracker : this.d) {
            if (nativeTracker.b.equals(trackerEventType)) {
                arrayList.add(nativeTracker);
            }
        }
        return arrayList;
    }

    public final void a(@NonNull NativeTracker nativeTracker) {
        this.d.add(nativeTracker);
    }

    @Nullable
    static bp a(JSONObject jSONObject) {
        try {
            bp bpVar = new bp(jSONObject.getInt("width"), jSONObject.getInt("height"), jSONObject.has("clickThroughUrl") ? jSONObject.getString("clickThroughUrl") : null, jSONObject.optString("id", null));
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.getString("trackers"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    NativeTracker nativeTrackerA = NativeTracker.a(new JSONObject(jSONArray.getString(i)));
                    if (nativeTrackerA != null) {
                        bpVar.a(nativeTrackerA);
                    }
                }
            } catch (JSONException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
            try {
                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("resources"));
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    a aVarA = a.a(new JSONObject(jSONArray2.getString(i2)));
                    if (aVarA != null) {
                        bpVar.a(aVarA);
                    }
                }
                return bpVar;
            } catch (JSONException e2) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                return bpVar;
            }
        } catch (JSONException e3) {
            new StringBuilder("Error building companion from JSON: ").append(e3.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
            return null;
        }
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.i != null) {
                jSONObject.put("id", this.i);
            }
            jSONObject.put("width", this.a);
            jSONObject.put("height", this.b);
            jSONObject.put("clickThroughUrl", this.e);
            JSONArray jSONArray = new JSONArray();
            Iterator<a> it = this.c.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toString());
            }
            jSONObject.put("resources", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<NativeTracker> it2 = this.d.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().toString());
            }
            jSONObject.put("trackers", jSONArray2);
            return jSONObject.toString();
        } catch (JSONException e) {
            new StringBuilder("Error serializing an ").append(h).append(" instance: ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return "";
        }
    }
}
