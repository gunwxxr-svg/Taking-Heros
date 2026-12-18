package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class Http2 {
    static final ByteString a = null;
    static final String[] b = null;
    static final String[] c = null;
    private static final String[] d = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2;-><clinit>()V");
            safedk_Http2_clinit_9ed1943b7ce227c996a3bb3be2d66be0();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2;-><clinit>()V");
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

    static void safedk_Http2_clinit_9ed1943b7ce227c996a3bb3be2d66be0() {
        a = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        d = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        b = new String[64];
        c = new String[256];
        for (int i = 0; i < c.length; i++) {
            c[i] = Util.format("%8s", Integer.toBinaryString(i)).replace(' ', '0');
        }
        b[0] = "";
        b[1] = "END_STREAM";
        int[] iArr = {1};
        b[8] = "PADDED";
        for (int i2 = 0; i2 <= 0; i2++) {
            int i3 = iArr[i2];
            b[i3 | 8] = b[i3] + "|PADDED";
        }
        b[4] = "END_HEADERS";
        b[32] = "PRIORITY";
        b[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 <= 0; i6++) {
                int i7 = iArr[i6];
                b[i7 | i5] = b[i7] + '|' + b[i5];
                b[i7 | i5 | 8] = b[i7] + '|' + b[i5] + "|PADDED";
            }
        }
        for (int i8 = 0; i8 < b.length; i8++) {
            if (b[i8] == null) {
                b[i8] = c[i8];
            }
        }
    }

    private Http2() {
    }

    static IllegalArgumentException a(String str, Object... objArr) {
        throw new IllegalArgumentException(Util.format(str, objArr));
    }

    static IOException b(String str, Object... objArr) throws IOException {
        throw new IOException(Util.format(str, objArr));
    }

    static String a(boolean z, int i, int i2, byte b2, byte b3) {
        String strReplace;
        String str = b2 < d.length ? d[b2] : Util.format("0x%02x", Byte.valueOf(b2));
        if (b3 != 0) {
            switch (b2) {
                case 2:
                case 3:
                case 7:
                case 8:
                    strReplace = c[b3];
                    break;
                case 4:
                case 6:
                    strReplace = b3 != 1 ? c[b3] : "ACK";
                    break;
                case 5:
                default:
                    strReplace = b3 < b.length ? b[b3] : c[b3];
                    if (b2 == 5 && (b3 & 4) != 0) {
                        strReplace = strReplace.replace("HEADERS", "PUSH_PROMISE");
                    } else if (b2 == 0 && (b3 & 32) != 0) {
                        strReplace = strReplace.replace("PRIORITY", "COMPRESSED");
                    }
                    break;
            }
        } else {
            strReplace = "";
        }
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = str;
        objArr[4] = strReplace;
        return Util.format("%s 0x%08x %5d %-13s %s", objArr);
    }
}
