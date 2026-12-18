package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hn extends hk {
    private final ed c;
    private final dx d;
    private final ek e;
    private final String f;

    private hn(ed edVar, dx dxVar, ek ekVar, String str) {
        this.c = edVar;
        this.d = dxVar;
        this.e = ekVar;
        this.f = str;
    }

    public hn(ee eeVar, String str) {
        this(eeVar.d, eeVar.e, eeVar.f, str);
    }

    @Override // com.tapjoy.internal.cf
    public final String c() {
        return "api/v1/tokens";
    }

    @Override // com.tapjoy.internal.hk, com.tapjoy.internal.cf
    public final Map e() {
        Map mapE = super.e();
        mapE.put(TJAdUnitConstants.String.VIDEO_INFO, new br(gr.a(this.c)));
        mapE.put("app", new br(gr.a(this.d)));
        mapE.put("user", new br(gr.a(this.e)));
        if (!aq.a(this.f)) {
            mapE.put("push_token", this.f);
        }
        return mapE;
    }
}
