package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class Protocol {
    private static final /* synthetic */ Protocol[] $VALUES = null;
    public static final Protocol HTTP_1_0 = null;
    public static final Protocol HTTP_1_1 = null;
    public static final Protocol HTTP_2 = null;
    public static final Protocol SPDY_3 = null;
    private final String protocol;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/Protocol;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Protocol;-><clinit>()V");
        safedk_Protocol_clinit_cddfb6338cbcc3417ad2774964e4fc5c();
        startTimeStats.stopMeasure("Lokhttp3/Protocol;-><clinit>()V");
    }

    public static Protocol valueOf(String name) {
        return (Protocol) Enum.valueOf(Protocol.class, name);
    }

    public static Protocol[] values() {
        return (Protocol[]) $VALUES.clone();
    }

    static void safedk_Protocol_clinit_cddfb6338cbcc3417ad2774964e4fc5c() {
        HTTP_1_0 = new Protocol("HTTP_1_0", 0, "http/1.0");
        HTTP_1_1 = new Protocol("HTTP_1_1", 1, "http/1.1");
        SPDY_3 = new Protocol("SPDY_3", 2, "spdy/3.1");
        HTTP_2 = new Protocol("HTTP_2", 3, "h2");
        $VALUES = new Protocol[]{HTTP_1_0, HTTP_1_1, SPDY_3, HTTP_2};
    }

    private Protocol(String str, int i, String protocol) {
        super(str, i);
        this.protocol = protocol;
    }

    public static Protocol get(String protocol) throws IOException {
        if (protocol.equals(HTTP_1_0.protocol)) {
            return HTTP_1_0;
        }
        if (protocol.equals(HTTP_1_1.protocol)) {
            return HTTP_1_1;
        }
        if (protocol.equals(HTTP_2.protocol)) {
            return HTTP_2;
        }
        if (protocol.equals(SPDY_3.protocol)) {
            return SPDY_3;
        }
        throw new IOException("Unexpected protocol: " + protocol);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
