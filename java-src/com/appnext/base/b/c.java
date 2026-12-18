package com.appnext.base.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static final String PACKAGE_NAME = "com.appnext.sdk";
    public static final String jA = "com.appnext.sdk.ACTIVITIES_BROADCAST_ACTION";
    public static final String jB = "com.appnext.sdk.ACTIVITIES_EXTRA";
    public static final String jC = "data";
    public static final String jD = "action";
    public static final String jE = "before_time_remove_data";
    public static final String jF = "type";
    public static final String jG = "service_key";
    public static final String jH = "isAidDisabled";
    public static final int jI = 6;
    public static final int jJ = 70;
    public static final int jK = 50;
    public static final int jL = 25;
    public static final int jM = 100;
    public static final String jN = "wpul_driving_state_dmstat";
    public static final int jO = 150;
    public static final String jP = "aidForSend";
    public static final String jc = "4.6.9";
    public static final String jd = "config.json";
    public static final String je = "plist.json";
    public static final String jf = "/data/appnext/";
    public static final String jg = "videos/";
    public static final String jh = ".tmp";
    public static final String ji = "http://cdn.appnext.com/tools/services/4.6.9/config.json";
    public static final String jj = "http://cdn.appnext.com/tools/services/4.6.9/plist.json";
    public static final int jk = 1024;
    public static final long jl = 1048576;
    public static final int jm = 15000;
    public static final String jn = "config_data_obj";
    public static final String jo = "second";
    public static final String jp = "minute";
    public static final String jq = "hour";
    public static final String jr = "day";
    public static final String js = "month";
    public static final String jt = "monitoring";
    public static final String ju = "time";
    public static final String jv = "once";
    public static final String jw = "interval";
    public static final String jx = "on";
    public static final String jy = "off";
    public static final String jz = "com.appnext.sdk.DETECTED_ACTIVITIES";
    public static final long serialVersionUID = 3596288679259847957L;

    public static final String cv() {
        return com.appnext.core.k.lZ;
    }

    public static final String cw() {
        return com.appnext.core.k.ma;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES = null;
        public static final a ArrayList = null;
        public static final a Boolean = null;
        public static final a Double = null;
        public static final a HashMap = null;
        public static final a Integer = null;
        public static final a JSONArray = null;
        public static final a JSONObject = null;
        public static final a Long = null;
        public static final a Set = null;
        public static final a String = null;
        private String mDataType;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/c$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/c$a;-><clinit>()V");
            safedk_c$a_clinit_7fa04027af4168ebadabfa961028b67d();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/c$a;-><clinit>()V");
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        static void safedk_c$a_clinit_7fa04027af4168ebadabfa961028b67d() {
            String = new a("String", 0, "String");
            Long = new a("Long", 1, "Long");
            Double = new a("Double", 2, "Double");
            Integer = new a("Integer", 3, "Integer");
            HashMap = new a("HashMap", 4, "HashMap");
            ArrayList = new a("ArrayList", 5, "ArrayList");
            Boolean = new a("Boolean", 6, "Boolean");
            JSONArray = new a("JSONArray", 7, "JSONArray");
            JSONObject = new a("JSONObject", 8, "JSONObject");
            Set = new a("Set", 9, "Set");
            $VALUES = new a[]{String, Long, Double, Integer, HashMap, ArrayList, Boolean, JSONArray, JSONObject, Set};
        }

        private a(String str, int i, String str2) {
            super(str, i);
            this.mDataType = str2;
        }

        public String getType() {
            return this.mDataType;
        }
    }
}
