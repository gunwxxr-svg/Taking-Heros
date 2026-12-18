package org.codehaus.jackson.util;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class InternCache extends LinkedHashMap<String, String> {
    private static final int MAX_ENTRIES = 192;
    public static final InternCache instance = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/util/InternCache;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/util/InternCache;-><clinit>()V");
            safedk_InternCache_clinit_4953de094e2e071caf2d4269e7d7cbf2();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/util/InternCache;-><clinit>()V");
        }
    }

    static void safedk_InternCache_clinit_4953de094e2e071caf2d4269e7d7cbf2() {
        instance = new InternCache();
    }

    private InternCache() {
        super(192, 0.8f, true);
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
        return size() > 192;
    }

    public synchronized String intern(String input) {
        String result;
        result = get(input);
        if (result == null) {
            result = input.intern();
            put(result, result);
        }
        return result;
    }
}
