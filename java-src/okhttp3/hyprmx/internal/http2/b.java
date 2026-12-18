package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes3.dex */
final class b implements Closeable {
    static final Logger a = null;
    final BufferedSource b;
    final boolean c;
    final okhttp3.hyprmx.internal.http2.a.C0325a d;
    private final a e;

    /* JADX INFO: renamed from: okhttp3.hyprmx.internal.http2.b$b, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    interface InterfaceC0326b {
        void a(int i, long j);

        void a(int i, List<Header> list) throws IOException;

        void a(int i, ErrorCode errorCode);

        void a(int i, ByteString byteString);

        void a(Settings settings);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, List<Header> list);

        void a(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;
    }

    static {
        com.safedk.android.utils.Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/b;-><clinit>()V");
            safedk_b_clinit_0cdb0bcd471339062fb9b551c9afa52a();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/b;-><clinit>()V");
        }
    }

    public static void safedk_BufferedSource_close_b9480e4d38fb1221a73cd0ad0a7b4c12(BufferedSource p0) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->close()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->close()V");
        }
    }

    public static boolean safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->exhausted()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->exhausted()Z");
        boolean zExhausted = p0.exhausted();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->exhausted()Z");
        return zExhausted;
    }

    public static ByteString safedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b(BufferedSource p0, long p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
        ByteString byteString = p0.readByteString(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
        return byteString;
    }

    public static byte safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByte()B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByte()B");
        byte b = p0.readByte();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByte()B");
        return b;
    }

    public static int safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readInt()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readInt()I");
        int i = p0.readInt();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readInt()I");
        return i;
    }

    public static short safedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readShort()S");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (short) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readShort()S");
        short s = p0.readShort();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readShort()S");
        return s;
    }

    public static void safedk_BufferedSource_require_919e5ee4f0832a8f8ba1c64662517ee5(BufferedSource p0, long p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->require(J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->require(J)V");
            p0.require(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->require(J)V");
        }
    }

    public static void safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(BufferedSource p0, long p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->skip(J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->skip(J)V");
            p0.skip(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->skip(J)V");
        }
    }

    public static ByteString safedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319() {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: SField> Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
        ByteString byteString = ByteString.EMPTY;
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
        return byteString;
    }

    static void safedk_b_clinit_0cdb0bcd471339062fb9b551c9afa52a() {
        a = Logger.getLogger(Http2.class.getName());
    }

    b(BufferedSource bufferedSource, boolean z) {
        this.b = bufferedSource;
        this.c = z;
        this.e = new a(this.b);
        this.d = new okhttp3.hyprmx.internal.http2.a.C0325a(this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(boolean z, InterfaceC0326b interfaceC0326b) throws IOException {
        int i;
        try {
            safedk_BufferedSource_require_919e5ee4f0832a8f8ba1c64662517ee5(this.b, 9L);
            int iA = a(this.b);
            if (iA < 0 || iA > 16384) {
                throw Http2.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
            }
            byte bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 = (byte) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255);
            if (z && bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 != 4) {
                throw Http2.b("Expected a SETTINGS frame but was %s", Byte.valueOf(bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31));
            }
            byte bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 = (byte) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255);
            int iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a = safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b) & Integer.MAX_VALUE;
            if (a.isLoggable(Level.FINE)) {
                a.fine(Http2.a(true, iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a, iA, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32));
            }
            switch (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31) {
                case 0:
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a == 0) {
                        throw Http2.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                    }
                    boolean z2 = (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 1) != 0;
                    if (((bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 32) != 0) != false) {
                        throw Http2.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    }
                    short sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 = (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 8) != 0 ? (short) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255) : (short) 0;
                    interfaceC0326b.a(z2, iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a, this.b, a(iA, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32, sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31));
                    safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(this.b, sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31);
                    return true;
                case 1:
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a == 0) {
                        throw Http2.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    }
                    boolean z3 = (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 1) != 0;
                    short sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 = (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 8) != 0 ? (short) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255) : (short) 0;
                    if ((bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 32) != 0) {
                        a();
                        i = iA - 5;
                    } else {
                        i = iA;
                    }
                    interfaceC0326b.a(z3, iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a, a(a(i, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32, sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32), sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32, iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a));
                    return true;
                case 2:
                    if (iA != 5) {
                        throw Http2.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iA));
                    }
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a == 0) {
                        throw Http2.b("TYPE_PRIORITY streamId == 0", new Object[0]);
                    }
                    a();
                    return true;
                case 3:
                    if (iA != 4) {
                        throw Http2.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iA));
                    }
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a == 0) {
                        throw Http2.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    }
                    int iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a2 = safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b);
                    ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a2);
                    if (errorCodeFromHttp2 == null) {
                        throw Http2.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a2));
                    }
                    interfaceC0326b.a(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a, errorCodeFromHttp2);
                    return true;
                case 4:
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a != 0) {
                        throw Http2.b("TYPE_SETTINGS streamId != 0", new Object[0]);
                    }
                    if ((bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 1) != 0) {
                        if (iA != 0) {
                            throw Http2.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                        }
                        return true;
                    }
                    if (iA % 6 != 0) {
                        throw Http2.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iA));
                    }
                    Settings settings = new Settings();
                    for (int i2 = 0; i2 < iA; i2 += 6) {
                        short sSafedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e = safedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e(this.b);
                        int iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3 = safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b);
                        switch (sSafedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e) {
                            case 2:
                                if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3 != 0 && iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3 != 1) {
                                    throw Http2.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                }
                                break;
                                break;
                            case 3:
                                sSafedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e = 4;
                                break;
                            case 4:
                                sSafedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e = 7;
                                if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3 < 0) {
                                    throw Http2.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                                break;
                                break;
                            case 5:
                                if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3 < 16384 || iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3 > 16777215) {
                                    throw Http2.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3));
                                }
                                break;
                                break;
                        }
                        settings.a(sSafedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e, iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a3);
                    }
                    interfaceC0326b.a(settings);
                    return true;
                case 5:
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a == 0) {
                        throw Http2.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    }
                    short sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f33 = (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 8) != 0 ? (short) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255) : (short) 0;
                    interfaceC0326b.a(safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b) & Integer.MAX_VALUE, a(a(iA - 4, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32, sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f33), sSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f33, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32, iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a));
                    return true;
                case 6:
                    if (iA != 8) {
                        throw Http2.b("TYPE_PING length != 8: %s", Integer.valueOf(iA));
                    }
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a != 0) {
                        throw Http2.b("TYPE_PING streamId != 0", new Object[0]);
                    }
                    interfaceC0326b.a((bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 1) != 0, safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b), safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b));
                    return true;
                case 7:
                    if (iA < 8) {
                        throw Http2.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iA));
                    }
                    if (iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a != 0) {
                        throw Http2.b("TYPE_GOAWAY streamId != 0", new Object[0]);
                    }
                    int iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a4 = safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b);
                    int iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a5 = safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b);
                    int i3 = iA - 8;
                    if (ErrorCode.fromHttp2(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a5) == null) {
                        throw Http2.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a5));
                    }
                    ByteString byteStringSafedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319 = safedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319();
                    if (i3 > 0) {
                        byteStringSafedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319 = safedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b(this.b, i3);
                    }
                    interfaceC0326b.a(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a4, byteStringSafedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319);
                    return true;
                case 8:
                    if (iA != 4) {
                        throw Http2.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iA));
                    }
                    long jSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a = ((long) safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b)) & 2147483647L;
                    if (jSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a == 0) {
                        throw Http2.b("windowSizeIncrement was 0", Long.valueOf(jSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a));
                    }
                    interfaceC0326b.a(iSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a, jSafedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a);
                    return true;
                default:
                    safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(this.b, iA);
                    return true;
            }
        } catch (IOException e) {
            return false;
        }
    }

    private List<Header> a(int i, short s, byte b, int i2) throws IOException {
        a aVar = this.e;
        this.e.d = i;
        aVar.a = i;
        this.e.e = s;
        this.e.b = b;
        this.e.c = i2;
        okhttp3.hyprmx.internal.http2.a.C0325a c0325a = this.d;
        while (!safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(c0325a.b)) {
            int iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 = safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(c0325a.b) & 255;
            if (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 == 128) {
                throw new IOException("index == 0");
            }
            if ((iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 128) == 128) {
                int iA = c0325a.a(iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31, 127) - 1;
                if (okhttp3.hyprmx.internal.http2.a.C0325a.c(iA)) {
                    c0325a.a.add(okhttp3.hyprmx.internal.http2.a.a[iA]);
                } else {
                    int iA2 = c0325a.a(iA - okhttp3.hyprmx.internal.http2.a.a.length);
                    if (iA2 < 0 || iA2 > c0325a.e.length - 1) {
                        throw new IOException("Header index too large " + (iA + 1));
                    }
                    c0325a.a.add(c0325a.e[iA2]);
                }
            } else if (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 != 64) {
                if ((iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 64) != 64) {
                    if ((iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 32) == 32) {
                        c0325a.d = c0325a.a(iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31, 31);
                        if (c0325a.d < 0 || c0325a.d > c0325a.c) {
                            throw new IOException("Invalid dynamic table size update " + c0325a.d);
                        }
                        c0325a.a();
                    } else if (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 == 16 || iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 == 0) {
                        c0325a.a.add(new Header(okhttp3.hyprmx.internal.http2.a.a(c0325a.b()), c0325a.b()));
                    } else {
                        c0325a.a.add(new Header(c0325a.b(c0325a.a(iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31, 15) - 1), c0325a.b()));
                    }
                } else {
                    c0325a.a(new Header(c0325a.b(c0325a.a(iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31, 63) - 1), c0325a.b()));
                }
            } else {
                c0325a.a(new Header(okhttp3.hyprmx.internal.http2.a.a(c0325a.b()), c0325a.b()));
            }
        }
        okhttp3.hyprmx.internal.http2.a.C0325a c0325a2 = this.d;
        ArrayList arrayList = new ArrayList(c0325a2.a);
        c0325a2.a.clear();
        return arrayList;
    }

    private void a() throws IOException {
        safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.b);
        safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        safedk_BufferedSource_close_b9480e4d38fb1221a73cd0ad0a7b4c12(this.b);
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class a implements Source {
        int a;
        byte b;
        int c;
        int d;
        short e;
        private final BufferedSource f;

        public static byte safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(BufferedSource p0) throws IOException {
            com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByte()B");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (byte) 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByte()B");
            byte b = p0.readByte();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByte()B");
            return b;
        }

        public static int safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(BufferedSource p0) throws IOException {
            com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readInt()I");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readInt()I");
            int i = p0.readInt();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readInt()I");
            return i;
        }

        public static long safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(BufferedSource p0, Buffer p1, long p2) {
            com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
            return j;
        }

        public static void safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(BufferedSource p0, long p1) throws IOException {
            com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->skip(J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->skip(J)V");
            }
        }

        public static Timeout safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(BufferedSource p0) {
            com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
            return timeout;
        }

        a(BufferedSource bufferedSource) {
            this.f = bufferedSource;
        }

        @Override // okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            while (this.d == 0) {
                safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(this.f, this.e);
                this.e = (short) 0;
                if ((this.b & 4) != 0) {
                    return -1L;
                }
                int i = this.c;
                int iA = b.a(this.f);
                this.d = iA;
                this.a = iA;
                byte bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 = (byte) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.f) & 255);
                this.b = (byte) (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.f) & 255);
                if (b.a.isLoggable(Level.FINE)) {
                    b.a.fine(Http2.a(true, this.c, this.a, bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31, this.b));
                }
                this.c = safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(this.f) & Integer.MAX_VALUE;
                if (bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 != 9) {
                    throw Http2.b("%s != TYPE_CONTINUATION", Byte.valueOf(bSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31));
                }
                if (this.c != i) {
                    throw Http2.b("TYPE_CONTINUATION streamId changed", new Object[0]);
                }
            }
            long jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 = safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(this.f, sink, Math.min(byteCount, this.d));
            if (jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 == -1) {
                return -1L;
            }
            this.d = (int) (((long) this.d) - jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21);
            return jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
        }

        @Override // okio.hyprmx.Source
        public final Timeout timeout() {
            return safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.f);
        }

        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }
    }

    static int a(BufferedSource bufferedSource) throws IOException {
        return ((safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(bufferedSource) & 255) << 16) | ((safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(bufferedSource) & 255) << 8) | (safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(bufferedSource) & 255);
    }

    private static int a(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s > i) {
            throw Http2.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        }
        return (short) (i - s);
    }
}
