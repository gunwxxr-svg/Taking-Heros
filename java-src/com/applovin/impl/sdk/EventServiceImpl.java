package com.applovin.impl.sdk;

import android.content.Intent;
import android.net.Uri;
import com.android.vending.billing.IabHelper;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class EventServiceImpl implements AppLovinEventService {
    private final AppLovinSdkImpl a;
    private final List<String> b;

    public EventServiceImpl(AppLovinSdk appLovinSdk) {
        this.a = (AppLovinSdkImpl) appLovinSdk;
        this.b = ad.a((String) ((AppLovinSdkImpl) appLovinSdk).get(ee.bQ));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Uri a(String str, Map<String, String> map) {
        try {
            return Uri.parse(str).buildUpon().encodedQuery(gh.a(map)).build();
        } catch (Throwable th) {
            this.a.getLogger().e("EventServiceImpl", "Unable to create postback uri due to invalid endpoint", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a() {
        return (String) this.a.get(ee.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public HashMap<String, String> a(dy dyVar, an anVar) {
        ak dataCollector = this.a.getDataCollector();
        aq aqVarA = dataCollector.a();
        ao aoVarC = dataCollector.c();
        boolean zContains = this.b.contains(dyVar.a());
        HashMap<String, String> map = new HashMap<>();
        map.put("event", zContains ? gh.c(dyVar.a()) : "postinstall");
        map.put(CampaignEx.JSON_KEY_ST_TS, Long.toString(dyVar.c()));
        map.put("platform", gh.c(aqVarA.c));
        map.put("model", gh.c(aqVarA.a));
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, gh.c(aoVarC.c));
        map.put("installer_name", gh.c(aoVarC.d));
        map.put("sdk_key", this.a.getSdkKey());
        map.put("ia", Long.toString(aoVarC.e));
        map.put("api_did", this.a.get(ee.f));
        map.put("brand", gh.c(aqVarA.d));
        map.put("brand_name", gh.c(aqVarA.e));
        map.put("hardware", gh.c(aqVarA.f));
        map.put("revision", gh.c(aqVarA.g));
        map.put(com.safedk.android.utils.d.g, AppLovinSdk.VERSION);
        map.put("os", gh.c(aqVarA.b));
        map.put("orientation_lock", aqVarA.l);
        map.put(TapjoyConstants.TJC_APP_VERSION_NAME, gh.c(aoVarC.b));
        map.put(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, gh.c(aqVarA.i));
        map.put("carrier", gh.c(aqVarA.j));
        map.put("tz_offset", String.valueOf(aqVarA.o));
        map.put("adr", aqVarA.q ? "1" : "0");
        map.put("volume", String.valueOf(aqVarA.s));
        map.put("sim", aqVarA.u ? "1" : "0");
        map.put("gy", String.valueOf(aqVarA.v));
        a(anVar, map);
        Boolean bool = aqVarA.w;
        if (bool != null) {
            map.put("huc", bool.toString());
        }
        Boolean bool2 = aqVarA.x;
        if (bool2 != null) {
            map.put("aru", bool2.toString());
        }
        ap apVar = aqVarA.r;
        if (apVar != null) {
            map.put("act", String.valueOf(apVar.a));
            map.put("acm", String.valueOf(apVar.b));
        }
        String str = aqVarA.t;
        if (AppLovinSdkUtils.isValidString(str)) {
            map.put("ua", gh.c(str));
        }
        if (!zContains) {
            map.put("sub_event", gh.c(dyVar.a()));
        }
        map.put("sc", gh.c((String) this.a.get(ee.A)));
        return map;
    }

    private Map<String, String> a(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if ((key instanceof String) && (value instanceof String)) {
                    map2.put(key, value);
                } else {
                    this.a.getLogger().w("EventServiceImpl", "Unexpected class type in trackEvent(); all keys and values passed as parameters must be String. Encountered " + key.getClass().getCanonicalName() + "/" + value.getClass().getCanonicalName() + "; will use toString() value instead, which may be unexpected...");
                    map2.put(key.toString(), value.toString());
                }
            }
        }
        return map2;
    }

    private void a(an anVar, Map<String, String> map) {
        String str = anVar.b;
        if (gh.isValidString(str)) {
            map.put("idfa", str);
        }
        map.put("dnt", Boolean.toString(anVar.a));
    }

    private void a(dy dyVar, boolean z) {
        if (((Boolean) this.a.get(ee.bR)).booleanValue()) {
            this.a.getLogger().d("EventServiceImpl", "Tracking event: " + dyVar);
            a(new aw(this, dyVar, z));
        }
    }

    private void a(ev evVar) {
        this.a.getTaskManager().a(new eu(this.a, evVar), fi.b);
    }

    private void a(String str, Map<String, String> map, boolean z) {
        a(new dy(str, a(map), System.currentTimeMillis(), gh.b(UUID.randomUUID().toString())), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        return (String) this.a.get(ee.s);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    void a(String str, boolean z) {
        a(str, new HashMap(), z);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String str, Map<String, String> map) {
        HashMap map2 = map != null ? new HashMap(map) : new HashMap(1);
        map2.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, str);
        trackEvent("checkout", map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, String> map) {
        a(str, map, true);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        HashMap map2 = map != null ? new HashMap(map) : new HashMap();
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, IabHelper.RESPONSE_INAPP_PURCHASE_DATA));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, IabHelper.RESPONSE_INAPP_SIGNATURE));
        } catch (Exception e) {
            this.a.getLogger().userError("EventServiceImpl", "Unable to track in app purchase; invalid purchanse intent", e);
        }
        trackEvent("iap", map2);
    }
}
