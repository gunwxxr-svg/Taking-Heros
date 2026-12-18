package com.applovin.impl.sdk;

import android.os.Build;
import com.applovin.sdk.AppLovinSdk;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ey extends eb {
    ey(AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskFetchBasicSettings", appLovinSdkImpl);
        this.g = true;
    }

    private String a(Map<String, String> map) {
        return aj.b("i", map, this.d);
    }

    private String b(Map<String, String> map) {
        return aj.d("i", map, this.d);
    }

    private Map<String, String> b() {
        HashMap map = new HashMap(11);
        map.put("sdk_key", this.d.getSdkKey());
        map.put(com.safedk.android.utils.d.g, AppLovinSdk.VERSION);
        map.put("build", String.valueOf(98));
        Boolean boolA = af.a(this.f);
        if (boolA != null) {
            map.put("huc", boolA.toString());
        }
        Boolean boolB = af.b(this.f);
        if (boolB != null) {
            map.put("aru", boolB.toString());
        }
        String str = (String) this.d.get(ee.I);
        if (gh.isValidString(str)) {
            map.put("plugin_version", gh.c(str));
        }
        String mediationProvider = this.d.getMediationProvider();
        if (gh.isValidString(mediationProvider)) {
            map.put("mediation_provider", gh.c(mediationProvider));
        }
        ao aoVarC = this.d.getDataCollector().c();
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, gh.c(aoVarC.c));
        map.put(TapjoyConstants.TJC_APP_VERSION_NAME, gh.c(aoVarC.b));
        map.put("platform", gh.c(this.d.getDataCollector().b()));
        map.put("os", gh.c(Build.VERSION.RELEASE));
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> mapB = b();
        String strA = a(mapB);
        String strB = b(mapB);
        ez ezVar = new ez(this, Values.GET, new JSONObject(), "TaskRepeatFetchBasicSettings", this.d);
        ezVar.g = this.g;
        ezVar.a(strA);
        ezVar.b(strB);
        ezVar.c(((Integer) this.d.get(ee.dj)).intValue());
        ezVar.a(((Integer) this.d.get(ee.dk)).intValue());
        ezVar.b(((Integer) this.d.get(ee.di)).intValue());
        ezVar.a(ee.n);
        ezVar.b(ee.r);
        ezVar.run();
    }
}
