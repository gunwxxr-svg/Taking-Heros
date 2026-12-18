package com.integralads.avid.library.adcolony.session.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionType {
    public static final SessionType DISPLAY = null;
    public static final SessionType MANAGED_DISPLAY = null;
    public static final SessionType MANAGED_VIDEO = null;
    public static final SessionType VIDEO = null;
    private static final /* synthetic */ SessionType[] b = null;
    private final String a;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/session/internal/SessionType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/internal/SessionType;-><clinit>()V");
        safedk_SessionType_clinit_f38a0679d05af88ada9119ef15ec11f9();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/internal/SessionType;-><clinit>()V");
    }

    public static SessionType valueOf(String name) {
        return (SessionType) Enum.valueOf(SessionType.class, name);
    }

    public static SessionType[] values() {
        return (SessionType[]) b.clone();
    }

    static void safedk_SessionType_clinit_f38a0679d05af88ada9119ef15ec11f9() {
        DISPLAY = new SessionType("DISPLAY", 0, "display");
        VIDEO = new SessionType("VIDEO", 1, "video");
        MANAGED_DISPLAY = new SessionType("MANAGED_DISPLAY", 2, "managedDisplay");
        MANAGED_VIDEO = new SessionType("MANAGED_VIDEO", 3, "managedVideo");
        b = new SessionType[]{DISPLAY, VIDEO, MANAGED_DISPLAY, MANAGED_VIDEO};
    }

    private SessionType(String str, int i, String value) {
        super(str, i);
        this.a = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
