package org.codehaus.jackson.format;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class MatchStrength {
    private static final /* synthetic */ MatchStrength[] $VALUES = null;
    public static final MatchStrength FULL_MATCH = null;
    public static final MatchStrength INCONCLUSIVE = null;
    public static final MatchStrength NO_MATCH = null;
    public static final MatchStrength SOLID_MATCH = null;
    public static final MatchStrength WEAK_MATCH = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/format/MatchStrength;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/format/MatchStrength;-><clinit>()V");
        safedk_MatchStrength_clinit_3eca9b4d4b25f1a75ff03681aa5ea73e();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/format/MatchStrength;-><clinit>()V");
    }

    private MatchStrength(String str, int i) {
        super(str, i);
    }

    public static MatchStrength valueOf(String name) {
        return (MatchStrength) Enum.valueOf(MatchStrength.class, name);
    }

    public static MatchStrength[] values() {
        return (MatchStrength[]) $VALUES.clone();
    }

    static void safedk_MatchStrength_clinit_3eca9b4d4b25f1a75ff03681aa5ea73e() {
        NO_MATCH = new MatchStrength("NO_MATCH", 0);
        INCONCLUSIVE = new MatchStrength("INCONCLUSIVE", 1);
        WEAK_MATCH = new MatchStrength("WEAK_MATCH", 2);
        SOLID_MATCH = new MatchStrength("SOLID_MATCH", 3);
        FULL_MATCH = new MatchStrength("FULL_MATCH", 4);
        $VALUES = new MatchStrength[]{NO_MATCH, INCONCLUSIVE, WEAK_MATCH, SOLID_MATCH, FULL_MATCH};
    }
}
