package com.google.ads.interactivemedia.v3.impl.data;

import android.util.Log;
import com.google.obf.kg;
import com.google.obf.ki;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    public double adBreakDuration;
    public String adBreakTime;
    public List<Float> adCuePoints;
    public b adData;
    public int adPosition;
    public long adTimeUpdateMs;
    public String adUiStyle;
    public double bufferedTime;
    public String clickThroughUrl;
    public Map<String, CompanionData> companions;
    public List<j> cuepoints;
    public double currentTime;
    public double duration;
    public int errorCode;
    public String errorMessage;
    public String eventId;
    public String innerError;
    public SortedSet<Float> internalCuePoints;
    public String ln;
    public a logData;
    public String m;
    public String minutes;
    public boolean monitorAppLifecycle;
    public String n;
    public String queryId;
    public String seconds;
    public String streamId;
    public String streamUrl;
    public List<HashMap<String, String>> subtitles;
    public int totalAds;
    public String translation;
    public String vastEvent;
    public String videoUrl;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        public int errorCode;
        public String errorMessage;
        public String innerError;
        public String type;

        public Map<String, String> constructMap() {
            HashMap map = new HashMap();
            map.put("type", this.type);
            map.put(IronSourceConstants.ERROR_CODE_KEY, String.valueOf(this.errorCode));
            map.put("errorMessage", this.errorMessage);
            if (this.innerError != null) {
                map.put("innerError", this.innerError);
            }
            return map;
        }

        public String toString() {
            return String.format("Log[type=%s, errorCode=%s, errorMessage=%s, innerError=%s]", this.type, Integer.valueOf(this.errorCode), this.errorMessage, this.innerError);
        }
    }

    public boolean equals(Object obj) {
        return kg.a(this, obj, new String[0]);
    }

    public int hashCode() {
        return ki.a(this, new String[0]);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("JavaScriptMsgData[");
        for (Field field : l.class.getFields()) {
            try {
                Object obj = field.get(this);
                sb.append(field.getName()).append(":");
                sb.append(obj).append(",");
            } catch (IllegalAccessException e) {
                Log.e("IMASDK", "IllegalAccessException occurred", e);
            } catch (IllegalArgumentException e2) {
                Log.e("IMASDK", "IllegalArgumentException occurred", e2);
            }
        }
        return sb.append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
