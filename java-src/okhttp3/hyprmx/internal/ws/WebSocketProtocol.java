package okhttp3.hyprmx.internal.ws;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocketProtocol {
    public static String safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        String strBase64 = p0.base64();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        return strBase64;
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

    public static ByteString safedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
        ByteString byteStringSha1 = p0.sha1();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
        return byteStringSha1;
    }

    static void a(byte[] bArr, long j, byte[] bArr2, long j2) {
        int length = bArr2.length;
        int i = 0;
        while (i < j) {
            bArr[i] = (byte) (bArr2[(int) (j2 % ((long) length))] ^ bArr[i]);
            i++;
            j2++;
        }
    }

    static String a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): " + i;
        }
        if ((i >= 1004 && i <= 1006) || (i >= 1012 && i <= 2999)) {
            return "Code " + i + " is reserved and may not be used.";
        }
        return null;
    }

    static void b(int i) {
        String strA = a(i);
        if (strA != null) {
            throw new IllegalArgumentException(strA);
        }
    }

    public static String acceptHeader(String key) {
        return safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(safedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743(safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")));
    }

    private WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }
}
