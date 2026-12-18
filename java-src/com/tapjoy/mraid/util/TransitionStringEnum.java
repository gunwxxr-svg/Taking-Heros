package com.tapjoy.mraid.util;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class TransitionStringEnum {
    public static final TransitionStringEnum DEFAULT = null;
    public static final TransitionStringEnum DISSOLVE = null;
    public static final TransitionStringEnum FADE = null;
    public static final TransitionStringEnum NONE = null;
    public static final TransitionStringEnum ROLL = null;
    public static final TransitionStringEnum SLIDE = null;
    public static final TransitionStringEnum ZOOM = null;
    private static final /* synthetic */ TransitionStringEnum[] b = null;
    private String a;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/TransitionStringEnum;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/TransitionStringEnum;-><clinit>()V");
        safedk_TransitionStringEnum_clinit_d76c238c36aa29a87e2279de8ef1f0fc();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/TransitionStringEnum;-><clinit>()V");
    }

    public static TransitionStringEnum valueOf(String name) {
        return (TransitionStringEnum) Enum.valueOf(TransitionStringEnum.class, name);
    }

    public static TransitionStringEnum[] values() {
        return (TransitionStringEnum[]) b.clone();
    }

    static void safedk_TransitionStringEnum_clinit_d76c238c36aa29a87e2279de8ef1f0fc() {
        DEFAULT = new TransitionStringEnum(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, "default");
        DISSOLVE = new TransitionStringEnum("DISSOLVE", 1, "dissolve");
        FADE = new TransitionStringEnum("FADE", 2, "fade");
        ROLL = new TransitionStringEnum("ROLL", 3, "roll");
        SLIDE = new TransitionStringEnum("SLIDE", 4, "slide");
        ZOOM = new TransitionStringEnum("ZOOM", 5, "zoom");
        NONE = new TransitionStringEnum(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 6, "none");
        b = new TransitionStringEnum[]{DEFAULT, DISSOLVE, FADE, ROLL, SLIDE, ZOOM, NONE};
    }

    private TransitionStringEnum(String str, int i, String text) {
        super(str, i);
        this.a = text;
    }

    public final String getText() {
        return this.a;
    }

    public static TransitionStringEnum fromString(String text) {
        if (text != null) {
            for (TransitionStringEnum transitionStringEnum : values()) {
                if (text.equalsIgnoreCase(transitionStringEnum.a)) {
                    return transitionStringEnum;
                }
            }
        }
        return null;
    }
}
