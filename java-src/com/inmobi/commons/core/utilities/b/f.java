package com.inmobi.commons.core.utilities.b;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: IdentityInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b/f;-><clinit>()V");
            safedk_f_clinit_1fef5195b04d1dd76147b153dbbc74b9();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_1fef5195b04d1dd76147b153dbbc74b9() {
        a = f.class.getSimpleName();
    }

    public static Map<String, String> a() {
        HashMap map = new HashMap();
        try {
            map.put("mk-version", com.inmobi.commons.a.b.a());
            com.inmobi.commons.core.utilities.uid.c.a();
            Boolean boolG = com.inmobi.commons.core.utilities.uid.c.g();
            if (boolG != null) {
                map.put("u-id-adt", String.valueOf(boolG.booleanValue() ? 1 : 0));
            }
            map.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            map.put("tz", String.valueOf(calendar.get(16) + calendar.get(15)));
            h hVarA = h.a();
            HashMap map2 = new HashMap();
            if (hVarA.d && hVarA.a != null) {
                map2.put("u-s-id", hVarA.a);
            }
            map.putAll(map2);
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in getting UID info; ").append(e.getMessage());
        }
        return map;
    }
}
