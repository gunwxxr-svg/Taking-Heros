package com.mintegral.msdk.videocommon.c;

import android.content.Context;
import android.os.Build;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.MTGConfiguration;
import com.safedk.android.utils.d;
import com.tapjoy.TapjoyConstants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: RewardSettingRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.mintegral.msdk.base.common.net.a {
    public b(Context context) {
        super(context);
    }

    @Override // com.mintegral.msdk.base.common.net.a, com.mintegral.msdk.base.common.net.c
    protected final void a(l lVar) {
        try {
            super.a(lVar);
            lVar.a("platform", "1");
            lVar.a(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
            lVar.a(CampaignEx.JSON_KEY_PACKAGE_NAME, com.mintegral.msdk.base.utils.c.l(this.b));
            lVar.a("app_version_name", com.mintegral.msdk.base.utils.c.i(this.b));
            lVar.a("app_version_code", new StringBuilder().append(com.mintegral.msdk.base.utils.c.h(this.b)).toString());
            lVar.a("orientation", new StringBuilder().append(com.mintegral.msdk.base.utils.c.f(this.b)).toString());
            lVar.a("model", com.mintegral.msdk.base.utils.c.c());
            lVar.a("brand", com.mintegral.msdk.base.utils.c.e());
            lVar.a(ApiHelperImpl.PARAM_GAID, com.mintegral.msdk.base.utils.c.k());
            lVar.a(Constants.RequestParameters.NETWORK_MNC, com.mintegral.msdk.base.utils.c.b());
            lVar.a(Constants.RequestParameters.NETWORK_MCC, com.mintegral.msdk.base.utils.c.a());
            int iN = com.mintegral.msdk.base.utils.c.n(this.b);
            lVar.a("network_type", String.valueOf(iN));
            lVar.a("network_str", com.mintegral.msdk.base.utils.c.a(this.b, iN));
            lVar.a(SchemaSymbols.ATTVAL_LANGUAGE, com.mintegral.msdk.base.utils.c.e(this.b));
            lVar.a("timezone", com.mintegral.msdk.base.utils.c.h());
            lVar.a("useragent", com.mintegral.msdk.base.utils.c.f());
            lVar.a(d.g, MTGConfiguration.SDK_VERSION);
            lVar.a("gp_version", com.mintegral.msdk.base.utils.c.o(this.b));
            lVar.a("screen_size", com.mintegral.msdk.base.utils.c.j(this.b) + "x" + com.mintegral.msdk.base.utils.c.k(this.b));
            com.mintegral.msdk.base.common.net.a.d.b(lVar);
            lVar.a("is_clever", com.mintegral.msdk.base.common.a.r);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
