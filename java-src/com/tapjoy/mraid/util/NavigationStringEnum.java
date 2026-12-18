package com.tapjoy.mraid.util;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class NavigationStringEnum {
    public static final NavigationStringEnum BACK = null;
    public static final NavigationStringEnum CLOSE = null;
    public static final NavigationStringEnum FORWARD = null;
    public static final NavigationStringEnum NONE = null;
    public static final NavigationStringEnum REFRESH = null;
    private static final /* synthetic */ NavigationStringEnum[] b = null;
    private String a;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/NavigationStringEnum;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/NavigationStringEnum;-><clinit>()V");
        safedk_NavigationStringEnum_clinit_dedc423e45d1632c1f6e1a2cd1d2eed0();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/NavigationStringEnum;-><clinit>()V");
    }

    public static NavigationStringEnum valueOf(String name) {
        return (NavigationStringEnum) Enum.valueOf(NavigationStringEnum.class, name);
    }

    public static NavigationStringEnum[] values() {
        return (NavigationStringEnum[]) b.clone();
    }

    static void safedk_NavigationStringEnum_clinit_dedc423e45d1632c1f6e1a2cd1d2eed0() {
        NONE = new NavigationStringEnum(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, "none");
        CLOSE = new NavigationStringEnum("CLOSE", 1, "close");
        BACK = new NavigationStringEnum("BACK", 2, "back");
        FORWARD = new NavigationStringEnum("FORWARD", 3, "forward");
        REFRESH = new NavigationStringEnum("REFRESH", 4, "refresh");
        b = new NavigationStringEnum[]{NONE, CLOSE, BACK, FORWARD, REFRESH};
    }

    private NavigationStringEnum(String str, int i, String text) {
        super(str, i);
        this.a = text;
    }

    public final String getText() {
        return this.a;
    }

    public static NavigationStringEnum fromString(String text) {
        if (text != null) {
            for (NavigationStringEnum navigationStringEnum : values()) {
                if (text.equalsIgnoreCase(navigationStringEnum.a)) {
                    return navigationStringEnum;
                }
            }
        }
        return null;
    }
}
