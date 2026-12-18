package okhttp3.internal.ws;

import android.support.v4.media.session.PlaybackStateCompat;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Random;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
final class WebSocketWriter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    boolean activeWriter;
    final Buffer buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
    final FrameSink frameSink = new FrameSink();
    final boolean isClient;
    final byte[] maskBuffer;
    final byte[] maskKey;
    final Random random;
    final BufferedSink sink;
    boolean writerClosed;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/ws/WebSocketWriter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/ws/WebSocketWriter;-><clinit>()V");
            safedk_WebSocketWriter_clinit_600e004b390f9728777500501dfc0343();
            startTimeStats.stopMeasure("Lokhttp3/internal/ws/WebSocketWriter;-><clinit>()V");
        }
    }

    public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
        return buffer;
    }

    public static ByteString safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readByteString()Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readByteString()Lokio/ByteString;");
        ByteString byteString = p0.readByteString();
        startTimeStats.stopMeasure("Lokio/Buffer;->readByteString()Lokio/ByteString;");
        return byteString;
    }

    public static int safedk_Buffer_read_8151ce0f66be56e1462f72146ac0a124(Buffer p0, byte[] p1, int p2, int p3) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->read([BII)I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->read([BII)I");
        int i = p0.read(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/Buffer;->read([BII)I");
        return i;
    }

    public static Buffer safedk_Buffer_writeShort_79871ed22b6aeb25db62754085f27755(Buffer p0, int p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeShort(I)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeShort(I)Lokio/Buffer;");
        Buffer bufferWriteShort = p0.writeShort(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeShort(I)Lokio/Buffer;");
        return bufferWriteShort;
    }

    public static Buffer safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(Buffer p0, ByteString p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;");
        Buffer bufferWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;");
        return bufferWrite;
    }

    public static BufferedSink safedk_BufferedSink_emit_e47d10f91c9526d76bfe9d8b57da16e4(BufferedSink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->emit()Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->emit()Lokio/BufferedSink;");
        BufferedSink bufferedSinkEmit = p0.emit();
        startTimeStats.stopMeasure("Lokio/BufferedSink;->emit()Lokio/BufferedSink;");
        return bufferedSinkEmit;
    }

    public static void safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(BufferedSink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->flush()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(BufferedSink p0, int p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
        return bufferedSinkWriteByte;
    }

    public static BufferedSink safedk_BufferedSink_writeLong_8c661681a14cb1df7f2995596b7bd0cb(BufferedSink p0, long p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeLong(J)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeLong(J)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteLong = p0.writeLong(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeLong(J)Lokio/BufferedSink;");
        return bufferedSinkWriteLong;
    }

    public static BufferedSink safedk_BufferedSink_writeShort_7f38eed584d69b74218f0610c5b5024a(BufferedSink p0, int p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeShort(I)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeShort(I)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteShort = p0.writeShort(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeShort(I)Lokio/BufferedSink;");
        return bufferedSinkWriteShort;
    }

    public static BufferedSink safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(BufferedSink p0, byte[] p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write([B)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write([B)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->write([B)Lokio/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static BufferedSink safedk_BufferedSink_write_b5bde26a0d1028c9c55147d7464b0f95(BufferedSink p0, byte[] p1, int p2, int p3) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write([BII)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write([BII)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->write([BII)Lokio/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static void safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(BufferedSink p0, Buffer p1, long p2) {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
            p0.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
        }
    }

    public static BufferedSink safedk_BufferedSink_write_fe694b3ed706f1212acdf48125d5f453(BufferedSink p0, ByteString p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write(Lokio/ByteString;)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write(Lokio/ByteString;)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->write(Lokio/ByteString;)Lokio/BufferedSink;");
        return bufferedSinkWrite;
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

    public static byte[] safedk_ByteString_toByteArray_8b983285744dfd4d732f555b59879fc9(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->toByteArray()[B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->toByteArray()[B");
        byte[] byteArray = p0.toByteArray();
        startTimeStats.stopMeasure("Lokio/ByteString;->toByteArray()[B");
        return byteArray;
    }

    public static ByteString safedk_getSField_ByteString_EMPTY_6b45773c62fc1f12deab3374d78e1bba() {
        Logger.d("Okio|SafeDK: SField> Lokio/ByteString;->EMPTY:Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->EMPTY:Lokio/ByteString;");
        ByteString byteString = ByteString.EMPTY;
        startTimeStats.stopMeasure("Lokio/ByteString;->EMPTY:Lokio/ByteString;");
        return byteString;
    }

    static void safedk_WebSocketWriter_clinit_600e004b390f9728777500501dfc0343() {
        $assertionsDisabled = !WebSocketWriter.class.desiredAssertionStatus();
    }

    WebSocketWriter(boolean isClient, BufferedSink sink, Random random) {
        if (sink == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.isClient = isClient;
        this.sink = sink;
        this.random = random;
        this.maskKey = isClient ? new byte[4] : null;
        this.maskBuffer = isClient ? new byte[8192] : null;
    }

    void writePing(ByteString payload) throws IOException {
        synchronized (this) {
            writeControlFrameSynchronized(9, payload);
        }
    }

    void writePong(ByteString payload) throws IOException {
        synchronized (this) {
            writeControlFrameSynchronized(10, payload);
        }
    }

    void writeClose(int code, ByteString reason) throws IOException {
        ByteString payload = safedk_getSField_ByteString_EMPTY_6b45773c62fc1f12deab3374d78e1bba();
        if (code != 0 || reason != null) {
            if (code != 0) {
                WebSocketProtocol.validateCloseCode(code);
            }
            Buffer buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
            safedk_Buffer_writeShort_79871ed22b6aeb25db62754085f27755(buffer, code);
            if (reason != null) {
                safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(buffer, reason);
            }
            payload = safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(buffer);
        }
        synchronized (this) {
            try {
                writeControlFrameSynchronized(8, payload);
                this.writerClosed = true;
            } catch (Throwable th) {
                this.writerClosed = true;
                throw th;
            }
        }
    }

    private void writeControlFrameSynchronized(int opcode, ByteString payload) throws IOException {
        if (!$assertionsDisabled && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int length = safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(payload);
        if (length > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        int b0 = opcode | 128;
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, b0);
        if (!this.isClient) {
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, length);
            safedk_BufferedSink_write_fe694b3ed706f1212acdf48125d5f453(this.sink, payload);
        } else {
            int b1 = length | 128;
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, b1);
            this.random.nextBytes(this.maskKey);
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(this.sink, this.maskKey);
            byte[] bytes = safedk_ByteString_toByteArray_8b983285744dfd4d732f555b59879fc9(payload);
            WebSocketProtocol.toggleMask(bytes, bytes.length, this.maskKey, 0L);
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(this.sink, bytes);
        }
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    Sink newMessageSink(int formatOpcode, long contentLength) {
        if (this.activeWriter) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.activeWriter = true;
        this.frameSink.formatOpcode = formatOpcode;
        this.frameSink.contentLength = contentLength;
        this.frameSink.isFirstFrame = true;
        this.frameSink.closed = false;
        return this.frameSink;
    }

    void writeMessageFrameSynchronized(int formatOpcode, long byteCount, boolean isFirstFrame, boolean isFinal) throws IOException {
        if (!$assertionsDisabled && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int b0 = isFirstFrame ? formatOpcode : 0;
        if (isFinal) {
            b0 |= 128;
        }
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, b0);
        int b1 = 0;
        if (this.isClient) {
            b1 = 0 | 128;
        }
        if (byteCount <= 125) {
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, b1 | ((int) byteCount));
        } else if (byteCount <= 65535) {
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, b1 | 126);
            safedk_BufferedSink_writeShort_7f38eed584d69b74218f0610c5b5024a(this.sink, (int) byteCount);
        } else {
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, b1 | 127);
            safedk_BufferedSink_writeLong_8c661681a14cb1df7f2995596b7bd0cb(this.sink, byteCount);
        }
        if (this.isClient) {
            this.random.nextBytes(this.maskKey);
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(this.sink, this.maskKey);
            long written = 0;
            while (written < byteCount) {
                int toRead = (int) Math.min(byteCount, this.maskBuffer.length);
                int read = safedk_Buffer_read_8151ce0f66be56e1462f72146ac0a124(this.buffer, this.maskBuffer, 0, toRead);
                if (read == -1) {
                    throw new AssertionError();
                }
                WebSocketProtocol.toggleMask(this.maskBuffer, read, this.maskKey, written);
                safedk_BufferedSink_write_b5bde26a0d1028c9c55147d7464b0f95(this.sink, this.maskBuffer, 0, read);
                written += (long) read;
            }
        } else {
            safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(this.sink, this.buffer, byteCount);
        }
        safedk_BufferedSink_emit_e47d10f91c9526d76bfe9d8b57da16e4(this.sink);
    }

    /* JADX INFO: loaded from: classes3.dex */
    final class FrameSink implements Sink {
        boolean closed;
        long contentLength;
        int formatOpcode;
        boolean isFirstFrame;

        public static long safedk_Buffer_completeSegmentByteCount_27b468b980e072a49b062370cbb5b652(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->completeSegmentByteCount()J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->completeSegmentByteCount()J");
            long jCompleteSegmentByteCount = p0.completeSegmentByteCount();
            startTimeStats.stopMeasure("Lokio/Buffer;->completeSegmentByteCount()J");
            return jCompleteSegmentByteCount;
        }

        public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
            return size;
        }

        public static void safedk_Buffer_write_bd511896b88b7b49d97246aedcde9b39(Buffer p0, Buffer p1, long p2) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write(Lokio/Buffer;J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Buffer;->write(Lokio/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/Buffer;->write(Lokio/Buffer;J)V");
            }
        }

        public static Timeout safedk_BufferedSink_timeout_6ed9375b24a13dca16596ebebc115d9b(BufferedSink p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            return timeout;
        }

        FrameSink() {
        }

        @Override // okio.Sink
        public void write(Buffer source, long byteCount) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            safedk_Buffer_write_bd511896b88b7b49d97246aedcde9b39(WebSocketWriter.this.buffer, source, byteCount);
            boolean deferWrite = this.isFirstFrame && this.contentLength != -1 && safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(WebSocketWriter.this.buffer) > this.contentLength - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long emitCount = safedk_Buffer_completeSegmentByteCount_27b468b980e072a49b062370cbb5b652(WebSocketWriter.this.buffer);
            if (emitCount > 0 && !deferWrite) {
                synchronized (WebSocketWriter.this) {
                    WebSocketWriter.this.writeMessageFrameSynchronized(this.formatOpcode, emitCount, this.isFirstFrame, false);
                }
                this.isFirstFrame = false;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            synchronized (WebSocketWriter.this) {
                WebSocketWriter.this.writeMessageFrameSynchronized(this.formatOpcode, safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(WebSocketWriter.this.buffer), this.isFirstFrame, false);
            }
            this.isFirstFrame = false;
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return safedk_BufferedSink_timeout_6ed9375b24a13dca16596ebebc115d9b(WebSocketWriter.this.sink);
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            synchronized (WebSocketWriter.this) {
                WebSocketWriter.this.writeMessageFrameSynchronized(this.formatOpcode, safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(WebSocketWriter.this.buffer), this.isFirstFrame, true);
            }
            this.closed = true;
            WebSocketWriter.this.activeWriter = false;
        }
    }
}
