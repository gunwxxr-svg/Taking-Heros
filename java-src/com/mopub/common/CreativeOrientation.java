package com.mopub.common;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class CreativeOrientation {
    private static final /* synthetic */ CreativeOrientation[] $VALUES = null;
    public static final CreativeOrientation LANDSCAPE = null;
    public static final CreativeOrientation PORTRAIT = null;
    public static final CreativeOrientation UNDEFINED = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CreativeOrientation;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CreativeOrientation;-><clinit>()V");
        safedk_CreativeOrientation_clinit_f3a7eac4ca141160dd19fee2b8a34a55();
        startTimeStats.stopMeasure("Lcom/mopub/common/CreativeOrientation;-><clinit>()V");
    }

    private CreativeOrientation(String str, int i) {
        super(str, i);
    }

    public static CreativeOrientation valueOf(String name) {
        return (CreativeOrientation) Enum.valueOf(CreativeOrientation.class, name);
    }

    public static CreativeOrientation[] values() {
        return (CreativeOrientation[]) $VALUES.clone();
    }

    static void safedk_CreativeOrientation_clinit_f3a7eac4ca141160dd19fee2b8a34a55() {
        PORTRAIT = new CreativeOrientation("PORTRAIT", 0);
        LANDSCAPE = new CreativeOrientation("LANDSCAPE", 1);
        UNDEFINED = new CreativeOrientation("UNDEFINED", 2);
        $VALUES = new CreativeOrientation[]{PORTRAIT, LANDSCAPE, UNDEFINED};
    }

    @NonNull
    public static CreativeOrientation fromHeader(@Nullable String orientation) {
        if ("l".equalsIgnoreCase(orientation)) {
            return LANDSCAPE;
        }
        if (TtmlNode.TAG_P.equalsIgnoreCase(orientation)) {
            return PORTRAIT;
        }
        return UNDEFINED;
    }
}
