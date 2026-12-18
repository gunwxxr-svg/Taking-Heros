package com.mopub.common.util;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class DateAndTime {
    protected static DateAndTime instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/DateAndTime;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/DateAndTime;-><clinit>()V");
            safedk_DateAndTime_clinit_3e18b8651b5a1966973fbdeaef26da8e();
            startTimeStats.stopMeasure("Lcom/mopub/common/util/DateAndTime;-><clinit>()V");
        }
    }

    static void safedk_DateAndTime_clinit_3e18b8651b5a1966973fbdeaef26da8e() {
        instance = new DateAndTime();
    }

    @Deprecated
    public static void setInstance(DateAndTime newInstance) {
        instance = newInstance;
    }

    public static TimeZone localTimeZone() {
        return instance.internalLocalTimeZone();
    }

    public static Date now() {
        return instance.internalNow();
    }

    public static String getTimeZoneOffsetString() {
        SimpleDateFormat format = new SimpleDateFormat("Z", Locale.US);
        format.setTimeZone(localTimeZone());
        return format.format(now());
    }

    public TimeZone internalLocalTimeZone() {
        return TimeZone.getDefault();
    }

    public Date internalNow() {
        return new Date();
    }
}
