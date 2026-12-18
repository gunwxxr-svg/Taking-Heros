package okhttp3.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes3.dex */
final class Http2Writer implements Closeable {
    private static final Logger logger = null;
    private final boolean client;
    private boolean closed;
    private final Buffer hpackBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
    final Hpack.Writer hpackWriter = new Hpack.Writer(this.hpackBuffer);
    private int maxFrameSize = 16384;
    private final BufferedSink sink;

    static {
        com.safedk.android.utils.Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Http2Writer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Http2Writer;-><clinit>()V");
            safedk_Http2Writer_clinit_de90d62398f8bbed3ea56120800fbd62();
            startTimeStats.stopMeasure("Lokhttp3/internal/http2/Http2Writer;-><clinit>()V");
        }
    }

    public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
        return buffer;
    }

    public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
        long size = p0.size();
        startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
        return size;
    }

    public static void safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(BufferedSink p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->close()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->close()V");
        }
    }

    public static void safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(BufferedSink p0) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->flush()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(BufferedSink p0, int p1) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
        return bufferedSinkWriteByte;
    }

    public static BufferedSink safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(BufferedSink p0, int p1) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeInt(I)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeInt(I)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteInt = p0.writeInt(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeInt(I)Lokio/BufferedSink;");
        return bufferedSinkWriteInt;
    }

    public static BufferedSink safedk_BufferedSink_writeShort_7f38eed584d69b74218f0610c5b5024a(BufferedSink p0, int p1) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeShort(I)Lokio/BufferedSink;");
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
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write([B)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write([B)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->write([B)Lokio/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static void safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(BufferedSink p0, Buffer p1, long p2) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
            p0.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
        }
    }

    public static String safedk_ByteString_hex_06d4cad64cb611753adfdcb10e5d5a31(ByteString p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->hex()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->hex()Ljava/lang/String;");
        String strHex = p0.hex();
        startTimeStats.stopMeasure("Lokio/ByteString;->hex()Ljava/lang/String;");
        return strHex;
    }

    public static byte[] safedk_ByteString_toByteArray_8b983285744dfd4d732f555b59879fc9(ByteString p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->toByteArray()[B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->toByteArray()[B");
        byte[] byteArray = p0.toByteArray();
        startTimeStats.stopMeasure("Lokio/ByteString;->toByteArray()[B");
        return byteArray;
    }

    static void safedk_Http2Writer_clinit_de90d62398f8bbed3ea56120800fbd62() {
        logger = Logger.getLogger(Http2.class.getName());
    }

    public Http2Writer(BufferedSink sink, boolean client) {
        this.sink = sink;
        this.client = client;
    }

    public synchronized void connectionPreface() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (this.client) {
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(Util.format(">> CONNECTION %s", safedk_ByteString_hex_06d4cad64cb611753adfdcb10e5d5a31(Http2.CONNECTION_PREFACE)));
            }
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(this.sink, safedk_ByteString_toByteArray_8b983285744dfd4d732f555b59879fc9(Http2.CONNECTION_PREFACE));
            safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
        }
    }

    public synchronized void applyAndAckSettings(Settings peerSettings) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.maxFrameSize = peerSettings.getMaxFrameSize(this.maxFrameSize);
        if (peerSettings.getHeaderTableSize() != -1) {
            this.hpackWriter.setHeaderTableSizeSetting(peerSettings.getHeaderTableSize());
        }
        frameHeader(0, 0, (byte) 4, (byte) 1);
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public synchronized void pushPromise(int streamId, int promisedStreamId, List<Header> requestHeaders) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(requestHeaders);
        long byteCount = safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.hpackBuffer);
        int length = (int) Math.min(this.maxFrameSize - 4, byteCount);
        byte flags = byteCount == ((long) length) ? (byte) 4 : (byte) 0;
        frameHeader(streamId, length + 4, (byte) 5, flags);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, Integer.MAX_VALUE & promisedStreamId);
        safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(this.sink, this.hpackBuffer, length);
        if (byteCount > length) {
            writeContinuationFrames(streamId, byteCount - ((long) length));
        }
    }

    public synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public synchronized void synStream(boolean outFinished, int streamId, int associatedStreamId, List<Header> headerBlock) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        headers(outFinished, streamId, headerBlock);
    }

    public synchronized void synReply(boolean outFinished, int streamId, List<Header> headerBlock) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        headers(outFinished, streamId, headerBlock);
    }

    public synchronized void headers(int streamId, List<Header> headerBlock) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        headers(false, streamId, headerBlock);
    }

    public synchronized void rstStream(int streamId, ErrorCode errorCode) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        frameHeader(streamId, 4, (byte) 3, (byte) 0);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, errorCode.httpCode);
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public int maxDataLength() {
        return this.maxFrameSize;
    }

    public synchronized void data(boolean outFinished, int streamId, Buffer source, int byteCount) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        byte flags = outFinished ? (byte) 1 : (byte) 0;
        dataFrame(streamId, flags, source, byteCount);
    }

    void dataFrame(int streamId, byte flags, Buffer buffer, int byteCount) throws IOException {
        frameHeader(streamId, byteCount, (byte) 0, flags);
        if (byteCount > 0) {
            safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(this.sink, buffer, byteCount);
        }
    }

    public synchronized void settings(Settings settings) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        int length = settings.size() * 6;
        frameHeader(0, length, (byte) 4, (byte) 0);
        for (int i = 0; i < 10; i++) {
            if (settings.isSet(i)) {
                int id = i;
                if (id == 4) {
                    id = 3;
                } else if (id == 7) {
                    id = 4;
                }
                safedk_BufferedSink_writeShort_7f38eed584d69b74218f0610c5b5024a(this.sink, id);
                safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, settings.get(i));
            }
        }
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public synchronized void ping(boolean ack, int payload1, int payload2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        byte flags = ack ? (byte) 1 : (byte) 0;
        frameHeader(0, 8, (byte) 6, flags);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, payload1);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, payload2);
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public synchronized void goAway(int lastGoodStreamId, ErrorCode errorCode, byte[] debugData) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
        }
        int length = debugData.length + 8;
        frameHeader(0, length, (byte) 7, (byte) 0);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, lastGoodStreamId);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, errorCode.httpCode);
        if (debugData.length > 0) {
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(this.sink, debugData);
        }
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public synchronized void windowUpdate(int streamId, long windowSizeIncrement) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (windowSizeIncrement == 0 || windowSizeIncrement > 2147483647L) {
            throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(windowSizeIncrement));
        }
        frameHeader(streamId, 4, (byte) 8, (byte) 0);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, (int) windowSizeIncrement);
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public void frameHeader(int streamId, int length, byte type, byte flags) throws IOException {
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Http2.frameLog(false, streamId, length, type, flags));
        }
        if (length > this.maxFrameSize) {
            throw Http2.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(this.maxFrameSize), Integer.valueOf(length));
        }
        if ((Integer.MIN_VALUE & streamId) != 0) {
            throw Http2.illegalArgument("reserved bit set: %s", Integer.valueOf(streamId));
        }
        writeMedium(this.sink, length);
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, type & 255);
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.sink, flags & 255);
        safedk_BufferedSink_writeInt_a4cc0ee0c752bb414df861ca8c2838bc(this.sink, Integer.MAX_VALUE & streamId);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(this.sink);
    }

    private static void writeMedium(BufferedSink sink, int i) throws IOException {
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(sink, (i >>> 16) & 255);
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(sink, (i >>> 8) & 255);
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(sink, i & 255);
    }

    private void writeContinuationFrames(int streamId, long byteCount) throws IOException {
        while (byteCount > 0) {
            int length = (int) Math.min(this.maxFrameSize, byteCount);
            byteCount -= (long) length;
            frameHeader(streamId, length, (byte) 9, byteCount == 0 ? (byte) 4 : (byte) 0);
            safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(this.sink, this.hpackBuffer, length);
        }
    }

    void headers(boolean outFinished, int streamId, List<Header> headerBlock) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(headerBlock);
        long byteCount = safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.hpackBuffer);
        int length = (int) Math.min(this.maxFrameSize, byteCount);
        byte flags = byteCount == ((long) length) ? (byte) 4 : (byte) 0;
        if (outFinished) {
            flags = (byte) (flags | 1);
        }
        frameHeader(streamId, length, (byte) 1, flags);
        safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(this.sink, this.hpackBuffer, length);
        if (byteCount > length) {
            writeContinuationFrames(streamId, byteCount - ((long) length));
        }
    }
}
