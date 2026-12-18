package okhttp3.internal.ws;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
final class WebSocketReader {
    boolean closed;
    long frameBytesRead;
    final FrameCallback frameCallback;
    long frameLength;
    final boolean isClient;
    boolean isControlFrame;
    boolean isFinalFrame;
    boolean isMasked;
    int opcode;
    final BufferedSource source;
    final byte[] maskKey = new byte[4];
    final byte[] maskBuffer = new byte[8192];

    /* JADX INFO: loaded from: classes2.dex */
    public interface FrameCallback {
        void onReadClose(int i, String str);

        void onReadMessage(String str) throws IOException;

        void onReadMessage(ByteString byteString) throws IOException;

        void onReadPing(ByteString byteString);

        void onReadPong(ByteString byteString);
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

    public static short safedk_Buffer_readShort_ce856ba24c568a3dc53c444b14add0b5(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readShort()S");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (short) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readShort()S");
        short s = p0.readShort();
        startTimeStats.stopMeasure("Lokio/Buffer;->readShort()S");
        return s;
    }

    public static String safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        String utf8 = p0.readUtf8();
        startTimeStats.stopMeasure("Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        return utf8;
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

    public static Buffer safedk_Buffer_write_7e06394944327ebf430f52e8c467c7fc(Buffer p0, byte[] p1, int p2, int p3) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write([BII)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->write([BII)Lokio/Buffer;");
        Buffer bufferWrite = p0.write(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/Buffer;->write([BII)Lokio/Buffer;");
        return bufferWrite;
    }

    public static byte safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByte()B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByte()B");
        byte b = p0.readByte();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readByte()B");
        return b;
    }

    public static void safedk_BufferedSource_readFully_260a1e526b5cbc4e8c9b78449dc7032d(BufferedSource p0, byte[] p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readFully([B)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readFully([B)V");
            p0.readFully(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readFully([B)V");
        }
    }

    public static void safedk_BufferedSource_readFully_40f7be4a2c8344866b044cac29c37cba(BufferedSource p0, Buffer p1, long p2) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readFully(Lokio/Buffer;J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readFully(Lokio/Buffer;J)V");
            p0.readFully(p1, p2);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readFully(Lokio/Buffer;J)V");
        }
    }

    public static long safedk_BufferedSource_readLong_b1d84b80f2d7f26da87768bb93bd4993(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readLong()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readLong()J");
        long j = p0.readLong();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readLong()J");
        return j;
    }

    public static short safedk_BufferedSource_readShort_c9e22644077ebc2ae41e0111db719b43(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readShort()S");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (short) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readShort()S");
        short s = p0.readShort();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readShort()S");
        return s;
    }

    public static long safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(BufferedSource p0, Buffer p1, long p2) {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
        long j = p0.read(p1, p2);
        startTimeStats.stopMeasure("Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
        return j;
    }

    public static int safedk_BufferedSource_read_f3240291b1f48b215ab136c9432739c7(BufferedSource p0, byte[] p1, int p2, int p3) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->read([BII)I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->read([BII)I");
        int i = p0.read(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/BufferedSource;->read([BII)I");
        return i;
    }

    public static Timeout safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(BufferedSource p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->timeout()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->timeout()Lokio/Timeout;");
        Timeout timeout = p0.timeout();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->timeout()Lokio/Timeout;");
        return timeout;
    }

    public static Timeout safedk_Timeout_clearTimeout_eb609da35ecd56b81d3fa59f568dfda6(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->clearTimeout()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->clearTimeout()Lokio/Timeout;");
        Timeout timeoutClearTimeout = p0.clearTimeout();
        startTimeStats.stopMeasure("Lokio/Timeout;->clearTimeout()Lokio/Timeout;");
        return timeoutClearTimeout;
    }

    public static long safedk_Timeout_timeoutNanos_c8e0eaf8b532b0bf093c2a903f5855bb(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->timeoutNanos()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->timeoutNanos()J");
        long jTimeoutNanos = p0.timeoutNanos();
        startTimeStats.stopMeasure("Lokio/Timeout;->timeoutNanos()J");
        return jTimeoutNanos;
    }

    public static Timeout safedk_Timeout_timeout_621320a29b9a7bb8be971d2f4732f87d(Timeout p0, long p1, TimeUnit p2) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;");
        Timeout timeout = p0.timeout(p1, p2);
        startTimeStats.stopMeasure("Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;");
        return timeout;
    }

    WebSocketReader(boolean isClient, BufferedSource source, FrameCallback frameCallback) {
        if (source == null) {
            throw new NullPointerException("source == null");
        }
        if (frameCallback == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.isClient = isClient;
        this.source = source;
        this.frameCallback = frameCallback;
    }

    void processNextFrame() throws IOException {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }

    private void readHeader() throws IOException {
        String str;
        if (this.closed) {
            throw new IOException("closed");
        }
        long timeoutBefore = safedk_Timeout_timeoutNanos_c8e0eaf8b532b0bf093c2a903f5855bb(safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(this.source));
        safedk_Timeout_clearTimeout_eb609da35ecd56b81d3fa59f568dfda6(safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(this.source));
        try {
            int b0 = safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255;
            safedk_Timeout_timeout_621320a29b9a7bb8be971d2f4732f87d(safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(this.source), timeoutBefore, TimeUnit.NANOSECONDS);
            this.opcode = b0 & 15;
            this.isFinalFrame = (b0 & 128) != 0;
            this.isControlFrame = (b0 & 8) != 0;
            if (this.isControlFrame && !this.isFinalFrame) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean reservedFlag1 = (b0 & 64) != 0;
            boolean reservedFlag2 = (b0 & 32) != 0;
            boolean reservedFlag3 = (b0 & 16) != 0;
            if (reservedFlag1 || reservedFlag2 || reservedFlag3) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            int b1 = safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255;
            this.isMasked = (b1 & 128) != 0;
            if (this.isMasked == this.isClient) {
                if (this.isClient) {
                    str = "Server-sent frames must not be masked.";
                } else {
                    str = "Client-sent frames must be masked.";
                }
                throw new ProtocolException(str);
            }
            this.frameLength = b1 & 127;
            if (this.frameLength == 126) {
                this.frameLength = ((long) safedk_BufferedSource_readShort_c9e22644077ebc2ae41e0111db719b43(this.source)) & 65535;
            } else if (this.frameLength == 127) {
                this.frameLength = safedk_BufferedSource_readLong_b1d84b80f2d7f26da87768bb93bd4993(this.source);
                if (this.frameLength < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            this.frameBytesRead = 0L;
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (this.isMasked) {
                safedk_BufferedSource_readFully_260a1e526b5cbc4e8c9b78449dc7032d(this.source, this.maskKey);
            }
        } catch (Throwable th) {
            safedk_Timeout_timeout_621320a29b9a7bb8be971d2f4732f87d(safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(this.source), timeoutBefore, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private void readControlFrame() throws IOException {
        Buffer buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        if (this.frameBytesRead < this.frameLength) {
            if (this.isClient) {
                safedk_BufferedSource_readFully_40f7be4a2c8344866b044cac29c37cba(this.source, buffer, this.frameLength);
            } else {
                while (this.frameBytesRead < this.frameLength) {
                    int toRead = (int) Math.min(this.frameLength - this.frameBytesRead, this.maskBuffer.length);
                    int read = safedk_BufferedSource_read_f3240291b1f48b215ab136c9432739c7(this.source, this.maskBuffer, 0, toRead);
                    if (read == -1) {
                        throw new EOFException();
                    }
                    WebSocketProtocol.toggleMask(this.maskBuffer, read, this.maskKey, this.frameBytesRead);
                    safedk_Buffer_write_7e06394944327ebf430f52e8c467c7fc(buffer, this.maskBuffer, 0, read);
                    this.frameBytesRead += (long) read;
                }
            }
        }
        switch (this.opcode) {
            case 8:
                int code = 1005;
                String reason = "";
                long bufferSize = safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(buffer);
                if (bufferSize == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (bufferSize != 0) {
                    code = safedk_Buffer_readShort_ce856ba24c568a3dc53c444b14add0b5(buffer);
                    reason = safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(buffer);
                    String codeExceptionMessage = WebSocketProtocol.closeCodeExceptionMessage(code);
                    if (codeExceptionMessage != null) {
                        throw new ProtocolException(codeExceptionMessage);
                    }
                }
                this.frameCallback.onReadClose(code, reason);
                this.closed = true;
                return;
            case 9:
                this.frameCallback.onReadPing(safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(buffer));
                return;
            case 10:
                this.frameCallback.onReadPong(safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(buffer));
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.opcode));
        }
    }

    private void readMessageFrame() throws IOException {
        int opcode = this.opcode;
        if (opcode != 1 && opcode != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(opcode));
        }
        Buffer message = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        readMessage(message);
        if (opcode == 1) {
            this.frameCallback.onReadMessage(safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(message));
        } else {
            this.frameCallback.onReadMessage(safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(message));
        }
    }

    void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            if (this.isControlFrame) {
                readControlFrame();
            } else {
                return;
            }
        }
    }

    private void readMessage(Buffer sink) throws IOException {
        long read;
        while (!this.closed) {
            if (this.frameBytesRead == this.frameLength) {
                if (!this.isFinalFrame) {
                    readUntilNonControlFrame();
                    if (this.opcode != 0) {
                        throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.opcode));
                    }
                    if (this.isFinalFrame && this.frameLength == 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            long toRead = this.frameLength - this.frameBytesRead;
            if (this.isMasked) {
                read = safedk_BufferedSource_read_f3240291b1f48b215ab136c9432739c7(this.source, this.maskBuffer, 0, (int) Math.min(toRead, this.maskBuffer.length));
                if (read == -1) {
                    throw new EOFException();
                }
                WebSocketProtocol.toggleMask(this.maskBuffer, read, this.maskKey, this.frameBytesRead);
                safedk_Buffer_write_7e06394944327ebf430f52e8c467c7fc(sink, this.maskBuffer, 0, (int) read);
            } else {
                read = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(this.source, sink, toRead);
                if (read == -1) {
                    throw new EOFException();
                }
            }
            this.frameBytesRead += read;
        }
        throw new IOException("closed");
    }
}
