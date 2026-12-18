package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonVideoParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class bg {

    @Nullable
    private String aB;

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context bJ;

    @NonNull
    private final ae eC;

    @NonNull
    private final ak fg;

    /* JADX INFO: compiled from: CommonVideoParser.java */
    interface a {
        public static final String HEIGHT = "height";
        public static final String WIDTH = "width";
        public static final String eA = "hasPause";
        public static final String et = "pointP";
        public static final String eu = "point";
        public static final String ev = "allowClose";
        public static final String ew = "allowCloseDelay";
        public static final String fh = "showPlayerControls";
        public static final String fi = "replayActionText";
        public static final String fj = "closeDelayActionText";
        public static final String fk = "closeActionText";
        public static final String fl = "automute";
        public static final String fm = "autoplay";
        public static final String fn = "hasCtaButton";
        public static final String fo = "previewLink";
        public static final String fp = "previewWidth";
        public static final String fq = "previewHeight";
        public static final String fr = "mediafiles";
        public static final String fs = "src";
        public static final String ft = "bitrate";
        public static final String fu = "allowReplay";
        public static final String fv = "allowBackButton";
    }

    @NonNull
    public static bg b(@NonNull ak akVar, @NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        return new bg(akVar, aeVar, bVar, context);
    }

    private bg(@NonNull ak akVar, @NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        this.fg = akVar;
        this.eC = aeVar;
        this.adConfig = bVar;
        this.bJ = context;
    }

    public void a(@NonNull JSONObject jSONObject, @NonNull am amVar) {
        amVar.setCloseActionText(jSONObject.optString(a.fk, amVar.getCloseActionText()));
        amVar.setReplayActionText(jSONObject.optString(a.fi, amVar.getReplayActionText()));
        amVar.setCloseDelayActionText(jSONObject.optString(a.fj, amVar.getCloseDelayActionText()));
        amVar.setAutoMute(jSONObject.optBoolean(a.fl, amVar.isAutoMute()));
        amVar.setShowPlayerControls(jSONObject.optBoolean(a.fh, amVar.isShowPlayerControls()));
        amVar.setAllowClose(jSONObject.optBoolean("allowClose", amVar.isAllowClose()));
        amVar.setAllowReplay(jSONObject.optBoolean(a.fu, amVar.isAllowReplay()));
        amVar.setAllowBackButton(jSONObject.optBoolean(a.fv, amVar.isAllowBackButton()));
        double dOptDouble = jSONObject.optDouble("allowCloseDelay", amVar.getAllowCloseDelay());
        if (dOptDouble >= 0.0d) {
            amVar.setAllowCloseDelay((float) dOptDouble);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0190  */
    public boolean a(@NonNull JSONObject jSONObject, @NonNull aj<VideoData> ajVar, @Nullable am amVar) {
        String closeActionText;
        VideoData videoDataChooseBest;
        VideoData videoDataD;
        be.a(this.fg, this.eC, this.adConfig, this.bJ).a(jSONObject, ajVar, this.fg.getClickArea());
        if ("statistics".equals(ajVar.getType())) {
            return true;
        }
        this.aB = ajVar.getId();
        float duration = ajVar.getDuration();
        if (duration <= 0.0f) {
            f(az.a.dY, "wrong videoBanner duration " + duration);
            return false;
        }
        if (amVar == null) {
            closeActionText = "Close";
        } else {
            closeActionText = amVar.getCloseActionText();
            if (TextUtils.isEmpty(closeActionText)) {
                closeActionText = "Close";
            }
        }
        ajVar.setCloseActionText(jSONObject.optString(a.fk, closeActionText));
        ajVar.setReplayActionText(jSONObject.optString(a.fi, amVar != null ? amVar.getReplayActionText() : am.dd));
        ajVar.setCloseDelayActionText(jSONObject.optString(a.fj, amVar != null ? amVar.getCloseDelayActionText() : am.de));
        ajVar.setAllowReplay(jSONObject.optBoolean(a.fu, amVar != null ? amVar.isAllowReplay() : true));
        ajVar.setAutoMute(jSONObject.optBoolean(a.fl, amVar != null ? amVar.isAutoMute() : false));
        ajVar.setAllowBackButton(jSONObject.optBoolean(a.fv, amVar != null ? amVar.isAllowBackButton() : true));
        ajVar.setAllowClose(jSONObject.optBoolean("allowClose", amVar != null ? amVar.isAllowClose() : true));
        ajVar.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", amVar != null ? amVar.getAllowCloseDelay() : 0.0f));
        ajVar.setShowPlayerControls(amVar != null ? amVar.isShowPlayerControls() : true);
        ajVar.setAutoPlay(jSONObject.optBoolean("autoplay", ajVar.isAutoPlay()));
        ajVar.setHasCtaButton(jSONObject.optBoolean(a.fn, ajVar.isHasCtaButton()));
        ajVar.setAllowPause(jSONObject.optBoolean("hasPause", ajVar.isAllowPause()));
        String strOptString = jSONObject.optString(a.fo);
        if (!TextUtils.isEmpty(strOptString)) {
            ajVar.setPreview(ImageData.newImageData(strOptString, jSONObject.optInt(a.fp), jSONObject.optInt(a.fq)));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(a.fr);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            g.a("mediafiles array is empty");
            f(az.a.dZ, "unable to find mediaFiles in MediaBanner");
            return false;
        }
        a(jSONObject, ajVar);
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (videoDataD = d(jSONObjectOptJSONObject)) != null) {
                arrayList.add(videoDataD);
            }
        }
        if (arrayList.size() <= 0 || (videoDataChooseBest = VideoData.chooseBest(arrayList, this.adConfig.getVideoQuality())) == null) {
            return false;
        }
        ajVar.setMediaData(videoDataChooseBest);
        return true;
    }

    private void a(@NonNull JSONObject jSONObject, @NonNull aj<VideoData> ajVar) {
        b(jSONObject, ajVar);
        Boolean boolJ = this.eC.J();
        if (boolJ != null) {
            ajVar.setAllowClose(boolJ.booleanValue());
        }
        Boolean boolK = this.eC.K();
        if (boolK != null) {
            ajVar.setAllowPause(boolK.booleanValue());
        }
        float allowCloseDelay = this.eC.getAllowCloseDelay();
        if (allowCloseDelay >= 0.0f) {
            ajVar.setAllowCloseDelay(allowCloseDelay);
        }
    }

    private void b(@NonNull JSONObject jSONObject, @NonNull aj<VideoData> ajVar) {
        double d = -1.0d;
        double point = this.eC.getPoint();
        if (point < 0.0d) {
            point = jSONObject.optDouble("point");
        }
        if (Double.isNaN(point)) {
            point = -1.0d;
        } else if (point < 0.0d) {
            f(az.a.dY, "Wrong value " + point + " for point");
        }
        double pointP = this.eC.getPointP();
        if (pointP < 0.0d) {
            pointP = jSONObject.optDouble("pointP");
        }
        if (Double.isNaN(pointP)) {
            pointP = -1.0d;
        } else if (pointP < 0.0d) {
            f(az.a.dY, "Wrong value " + pointP + " for pointP");
        }
        if (point >= 0.0d || pointP >= 0.0d) {
            d = point;
        } else {
            pointP = 50.0d;
        }
        ajVar.setPoint((float) d);
        ajVar.setPointP((float) pointP);
    }

    @Nullable
    private VideoData d(@NonNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString(a.fs);
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        if (!TextUtils.isEmpty(strOptString) && iOptInt > 0 && iOptInt2 > 0) {
            VideoData videoDataNewVideoData = VideoData.newVideoData(strOptString, iOptInt, iOptInt2);
            videoDataNewVideoData.setBitrate(jSONObject.optInt("bitrate"));
            return videoDataNewVideoData;
        }
        f(az.a.dY, "bad mediafile object, src = " + strOptString + ", width = " + iOptInt + ", height = " + iOptInt2);
        return null;
    }

    private void f(String str, String str2) {
        az.y(str).z(str2).h(this.adConfig.getSlotId()).B(this.aB).A(this.eC.getUrl()).e(this.bJ);
    }
}
