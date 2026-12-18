package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.af;
import com.my.target.ai;
import com.my.target.aj;
import com.my.target.al;
import com.my.target.az;
import com.my.target.bd;
import com.my.target.be;
import com.my.target.bg;
import com.my.target.bj;
import com.my.target.common.models.AudioData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AudioBannerParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    @NonNull
    private final ae F;

    @NonNull
    private final be G;

    @NonNull
    private final com.my.target.b adConfig;

    @NonNull
    private final Context context;

    public static j a(@NonNull al alVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new j(alVar, aeVar, bVar, context);
    }

    private j(@NonNull al alVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.F = aeVar;
        this.adConfig = bVar;
        this.context = context;
        this.G = be.a(alVar, aeVar, bVar, context);
    }

    public final boolean a(@NonNull JSONObject jSONObject, @NonNull aj<AudioData> ajVar) {
        double d;
        this.G.a(jSONObject, ajVar, (af) null);
        if (ajVar.getType().equals("statistics")) {
            return true;
        }
        float fOptDouble = (float) jSONObject.optDouble("duration", 0.0d);
        if (fOptDouble <= 0.0f) {
            a(az.a.dZ, "unable to set duration ".concat(String.valueOf(fOptDouble)), ajVar.getId());
            return false;
        }
        ajVar.setAutoPlay(jSONObject.optBoolean("autoplay", ajVar.isAutoPlay()));
        ajVar.setHasCtaButton(jSONObject.optBoolean(bg.a.fn, ajVar.isHasCtaButton()));
        ajVar.setAdText(jSONObject.optString("adText", ajVar.getAdText()));
        double point = this.F.getPoint();
        if (point < 0.0d) {
            point = jSONObject.optDouble("point");
        }
        if (Double.isNaN(point)) {
            point = -1.0d;
        } else if (point < 0.0d) {
            a(az.a.dY, "Wrong value " + point + " for point", ajVar.getId());
        }
        double pointP = this.F.getPointP();
        if (pointP < 0.0d) {
            pointP = jSONObject.optDouble("pointP");
        }
        if (Double.isNaN(pointP)) {
            pointP = -1.0d;
        } else if (pointP < 0.0d) {
            a(az.a.dY, "Wrong value " + pointP + " for pointP", ajVar.getId());
        }
        if (point >= 0.0d || pointP >= 0.0d) {
            d = point;
        } else {
            d = -1.0d;
            pointP = 50.0d;
        }
        ajVar.setPoint((float) d);
        ajVar.setPointP((float) pointP);
        Boolean boolJ = this.F.J();
        if (boolJ != null) {
            ajVar.setAllowClose(boolJ.booleanValue());
        } else {
            ajVar.setAllowClose(jSONObject.optBoolean("allowClose", ajVar.isAllowClose()));
        }
        Boolean boolL = this.F.L();
        if (boolL != null) {
            ajVar.setAllowSeek(boolL.booleanValue());
        } else {
            ajVar.setAllowSeek(jSONObject.optBoolean(bd.a.ex, ajVar.isAllowSeek()));
        }
        Boolean boolM = this.F.M();
        if (boolM != null) {
            ajVar.setAllowSkip(boolM.booleanValue());
        } else {
            ajVar.setAllowSkip(jSONObject.optBoolean(bd.a.ey, ajVar.isAllowSkip()));
        }
        Boolean boolN = this.F.N();
        if (boolN != null) {
            ajVar.setAllowTrackChange(boolN.booleanValue());
        } else {
            ajVar.setAllowTrackChange(jSONObject.optBoolean(bd.a.ez, ajVar.isAllowTrackChange()));
        }
        Boolean boolK = this.F.K();
        if (boolK != null) {
            ajVar.setAllowPause(boolK.booleanValue());
        } else {
            ajVar.setAllowPause(jSONObject.optBoolean("hasPause", ajVar.isAllowPause()));
        }
        float allowCloseDelay = this.F.getAllowCloseDelay();
        if (allowCloseDelay >= 0.0f) {
            ajVar.setAllowCloseDelay(allowCloseDelay);
        } else {
            ajVar.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", ajVar.getAllowCloseDelay()));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("companionAds");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                String id = ajVar.getId();
                ai aiVarNewBanner = ai.newBanner();
                this.G.a(jSONObjectOptJSONObject, aiVarNewBanner, (af) null);
                if (aiVarNewBanner.getWidth() == 0 || aiVarNewBanner.getHeight() == 0) {
                    a(az.a.dZ, "Unable to add companion banner with width " + aiVarNewBanner.getWidth() + " and height " + aiVarNewBanner.getHeight(), id);
                    aiVarNewBanner = null;
                } else {
                    aiVarNewBanner.setAssetWidth(jSONObjectOptJSONObject.optInt(bj.gz));
                    aiVarNewBanner.setAssetHeight(jSONObjectOptJSONObject.optInt(bj.gA));
                    aiVarNewBanner.setExpandedWidth(jSONObjectOptJSONObject.optInt(bj.gB));
                    aiVarNewBanner.setExpandedHeight(jSONObjectOptJSONObject.optInt(bj.gC));
                    aiVarNewBanner.setStaticResource(jSONObjectOptJSONObject.optString("staticResource"));
                    aiVarNewBanner.setIframeResource(jSONObjectOptJSONObject.optString("iframeResource"));
                    aiVarNewBanner.setHtmlResource(jSONObjectOptJSONObject.optString("htmlResource"));
                    aiVarNewBanner.setApiFramework(jSONObjectOptJSONObject.optString(bj.apiFramework));
                    aiVarNewBanner.setAdSlotID(jSONObjectOptJSONObject.optString(bj.adSlotID));
                    String strOptString = jSONObjectOptJSONObject.optString("required");
                    if (strOptString != null) {
                        if (!bj.gw.equals(strOptString) && !bj.gv.equals(strOptString) && !"none".equals(strOptString)) {
                            a(az.a.dY, "Wrong companion required attribute:".concat(String.valueOf(strOptString)), id);
                        } else {
                            aiVarNewBanner.setRequired(strOptString);
                        }
                    }
                }
                if (aiVarNewBanner != null) {
                    ajVar.addCompanion(aiVarNewBanner);
                }
            }
        }
        return b(jSONObject, ajVar);
    }

    private boolean b(@NonNull JSONObject jSONObject, @NonNull aj<AudioData> ajVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(bg.a.fr);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            com.my.target.g.a("mediafiles array is empty");
            return false;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(bg.a.fs);
                if (!TextUtils.isEmpty(strOptString)) {
                    AudioData audioDataNewAudioData = AudioData.newAudioData(strOptString);
                    audioDataNewAudioData.setBitrate(jSONObjectOptJSONObject.optInt("bitrate"));
                    ajVar.setMediaData(audioDataNewAudioData);
                    return true;
                }
                a(az.a.dY, "bad mediafile object, src = ".concat(String.valueOf(strOptString)), ajVar.getId());
            }
        }
        return false;
    }

    private void a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        az.y(str).z(str2).h(this.adConfig.getSlotId()).B(str3).A(this.F.getUrl()).e(this.context);
    }
}
