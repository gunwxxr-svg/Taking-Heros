package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.charset.Charset;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class Credentials {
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

    public static ByteString safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(byte[] p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->of([B)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->of([B)Lokio/ByteString;");
        ByteString byteStringOf = ByteString.of(p0);
        startTimeStats.stopMeasure("Lokio/ByteString;->of([B)Lokio/ByteString;");
        return byteStringOf;
    }

    private Credentials() {
    }

    public static String basic(String userName, String password) {
        return basic(userName, password, Charset.forName("ISO-8859-1"));
    }

    public static String basic(String userName, String password, Charset charset) {
        String usernameAndPassword = userName + ":" + password;
        byte[] bytes = usernameAndPassword.getBytes(charset);
        String encoded = safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(bytes));
        return "Basic " + encoded;
    }
}
