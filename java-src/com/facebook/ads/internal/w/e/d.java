package com.facebook.ads.internal.w.e;

import android.content.Context;
import android.support.annotation.AnyThread;
import android.text.TextUtils;
import com.appnext.base.b.k;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@AnyThread
public class d {
    private static String a;
    private static final Set<String> b = null;
    private static final Set<String> c = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/e/d;-><clinit>()V");
            safedk_d_clinit_8eb132a7319078e6dfcddabc881b068c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/d;-><clinit>()V");
        }
    }

    public static com.facebook.ads.internal.v.a.a a(Context context) {
        com.facebook.ads.internal.v.a.a aVar = new com.facebook.ads.internal.v.a.a();
        a(context, aVar, true);
        return aVar;
    }

    public static com.facebook.ads.internal.v.a.a a(Context context, boolean z) {
        com.facebook.ads.internal.v.a.a aVar = new com.facebook.ads.internal.v.a.a();
        a(context, aVar, z);
        if (!a()) {
            aVar.b(c);
            aVar.a(b);
        }
        return aVar;
    }

    private static void a(Context context, com.facebook.ads.internal.v.a.a aVar, boolean z) {
        if (a()) {
            aVar.c(360000);
            aVar.d(k.ku);
        } else {
            aVar.c(30000);
        }
        aVar.b(3);
        aVar.a("user-agent", com.facebook.ads.internal.n.d.a(new com.facebook.ads.internal.l.b(context), context, z));
    }

    public static boolean a() {
        String urlPrefix = AdInternalSettings.getUrlPrefix();
        return !TextUtils.isEmpty(urlPrefix) && urlPrefix.endsWith(".sb");
    }

    public static com.facebook.ads.internal.v.a.a b(Context context) {
        return a(context, true);
    }

    static void safedk_d_clinit_8eb132a7319078e6dfcddabc881b068c() {
        a = null;
        b = new HashSet(1);
        c = new HashSet(2);
        b.add("1ww8E0AYsR2oX5lndk2hwp2Uosk=\n");
        c.add("toZ2GRnRjC9P5VVUdCpOrFH8lfQ=\n");
        c.add("3lKvjNsfmrn+WmfDhvr2iVh/yRs=\n");
        c.add("B08QtE4yLCdli4rptyqAEczXOeA=\n");
        c.add("XZXI6anZbdKf+taURdnyUH5ipgM=\n");
    }
}
