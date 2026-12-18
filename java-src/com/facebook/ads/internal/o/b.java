package com.facebook.ads.internal.o;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final List<a> a = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/o/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/o/b;-><clinit>()V");
            safedk_b_clinit_ad0c20d8ae4e9d3d3c597d3490927770();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/o/b;-><clinit>()V");
        }
    }

    public static String a() {
        synchronized (a) {
            if (a.isEmpty()) {
                return "";
            }
            ArrayList arrayList = new ArrayList(a);
            a.clear();
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((a) it.next()).a());
            }
            return jSONArray.toString();
        }
    }

    public static void a(a aVar) {
        synchronized (a) {
            a.add(aVar);
        }
    }

    static void safedk_b_clinit_ad0c20d8ae4e9d3d3c597d3490927770() {
        a = new ArrayList();
    }
}
