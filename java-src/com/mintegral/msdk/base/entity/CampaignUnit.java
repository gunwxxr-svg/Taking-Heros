package com.mintegral.msdk.base.entity;

import android.os.Build;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.MTGConfiguration;
import com.mintegral.msdk.system.NoProGuard;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CampaignUnit implements NoProGuard, Serializable {
    public static final String JSON_KEY_ADS = "ads";
    public static final String JSON_KEY_AD_TYPE = "ad_type";
    public static final String JSON_KEY_CSP = "csp";
    public static final String JSON_KEY_DO = "do";
    public static final String JSON_KEY_END_SCREEN_URL = "end_screen_url";
    public static final String JSON_KEY_FRAME_ADS = "frames";
    public static final String JSON_KEY_HTML_URL = "html_url";
    public static final String JSON_KEY_JM_DO = "jm_do";
    public static final String JSON_KEY_ONLY_IMPRESSION_URL = "only_impression_url";
    public static final String JSON_KEY_PARENT_SESSION_ID = "parent_session_id";
    public static final String JSON_KEY_RKS = "rks";
    public static final String JSON_KEY_SESSION_ID = "session_id";
    public static final String JSON_KEY_SH = "sh";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_UNIT_SIZE = "unit_size";
    private static final String TAG = null;
    private static final long serialVersionUID = 1;
    private int adType;
    public ArrayList<CampaignEx> ads;
    private StringBuffer cParams = new StringBuffer();
    private String csp;
    private String domain;
    private String htmlUrl;
    private int jmDo;
    private List<Frame> listFrames;
    private String onlyImpressionUrl;
    private String parentSessionId;
    private HashMap<String, String> rks;
    private String sessionId;
    private String sh;
    private int template;
    private String unitSize;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/entity/CampaignUnit;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/CampaignUnit;-><clinit>()V");
            safedk_CampaignUnit_clinit_e45d958a5074ae84f8f24a19f432968b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/CampaignUnit;-><clinit>()V");
        }
    }

    static void safedk_CampaignUnit_clinit_e45d958a5074ae84f8f24a19f432968b() {
        TAG = CampaignUnit.class.getSimpleName();
    }

    public HashMap<String, String> getRks() {
        return this.rks;
    }

    public void setRks(HashMap<String, String> map) {
        this.rks = map;
    }

    public String getCsp() {
        return this.csp;
    }

    public void setCsp(String str) {
        this.csp = str;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public String getSh() {
        return this.sh;
    }

    public void setSh(String str) {
        this.sh = str;
    }

    public int getJmDo() {
        return this.jmDo;
    }

    public void setJmDo(int i) {
        this.jmDo = i;
    }

    public List<Frame> getListFrames() {
        return this.listFrames;
    }

    public void setListFrames(List<Frame> list) {
        this.listFrames = list;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    public void setParentSessionId(String str) {
        this.parentSessionId = str;
    }

    public int getAdType() {
        return this.adType;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public String getUnitSize() {
        return this.unitSize;
    }

    public void setUnitSize(String str) {
        this.unitSize = str;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public void setHtmlUrl(String str) {
        this.htmlUrl = str;
    }

    public String getOnlyImpressionUrl() {
        return this.onlyImpressionUrl;
    }

    public void setOnlyImpressionUrl(String str) {
        this.onlyImpressionUrl = str;
    }

    public ArrayList<CampaignEx> getAds() {
        return this.ads;
    }

    public void setAds(ArrayList<CampaignEx> arrayList) {
        this.ads = arrayList;
    }

    public int getTemplate() {
        return this.template;
    }

    public void setTemplate(int i) {
        this.template = i;
    }

    private Object nullToEmpty(Object obj) {
        return obj == null ? "" : obj;
    }

    public String assembCParams() {
        if (this.cParams != null && this.cParams.length() > 0) {
            return this.cParams.toString();
        }
        try {
            String strK = com.mintegral.msdk.base.utils.c.k();
            com.mintegral.msdk.base.controller.a.d().i();
            String strB = com.mintegral.msdk.base.utils.c.b();
            com.mintegral.msdk.base.controller.a.d().i();
            String strA = com.mintegral.msdk.base.utils.c.a();
            String strValueOf = "";
            String str = "";
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                strValueOf = String.valueOf(com.mintegral.msdk.base.utils.c.n(com.mintegral.msdk.base.controller.a.d().i()));
                str = com.mintegral.msdk.base.utils.c.j(com.mintegral.msdk.base.controller.a.d().i()) + "x" + com.mintegral.msdk.base.utils.c.k(com.mintegral.msdk.base.controller.a.d().i());
            }
            this.cParams = this.cParams.append(getAdType()).append("|").append(nullToEmpty("1")).append("|").append(nullToEmpty(Build.VERSION.RELEASE)).append("|").append(nullToEmpty(MTGConfiguration.SDK_VERSION)).append("|").append(nullToEmpty(com.mintegral.msdk.base.utils.c.c())).append("|").append(nullToEmpty(str)).append("|").append(nullToEmpty(Integer.valueOf(com.mintegral.msdk.base.utils.c.f(com.mintegral.msdk.base.controller.a.d().i())))).append("|").append(nullToEmpty(com.mintegral.msdk.base.utils.c.e(com.mintegral.msdk.base.controller.a.d().i()))).append("|").append(nullToEmpty(strValueOf)).append("|").append(nullToEmpty(strA)).append(nullToEmpty(strB)).append("|").append(nullToEmpty(com.mintegral.msdk.base.utils.c.b(com.mintegral.msdk.base.controller.a.d().i()))).append("|").append(nullToEmpty(com.mintegral.msdk.base.utils.c.g(com.mintegral.msdk.base.controller.a.d().i()))).append("|").append(nullToEmpty(com.mintegral.msdk.base.utils.c.c(com.mintegral.msdk.base.controller.a.d().i()))).append("|").append(nullToEmpty(strK)).append("|").append(nullToEmpty("")).append("|").append(nullToEmpty(com.mintegral.msdk.base.utils.c.e())).append("|").append(nullToEmpty(""));
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c(TAG, th.getMessage(), th);
        }
        return this.cParams.toString();
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        if (jSONObject == null) {
            return null;
        }
        try {
            campaignUnit = new CampaignUnit();
            try {
                String strOptString = jSONObject.optString(JSON_KEY_RKS);
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap<String, String> map = new HashMap<>();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.optString(next));
                    }
                    campaignUnit.setRks(map);
                }
                campaignUnit.setSessionId(jSONObject.optString("session_id"));
                campaignUnit.setParentSessionId(jSONObject.optString("parent_session_id"));
                campaignUnit.setAdType(jSONObject.optInt("ad_type"));
                campaignUnit.setUnitSize(jSONObject.optString("unit_size"));
                campaignUnit.setHtmlUrl(jSONObject.optString("html_url"));
                campaignUnit.setOnlyImpressionUrl(jSONObject.optString("only_impression_url"));
                campaignUnit.setTemplate(jSONObject.optInt("template"));
                campaignUnit.setJmDo(jSONObject.optInt(JSON_KEY_JM_DO));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(JSON_KEY_ADS);
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("frames");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(JSON_KEY_ADS);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            arrayList2.add(CampaignEx.parseCampaign(jSONArray.optJSONObject(i2), jSONObject.optString("only_impression_url"), jSONObject.optString("html_url"), jSONObject.optString("end_screen_url"), false, campaignUnit));
                        }
                        Frame frame = new Frame();
                        frame.setParentSessionId(jSONObject.optString("parent_session_id"));
                        frame.setSessionId(jSONObject.optString("session_id"));
                        frame.setCampaigns(arrayList2);
                        frame.setTemplate(jSONObjectOptJSONObject.optInt("template"));
                        arrayList.add(frame);
                    }
                    campaignUnit.setListFrames(arrayList);
                    return campaignUnit;
                }
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList<CampaignEx> arrayList3 = new ArrayList<>();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        arrayList3.add(CampaignEx.parseCampaign(jSONArrayOptJSONArray.optJSONObject(i3), jSONObject.optString("only_impression_url"), jSONObject.optString("html_url"), jSONObject.optString("end_screen_url"), false, campaignUnit));
                    }
                    campaignUnit.setAds(arrayList3);
                    return campaignUnit;
                }
                return campaignUnit;
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(TAG, "parse campaign unit exception");
                return campaignUnit;
            }
        } catch (Exception e2) {
            campaignUnit = null;
        }
    }
}
