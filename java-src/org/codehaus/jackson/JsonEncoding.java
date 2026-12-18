package org.codehaus.jackson;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class JsonEncoding {
    private static final /* synthetic */ JsonEncoding[] $VALUES = null;
    public static final JsonEncoding UTF16_BE = null;
    public static final JsonEncoding UTF16_LE = null;
    public static final JsonEncoding UTF32_BE = null;
    public static final JsonEncoding UTF32_LE = null;
    public static final JsonEncoding UTF8 = null;
    protected final boolean _bigEndian;
    protected final String _javaName;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonEncoding;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonEncoding;-><clinit>()V");
        safedk_JsonEncoding_clinit_62ec929f6173c993b7f9d1cacac99453();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonEncoding;-><clinit>()V");
    }

    public static JsonEncoding valueOf(String name) {
        return (JsonEncoding) Enum.valueOf(JsonEncoding.class, name);
    }

    public static JsonEncoding[] values() {
        return (JsonEncoding[]) $VALUES.clone();
    }

    static void safedk_JsonEncoding_clinit_62ec929f6173c993b7f9d1cacac99453() {
        UTF8 = new JsonEncoding("UTF8", 0, "UTF-8", false);
        UTF16_BE = new JsonEncoding("UTF16_BE", 1, "UTF-16BE", true);
        UTF16_LE = new JsonEncoding("UTF16_LE", 2, "UTF-16LE", false);
        UTF32_BE = new JsonEncoding("UTF32_BE", 3, "UTF-32BE", true);
        UTF32_LE = new JsonEncoding("UTF32_LE", 4, "UTF-32LE", false);
        $VALUES = new JsonEncoding[]{UTF8, UTF16_BE, UTF16_LE, UTF32_BE, UTF32_LE};
    }

    private JsonEncoding(String str, int i, String javaName, boolean bigEndian) {
        super(str, i);
        this._javaName = javaName;
        this._bigEndian = bigEndian;
    }

    public String getJavaName() {
        return this._javaName;
    }

    public boolean isBigEndian() {
        return this._bigEndian;
    }
}
