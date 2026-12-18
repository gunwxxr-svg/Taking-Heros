package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAsset.java */
/* JADX INFO: loaded from: classes.dex */
public class ag {
    private static final String z = null;
    String a;
    String b;
    public ah c;
    String d;
    Object e;
    JSONObject f;
    String g;
    boolean h;
    int i;
    String j;
    int k;
    int l;
    int m;
    int n;
    int o;
    int p;
    String q;
    String r;
    String s;
    ag t;
    List<NativeTracker> u;
    public Map<String, Object> v;
    Object w;
    int x;
    public ag y;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ag;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ag;-><clinit>()V");
            safedk_ag_clinit_1324e147bf37652ef614b2196b204b7e();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ag;-><clinit>()V");
        }
    }

    static void safedk_ag_clinit_1324e147bf37652ef614b2196b204b7e() {
        z = ag.class.getSimpleName();
    }

    public ag() {
        this("", "root", "CONTAINER");
    }

    private ag(String str, String str2, String str3) {
        this(str, str2, str3, new ah());
    }

    public ag(String str, String str2, String str3, ah ahVar) {
        this(str, str2, str3, ahVar, new LinkedList());
    }

    public ag(String str, String str2, String str3, ah ahVar, List<NativeTracker> list) {
        this.a = str;
        this.d = str2;
        this.b = str3;
        this.c = ahVar;
        this.e = null;
        this.g = "";
        this.h = false;
        this.i = 0;
        this.j = "";
        this.l = 0;
        this.k = 0;
        this.m = 0;
        this.n = 2;
        this.x = 0;
        this.o = -1;
        this.q = "";
        this.r = "";
        this.f = new JSONObject();
        this.u = new LinkedList();
        this.u.addAll(list);
        this.v = new HashMap();
    }

    final void a(List<NativeTracker> list, NativeTracker.TrackerEventType trackerEventType) {
        for (NativeTracker nativeTracker : list) {
            if (trackerEventType == nativeTracker.b) {
                this.u.add(nativeTracker);
            }
        }
    }

    public final void a(NativeTracker.TrackerEventType trackerEventType, @Nullable Map<String, String> map) {
        if (this.u.size() != 0) {
            for (NativeTracker nativeTracker : this.u) {
                if (trackerEventType == nativeTracker.b) {
                    a(nativeTracker, map);
                }
            }
        }
    }

    final void a(List<NativeTracker> list) {
        this.u.addAll(list);
    }

    final void a(String str) {
        this.r = str.trim();
    }

    final void b(@NonNull String str) {
        this.s = str.trim();
    }

    public static ag a(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        ag agVar = new ag();
        agVar.a(str);
        if (str2 != null) {
            agVar.b(str2);
        }
        agVar.w = str3;
        return agVar;
    }

    static void a(@NonNull NativeTracker nativeTracker, @Nullable Map<String, String> map) {
        com.inmobi.rendering.a.c.a().a(com.inmobi.commons.core.utilities.d.a(nativeTracker.a, map), nativeTracker.c);
    }
}
