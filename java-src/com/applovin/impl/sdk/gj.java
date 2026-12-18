package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class gj {
    public static final gj a = null;
    protected String b;
    protected final List<gj> c;
    private final gj d;
    private final String e;
    private final Map<String, String> f;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/gj;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/gj;-><clinit>()V");
            safedk_gj_clinit_7b1450ae3e3295b885a7fa6cae8fb38b();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/gj;-><clinit>()V");
        }
    }

    private gj() {
        this.d = null;
        this.e = "";
        this.f = Collections.emptyMap();
        this.b = "";
        this.c = Collections.emptyList();
    }

    public gj(String str, Map<String, String> map, gj gjVar) {
        this.d = gjVar;
        this.e = str;
        this.f = Collections.unmodifiableMap(map);
        this.c = new ArrayList();
    }

    static void safedk_gj_clinit_7b1450ae3e3295b885a7fa6cae8fb38b() {
        a = new gj();
    }

    public String a() {
        return this.e;
    }

    public List<gj> a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        ArrayList arrayList = new ArrayList(this.c.size());
        for (gj gjVar : this.c) {
            if (str.equalsIgnoreCase(gjVar.a())) {
                arrayList.add(gjVar);
            }
        }
        return arrayList;
    }

    public gj b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        for (gj gjVar : this.c) {
            if (str.equalsIgnoreCase(gjVar.a())) {
                return gjVar;
            }
        }
        return null;
    }

    public Map<String, String> b() {
        return this.f;
    }

    public gj c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        if (this.c.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this);
            while (!arrayList.isEmpty()) {
                gj gjVar = (gj) arrayList.get(0);
                arrayList.remove(0);
                if (str.equalsIgnoreCase(gjVar.a())) {
                    return gjVar;
                }
                arrayList.addAll(gjVar.d());
            }
        }
        return null;
    }

    public String c() {
        return this.b;
    }

    public List<gj> d() {
        return Collections.unmodifiableList(this.c);
    }

    public String toString() {
        return "XmlNode{, elementName='" + this.e + "', text='" + this.b + "', attributes=" + this.f + '}';
    }
}
