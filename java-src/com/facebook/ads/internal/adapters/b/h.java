package com.facebook.ads.internal.adapters.b;

import android.graphics.Color;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h implements Serializable {
    public static final int a = 0;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 0;
    public static final int f = 0;
    private static final long serialVersionUID = 8946536326456653736L;
    private int g = a;
    private int h = b;
    private int i = -16777216;
    private int j = c;
    private int k = d;
    private int l = -1;
    private int m = -16777216;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/b/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/b/h;-><clinit>()V");
            safedk_h_clinit_9e174cb70643803b2a223644962983c8();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/b/h;-><clinit>()V");
        }
    }

    public static h a(JSONObject jSONObject) {
        h hVar = new h();
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("accent_color");
            String strOptString2 = jSONObject.optString("body_color");
            String strOptString3 = jSONObject.optString("subtitle_color");
            String strOptString4 = jSONObject.optString("bg_color");
            String strOptString5 = jSONObject.optString("cta_color");
            String strOptString6 = jSONObject.optString("cta_text_color");
            String strOptString7 = jSONObject.optString("title_color");
            if (!TextUtils.isEmpty(strOptString)) {
                hVar.g = Color.parseColor(strOptString);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                hVar.h = Color.parseColor(strOptString2);
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                hVar.i = Color.parseColor(strOptString3);
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                hVar.j = Color.parseColor(strOptString4);
            }
            if (!TextUtils.isEmpty(strOptString5)) {
                hVar.k = Color.parseColor(strOptString5);
            }
            if (!TextUtils.isEmpty(strOptString6)) {
                hVar.l = Color.parseColor(strOptString6);
            }
            if (!TextUtils.isEmpty(strOptString7)) {
                hVar.m = Color.parseColor(strOptString7);
            }
        }
        return hVar;
    }

    static void safedk_h_clinit_9e174cb70643803b2a223644962983c8() {
        a = Color.parseColor("#90949c");
        b = Color.parseColor("#4b4f56");
        c = Color.parseColor("#f6f7f9");
        d = Color.parseColor("#ff4080ff");
        e = Color.parseColor("#23272F");
        f = Color.parseColor("#ff4080ff");
    }

    public int a(boolean z) {
        if (z) {
            return -1;
        }
        return this.g;
    }

    public void a(int i) {
        this.k = i;
    }

    public int b(boolean z) {
        if (z) {
            return -1;
        }
        return this.h;
    }

    public int c(boolean z) {
        if (z) {
            return -1;
        }
        return this.i;
    }

    public int d(boolean z) {
        return z ? e : this.j;
    }

    public int e(boolean z) {
        if (z) {
            return -1;
        }
        return this.k;
    }

    public int f(boolean z) {
        return z ? f : this.l;
    }

    public int g(boolean z) {
        if (z) {
            return -1;
        }
        return this.m;
    }
}
