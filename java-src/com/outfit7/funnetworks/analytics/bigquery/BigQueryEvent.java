package com.outfit7.funnetworks.analytics.bigquery;

import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.SimpleTimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BigQueryEvent {
    public String data;
    public Long sequenceNumber;

    public BigQueryEvent(String data) {
        this.data = data;
    }

    public BigQueryEvent(Long sequenceNumber, String data) {
        this.sequenceNumber = sequenceNumber;
        this.data = data;
    }

    public String getGroupID() {
        try {
            return new JSONObject(this.data).getString("gid");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return "BigQueryEvent [ sequenceNumber = " + this.sequenceNumber + ", data = '" + this.data + "' ]";
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {
        private static final String REWARDED_PUSH_REQUEST = "rewardedPushRequest";
        private static final String TAG = "BigQueryEvent.Builder";
        private JSONObject data;

        /* JADX INFO: loaded from: classes4.dex */
        public interface ParamKeys {
            public static final String APV = "appVersion";
            public static final String DATA = "data";
            public static final String EID = "eid";
            public static final String GID = "gid";
            public static final String JB = "jb";
            public static final String P1 = "p1";
            public static final String P2 = "p2";
            public static final String P3 = "p3";
            public static final String P4 = "p4";
            public static final String P5 = "p5";
            public static final String RES = "res";
            public static final String RID = "reportingId";
            public static final String RP = "rp";
            public static final String RTS = "rts";
            public static final String RTZO = "rtzo";
            public static final String SEQ_NUM = "seqNum";
            public static final String SID = "sid";
            public static final String WIFI = "wifi";
        }

        public static Builder createBuilder(String groupId, String eventId) {
            return new Builder(groupId, eventId);
        }

        public Builder(String groupId, String eventId) {
            Preconditions.checkNotNull(groupId);
            Preconditions.checkNotNull(eventId);
            this.data = new JSONObject();
            setParam("gid", groupId);
            setParam("eid", eventId);
        }

        public BigQueryEvent build(Context context) {
            int wifi;
            SharedPreferences preferences = Util.getAppSharedPreferences(context);
            if (!Util.isOnline(context)) {
                wifi = 0;
            } else if (!Util.isWifi(context)) {
                wifi = 1;
            } else {
                wifi = 2;
            }
            boolean jb = Util.isPhoneRooted();
            boolean rp = preferences.getString("rewardedPushRequest", "false").equals("true");
            long rts = System.currentTimeMillis();
            int rtzo = SimpleTimeZone.getDefault().getOffset(System.currentTimeMillis());
            String apv = FunNetworks.getVersion();
            String rid = Util.getReportingID(context);
            long sid = Util.getSessionNumber(context);
            try {
                this.data.put("wifi", wifi);
                this.data.put("jb", jb);
                this.data.put("rp", rp);
                this.data.put("rts", rts);
                this.data.put("appVersion", apv);
                this.data.put("reportingId", rid);
                this.data.put("rtzo", rtzo);
                this.data.put(ParamKeys.SID, sid);
                return new BigQueryEvent(this.data.toString());
            } catch (JSONException e) {
                Logger.error(TAG, e.getMessage(), (Throwable) e);
                throw new RuntimeException(e);
            }
        }

        private Builder setParam(String param, Object value) {
            Preconditions.checkNotNull(param, "BQ event param must not null!");
            Preconditions.checkArgument(!param.trim().isEmpty(), "BQ event param must not be empty!");
            try {
                this.data.put(param, value);
                return this;
            } catch (JSONException e) {
                Logger.warning(TAG, "Can't put param: '%s' with value: %s", param, value, e);
                throw new RuntimeException(e);
            }
        }

        public Builder setElapsedTime(Long value) {
            return setParam("res", value);
        }

        public Builder setP1(String value) {
            return setParam("p1", value);
        }

        public Builder setP2(String value) {
            return setParam("p2", value);
        }

        public Builder setP3(Long value) {
            return setParam("p3", value);
        }

        public Builder setP4(Long value) {
            return setParam("p4", value);
        }

        public Builder setP5(String value) {
            return setParam("p5", value);
        }

        public Builder setCustomData(String value) {
            return setParam("data", value);
        }
    }
}
