package com.inmobi.commons.core.network;

import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import android.util.Base64;
import com.inmobi.commons.core.configs.g;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static final String a = null;
    private com.inmobi.commons.core.utilities.uid.d b;
    private byte[] c;
    private byte[] d;
    private boolean e;
    protected Map<String, String> k;
    protected Map<String, String> l;
    public Map<String, String> m;
    String n;
    public String o;
    public int p;
    public int q;
    public boolean r;
    boolean s;
    public boolean t;
    public long u;
    boolean v;
    int w;
    public boolean x;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/c;-><clinit>()V");
            safedk_c_clinit_a3aa6ec212235dda2093dbf15f44f411();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_a3aa6ec212235dda2093dbf15f44f411() {
        a = c.class.getSimpleName();
    }

    public c(String str, String str2, boolean z, com.inmobi.commons.core.utilities.uid.d dVar) {
        this(str, str2, z, dVar, false, 0);
    }

    public c(String str, String str2) {
        this(str, str2, false, null, false, 0);
        this.e = false;
    }

    public c(String str, String str2, com.inmobi.commons.core.utilities.uid.d dVar, int i) {
        this(str, str2, true, dVar, false, i);
    }

    public c(String str, String str2, boolean z, com.inmobi.commons.core.utilities.uid.d dVar, boolean z2, int i) {
        this.k = new HashMap();
        this.p = 60000;
        this.q = 60000;
        this.r = true;
        this.t = true;
        this.u = -1L;
        this.w = 0;
        this.e = true;
        this.x = false;
        this.n = str;
        this.o = str2;
        this.s = z;
        this.b = dVar;
        this.k.put(Values.USER_AGENT, com.inmobi.commons.a.a.f());
        this.v = z2;
        this.w = i;
        if (Values.GET.equals(str)) {
            this.l = new HashMap();
        } else if (Values.POST.equals(str)) {
            this.m = new HashMap();
        }
    }

    public final void a(Map<String, String> map) {
        if (map != null) {
            this.k.putAll(map);
        }
    }

    public final void b(Map<String, String> map) {
        if (map != null) {
            this.l.putAll(map);
        }
    }

    public final Map<String, String> b() {
        com.inmobi.commons.core.utilities.d.a(this.k);
        return this.k;
    }

    public final String c() {
        String strF;
        String str = this.o;
        if (this.l != null && (strF = f()) != null && strF.trim().length() != 0) {
            if (!str.contains("?")) {
                str = str + "?";
            }
            if (!str.endsWith(Constants.RequestParameters.AMPERSAND) && !str.endsWith("?")) {
                str = str + Constants.RequestParameters.AMPERSAND;
            }
            return str + strF;
        }
        return str;
    }

    @CallSuper
    public void a() {
        JSONObject jSONObjectA;
        com.inmobi.commons.core.utilities.b.e.c();
        this.w = com.inmobi.commons.core.utilities.b.e.a(this.w == 1);
        if (this.t) {
            if (Values.GET.equals(this.n)) {
                c(this.l);
            } else if (Values.POST.equals(this.n)) {
                c(this.m);
            }
        }
        if (this.e && (jSONObjectA = com.inmobi.commons.core.utilities.b.e.a()) != null) {
            if (Values.GET.equals(this.n)) {
                this.l.put("consentObject", jSONObjectA.toString());
            } else if (Values.POST.equals(this.n)) {
                this.m.put("consentObject", jSONObjectA.toString());
            }
        }
    }

    private String f() {
        com.inmobi.commons.core.utilities.d.a(this.l);
        return com.inmobi.commons.core.utilities.d.a(this.l, Constants.RequestParameters.AMPERSAND);
    }

    public final String d() {
        com.inmobi.commons.core.utilities.d.a(this.m);
        String strA = com.inmobi.commons.core.utilities.d.a(this.m, Constants.RequestParameters.AMPERSAND);
        new StringBuilder("Post body url: ").append(this.o);
        if (!this.s) {
            return strA;
        }
        byte[] bArrA = com.inmobi.commons.core.utilities.a.b.a(8);
        this.c = com.inmobi.commons.core.utilities.a.b.a(16);
        this.d = com.inmobi.commons.core.utilities.a.b.a();
        HashMap map = new HashMap();
        g gVar = new g();
        com.inmobi.commons.core.configs.b.a().a(gVar, (com.inmobi.commons.core.configs.b.c) null);
        map.put("sm", com.inmobi.commons.core.utilities.a.b.a(strA, this.d, this.c, bArrA, gVar.b, gVar.a));
        map.put("sn", gVar.c);
        return com.inmobi.commons.core.utilities.d.a(map, Constants.RequestParameters.AMPERSAND);
    }

    private void c(Map<String, String> map) {
        map.putAll(com.inmobi.commons.core.utilities.b.a.a().b);
        map.putAll(com.inmobi.commons.core.utilities.b.b.a(this.x));
        map.putAll(com.inmobi.commons.core.utilities.b.f.a());
        if (this.b != null) {
            if (this.s) {
                com.inmobi.commons.core.utilities.uid.d dVar = this.b;
                HashMap map2 = new HashMap();
                map2.put("u-id-map", new JSONObject(dVar.a((String) null, false)).toString());
                map.putAll(map2);
                return;
            }
            com.inmobi.commons.core.utilities.uid.d dVar2 = this.b;
            String string = Integer.toString(new Random().nextInt());
            String strA = com.inmobi.commons.core.utilities.a.c.a(new JSONObject(dVar2.a(string, true)).toString());
            Map<? extends String, ? extends String> map3 = new HashMap<>();
            map3.put("u-id-map", strA);
            map3.put("u-id-key", string);
            com.inmobi.commons.core.utilities.uid.c.a();
            map3.put("u-key-ver", com.inmobi.commons.core.utilities.uid.c.d());
            map.putAll(map3);
        }
    }

    @Nullable
    protected final byte[] a(byte[] bArr) {
        try {
            return com.inmobi.commons.core.utilities.a.b.a(Base64.decode(bArr, 0), this.d, this.c);
        } catch (IllegalArgumentException e) {
            new StringBuilder("Msg : ").append(e.getMessage());
            return null;
        }
    }

    public final long e() {
        long length = 0;
        try {
            if (Values.GET.equals(this.n)) {
                length = 0 + ((long) f().length());
            } else if (Values.POST.equals(this.n)) {
                length = 0 + ((long) d().length());
            }
        } catch (Exception e) {
        }
        return length;
    }
}
