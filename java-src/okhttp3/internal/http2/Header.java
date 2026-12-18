package okhttp3.internal.http2;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import okhttp3.internal.Util;
import okio.ByteString;

/* JADX INFO: loaded from: classes3.dex */
public final class Header {
    public static final ByteString PSEUDO_PREFIX = null;
    public static final ByteString RESPONSE_STATUS = null;
    public static final ByteString TARGET_AUTHORITY = null;
    public static final ByteString TARGET_METHOD = null;
    public static final ByteString TARGET_PATH = null;
    public static final ByteString TARGET_SCHEME = null;
    final int hpackSize;
    public final ByteString name;
    public final ByteString value;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Header;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Header;-><clinit>()V");
            safedk_Header_clinit_abdbe0ac86a7e529c2f0ab8272ac15be();
            startTimeStats.stopMeasure("Lokhttp3/internal/http2/Header;-><clinit>()V");
        }
    }

    public static ByteString safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(String p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(p0);
        startTimeStats.stopMeasure("Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        return byteStringEncodeUtf8;
    }

    public static boolean safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(ByteString p0, Object p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static int safedk_ByteString_hashCode_baf36826faa6be55e01132127a43359b(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->hashCode()I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->hashCode()I");
        int iHashCode = p0.hashCode();
        startTimeStats.stopMeasure("Lokio/ByteString;->hashCode()I");
        return iHashCode;
    }

    public static int safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/ByteString;->size()I");
        return size;
    }

    public static String safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    static void safedk_Header_clinit_abdbe0ac86a7e529c2f0ab8272ac15be() {
        PSEUDO_PREFIX = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(":");
        RESPONSE_STATUS = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(":status");
        TARGET_METHOD = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(":method");
        TARGET_PATH = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(":path");
        TARGET_SCHEME = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(":scheme");
        TARGET_AUTHORITY = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(":authority");
    }

    public Header(String name, String value) {
        this(safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(name), safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(value));
    }

    public Header(ByteString name, String value) {
        this(name, safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(value));
    }

    public Header(ByteString name, ByteString value) {
        this.name = name;
        this.value = value;
        this.hpackSize = safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(name) + 32 + safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(value);
    }

    public boolean equals(Object other) {
        if (!(other instanceof Header)) {
            return false;
        }
        Header that = (Header) other;
        return safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(this.name, that.name) && safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(this.value, that.value);
    }

    public int hashCode() {
        int result = safedk_ByteString_hashCode_baf36826faa6be55e01132127a43359b(this.name) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return (result * 31) + safedk_ByteString_hashCode_baf36826faa6be55e01132127a43359b(this.value);
    }

    public String toString() {
        return Util.format("%s: %s", safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(this.name), safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(this.value));
    }
}
