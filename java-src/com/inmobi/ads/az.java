package com.inmobi.ads;

import android.content.ContentValues;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeVideoAd.java */
/* JADX INFO: loaded from: classes.dex */
class az extends a {
    private static final String l = null;
    final String i;
    final String j;
    final String k;
    private final String m;
    private final String n;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/az;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/az;-><clinit>()V");
            safedk_az_clinit_e866424d257fd709803431e8ac518591();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/az;-><clinit>()V");
        }
    }

    static void safedk_az_clinit_e866424d257fd709803431e8ac518591() {
        l = az.class.getSimpleName();
    }

    public az(JSONObject jSONObject, String str, long j, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, InMobiAdRequest.MonetizationContext monetizationContext, boolean z, long j2) {
        super(jSONObject, str, j, str2, str3, str4, str5, monetizationContext, z, j2);
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.m = str9;
        this.n = str10;
    }

    az(ContentValues contentValues) {
        super(contentValues);
        this.i = contentValues.getAsString("video_url");
        this.j = contentValues.getAsString("video_track_duration");
        this.k = contentValues.getAsString("click_url");
        this.m = contentValues.getAsString("video_trackers");
        this.n = contentValues.getAsString("companion_ads");
    }

    @Override // com.inmobi.ads.a
    public final ContentValues a() {
        ContentValues contentValuesA = super.a();
        contentValuesA.put("video_url", this.i);
        contentValuesA.put("video_track_duration", this.j);
        contentValuesA.put("click_url", this.k);
        contentValuesA.put("video_trackers", this.m);
        contentValuesA.put("companion_ads", this.n);
        return contentValuesA;
    }

    @NonNull
    public final List<NativeTracker> f() {
        ArrayList arrayList = new ArrayList();
        if (this.m != null && this.m.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(this.m);
                if (jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        NativeTracker nativeTrackerA = NativeTracker.a(new JSONObject(jSONArray.getString(i)));
                        if (nativeTrackerA != null) {
                            arrayList.add(nativeTrackerA);
                        }
                    }
                }
            } catch (JSONException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
        }
        return arrayList;
    }

    @NonNull
    final List<bp> g() {
        ArrayList arrayList = new ArrayList();
        if (this.n != null && this.n.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(this.n);
                if (jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        bp bpVarA = bp.a(new JSONObject(jSONArray.getString(i)));
                        if (bpVarA != null) {
                            arrayList.add(bpVarA);
                        }
                    }
                }
            } catch (JSONException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
        }
        return arrayList;
    }
}
