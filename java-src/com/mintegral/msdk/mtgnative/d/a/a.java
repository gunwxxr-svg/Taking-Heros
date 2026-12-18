package com.mintegral.msdk.mtgnative.d.a;

import android.content.Context;
import android.os.Build;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.out.MTGConfiguration;
import com.safedk.android.utils.d;
import com.tapjoy.TapjoyConstants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: NativeRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.mintegral.msdk.base.common.net.a {
    public a(Context context) {
        super(context, 0);
    }

    @Override // com.mintegral.msdk.base.common.net.a, com.mintegral.msdk.base.common.net.c
    protected final void a(l lVar) {
        super.a(lVar);
        lVar.a("platform", "1");
        lVar.a(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
        lVar.a(CampaignEx.JSON_KEY_PACKAGE_NAME, c.l(this.b));
        lVar.a("app_version_name", c.i(this.b));
        lVar.a("app_version_code", new StringBuilder().append(c.h(this.b)).toString());
        lVar.a("orientation", new StringBuilder().append(c.f(this.b)).toString());
        lVar.a("model", c.c());
        lVar.a("brand", c.e());
        lVar.a(ApiHelperImpl.PARAM_GAID, c.k());
        lVar.a(Constants.RequestParameters.NETWORK_MNC, c.b());
        lVar.a(Constants.RequestParameters.NETWORK_MCC, c.a());
        int iN = c.n(this.b);
        lVar.a("network_type", String.valueOf(iN));
        lVar.a("network_str", c.a(this.b, iN));
        lVar.a(SchemaSymbols.ATTVAL_LANGUAGE, c.e(this.b));
        lVar.a("timezone", c.h());
        lVar.a("useragent", c.f());
        lVar.a(d.g, MTGConfiguration.SDK_VERSION);
        lVar.a("gp_version", c.o(this.b));
        lVar.a("screen_size", c.j(this.b) + "x" + c.k(this.b));
        lVar.a("is_clever", com.mintegral.msdk.base.common.a.r);
        com.mintegral.msdk.base.common.net.a.d.a(lVar, this.b);
        com.mintegral.msdk.base.common.net.a.d.a(lVar);
    }
}
