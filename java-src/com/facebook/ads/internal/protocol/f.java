package com.facebook.ads.internal.protocol;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static final Map<d, e> a = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/f;-><clinit>()V");
            safedk_f_clinit_a5031d1ec4a1f3a36fbb361fc5eec807();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/f;-><clinit>()V");
        }
    }

    public static e a(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int i2 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i >= 640 && i2 >= 640) {
            return e.i;
        }
        return i2 > i ? e.h : e.g;
    }

    public static e a(d dVar) {
        e eVar = a.get(dVar);
        return eVar == null ? e.b : eVar;
    }

    public static void a(DisplayMetrics displayMetrics, View view, d dVar) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(((int) (((float) displayMetrics.widthPixels) / displayMetrics.density)) >= dVar.a() ? displayMetrics.widthPixels : (int) Math.ceil(dVar.a() * displayMetrics.density), (int) Math.ceil(dVar.b() * displayMetrics.density));
        layoutParams.addRule(14, -1);
        view.setLayoutParams(layoutParams);
    }

    static void safedk_f_clinit_a5031d1ec4a1f3a36fbb361fc5eec807() {
        a = new HashMap();
        a.put(d.e, e.e);
        a.put(d.d, e.d);
        a.put(d.c, e.c);
    }
}
