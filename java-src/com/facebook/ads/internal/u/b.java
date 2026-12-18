package com.facebook.ads.internal.u;

import android.content.Context;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.w.b.m;
import com.facebook.ads.internal.w.b.v;
import com.facebook.ads.internal.w.b.z;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private String a;
    private com.facebook.ads.internal.protocol.c b;
    private final AdPlacementType c;
    private final String d;
    private Context e;
    private com.facebook.ads.internal.protocol.e f;
    private boolean g;
    private boolean h;
    private int i;
    private m j;
    private final Map<String, String> k;
    private final com.facebook.ads.internal.protocol.g l;
    private String m;
    private String n;

    public b(Context context, com.facebook.ads.internal.n.d dVar, String str, m mVar, com.facebook.ads.internal.protocol.e eVar, String str2, int i, boolean z, boolean z2, com.facebook.ads.internal.protocol.g gVar, String str3, String str4) {
        this.e = context;
        this.k = dVar.b();
        this.a = str;
        this.j = mVar;
        this.f = eVar;
        this.d = str2;
        this.i = i;
        this.g = z;
        this.h = z2;
        this.l = gVar;
        this.b = com.facebook.ads.internal.protocol.c.a(eVar);
        this.c = this.b.a();
        this.m = str3;
        this.n = str4;
    }

    private void a(Map<String, String> map, String str, String str2) {
        map.put(str, str2);
    }

    public com.facebook.ads.internal.protocol.e a() {
        return this.f;
    }

    public String b() {
        return this.a;
    }

    public com.facebook.ads.internal.protocol.c c() {
        return this.b;
    }

    public m d() {
        return this.j;
    }

    public int e() {
        return this.i;
    }

    public com.facebook.ads.internal.protocol.g f() {
        return this.l;
    }

    public Map<String, String> g() {
        HashMap map = new HashMap(this.k);
        a(map, "IDFA", com.facebook.ads.internal.g.b.b);
        a(map, "IDFA_FLAG", com.facebook.ads.internal.g.b.c ? "0" : "1");
        a(map, "COPPA", String.valueOf(this.h));
        a(map, "PLACEMENT_ID", this.a);
        if (this.c != AdPlacementType.UNKNOWN) {
            a(map, "PLACEMENT_TYPE", this.c.toString().toLowerCase());
        }
        if (this.j != null) {
            a(map, "WIDTH", String.valueOf(this.j.b()));
            a(map, "HEIGHT", String.valueOf(this.j.a()));
        }
        if (this.f != null) {
            a(map, "TEMPLATE_ID", String.valueOf(this.f.a()));
        }
        if (this.g) {
            a(map, "TEST_MODE", "1");
        }
        if (this.d != null) {
            a(map, "DEMO_AD_ID", this.d);
        }
        if (this.i != 0) {
            a(map, "NUM_ADS_REQUESTED", String.valueOf(this.i));
        }
        a(map, "CLIENT_EVENTS", com.facebook.ads.internal.o.b.a());
        a(map, "KG_RESTRICTED", String.valueOf(z.a(this.e)));
        a(map, "REQUEST_TIME", v.b(System.currentTimeMillis()));
        if (this.l.c()) {
            a(map, "BID_ID", this.l.d());
        }
        if (this.m != null) {
            a(map, "STACK_TRACE", this.m);
        }
        a(map, "CLIENT_REQUEST_ID", UUID.randomUUID().toString());
        a(map, "AD_REPORTING_CONFIG_LAST_UPDATE_TIME", v.a(com.facebook.ads.internal.f.a.a(this.e)));
        if (this.n != null) {
            a(map, "EXTRA_HINTS", this.n);
        }
        return map;
    }
}
