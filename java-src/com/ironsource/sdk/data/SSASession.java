package com.ironsource.sdk.data;

import android.content.Context;
import com.ironsource.environment.ConnectivityService;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SSASession {
    private String connectivity;
    private long sessionEndTime;
    private long sessionStartTime;
    private SessionType sessionType;
    public final String SESSION_START_TIME = "sessionStartTime";
    public final String SESSION_END_TIME = "sessionEndTime";
    public final String SESSION_TYPE = "sessionType";
    public final String CONNECTIVITY = "connectivity";

    public SSASession(Context context, SessionType type) {
        setSessionStartTime(SDKUtils.getCurrentTimeMillis().longValue());
        setSessionType(type);
        setConnectivity(ConnectivityService.getConnectionType(context));
    }

    public SSASession(JSONObject jsonObj) {
        try {
            jsonObj.get("sessionStartTime");
            jsonObj.get("sessionEndTime");
            jsonObj.get("sessionType");
            jsonObj.get("connectivity");
        } catch (JSONException e) {
        }
    }

    public void endSession() {
        setSessionEndTime(SDKUtils.getCurrentTimeMillis().longValue());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class SessionType {
        private static final /* synthetic */ SessionType[] $VALUES = null;
        public static final SessionType backFromBG = null;
        public static final SessionType launched = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/data/SSASession$SessionType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/data/SSASession$SessionType;-><clinit>()V");
            safedk_SSASession$SessionType_clinit_0fe48a55195cf2b9628489dc30743b9a();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/data/SSASession$SessionType;-><clinit>()V");
        }

        private SessionType(String str, int i) {
            super(str, i);
        }

        public static SessionType valueOf(String name) {
            return (SessionType) Enum.valueOf(SessionType.class, name);
        }

        public static SessionType[] values() {
            return (SessionType[]) $VALUES.clone();
        }

        static void safedk_SSASession$SessionType_clinit_0fe48a55195cf2b9628489dc30743b9a() {
            launched = new SessionType("launched", 0);
            backFromBG = new SessionType("backFromBG", 1);
            $VALUES = new SessionType[]{launched, backFromBG};
        }
    }

    public long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public void setSessionStartTime(long sessionStartTime) {
        this.sessionStartTime = sessionStartTime;
    }

    public long getSessionEndTime() {
        return this.sessionEndTime;
    }

    public void setSessionEndTime(long sessionEndTime) {
        this.sessionEndTime = sessionEndTime;
    }

    public SessionType getSessionType() {
        return this.sessionType;
    }

    public void setSessionType(SessionType sessionType) {
        this.sessionType = sessionType;
    }

    public String getConnectivity() {
        return this.connectivity;
    }

    public void setConnectivity(String connectivity) {
        this.connectivity = connectivity;
    }
}
