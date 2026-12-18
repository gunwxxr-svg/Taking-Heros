package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes3.dex */
final class c implements Closeable {
    private static final Logger c = null;
    private final BufferedSink d;
    private final boolean e;
    private boolean g;
    private final Buffer f = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
    final a.b b = new a.b(this.f);
    int a = 16384;

    static {
        com.safedk.android.utils.Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/c;-><clinit>()V");
            safedk_c_clinit_f4ed63d70e93e256277803abcf6dee48();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/c;-><clinit>()V");
        }
    }

    public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
        return buffer;
    }

    public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
        long size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
        return size;
    }

    public static void safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(BufferedSink p0) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->close()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->close()V");
        }
    }

    public static void safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(BufferedSink p0) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->flush()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(BufferedSink p0, int p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteByte;
    }

    public static BufferedSink safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(BufferedSink p0, int p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeInt(I)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeInt(I)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteInt = p0.writeInt(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeInt(I)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteInt;
    }

    public static BufferedSink safedk_BufferedSink_writeShort_c1524a19019917c6dde7c2e5d8c4dcc3(BufferedSink p0, int p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeShort(I)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeShort(I)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteShort = p0.writeShort(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeShort(I)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteShort;
    }

    public static BufferedSink safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(BufferedSink p0, byte[] p1) throws IOException {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write([B)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write([B)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write([B)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static void safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(BufferedSink p0, Buffer p1, long p2) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
            p0.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
        }
    }

    public static String safedk_ByteString_hex_3f9480348bb5be902c1e04df8bf47d2a(ByteString p0) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
        String strHex = p0.hex();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
        return strHex;
    }

    public static byte[] safedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f(ByteString p0) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->toByteArray()[B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->toByteArray()[B");
        byte[] byteArray = p0.toByteArray();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->toByteArray()[B");
        return byteArray;
    }

    static void safedk_c_clinit_f4ed63d70e93e256277803abcf6dee48() {
        c = Logger.getLogger(Http2.class.getName());
    }

    c(BufferedSink bufferedSink, boolean z) {
        this.d = bufferedSink;
        this.e = z;
    }

    public final synchronized void a() throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (this.e) {
            if (c.isLoggable(Level.FINE)) {
                c.fine(Util.format(">> CONNECTION %s", safedk_ByteString_hex_3f9480348bb5be902c1e04df8bf47d2a(Http2.a)));
            }
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(this.d, safedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f(Http2.a));
            safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
        }
    }

    public final synchronized void a(Settings settings) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        int i = this.a;
        if ((settings.a & 32) != 0) {
            i = settings.b[5];
        }
        this.a = i;
        if (settings.a() != -1) {
            this.b.a(settings.a());
        }
        a(0, 0, (byte) 4, (byte) 1);
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    public final synchronized void a(int i, int i2, List<Header> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        this.b.a(list);
        long jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a = safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f);
        int iMin = (int) Math.min(this.a - 4, jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a);
        a(i, iMin + 4, (byte) 5, jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a == ((long) iMin) ? (byte) 4 : (byte) 0);
        safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, Integer.MAX_VALUE & i2);
        safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(this.d, this.f, iMin);
        if (jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a > iMin) {
            b(i, jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a - ((long) iMin));
        }
    }

    public final synchronized void b() throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    public final synchronized void a(boolean z, int i, List<Header> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        c(z, i, list);
    }

    public final synchronized void b(boolean z, int i, List<Header> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        c(z, i, list);
    }

    public final synchronized void a(int i, ErrorCode errorCode) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        a(i, 4, (byte) 3, (byte) 0);
        safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, errorCode.httpCode);
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    public final synchronized void a(boolean z, int i, Buffer buffer, int i2) throws IOException {
        synchronized (this) {
            if (this.g) {
                throw new IOException("closed");
            }
            a(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(this.d, buffer, i2);
            }
        }
    }

    public final synchronized void b(Settings settings) throws IOException {
        int i;
        int i2 = 0;
        synchronized (this) {
            if (this.g) {
                throw new IOException("closed");
            }
            a(0, Integer.bitCount(settings.a) * 6, (byte) 4, (byte) 0);
            while (i2 < 10) {
                if (settings.a(i2)) {
                    if (i2 == 4) {
                        i = 3;
                    } else {
                        i = i2 == 7 ? 4 : i2;
                    }
                    safedk_BufferedSink_writeShort_c1524a19019917c6dde7c2e5d8c4dcc3(this.d, i);
                    safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, settings.b[i2]);
                }
                i2++;
            }
            safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
        }
    }

    public final synchronized void a(boolean z, int i, int i2) throws IOException {
        synchronized (this) {
            if (this.g) {
                throw new IOException("closed");
            }
            a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, i);
            safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, i2);
            safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
        }
    }

    public final synchronized void a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw Http2.a("errorCode.httpCode == -1", new Object[0]);
        }
        a(0, bArr.length + 8, (byte) 7, (byte) 0);
        safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, i);
        safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, errorCode.httpCode);
        if (bArr.length > 0) {
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(this.d, bArr);
        }
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    public final synchronized void a(int i, long j) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw Http2.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        a(i, 4, (byte) 8, (byte) 0);
        safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, (int) j);
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    private void a(int i, int i2, byte b, byte b2) throws IOException {
        if (c.isLoggable(Level.FINE)) {
            c.fine(Http2.a(false, i, i2, b, b2));
        }
        if (i2 > this.a) {
            throw Http2.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(this.a), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw Http2.a("reserved bit set: %s", Integer.valueOf(i));
        }
        BufferedSink bufferedSink = this.d;
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSink, (i2 >>> 16) & 255);
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSink, (i2 >>> 8) & 255);
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSink, i2 & 255);
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.d, b & 255);
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.d, b2 & 255);
        safedk_BufferedSink_writeInt_49d6bc82fce6643bcb28252ca7a7ed9f(this.d, Integer.MAX_VALUE & i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.g = true;
        safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(this.d);
    }

    private void b(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.a, j);
            j -= (long) iMin;
            a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(this.d, this.f, iMin);
        }
    }

    private void c(boolean z, int i, List<Header> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        this.b.a(list);
        long jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a = safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f);
        int iMin = (int) Math.min(this.a, jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a);
        byte b = jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a == ((long) iMin) ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        a(i, iMin, (byte) 1, b);
        safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(this.d, this.f, iMin);
        if (jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a > iMin) {
            b(i, jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a - ((long) iMin));
        }
    }
}
