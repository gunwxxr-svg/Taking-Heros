package okhttp3.internal.ws;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class WebSocketProtocol {
    static final String ACCEPT_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    static final int B0_FLAG_FIN = 128;
    static final int B0_FLAG_RSV1 = 64;
    static final int B0_FLAG_RSV2 = 32;
    static final int B0_FLAG_RSV3 = 16;
    static final int B0_MASK_OPCODE = 15;
    static final int B1_FLAG_MASK = 128;
    static final int B1_MASK_LENGTH = 127;
    static final int CLOSE_ABNORMAL_TERMINATION = 1006;
    static final int CLOSE_CLIENT_GOING_AWAY = 1001;
    static final long CLOSE_MESSAGE_MAX = 123;
    static final int CLOSE_NO_STATUS_CODE = 1005;
    static final int CLOSE_PROTOCOL_EXCEPTION = 1002;
    static final int OPCODE_BINARY = 2;
    static final int OPCODE_CONTINUATION = 0;
    static final int OPCODE_CONTROL_CLOSE = 8;
    static final int OPCODE_CONTROL_PING = 9;
    static final int OPCODE_CONTROL_PONG = 10;
    static final int OPCODE_FLAG_CONTROL = 8;
    static final int OPCODE_TEXT = 1;
    static final long PAYLOAD_BYTE_MAX = 125;
    static final int PAYLOAD_LONG = 127;
    static final int PAYLOAD_SHORT = 126;
    static final long PAYLOAD_SHORT_MAX = 65535;

    public static String safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->base64()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->base64()Ljava/lang/String;");
        String strBase64 = p0.base64();
        startTimeStats.stopMeasure("Lokio/ByteString;->base64()Ljava/lang/String;");
        return strBase64;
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

    public static ByteString safedk_ByteString_sha1_0a1114974da5224a13afd4cc4129e2da(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->sha1()Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->sha1()Lokio/ByteString;");
        ByteString byteStringSha1 = p0.sha1();
        startTimeStats.stopMeasure("Lokio/ByteString;->sha1()Lokio/ByteString;");
        return byteStringSha1;
    }

    static void toggleMask(byte[] buffer, long byteCount, byte[] key, long frameBytesRead) {
        int keyLength = key.length;
        int i = 0;
        while (i < byteCount) {
            int keyIndex = (int) (frameBytesRead % ((long) keyLength));
            buffer[i] = (byte) (buffer[i] ^ key[keyIndex]);
            i++;
            frameBytesRead++;
        }
    }

    static String closeCodeExceptionMessage(int code) {
        if (code < 1000 || code >= 5000) {
            return "Code must be in range [1000,5000): " + code;
        }
        if ((code >= 1004 && code <= 1006) || (code >= 1012 && code <= 2999)) {
            return "Code " + code + " is reserved and may not be used.";
        }
        return null;
    }

    static void validateCloseCode(int code) {
        String message = closeCodeExceptionMessage(code);
        if (message != null) {
            throw new IllegalArgumentException(message);
        }
    }

    public static String acceptHeader(String key) {
        return safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(safedk_ByteString_sha1_0a1114974da5224a13afd4cc4129e2da(safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(key + ACCEPT_MAGIC)));
    }

    private WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }
}
