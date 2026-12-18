package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.charset.Charset;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class Credentials {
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

    public static ByteString safedk_ByteString_encodeString_5bed9aa164211f8f5656de12684d1c58(String p0, Charset p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->encodeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->encodeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/hyprmx/ByteString;");
        ByteString byteStringEncodeString = ByteString.encodeString(p0, p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->encodeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/hyprmx/ByteString;");
        return byteStringEncodeString;
    }

    private Credentials() {
    }

    public static String basic(String userName, String password) {
        return basic(userName, password, Util.ISO_8859_1);
    }

    public static String basic(String userName, String password, Charset charset) {
        return "Basic " + safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(safedk_ByteString_encodeString_5bed9aa164211f8f5656de12684d1c58(userName + ":" + password, charset));
    }
}
