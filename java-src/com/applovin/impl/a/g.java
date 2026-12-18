package com.applovin.impl.a;

import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.ad;
import com.applovin.impl.sdk.by;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.exoplayer2.util.MimeTypes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static final List<String> c = null;
    private final AppLovinSdkImpl b;
    private final JSONObject d;
    private final JSONObject e;
    private final com.applovin.impl.sdk.m f;
    protected List<gj> a = new ArrayList();
    private final long g = System.currentTimeMillis();

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/g;-><clinit>()V");
            safedk_g_clinit_cd8ef9704e22a8b83d1cd25e01349804();
            startTimeStats.stopMeasure("Lcom/applovin/impl/a/g;-><clinit>()V");
        }
    }

    public g(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.m mVar, AppLovinSdkImpl appLovinSdkImpl) {
        this.b = appLovinSdkImpl;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = mVar;
    }

    static void safedk_g_clinit_cd8ef9704e22a8b83d1cd25e01349804() {
        c = Arrays.asList("video/mp4", MimeTypes.VIDEO_WEBM, "video/3gpp", "video/x-matroska");
    }

    public int a() {
        return this.a.size();
    }

    public List<gj> b() {
        return this.a;
    }

    public JSONObject c() {
        return this.d;
    }

    public JSONObject d() {
        return this.e;
    }

    public com.applovin.impl.sdk.m e() {
        return this.f;
    }

    public long f() {
        return this.g;
    }

    public com.applovin.impl.sdk.p g() {
        String strA = by.a(this.e, "zone_id", (String) null, this.b);
        return com.applovin.impl.sdk.p.a(AppLovinAdSize.fromString(by.a(this.e, "ad_size", (String) null, this.b)), AppLovinAdType.fromString(by.a(this.e, "ad_type", (String) null, this.b)), com.applovin.impl.sdk.q.b, strA, this.b);
    }

    public List<String> h() {
        List<String> listA = ad.a(by.a(this.d, "vast_preferred_video_types", (String) null, (AppLovinSdk) null));
        return !listA.isEmpty() ? listA : c;
    }

    public int i() {
        return gh.a(this.d);
    }
}
