package com.tapjoy.internal;

import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TapjoyConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class hk extends ce {
    @Override // com.tapjoy.internal.cf
    public final String b() {
        return Values.POST;
    }

    @Override // com.tapjoy.internal.cf
    public final String d() {
        return "application/json";
    }

    @Override // com.tapjoy.internal.cf
    public Map e() {
        Map mapE = super.e();
        gb gbVarA = gb.a();
        mapE.put("sdk_ver", gbVarA.m + "/Android");
        mapE.put(TapjoyConstants.TJC_API_KEY, gbVarA.l);
        if (fy.a) {
            mapE.put("debug", true);
        }
        return mapE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.cf
    public Object f() throws Exception {
        try {
            return super.f();
        } catch (Exception e) {
            new Object[1][0] = this;
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.ce
    public Object a(bs bsVar) {
        bsVar.s();
        return null;
    }
}
