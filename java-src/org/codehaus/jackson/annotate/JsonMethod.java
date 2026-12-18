package org.codehaus.jackson.annotate;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class JsonMethod {
    private static final /* synthetic */ JsonMethod[] $VALUES = null;
    public static final JsonMethod ALL = null;
    public static final JsonMethod CREATOR = null;
    public static final JsonMethod FIELD = null;
    public static final JsonMethod GETTER = null;
    public static final JsonMethod IS_GETTER = null;
    public static final JsonMethod NONE = null;
    public static final JsonMethod SETTER = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/annotate/JsonMethod;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonMethod;-><clinit>()V");
        safedk_JsonMethod_clinit_75e6618754762a53f749720d6127ac8e();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonMethod;-><clinit>()V");
    }

    public static JsonMethod valueOf(String name) {
        return (JsonMethod) Enum.valueOf(JsonMethod.class, name);
    }

    public static JsonMethod[] values() {
        return (JsonMethod[]) $VALUES.clone();
    }

    static void safedk_JsonMethod_clinit_75e6618754762a53f749720d6127ac8e() {
        GETTER = new JsonMethod("GETTER", 0);
        SETTER = new JsonMethod("SETTER", 1);
        CREATOR = new JsonMethod("CREATOR", 2);
        FIELD = new JsonMethod("FIELD", 3);
        IS_GETTER = new JsonMethod("IS_GETTER", 4);
        NONE = new JsonMethod(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 5);
        ALL = new JsonMethod(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 6);
        $VALUES = new JsonMethod[]{GETTER, SETTER, CREATOR, FIELD, IS_GETTER, NONE, ALL};
    }

    private JsonMethod(String str, int i) {
        super(str, i);
    }

    public boolean creatorEnabled() {
        return this == CREATOR || this == ALL;
    }

    public boolean getterEnabled() {
        return this == GETTER || this == ALL;
    }

    public boolean isGetterEnabled() {
        return this == IS_GETTER || this == ALL;
    }

    public boolean setterEnabled() {
        return this == SETTER || this == ALL;
    }

    public boolean fieldEnabled() {
        return this == FIELD || this == ALL;
    }
}
