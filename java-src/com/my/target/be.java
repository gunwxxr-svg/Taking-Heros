package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonBannerParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class be {

    @Nullable
    private String aB;

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context bJ;

    @NonNull
    private final ak eB;

    @NonNull
    private final ae eC;

    /* JADX INFO: compiled from: CommonBannerParser.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        public static final String CATEGORY = "category";
        public static final String DEEPLINK = "deeplink";
        public static final String DESCRIPTION = "description";
        public static final String DURATION = "duration";
        public static final String HEIGHT = "height";
        public static final String ID = "id";
        public static final String TITLE = "title";
        public static final String TYPE = "type";
        public static final String URL = "url";
        public static final String VALUE = "value";
        public static final String WIDTH = "width";
        public static final String cN = "statistics";
        public static final String eD = "timeout";
        public static final String eE = "trackingLink";
        public static final String eF = "disclaimer";
        public static final String eG = "votes";
        public static final String eH = "rating";
        public static final String eI = "domain";
        public static final String eJ = "subcategory";
        public static final String eK = "urlscheme";
        public static final String eL = "ageRestrictions";
        public static final String eM = "bundle_id";
        public static final String eN = "openInBrowser";
        public static final String eO = "usePlayStoreAction";
        public static final String eP = "directLink";
        public static final String eQ = "navigationType";
        public static final String eR = "ctaText";
        public static final String eS = "iconLink";
        public static final String eT = "iconWidth";
        public static final String eU = "iconHeight";
        public static final String eV = "imageLink";
        public static final String eW = "imageWidth";
        public static final String eX = "imageHeight";
        public static final String eY = "pvalue";
        public static final String eZ = "viewablePercent";
        public static final String eg = "bannerID";
        public static final String fa = "ovv";
        public static final String fb = "source";
        public static final String fc = "clickArea";
        public static final String fd = "extendedClickArea";
    }

    @NonNull
    public static be a(@NonNull ak akVar, @NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        return new be(akVar, aeVar, bVar, context);
    }

    @Nullable
    public static String g(@NonNull String str, @NonNull String str2) {
        StringBuilder sb = new StringBuilder(str2);
        if (sb.length() > 0) {
            Matcher matcher = Pattern.compile("<script\\s+[^>]*\\bsrc\\s*=\\s*(\\\\?[\\\"\\'])mraid\\.js\\1[^>]*>\\s*<\\/script>\\n*", 2).matcher(str2);
            if (matcher.find()) {
                int iStart = matcher.start();
                sb.delete(iStart, matcher.end());
                sb.insert(iStart, "<script src=\"" + str + "\"></script>");
                return sb.toString();
            }
        }
        return null;
    }

    private be(@NonNull ak akVar, @NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        this.eB = akVar;
        this.eC = aeVar;
        this.adConfig = bVar;
        this.bJ = context;
    }

    public void a(@NonNull JSONObject jSONObject, @NonNull ah ahVar, @Nullable af afVar) {
        this.aB = jSONObject.optString("id");
        if (TextUtils.isEmpty(this.aB)) {
            this.aB = jSONObject.optString(a.eg, ahVar.getId());
        }
        ahVar.setId(this.aB);
        String strOptString = jSONObject.optString("type");
        if (!TextUtils.isEmpty(strOptString)) {
            ahVar.setType(strOptString);
        }
        ahVar.setTimeout(jSONObject.optInt(a.eD, ahVar.getTimeout()));
        ahVar.setWidth(jSONObject.optInt("width", ahVar.getWidth()));
        ahVar.setHeight(jSONObject.optInt("height", ahVar.getHeight()));
        String strOptString2 = jSONObject.optString(a.eL);
        if (!TextUtils.isEmpty(strOptString2)) {
            ahVar.setAgeRestrictions(strOptString2);
        }
        String strOptString3 = jSONObject.optString("deeplink");
        if (!TextUtils.isEmpty(strOptString3)) {
            ahVar.setDeeplink(strOptString3);
        }
        String strOptString4 = jSONObject.optString(a.eE);
        if (!TextUtils.isEmpty(strOptString4)) {
            ahVar.setTrackingLink(strOptString4);
        }
        String strOptString5 = jSONObject.optString("bundle_id");
        if (!TextUtils.isEmpty(strOptString5)) {
            ahVar.setBundleId(strOptString5);
        }
        String strOptString6 = jSONObject.optString(a.eK);
        if (!TextUtils.isEmpty(strOptString6)) {
            ahVar.setUrlscheme(strOptString6);
        }
        ahVar.setOpenInBrowser(jSONObject.optBoolean(a.eN, ahVar.isOpenInBrowser()));
        ahVar.setUsePlayStoreAction(jSONObject.optBoolean(a.eO, ahVar.isUsePlayStoreAction()));
        ahVar.setDirectLink(jSONObject.optBoolean(a.eP, ahVar.isDirectLink()));
        String strOptString7 = jSONObject.optString(a.eQ);
        if (!TextUtils.isEmpty(strOptString7)) {
            if ("deeplink".equals(strOptString7)) {
                ahVar.setNavigationType("store");
            } else {
                ahVar.setNavigationType(strOptString7);
            }
        }
        String strOptString8 = jSONObject.optString("title");
        if (!TextUtils.isEmpty(strOptString8)) {
            ahVar.setTitle(strOptString8);
        }
        String strOptString9 = jSONObject.optString("description");
        if (!TextUtils.isEmpty(strOptString9)) {
            ahVar.setDescription(strOptString9);
        }
        String strOptString10 = jSONObject.optString(a.eF);
        if (!TextUtils.isEmpty(strOptString10)) {
            ahVar.setDisclaimer(strOptString10);
        }
        ahVar.setVotes(jSONObject.optInt(a.eG, ahVar.getVotes()));
        String strOptString11 = jSONObject.optString(a.CATEGORY);
        if (!TextUtils.isEmpty(strOptString11)) {
            ahVar.setCategory(strOptString11);
        }
        String strOptString12 = jSONObject.optString(a.eJ);
        if (!TextUtils.isEmpty(strOptString12)) {
            ahVar.setSubCategory(strOptString12);
        }
        String strOptString13 = jSONObject.optString("domain");
        if (!TextUtils.isEmpty(strOptString13)) {
            ahVar.setDomain(strOptString13);
        }
        ahVar.setDuration((float) jSONObject.optDouble("duration", ahVar.getDuration()));
        ahVar.setAdvertisingLabel(this.eB.getAdvertisingLabel());
        if (jSONObject.has("rating")) {
            float fOptDouble = (float) jSONObject.optDouble("rating", -1.0d);
            if (fOptDouble <= 5.0d && fOptDouble >= 0.0d) {
                ahVar.setRating(fOptDouble);
            } else {
                f(az.a.dY, "unable to parse rating " + fOptDouble);
            }
        }
        ahVar.setCtaText(jSONObject.optString(a.eR, ahVar.getCtaText()));
        String strOptString14 = jSONObject.optString(a.eS);
        int iOptInt = jSONObject.optInt(a.eT);
        int iOptInt2 = jSONObject.optInt(a.eU);
        if (!TextUtils.isEmpty(strOptString14)) {
            ahVar.setIcon(ImageData.newImageData(strOptString14, iOptInt, iOptInt2));
        }
        String strOptString15 = jSONObject.optString(a.eV);
        int iOptInt3 = jSONObject.optInt(a.eW);
        int iOptInt4 = jSONObject.optInt(a.eX);
        if (!TextUtils.isEmpty(strOptString15)) {
            ahVar.setImage(ImageData.newImageData(strOptString15, iOptInt3, iOptInt4));
        }
        if (afVar == null) {
            afVar = this.eB.getClickArea();
        }
        if (jSONObject.has("clickArea")) {
            int iOptInt5 = jSONObject.optInt("clickArea");
            if (iOptInt5 <= 0) {
                f(az.a.dY, "Bad ClickArea mask " + iOptInt5);
                ahVar.setClickArea(afVar);
            } else {
                ahVar.setClickArea(af.d(iOptInt5));
            }
        } else {
            ahVar.setClickArea(afVar);
        }
        a(ahVar, jSONObject);
    }

    public boolean a(@NonNull String str, @NonNull JSONObject jSONObject) {
        jSONObject.remove("source");
        try {
            jSONObject.put("source", str);
            return true;
        } catch (JSONException e) {
            f(az.a.ea, "Unable to re-encode source of html banner");
            return false;
        }
    }

    private void a(@NonNull ah ahVar, @NonNull JSONObject jSONObject) {
        int length;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("statistics");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString("type");
                String strOptString2 = jSONObjectOptJSONObject.optString("url");
                if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                    f(az.a.dZ, "failed to parse stat " + jSONObjectOptJSONObject.toString());
                    return;
                }
                ar statHolder = ahVar.getStatHolder();
                float duration = ahVar.getDuration();
                switch (strOptString) {
                    case "playheadReachedValue":
                        ap apVarA = a(jSONObjectOptJSONObject, strOptString2, duration);
                        if (apVarA != null) {
                            statHolder.a(apVarA);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "playheadViewabilityValue":
                        a(jSONObjectOptJSONObject, strOptString2, duration, statHolder);
                        break;
                    default:
                        statHolder.c(strOptString, strOptString2);
                        break;
                }
            }
        }
    }

    private void a(@NonNull JSONObject jSONObject, @NonNull String str, float f, @NonNull ar arVar) {
        int iOptInt = jSONObject.optInt(a.eZ, -1);
        if (iOptInt < 0 || iOptInt > 100) {
            f(az.a.dY, "failed to parse viewAbilityStat " + jSONObject.toString());
            return;
        }
        if (jSONObject.has(a.fa)) {
            ao aoVarU = ao.u(str);
            aoVarU.g(iOptInt);
            aoVarU.f(jSONObject.optBoolean(a.fa, false));
            if (jSONObject.has(a.eY)) {
                float fOptDouble = (float) jSONObject.optDouble(a.eY, aoVarU.aa());
                if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                    aoVarU.c((fOptDouble * f) / 100.0f);
                    arVar.a(aoVarU);
                    return;
                }
            }
            if (jSONObject.has("value")) {
                float fOptDouble2 = (float) jSONObject.optDouble("value", aoVarU.Z());
                if (fOptDouble2 >= 0.0f) {
                    aoVarU.c(fOptDouble2);
                    arVar.a(aoVarU);
                    return;
                }
            }
        } else if (jSONObject.has("duration")) {
            an anVarT = an.t(str);
            anVarT.g(iOptInt);
            float fOptDouble3 = (float) jSONObject.optDouble("duration", anVarT.getDuration());
            if (fOptDouble3 >= 0.0f) {
                anVarT.setDuration(fOptDouble3);
                arVar.a(anVarT);
                return;
            }
        }
        f(az.a.dY, "failed to parse viewAbilityStat " + jSONObject.toString());
    }

    @Nullable
    private ap a(@NonNull JSONObject jSONObject, @NonNull String str, float f) {
        ap apVarV = ap.v(str);
        if (jSONObject.has(a.eY)) {
            float fOptDouble = (float) jSONObject.optDouble(a.eY, apVarV.aa());
            if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                apVarV.c((fOptDouble * f) / 100.0f);
                g.a("");
                return apVarV;
            }
        }
        if (jSONObject.has("value")) {
            float fOptDouble2 = (float) jSONObject.optDouble("value", apVarV.Z());
            if (fOptDouble2 >= 0.0f) {
                apVarV.c(fOptDouble2);
                return apVarV;
            }
        }
        return null;
    }

    private void f(@NonNull String str, @NonNull String str2) {
        az.y(str).z(str2).h(this.adConfig.getSlotId()).B(this.aB).A(this.eC.getUrl()).e(this.bJ);
    }
}
