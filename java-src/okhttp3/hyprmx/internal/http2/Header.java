package okhttp3.hyprmx.internal.http2;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class Header {
    public static final ByteString PSEUDO_PREFIX = null;
    public static final ByteString RESPONSE_STATUS = null;
    public static final ByteString TARGET_AUTHORITY = null;
    public static final ByteString TARGET_METHOD = null;
    public static final ByteString TARGET_PATH = null;
    public static final ByteString TARGET_SCHEME = null;
    final int a;
    public final ByteString name;
    public final ByteString value;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Header;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Header;-><clinit>()V");
            safedk_Header_clinit_f9c2a787e45addfadfe0737a23c62ca5();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Header;-><clinit>()V");
        }
    }

    public static ByteString safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(String p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        return byteStringEncodeUtf8;
    }

    public static boolean safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(ByteString p0, Object p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static int safedk_ByteString_hashCode_83bf4fdca709cdbc2c0046ef95fdf7f4(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->hashCode()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->hashCode()I");
        int iHashCode = p0.hashCode();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->hashCode()I");
        return iHashCode;
    }

    public static int safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->size()I");
        return size;
    }

    public static String safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    static void safedk_Header_clinit_f9c2a787e45addfadfe0737a23c62ca5() {
        PSEUDO_PREFIX = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(":");
        RESPONSE_STATUS = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(":status");
        TARGET_METHOD = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(":method");
        TARGET_PATH = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(":path");
        TARGET_SCHEME = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(":scheme");
        TARGET_AUTHORITY = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(":authority");
    }

    public Header(String name, String value) {
        this(safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(name), safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(value));
    }

    public Header(ByteString name, String value) {
        this(name, safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(value));
    }

    public Header(ByteString name, ByteString value) {
        this.name = name;
        this.value = value;
        this.a = safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(name) + 32 + safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(value);
    }

    public final boolean equals(Object other) {
        if (!(other instanceof Header)) {
            return false;
        }
        Header header = (Header) other;
        return safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(this.name, header.name) && safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(this.value, header.value);
    }

    public final int hashCode() {
        return ((safedk_ByteString_hashCode_83bf4fdca709cdbc2c0046ef95fdf7f4(this.name) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + safedk_ByteString_hashCode_83bf4fdca709cdbc2c0046ef95fdf7f4(this.value);
    }

    public final String toString() {
        return Util.format("%s: %s", safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(this.name), safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(this.value));
    }
}
