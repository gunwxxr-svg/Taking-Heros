package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyLog;
import com.vungle.warren.ui.VungleActivity;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class et {
    private static final String c = null;
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/et;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/et;-><clinit>()V");
            safedk_et_clinit_00cdc1f12e0da63463dae73346087bad();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/et;-><clinit>()V");
        }
    }

    static void safedk_et_clinit_00cdc1f12e0da63463dae73346087bad() {
        c = et.class.getSimpleName();
    }

    protected et(String str, String str2, String str3) {
        this.a.put(VungleActivity.PLACEMENT_EXTRA, str);
        this.a.put("placement_type", str2);
        this.a.put("content_type", str3);
    }

    protected final fh.a a(String str, Map map, Map map2) {
        fh.a aVarB = fh.e(str).a().a(this.a).a(map).b(map2);
        this.b.put(str, aVarB);
        return aVarB;
    }

    public final void a(String str, Object obj) {
        this.a.put(str, obj);
    }

    public final fh.a a() {
        return a("Content.rendered", null, null);
    }

    public final fh.a b() {
        return b("Content.rendered", null, null);
    }

    protected final fh.a b(String str, Map map, Map map2) {
        fh.a aVar;
        if (!aq.a(str)) {
            aVar = (fh.a) this.b.remove(str);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            TapjoyLog.e(c, "Error when calling endTrackingEvent -- " + str + " tracking has not been started.");
        } else {
            aVar.a(this.a).a(map).b(map2).b().c();
        }
        return aVar;
    }
}
