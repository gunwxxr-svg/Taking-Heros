package com.integralads.avid.library.inmobi.session.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionType {
    private static final /* synthetic */ SessionType[] $VALUES = null;
    public static final SessionType DISPLAY = null;
    public static final SessionType MANAGED_DISPLAY = null;
    public static final SessionType MANAGED_VIDEO = null;
    public static final SessionType VIDEO = null;
    private final String value;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/session/internal/SessionType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/internal/SessionType;-><clinit>()V");
        safedk_SessionType_clinit_0e5a7d1f4da435bd77bdafee2fcbddc3();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/internal/SessionType;-><clinit>()V");
    }

    public static SessionType valueOf(String str) {
        return (SessionType) Enum.valueOf(SessionType.class, str);
    }

    public static SessionType[] values() {
        return (SessionType[]) $VALUES.clone();
    }

    static void safedk_SessionType_clinit_0e5a7d1f4da435bd77bdafee2fcbddc3() {
        DISPLAY = new SessionType("DISPLAY", 0, "display");
        VIDEO = new SessionType("VIDEO", 1, "video");
        MANAGED_DISPLAY = new SessionType("MANAGED_DISPLAY", 2, "managedDisplay");
        MANAGED_VIDEO = new SessionType("MANAGED_VIDEO", 3, "managedVideo");
        $VALUES = new SessionType[]{DISPLAY, VIDEO, MANAGED_DISPLAY, MANAGED_VIDEO};
    }

    private SessionType(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
