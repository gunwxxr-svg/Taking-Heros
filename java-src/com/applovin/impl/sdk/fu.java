package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class fu extends eb {
    private final AppLovinNativeAdLoadListener a;
    private final JSONObject b;

    fu(JSONObject jSONObject, AppLovinSdkImpl appLovinSdkImpl, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        super("TaskRenderNativeAd", appLovinSdkImpl);
        this.a = appLovinNativeAdLoadListener;
        this.b = jSONObject;
    }

    private String a(Map<String, String> map, String str) {
        String str2 = map.get("simp_url");
        if (AppLovinSdkUtils.isValidString(str2)) {
            return str2.replace("{CLCODE}", str);
        }
        throw new IllegalArgumentException("No impression URL available");
    }

    private String a(Map<String, String> map, String str, String str2) {
        String str3 = map.get("click_url");
        if (!AppLovinSdkUtils.isValidString(str3)) {
            throw new IllegalArgumentException("No impression URL available");
        }
        if (str2 == null) {
            str2 = "";
        }
        return str3.replace("{CLCODE}", str).replace("{EVENT_ID}", str2);
    }

    private void a(JSONObject jSONObject) throws JSONException, MalformedURLException {
        List<Map> listA = by.a(jSONObject.getJSONArray("native_ads"));
        Map<String, String> mapA = by.a(jSONObject.getJSONObject("native_settings"));
        ArrayList arrayList = new ArrayList(listA.size());
        for (Map map : listA) {
            String str = (String) map.get("clcode");
            String strA = by.a(jSONObject, "zone_id", (String) null, this.d);
            p pVarB = p.b(strA, this.d);
            String str2 = (String) map.get("resource_cache_prefix");
            NativeAdImpl nativeAdImplA = new dg().a(pVarB).e(strA).f((String) map.get("title")).g((String) map.get("description")).h((String) map.get("caption")).q((String) map.get("cta")).a((String) map.get(CampaignEx.JSON_KEY_ICON_URL)).b((String) map.get("image_url")).d((String) map.get("video_url")).c((String) map.get("star_rating_url")).i((String) map.get(CampaignEx.JSON_KEY_ICON_URL)).j((String) map.get("image_url")).k((String) map.get("video_url")).a(Float.parseFloat((String) map.get("star_rating"))).p(str).l(a(mapA, str)).m(a(mapA, str, (String) map.get("event_id"))).n(b(mapA, str)).o(c(mapA, str)).a(Long.parseLong((String) map.get("ad_id"))).a(str2 != null ? ad.a(str2) : this.d.getAsList(ee.M)).a(this.d).a();
            arrayList.add(nativeAdImplA);
            this.d.getLogger().d("TaskRenderNativeAd", "Prepared native ad: " + nativeAdImplA.getAdId());
        }
        if (this.a != null) {
            this.a.onNativeAdsLoaded(arrayList);
        }
    }

    private String b(Map<String, String> map, String str) {
        String str2 = map.get("video_start_url");
        if (str2 != null) {
            return str2.replace("{CLCODE}", str);
        }
        return null;
    }

    private String c(Map<String, String> map, String str) {
        String str2 = map.get("video_end_url");
        if (str2 != null) {
            return str2.replace("{CLCODE}", str);
        }
        return null;
    }

    void a(int i) {
        try {
            if (this.a != null) {
                this.a.onNativeAdsFailedToLoad(i);
            }
        } catch (Exception e) {
            this.d.getLogger().e("TaskRenderNativeAd", "Unable to notify listener about failure.", e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b == null || this.b.length() == 0) {
                a(-700);
            } else {
                a(this.b);
            }
        } catch (Exception e) {
            this.d.getLogger().e("TaskRenderNativeAd", "Unable to render widget.", e);
            a(-200);
        }
    }
}
