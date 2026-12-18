package com.mintegral.msdk.rover;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.appnext.base.b.i;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.out.MTGConfiguration;
import com.tapjoy.TapjoyConstants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONObject;

/* JADX INFO: compiled from: RoverRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.mintegral.msdk.base.common.net.a {
    private g(Context context) {
        super(context, 0);
    }

    public g(Context context, byte b) {
        this(context);
    }

    @Override // com.mintegral.msdk.base.common.net.a, com.mintegral.msdk.base.common.net.c
    protected final void a(l lVar) {
        Location locationH;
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
        lVar.a(com.safedk.android.utils.d.g, MTGConfiguration.SDK_VERSION);
        lVar.a("gp_version", com.mintegral.msdk.base.utils.c.o(this.b));
        lVar.a("screen_size", com.mintegral.msdk.base.utils.c.j(this.b) + "x" + com.mintegral.msdk.base.utils.c.k(this.b));
        lVar.a("sign", CommonMD5.getMD5(com.mintegral.msdk.base.controller.a.d().k() + com.mintegral.msdk.base.controller.a.d().l()));
        lVar.a("app_id", com.mintegral.msdk.base.controller.a.d().k());
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (aVarB.am() == 1) {
                    if (com.mintegral.msdk.base.utils.c.b(this.b) != null) {
                        jSONObject.put("imei", com.mintegral.msdk.base.utils.c.b(this.b));
                    }
                    if (com.mintegral.msdk.base.utils.c.g(this.b) != null) {
                        jSONObject.put("mac", com.mintegral.msdk.base.utils.c.g(this.b));
                    }
                }
                if (aVarB.ao() == 1 && com.mintegral.msdk.base.utils.c.c(this.b) != null) {
                    jSONObject.put("android_id", com.mintegral.msdk.base.utils.c.c(this.b));
                }
                if (aVarB.aH() == 1 && (locationH = com.mintegral.msdk.base.controller.a.d().h()) != null) {
                    String string = new StringBuilder().append(locationH.getLatitude()).toString();
                    String string2 = new StringBuilder().append(locationH.getLongitude()).toString();
                    String string3 = new StringBuilder().append(locationH.getTime()).toString();
                    String string4 = new StringBuilder().append(locationH.getAccuracy()).toString();
                    String provider = locationH.getProvider();
                    jSONObject.put(i.ki, string);
                    jSONObject.put("lng", string2);
                    jSONObject.put("gpst", string3);
                    jSONObject.put("gps_accuracy", string4);
                    jSONObject.put("gps_type", provider);
                }
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String strB = com.mintegral.msdk.base.utils.a.b(jSONObject.toString());
                    if (!TextUtils.isEmpty(strB)) {
                        lVar.a("dvi", strB);
                        return;
                    } else {
                        lVar.a("dvi", "");
                        return;
                    }
                }
                lVar.a("dvi", "");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        lVar.a("dvi", "");
    }
}
