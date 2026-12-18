package com.inmobi.commons.core.configs;

import com.applovin.sdk.AppLovinEventTypes;
import com.inmobi.commons.core.network.NetworkError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class ConfigNetworkResponse {
    private static final String b = null;
    Map<String, ConfigResponse> a = new HashMap();
    private Map<String, a> c;
    private com.inmobi.commons.core.network.d d;
    private d e;
    private long f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/configs/ConfigNetworkResponse;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/configs/ConfigNetworkResponse;-><clinit>()V");
            safedk_ConfigNetworkResponse_clinit_d6a2a48196e92900469f6442a237baba();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/configs/ConfigNetworkResponse;-><clinit>()V");
        }
    }

    static void safedk_ConfigNetworkResponse_clinit_d6a2a48196e92900469f6442a237baba() {
        b = ConfigNetworkResponse.class.getName();
    }

    ConfigNetworkResponse(Map<String, a> map, com.inmobi.commons.core.network.d dVar, long j) {
        this.c = map;
        this.d = dVar;
        this.f = j;
        c();
    }

    private void c() {
        if (!this.d.a()) {
            try {
                JSONObject jSONObject = new JSONObject(this.d.b());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (this.c.get(next) != null) {
                        this.a.put(next, new ConfigResponse(jSONObject2, this.c.get(next)));
                    }
                }
                return;
            } catch (JSONException e) {
                this.e = new d(2, e.getLocalizedMessage());
                new StringBuilder("Error code:").append(this.e.a).append(" Error message:").append(this.e.b);
                try {
                    HashMap map = new HashMap();
                    map.put("name", a(this.c));
                    map.put(IronSourceConstants.ERROR_CODE_KEY, "ParsingError");
                    map.put("reason", e.getLocalizedMessage());
                    map.put(NetworkStatsEvent.b, Long.valueOf(this.f));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a("root", "InvalidConfig", map);
                    return;
                } catch (Exception e2) {
                    new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
                    return;
                }
            }
        }
        for (Map.Entry<String, a> entry : this.c.entrySet()) {
            ConfigResponse configResponse = new ConfigResponse(null, entry.getValue());
            configResponse.c = new d(0, "Network error in fetching config.");
            this.a.put(entry.getKey(), configResponse);
        }
        this.e = new d(0, this.d.b.b);
        new StringBuilder("Error code:").append(this.e.a).append(" Error message:").append(this.e.b);
        try {
            HashMap map2 = new HashMap();
            map2.put("name", a(this.c));
            map2.put(IronSourceConstants.ERROR_CODE_KEY, String.valueOf(this.d.b.a.getValue()));
            map2.put("reason", this.d.b.b);
            map2.put(NetworkStatsEvent.b, Long.valueOf(this.f));
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a("root", "InvalidConfig", map2);
        } catch (Exception e3) {
            new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
        }
    }

    public final boolean a() {
        if (this.d != null && this.d.b != null) {
            if (this.d.b.a == NetworkError.ErrorCode.BAD_REQUEST) {
                return true;
            }
            int value = this.d.b.a.getValue();
            if (500 <= value && value < 600) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ConfigResponse {
        ConfigResponseStatus a;
        a b;
        d c;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes4.dex */
        public static final class ConfigResponseStatus {
            private static final /* synthetic */ ConfigResponseStatus[] $VALUES = null;
            public static final ConfigResponseStatus INTERNAL_ERROR = null;
            public static final ConfigResponseStatus NOT_MODIFIED = null;
            public static final ConfigResponseStatus PRODUCT_NOT_FOUND = null;
            public static final ConfigResponseStatus SUCCESS = null;
            public static final ConfigResponseStatus UNKNOWN = null;
            private int a;

            static {
                Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/configs/ConfigNetworkResponse$ConfigResponse$ConfigResponseStatus;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/configs/ConfigNetworkResponse$ConfigResponse$ConfigResponseStatus;-><clinit>()V");
                safedk_ConfigNetworkResponse$ConfigResponse$ConfigResponseStatus_clinit_42b5fbd1102c89032301329dc801b428();
                startTimeStats.stopMeasure("Lcom/inmobi/commons/core/configs/ConfigNetworkResponse$ConfigResponse$ConfigResponseStatus;-><clinit>()V");
            }

            public static ConfigResponseStatus valueOf(String str) {
                return (ConfigResponseStatus) Enum.valueOf(ConfigResponseStatus.class, str);
            }

            public static ConfigResponseStatus[] values() {
                return (ConfigResponseStatus[]) $VALUES.clone();
            }

            static void safedk_ConfigNetworkResponse$ConfigResponse$ConfigResponseStatus_clinit_42b5fbd1102c89032301329dc801b428() {
                SUCCESS = new ConfigResponseStatus("SUCCESS", 0, 200);
                NOT_MODIFIED = new ConfigResponseStatus("NOT_MODIFIED", 1, 304);
                PRODUCT_NOT_FOUND = new ConfigResponseStatus("PRODUCT_NOT_FOUND", 2, 404);
                INTERNAL_ERROR = new ConfigResponseStatus("INTERNAL_ERROR", 3, 500);
                UNKNOWN = new ConfigResponseStatus("UNKNOWN", 4, -1);
                $VALUES = new ConfigResponseStatus[]{SUCCESS, NOT_MODIFIED, PRODUCT_NOT_FOUND, INTERNAL_ERROR, UNKNOWN};
            }

            private ConfigResponseStatus(String str, int i, int i2) {
                super(str, i);
                this.a = i2;
            }

            public final int getValue() {
                return this.a;
            }

            public static ConfigResponseStatus fromValue(int i) {
                for (ConfigResponseStatus configResponseStatus : values()) {
                    if (configResponseStatus.a == i) {
                        return configResponseStatus;
                    }
                }
                return UNKNOWN;
            }
        }

        public ConfigResponse(JSONObject jSONObject, a aVar) {
            this.b = aVar;
            if (jSONObject != null) {
                try {
                    this.a = ConfigResponseStatus.fromValue(jSONObject.getInt("status"));
                    if (this.a == ConfigResponseStatus.SUCCESS) {
                        this.b.a(jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT));
                        if (!this.b.c()) {
                            this.c = new d(2, "The received config has failed validation.");
                            String unused = ConfigNetworkResponse.b;
                            new StringBuilder("Config type:").append(this.b.a()).append(" Error code:").append(this.c.a).append(" Error message:").append(this.c.b);
                        }
                    } else if (this.a == ConfigResponseStatus.NOT_MODIFIED) {
                        String unused2 = ConfigNetworkResponse.b;
                        new StringBuilder("Config type:").append(this.b.a()).append(" Config not modified");
                    } else {
                        this.c = new d(1, this.a.toString());
                        String unused3 = ConfigNetworkResponse.b;
                        new StringBuilder("Config type:").append(this.b.a()).append(" Error code:").append(this.c.a).append(" Error message:").append(this.c.b);
                    }
                } catch (JSONException e) {
                    this.c = new d(2, e.getLocalizedMessage());
                    String unused4 = ConfigNetworkResponse.b;
                    new StringBuilder("Config type:").append(this.b.a()).append(" Error code:").append(this.c.a).append(" Error message:").append(this.c.b);
                }
            }
        }

        public final boolean a() {
            return this.c != null;
        }
    }

    private static String a(Map<String, a> map) {
        String str = "";
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            String str2 = str;
            if (it.hasNext()) {
                str = str2 + it.next() + ",";
            } else {
                return str2.substring(0, str2.length() - 1);
            }
        }
    }
}
