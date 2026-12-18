package okhttp3.internal.cache2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes3.dex */
final class Relay {
    private static final long FILE_HEADER_SIZE = 32;
    static final ByteString PREFIX_CLEAN = null;
    static final ByteString PREFIX_DIRTY = null;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    final long bufferMaxSize;
    boolean complete;
    RandomAccessFile file;
    private final ByteString metadata;
    int sourceCount;
    Source upstream;
    long upstreamPos;
    Thread upstreamReader;
    final Buffer upstreamBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
    final Buffer buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/cache2/Relay;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/cache2/Relay;-><clinit>()V");
            safedk_Relay_clinit_1a7058db1e4e9c30b06bd75ee76421a5();
            startTimeStats.stopMeasure("Lokhttp3/internal/cache2/Relay;-><clinit>()V");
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

    public static ByteString safedk_Buffer_readByteString_20ae40b728b047c110ce6d85b3201051(Buffer p0, long p1) throws EOFException {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readByteString(J)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readByteString(J)Lokio/ByteString;");
        ByteString byteString = p0.readByteString(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->readByteString(J)Lokio/ByteString;");
        return byteString;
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

    public static long safedk_Buffer_readLong_69f4489ad0f9b634381d8727f0bf5948(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readLong()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readLong()J");
        long j = p0.readLong();
        startTimeStats.stopMeasure("Lokio/Buffer;->readLong()J");
        return j;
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

    public static Buffer safedk_Buffer_writeLong_915ef4219b95f128cc454f775748e652(Buffer p0, long p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeLong(J)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeLong(J)Lokio/Buffer;");
        Buffer bufferWriteLong = p0.writeLong(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeLong(J)Lokio/Buffer;");
        return bufferWriteLong;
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

    public static ByteString safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(String p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(p0);
        startTimeStats.stopMeasure("Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        return byteStringEncodeUtf8;
    }

    public static boolean safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(ByteString p0, Object p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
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

    static void safedk_Relay_clinit_1a7058db1e4e9c30b06bd75ee76421a5() {
        PREFIX_CLEAN = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("OkHttp cache v1\n");
        PREFIX_DIRTY = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("OkHttp DIRTY :(\n");
    }

    private Relay(RandomAccessFile file, Source upstream, long upstreamPos, ByteString metadata, long bufferMaxSize) {
        this.file = file;
        this.upstream = upstream;
        this.complete = upstream == null;
        this.upstreamPos = upstreamPos;
        this.metadata = metadata;
        this.bufferMaxSize = bufferMaxSize;
    }

    public static Relay edit(File file, Source upstream, ByteString metadata, long bufferMaxSize) throws IOException {
        RandomAccessFile randomAccessFile = OkHttpFilesBridge.randomAccessFileCtor(file, "rw");
        Relay result = new Relay(randomAccessFile, upstream, 0L, metadata, bufferMaxSize);
        randomAccessFile.setLength(0L);
        result.writeHeader(PREFIX_DIRTY, -1L, -1L);
        return result;
    }

    public static Relay read(File file) throws IOException {
        RandomAccessFile randomAccessFile = OkHttpFilesBridge.randomAccessFileCtor(file, "rw");
        FileOperator fileOperator = new FileOperator(randomAccessFile.getChannel());
        Buffer header = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        fileOperator.read(0L, header, 32L);
        ByteString prefix = safedk_Buffer_readByteString_20ae40b728b047c110ce6d85b3201051(header, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(PREFIX_CLEAN));
        if (!safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(prefix, PREFIX_CLEAN)) {
            throw new IOException("unreadable cache file");
        }
        long upstreamSize = safedk_Buffer_readLong_69f4489ad0f9b634381d8727f0bf5948(header);
        long metadataSize = safedk_Buffer_readLong_69f4489ad0f9b634381d8727f0bf5948(header);
        Buffer metadataBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        fileOperator.read(32 + upstreamSize, metadataBuffer, metadataSize);
        ByteString metadata = safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(metadataBuffer);
        return new Relay(randomAccessFile, null, upstreamSize, metadata, 0L);
    }

    private void writeHeader(ByteString prefix, long upstreamSize, long metadataSize) throws IOException {
        Buffer header = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(header, prefix);
        safedk_Buffer_writeLong_915ef4219b95f128cc454f775748e652(header, upstreamSize);
        safedk_Buffer_writeLong_915ef4219b95f128cc454f775748e652(header, metadataSize);
        if (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(header) != 32) {
            throw new IllegalArgumentException();
        }
        FileOperator fileOperator = new FileOperator(this.file.getChannel());
        fileOperator.write(0L, header, 32L);
    }

    private void writeMetadata(long upstreamSize) throws IOException {
        Buffer metadataBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(metadataBuffer, this.metadata);
        FileOperator fileOperator = new FileOperator(this.file.getChannel());
        fileOperator.write(32 + upstreamSize, metadataBuffer, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(this.metadata));
    }

    void commit(long upstreamSize) throws IOException {
        writeMetadata(upstreamSize);
        this.file.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, upstreamSize, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(this.metadata));
        this.file.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
        }
        Util.closeQuietly(this.upstream);
        this.upstream = null;
    }

    boolean isClosed() {
        return this.file == null;
    }

    public ByteString metadata() {
        return this.metadata;
    }

    public Source newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    class RelaySource implements Source {
        private FileOperator fileOperator;
        private long sourcePos;
        private final Timeout timeout = safedk_Timeout_init_c9225cce38e6a634c4218cb1b3b877be();

        public static Buffer safedk_Buffer_clone_5f1931c09cfb419d24778482570f03fa(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->clone()Lokio/Buffer;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->clone()Lokio/Buffer;");
            Buffer bufferClone = p0.clone();
            startTimeStats.stopMeasure("Lokio/Buffer;->clone()Lokio/Buffer;");
            return bufferClone;
        }

        public static Buffer safedk_Buffer_copyTo_53c4aa796e22e1093b8a092f36e7316c(Buffer p0, Buffer p1, long p2, long p3) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;");
            Buffer bufferCopyTo = p0.copyTo(p1, p2, p3);
            startTimeStats.stopMeasure("Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;");
            return bufferCopyTo;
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

        public static void safedk_Buffer_skip_8153ae3c10ef8c9f76e8c76a4d1bb81c(Buffer p0, long p1) throws EOFException {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->skip(J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Buffer;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/Buffer;->skip(J)V");
            }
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

        public static long safedk_Source_read_92ea302c031e5d777e04a139f02c8068(Source p0, Buffer p1, long p2) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/Source;->read(Lokio/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Source;->read(Lokio/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/Source;->read(Lokio/Buffer;J)J");
            return j;
        }

        public static Timeout safedk_Timeout_init_c9225cce38e6a634c4218cb1b3b877be() {
            Logger.d("Okio|SafeDK: Call> Lokio/Timeout;-><init>()V");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Timeout;-><init>()V");
            Timeout timeout = new Timeout();
            startTimeStats.stopMeasure("Lokio/Timeout;-><init>()V");
            return timeout;
        }

        public static void safedk_Timeout_waitUntilNotified_b502b7aa4020e66ae20c697adb20c248(Timeout p0, Object p1) throws InterruptedIOException {
            Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->waitUntilNotified(Ljava/lang/Object;)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Timeout;->waitUntilNotified(Ljava/lang/Object;)V");
                p0.waitUntilNotified(p1);
                startTimeStats.stopMeasure("Lokio/Timeout;->waitUntilNotified(Ljava/lang/Object;)V");
            }
        }

        RelaySource() {
            this.fileOperator = new FileOperator(Relay.this.file.getChannel());
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            long upstreamPos;
            int source;
            if (this.fileOperator == null) {
                throw new IllegalStateException("closed");
            }
            synchronized (Relay.this) {
                while (true) {
                    long j = this.sourcePos;
                    upstreamPos = Relay.this.upstreamPos;
                    if (j == upstreamPos) {
                        if (!Relay.this.complete) {
                            if (Relay.this.upstreamReader != null) {
                                safedk_Timeout_waitUntilNotified_b502b7aa4020e66ae20c697adb20c248(this.timeout, Relay.this);
                            } else {
                                Relay.this.upstreamReader = Thread.currentThread();
                                source = 1;
                                break;
                            }
                        } else {
                            return -1L;
                        }
                    } else {
                        long bufferPos = upstreamPos - safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Relay.this.buffer);
                        if (this.sourcePos < bufferPos) {
                            source = 2;
                            break;
                        }
                        long bytesToRead = Math.min(byteCount, upstreamPos - this.sourcePos);
                        safedk_Buffer_copyTo_53c4aa796e22e1093b8a092f36e7316c(Relay.this.buffer, sink, this.sourcePos - bufferPos, bytesToRead);
                        this.sourcePos += bytesToRead;
                        return bytesToRead;
                    }
                }
                if (source == 2) {
                    long bytesToRead2 = Math.min(byteCount, upstreamPos - this.sourcePos);
                    this.fileOperator.read(32 + this.sourcePos, sink, bytesToRead2);
                    this.sourcePos += bytesToRead2;
                    return bytesToRead2;
                }
                try {
                    long upstreamBytesRead = safedk_Source_read_92ea302c031e5d777e04a139f02c8068(Relay.this.upstream, Relay.this.upstreamBuffer, Relay.this.bufferMaxSize);
                    if (upstreamBytesRead == -1) {
                        Relay.this.commit(upstreamPos);
                        synchronized (Relay.this) {
                            Relay.this.upstreamReader = null;
                            Relay.this.notifyAll();
                        }
                        return -1L;
                    }
                    long bytesRead = Math.min(upstreamBytesRead, byteCount);
                    safedk_Buffer_copyTo_53c4aa796e22e1093b8a092f36e7316c(Relay.this.upstreamBuffer, sink, 0L, bytesRead);
                    this.sourcePos += bytesRead;
                    this.fileOperator.write(32 + upstreamPos, safedk_Buffer_clone_5f1931c09cfb419d24778482570f03fa(Relay.this.upstreamBuffer), upstreamBytesRead);
                    synchronized (Relay.this) {
                        safedk_Buffer_write_bd511896b88b7b49d97246aedcde9b39(Relay.this.buffer, Relay.this.upstreamBuffer, upstreamBytesRead);
                        if (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Relay.this.buffer) > Relay.this.bufferMaxSize) {
                            safedk_Buffer_skip_8153ae3c10ef8c9f76e8c76a4d1bb81c(Relay.this.buffer, safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Relay.this.buffer) - Relay.this.bufferMaxSize);
                        }
                        Relay.this.upstreamPos += upstreamBytesRead;
                    }
                    synchronized (Relay.this) {
                        Relay.this.upstreamReader = null;
                        Relay.this.notifyAll();
                    }
                    return bytesRead;
                } catch (Throwable th) {
                    synchronized (Relay.this) {
                        Relay.this.upstreamReader = null;
                        Relay.this.notifyAll();
                        throw th;
                    }
                }
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.fileOperator != null) {
                this.fileOperator = null;
                RandomAccessFile fileToClose = null;
                synchronized (Relay.this) {
                    Relay.this.sourceCount--;
                    if (Relay.this.sourceCount == 0) {
                        fileToClose = Relay.this.file;
                        Relay.this.file = null;
                    }
                }
                if (fileToClose != null) {
                    Util.closeQuietly(fileToClose);
                }
            }
        }
    }
}
