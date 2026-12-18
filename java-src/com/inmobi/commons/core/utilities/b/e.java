package com.inmobi.commons.core.utilities.b;

import android.support.annotation.Nullable;
import com.inmobi.sdk.InMobiSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GDPRInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private static final String a = null;
    private static JSONObject b;
    private static com.inmobi.commons.core.configs.h c;
    private static com.inmobi.commons.core.configs.b.c d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b/e;-><clinit>()V");
            safedk_e_clinit_c05b09af33d799e4c07f2b16645bf136();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_c05b09af33d799e4c07f2b16645bf136() {
        a = e.class.getName();
        c = new com.inmobi.commons.core.configs.h();
        d = new com.inmobi.commons.core.configs.b.c() { // from class: com.inmobi.commons.core.utilities.b.e.1
            @Override // com.inmobi.commons.core.configs.b.c
            public final void a(com.inmobi.commons.core.configs.a aVar) {
                com.inmobi.commons.core.configs.h unused = e.c = (com.inmobi.commons.core.configs.h) aVar;
            }
        };
    }

    private e() {
    }

    @Nullable
    public static JSONObject a() {
        return b;
    }

    public static void a(@Nullable JSONObject jSONObject) {
        b = jSONObject;
    }

    public static void c() {
        com.inmobi.commons.core.configs.b.a().a(c, d);
    }

    public static int d() {
        return a(false);
    }

    public static int a(boolean z) {
        int i = c.d;
        int iF = f();
        if (iF == 1 || i == 1 || z) {
            return 1;
        }
        return (i == 0 || i != -1 || iF == 0) ? 0 : 1;
    }

    private static int f() {
        JSONObject jSONObject = b;
        if (jSONObject == null || !jSONObject.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE)) {
            return -1;
        }
        try {
            return jSONObject.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE) ? 1 : 0;
        } catch (JSONException e) {
            return -1;
        }
    }

    public static boolean b() {
        JSONObject jSONObject = b;
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE) && !jSONObject.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE);
        } catch (JSONException e) {
            return false;
        }
    }

    public static boolean e() {
        return a(false) != 0;
    }
}
