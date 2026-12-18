package okhttp3.hyprmx.internal.ws;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes3.dex */
final class WebSocketReader {
    final boolean a;
    final BufferedSource b;
    final FrameCallback c;
    boolean d;
    int e;
    long f;
    long g;
    boolean h;
    boolean i;
    boolean j;
    final byte[] k = new byte[4];
    final byte[] l = new byte[8192];

    /* JADX INFO: loaded from: classes4.dex */
    public interface FrameCallback {
        void onReadClose(int i, String str);

        void onReadMessage(String str) throws IOException;

        void onReadMessage(ByteString byteString) throws IOException;

        void onReadPing(ByteString byteString);

        void onReadPong(ByteString byteString);
    }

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

    public static ByteString safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
        ByteString byteString = p0.readByteString();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
        return byteString;
    }

    public static short safedk_Buffer_readShort_1c97d0fd7625b778a77adff420cd18f4(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readShort()S");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (short) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readShort()S");
        short s = p0.readShort();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readShort()S");
        return s;
    }

    public static String safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        String utf8 = p0.readUtf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        return utf8;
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

    public static Buffer safedk_Buffer_write_39b9cc94249d58f65dc0b76d863a8534(Buffer p0, byte[] p1, int p2, int p3) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write([BII)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write([BII)Lokio/hyprmx/Buffer;");
        Buffer bufferWrite = p0.write(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write([BII)Lokio/hyprmx/Buffer;");
        return bufferWrite;
    }

    public static byte safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByte()B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByte()B");
        byte b = p0.readByte();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByte()B");
        return b;
    }

    public static void safedk_BufferedSource_readFully_21947428b7e5c6c768521087e8d7c913(BufferedSource p0, Buffer p1, long p2) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readFully(Lokio/hyprmx/Buffer;J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readFully(Lokio/hyprmx/Buffer;J)V");
            p0.readFully(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readFully(Lokio/hyprmx/Buffer;J)V");
        }
    }

    public static void safedk_BufferedSource_readFully_7854f42f637d0d3e340e239a9dfc3fba(BufferedSource p0, byte[] p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readFully([B)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readFully([B)V");
            p0.readFully(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readFully([B)V");
        }
    }

    public static long safedk_BufferedSource_readLong_c22b969460b281c7506c8389872bf575(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readLong()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readLong()J");
        long j = p0.readLong();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readLong()J");
        return j;
    }

    public static short safedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readShort()S");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (short) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readShort()S");
        short s = p0.readShort();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readShort()S");
        return s;
    }

    public static long safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(BufferedSource p0, Buffer p1, long p2) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
        long j = p0.read(p1, p2);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
        return j;
    }

    public static int safedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d(BufferedSource p0, byte[] p1, int p2, int p3) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->read([BII)I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->read([BII)I");
        int i = p0.read(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->read([BII)I");
        return i;
    }

    public static Timeout safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(BufferedSource p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
        Timeout timeout = p0.timeout();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
        return timeout;
    }

    public static Timeout safedk_Timeout_clearTimeout_edb5e90688212ed535ae1a62ce89fb5d(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->clearTimeout()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->clearTimeout()Lokio/hyprmx/Timeout;");
        Timeout timeoutClearTimeout = p0.clearTimeout();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->clearTimeout()Lokio/hyprmx/Timeout;");
        return timeoutClearTimeout;
    }

    public static long safedk_Timeout_timeoutNanos_2c22002cb5e3b5a7c29012b1f68d627e(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->timeoutNanos()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->timeoutNanos()J");
        long jTimeoutNanos = p0.timeoutNanos();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->timeoutNanos()J");
        return jTimeoutNanos;
    }

    public static Timeout safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(Timeout p0, long p1, TimeUnit p2) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/hyprmx/Timeout;");
        Timeout timeout = p0.timeout(p1, p2);
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/hyprmx/Timeout;");
        return timeout;
    }

    WebSocketReader(boolean isClient, BufferedSource source, FrameCallback frameCallback) {
        if (source == null) {
            throw new NullPointerException("source == null");
        }
        if (frameCallback == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.a = isClient;
        this.b = source;
        this.c = frameCallback;
    }

    final void a() throws IOException {
        String str;
        if (this.d) {
            throw new IOException("closed");
        }
        long jSafedk_Timeout_timeoutNanos_2c22002cb5e3b5a7c29012b1f68d627e = safedk_Timeout_timeoutNanos_2c22002cb5e3b5a7c29012b1f68d627e(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.b));
        safedk_Timeout_clearTimeout_edb5e90688212ed535ae1a62ce89fb5d(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.b));
        try {
            int iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 = safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255;
            safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.b), jSafedk_Timeout_timeoutNanos_2c22002cb5e3b5a7c29012b1f68d627e, TimeUnit.NANOSECONDS);
            this.e = iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 15;
            this.h = (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 128) != 0;
            this.i = (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 8) != 0;
            if (this.i && !this.h) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z = (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 64) != 0;
            boolean z2 = (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 32) != 0;
            boolean z3 = (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31 & 16) != 0;
            if (z || z2 || z3) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            int iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 = safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255;
            this.j = (iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 128) != 0;
            if (this.j == this.a) {
                if (this.a) {
                    str = "Server-sent frames must not be masked.";
                } else {
                    str = "Client-sent frames must be masked.";
                }
                throw new ProtocolException(str);
            }
            this.f = iSafedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f32 & 127;
            if (this.f == 126) {
                this.f = ((long) safedk_BufferedSource_readShort_518e7319f4cd600e02720fa22e98604e(this.b)) & 65535;
            } else if (this.f == 127) {
                this.f = safedk_BufferedSource_readLong_c22b969460b281c7506c8389872bf575(this.b);
                if (this.f < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            this.g = 0L;
            if (this.i && this.f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (this.j) {
                safedk_BufferedSource_readFully_7854f42f637d0d3e340e239a9dfc3fba(this.b, this.k);
            }
        } catch (Throwable th) {
            safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.b), jSafedk_Timeout_timeoutNanos_2c22002cb5e3b5a7c29012b1f68d627e, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    final void b() throws IOException {
        Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
        if (this.g < this.f) {
            if (this.a) {
                safedk_BufferedSource_readFully_21947428b7e5c6c768521087e8d7c913(this.b, bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, this.f);
            } else {
                while (this.g < this.f) {
                    int iSafedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d = safedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d(this.b, this.l, 0, (int) Math.min(this.f - this.g, this.l.length));
                    if (iSafedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d == -1) {
                        throw new EOFException();
                    }
                    WebSocketProtocol.a(this.l, iSafedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d, this.k, this.g);
                    safedk_Buffer_write_39b9cc94249d58f65dc0b76d863a8534(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, this.l, 0, iSafedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d);
                    this.g += (long) iSafedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d;
                }
            }
        }
        switch (this.e) {
            case 8:
                short sSafedk_Buffer_readShort_1c97d0fd7625b778a77adff420cd18f4 = 1005;
                String strSafedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82 = "";
                long jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a = safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                if (jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a != 0) {
                    sSafedk_Buffer_readShort_1c97d0fd7625b778a77adff420cd18f4 = safedk_Buffer_readShort_1c97d0fd7625b778a77adff420cd18f4(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                    strSafedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82 = safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                    String strA = WebSocketProtocol.a(sSafedk_Buffer_readShort_1c97d0fd7625b778a77adff420cd18f4);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                }
                this.c.onReadClose(sSafedk_Buffer_readShort_1c97d0fd7625b778a77adff420cd18f4, strSafedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82);
                this.d = true;
                return;
            case 9:
                this.c.onReadPing(safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740));
                return;
            case 10:
                this.c.onReadPong(safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740));
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.e));
        }
    }

    private void c() throws IOException {
        while (!this.d) {
            a();
            if (this.i) {
                b();
            } else {
                return;
            }
        }
    }

    final void a(Buffer buffer) throws IOException {
        long jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
        while (!this.d) {
            if (this.g == this.f) {
                if (!this.h) {
                    c();
                    if (this.e != 0) {
                        throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.e));
                    }
                    if (this.h && this.f == 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            long j = this.f - this.g;
            if (this.j) {
                jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 = safedk_BufferedSource_read_bd218031733cf9696a1057105c0bd80d(this.b, this.l, 0, (int) Math.min(j, this.l.length));
                if (jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 == -1) {
                    throw new EOFException();
                }
                WebSocketProtocol.a(this.l, jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21, this.k, this.g);
                safedk_Buffer_write_39b9cc94249d58f65dc0b76d863a8534(buffer, this.l, 0, (int) jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21);
            } else {
                jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 = safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(this.b, buffer, j);
                if (jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 == -1) {
                    throw new EOFException();
                }
            }
            this.g += jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
        }
        throw new IOException("closed");
    }
}
