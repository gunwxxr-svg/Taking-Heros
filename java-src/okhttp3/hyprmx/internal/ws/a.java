package okhttp3.hyprmx.internal.ws;

import android.support.v4.media.session.PlaybackStateCompat;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Random;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.ByteString;
import okio.hyprmx.Sink;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes2.dex */
final class a {
    final boolean a;
    final Random b;
    final BufferedSink c;
    boolean d;
    final Buffer e = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
    final C0328a f = new C0328a();
    boolean g;
    final byte[] h;
    final byte[] i;

    public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
        return buffer;
    }

    public static int safedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd(Buffer p0, byte[] p1, int p2, int p3) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->read([BII)I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->read([BII)I");
        int i = p0.read(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->read([BII)I");
        return i;
    }

    public static BufferedSink safedk_BufferedSink_emit_e506127e86a3066e2db7312412caba63(BufferedSink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->emit()Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->emit()Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkEmit = p0.emit();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->emit()Lokio/hyprmx/BufferedSink;");
        return bufferedSinkEmit;
    }

    public static void safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(BufferedSink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->flush()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(BufferedSink p0, int p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteByte;
    }

    public static BufferedSink safedk_BufferedSink_writeLong_5bdfc80218474a45010c395389d1c7ee(BufferedSink p0, long p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeLong(J)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeLong(J)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteLong = p0.writeLong(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeLong(J)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteLong;
    }

    public static BufferedSink safedk_BufferedSink_writeShort_c1524a19019917c6dde7c2e5d8c4dcc3(BufferedSink p0, int p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeShort(I)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeShort(I)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteShort = p0.writeShort(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeShort(I)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteShort;
    }

    public static BufferedSink safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(BufferedSink p0, ByteString p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static BufferedSink safedk_BufferedSink_write_504f945398b0138d84d217e64c8eca90(BufferedSink p0, byte[] p1, int p2, int p3) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write([BII)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write([BII)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write([BII)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static BufferedSink safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(BufferedSink p0, byte[] p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write([B)Lokio/hyprmx/BufferedSink;");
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
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
            p0.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
        }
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

    public static byte[] safedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->toByteArray()[B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->toByteArray()[B");
        byte[] byteArray = p0.toByteArray();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->toByteArray()[B");
        return byteArray;
    }

    a(boolean z, BufferedSink bufferedSink, Random random) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.a = z;
        this.c = bufferedSink;
        this.b = random;
        this.h = z ? new byte[4] : null;
        this.i = z ? new byte[8192] : null;
    }

    final void a(int i, ByteString byteString) throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        int iSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3 = safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString);
        if (iSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3 > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, i | 128);
        if (this.a) {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, iSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3 | 128);
            this.b.nextBytes(this.h);
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(this.c, this.h);
            byte[] bArrSafedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f = safedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f(byteString);
            WebSocketProtocol.a(bArrSafedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f, bArrSafedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f.length, this.h, 0L);
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(this.c, bArrSafedk_ByteString_toByteArray_1c4823c743593f9a4077d0f66d2cb41f);
        } else {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, iSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3);
            safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(this.c, byteString);
        }
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.c);
    }

    final void a(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        int i2 = z ? i : 0;
        if (z2) {
            i2 |= 128;
        }
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, i2);
        int i3 = this.a ? 128 : 0;
        if (j <= 125) {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, i3 | ((int) j));
        } else if (j <= 65535) {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, i3 | 126);
            safedk_BufferedSink_writeShort_c1524a19019917c6dde7c2e5d8c4dcc3(this.c, (int) j);
        } else {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.c, i3 | 127);
            safedk_BufferedSink_writeLong_5bdfc80218474a45010c395389d1c7ee(this.c, j);
        }
        if (this.a) {
            this.b.nextBytes(this.h);
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(this.c, this.h);
            long j2 = 0;
            while (j2 < j) {
                int iSafedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd = safedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd(this.e, this.i, 0, (int) Math.min(j, this.i.length));
                if (iSafedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd == -1) {
                    throw new AssertionError();
                }
                WebSocketProtocol.a(this.i, iSafedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd, this.h, j2);
                safedk_BufferedSink_write_504f945398b0138d84d217e64c8eca90(this.c, this.i, 0, iSafedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd);
                j2 += (long) iSafedk_Buffer_read_ebf84b00c9b1fbb77324dd65554166bd;
            }
        } else {
            safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(this.c, this.e, j);
        }
        safedk_BufferedSink_emit_e506127e86a3066e2db7312412caba63(this.c);
    }

    /* JADX INFO: renamed from: okhttp3.hyprmx.internal.ws.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class C0328a implements Sink {
        int a;
        long b;
        boolean c;
        boolean d;

        public static long safedk_Buffer_completeSegmentByteCount_2bc84e3e000c8240253f3116bb4bd437(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->completeSegmentByteCount()J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->completeSegmentByteCount()J");
            long jCompleteSegmentByteCount = p0.completeSegmentByteCount();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->completeSegmentByteCount()J");
            return jCompleteSegmentByteCount;
        }

        public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
            return size;
        }

        public static void safedk_Buffer_write_459952ca9a03c441e464b8e3f88562ab(Buffer p0, Buffer p1, long p2) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
            }
        }

        public static Timeout safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(BufferedSink p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            return timeout;
        }

        C0328a() {
        }

        @Override // okio.hyprmx.Sink
        public final void write(Buffer source, long byteCount) throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            safedk_Buffer_write_459952ca9a03c441e464b8e3f88562ab(a.this.e, source, byteCount);
            boolean z = this.c && this.b != -1 && safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(a.this.e) > this.b - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long jSafedk_Buffer_completeSegmentByteCount_2bc84e3e000c8240253f3116bb4bd437 = safedk_Buffer_completeSegmentByteCount_2bc84e3e000c8240253f3116bb4bd437(a.this.e);
            if (jSafedk_Buffer_completeSegmentByteCount_2bc84e3e000c8240253f3116bb4bd437 > 0 && !z) {
                a.this.a(this.a, jSafedk_Buffer_completeSegmentByteCount_2bc84e3e000c8240253f3116bb4bd437, this.c, false);
                this.c = false;
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Flushable
        public final void flush() throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            a.this.a(this.a, safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(a.this.e), this.c, false);
            this.c = false;
        }

        @Override // okio.hyprmx.Sink
        public final Timeout timeout() {
            return safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(a.this.c);
        }

        @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            a.this.a(this.a, safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(a.this.e), this.c, true);
            this.d = true;
            a.this.g = false;
        }
    }
}
