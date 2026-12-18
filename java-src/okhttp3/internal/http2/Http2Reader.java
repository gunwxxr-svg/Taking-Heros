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
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes3.dex */
final class Http2Reader implements Closeable {
    static final Logger logger = null;
    private final boolean client;
    private final ContinuationSource continuation;
    final Hpack.Reader hpackReader;
    private final BufferedSource source;

    /* JADX INFO: loaded from: classes.dex */
    interface Handler {
        void ackSettings();

        void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j);

        void data(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        void goAway(int i, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z, int i, int i2, List<Header> list);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, List<Header> list) throws IOException;

        void rstStream(int i, ErrorCode errorCode);

        void settings(boolean z, Settings settings);

        void windowUpdate(int i, long j);
    }

    static {
        com.safedk.android.utils.Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Http2Reader;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Http2Reader;-><clinit>()V");
            safedk_Http2Reader_clinit_2d633feba9c34c1860a40c909a40f7d3();
            startTimeStats.stopMeasure("Lokhttp3/internal/http2/Http2Reader;-><clinit>()V");
        }
    }

    public static void safedk_BufferedSource_close_2af71e1c935a5260ea889570f9938b31(BufferedSource p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->close()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->close()V");
        }
    }

    public static ByteString safedk_BufferedSource_readByteString_45b4e4a57751b579f4b587bbf19e005d(BufferedSource p0, long p1) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;");
        ByteString byteString = p0.readByteString(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;");
        return byteString;
    }

    public static byte safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByte()B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByte()B");
        byte b = p0.readByte();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readByte()B");
        return b;
    }

    public static int safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readInt()I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readInt()I");
        int i = p0.readInt();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readInt()I");
        return i;
    }

    public static short safedk_BufferedSource_readShort_c9e22644077ebc2ae41e0111db719b43(BufferedSource p0) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readShort()S");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (short) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readShort()S");
        short s = p0.readShort();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readShort()S");
        return s;
    }

    public static void safedk_BufferedSource_require_9274cf6e75b3bbc84d77e1ac41db79fd(BufferedSource p0, long p1) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->require(J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->require(J)V");
            p0.require(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->require(J)V");
        }
    }

    public static void safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(BufferedSource p0, long p1) throws IOException {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->skip(J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->skip(J)V");
            p0.skip(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->skip(J)V");
        }
    }

    public static boolean safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(ByteString p0, Object p1) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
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

    public static int safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(ByteString p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/ByteString;->size()I");
        return size;
    }

    public static String safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(ByteString p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    public static ByteString safedk_getSField_ByteString_EMPTY_6b45773c62fc1f12deab3374d78e1bba() {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: SField> Lokio/ByteString;->EMPTY:Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->EMPTY:Lokio/ByteString;");
        ByteString byteString = ByteString.EMPTY;
        startTimeStats.stopMeasure("Lokio/ByteString;->EMPTY:Lokio/ByteString;");
        return byteString;
    }

    static void safedk_Http2Reader_clinit_2d633feba9c34c1860a40c909a40f7d3() {
        logger = Logger.getLogger(Http2.class.getName());
    }

    public Http2Reader(BufferedSource source, boolean client) {
        this.source = source;
        this.client = client;
        this.continuation = new ContinuationSource(this.source);
        this.hpackReader = new Hpack.Reader(4096, this.continuation);
    }

    public void readConnectionPreface(Handler handler) throws IOException {
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw Http2.ioException("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        ByteString connectionPreface = safedk_BufferedSource_readByteString_45b4e4a57751b579f4b587bbf19e005d(this.source, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(Http2.CONNECTION_PREFACE));
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Util.format("<< CONNECTION %s", safedk_ByteString_hex_06d4cad64cb611753adfdcb10e5d5a31(connectionPreface)));
        }
        if (!safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(Http2.CONNECTION_PREFACE, connectionPreface)) {
            throw Http2.ioException("Expected a connection header but was %s", safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(connectionPreface));
        }
    }

    public boolean nextFrame(boolean requireSettings, Handler handler) throws IOException {
        try {
            safedk_BufferedSource_require_9274cf6e75b3bbc84d77e1ac41db79fd(this.source, 9L);
            int length = readMedium(this.source);
            if (length < 0 || length > 16384) {
                throw Http2.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(length));
            }
            byte type = (byte) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255);
            if (requireSettings && type != 4) {
                throw Http2.ioException("Expected a SETTINGS frame but was %s", Byte.valueOf(type));
            }
            byte flags = (byte) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255);
            int streamId = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source) & Integer.MAX_VALUE;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.frameLog(true, streamId, length, type, flags));
            }
            switch (type) {
                case 0:
                    readData(handler, length, flags, streamId);
                    return true;
                case 1:
                    readHeaders(handler, length, flags, streamId);
                    return true;
                case 2:
                    readPriority(handler, length, flags, streamId);
                    return true;
                case 3:
                    readRstStream(handler, length, flags, streamId);
                    return true;
                case 4:
                    readSettings(handler, length, flags, streamId);
                    return true;
                case 5:
                    readPushPromise(handler, length, flags, streamId);
                    return true;
                case 6:
                    readPing(handler, length, flags, streamId);
                    return true;
                case 7:
                    readGoAway(handler, length, flags, streamId);
                    return true;
                case 8:
                    readWindowUpdate(handler, length, flags, streamId);
                    return true;
                default:
                    safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(this.source, length);
                    return true;
            }
        } catch (IOException e) {
            return false;
        }
    }

    private void readHeaders(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean endStream = (flags & 1) != 0;
        short padding = (flags & 8) != 0 ? (short) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255) : (short) 0;
        if ((flags & 32) != 0) {
            readPriority(handler, streamId);
            length -= 5;
        }
        List<Header> headerBlock = readHeaderBlock(lengthWithoutPadding(length, flags, padding), padding, flags, streamId);
        handler.headers(endStream, streamId, -1, headerBlock);
    }

    private List<Header> readHeaderBlock(int length, short padding, byte flags, int streamId) throws IOException {
        ContinuationSource continuationSource = this.continuation;
        this.continuation.left = length;
        continuationSource.length = length;
        this.continuation.padding = padding;
        this.continuation.flags = flags;
        this.continuation.streamId = streamId;
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private void readData(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean inFinished = (flags & 1) != 0;
        boolean gzipped = (flags & 32) != 0;
        if (gzipped) {
            throw Http2.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short padding = (flags & 8) != 0 ? (short) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255) : (short) 0;
        handler.data(inFinished, streamId, this.source, lengthWithoutPadding(length, flags, padding));
        safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(this.source, padding);
    }

    private void readPriority(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (length != 5) {
            throw Http2.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(length));
        }
        if (streamId == 0) {
            throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        readPriority(handler, streamId);
    }

    private void readPriority(Handler handler, int streamId) throws IOException {
        int w1 = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
        boolean exclusive = (Integer.MIN_VALUE & w1) != 0;
        int streamDependency = w1 & Integer.MAX_VALUE;
        int weight = (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255) + 1;
        handler.priority(streamId, streamDependency, weight, exclusive);
    }

    private void readRstStream(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (length != 4) {
            throw Http2.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(length));
        }
        if (streamId == 0) {
            throw Http2.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int errorCodeInt = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
        ErrorCode errorCode = ErrorCode.fromHttp2(errorCodeInt);
        if (errorCode == null) {
            throw Http2.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(errorCodeInt));
        }
        handler.rstStream(streamId, errorCode);
    }

    private void readSettings(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (streamId != 0) {
            throw Http2.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((flags & 1) != 0) {
            if (length != 0) {
                throw Http2.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            handler.ackSettings();
            return;
        }
        if (length % 6 != 0) {
            throw Http2.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(length));
        }
        Settings settings = new Settings();
        for (int i = 0; i < length; i += 6) {
            short id = safedk_BufferedSource_readShort_c9e22644077ebc2ae41e0111db719b43(this.source);
            int value = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
            switch (id) {
                case 2:
                    if (value != 0 && value != 1) {
                        throw Http2.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                    }
                    break;
                    break;
                case 3:
                    id = 4;
                    break;
                case 4:
                    id = 7;
                    if (value < 0) {
                        throw Http2.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                    break;
                    break;
                case 5:
                    if (value < 16384 || value > 16777215) {
                        throw Http2.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(value));
                    }
                    break;
                    break;
            }
            settings.set(id, value);
        }
        handler.settings(false, settings);
    }

    private void readPushPromise(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short padding = (flags & 8) != 0 ? (short) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255) : (short) 0;
        int promisedStreamId = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source) & Integer.MAX_VALUE;
        List<Header> headerBlock = readHeaderBlock(lengthWithoutPadding(length - 4, flags, padding), padding, flags, streamId);
        handler.pushPromise(streamId, promisedStreamId, headerBlock);
    }

    private void readPing(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (length != 8) {
            throw Http2.ioException("TYPE_PING length != 8: %s", Integer.valueOf(length));
        }
        if (streamId != 0) {
            throw Http2.ioException("TYPE_PING streamId != 0", new Object[0]);
        }
        int payload1 = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
        int payload2 = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
        boolean ack = (flags & 1) != 0;
        handler.ping(ack, payload1, payload2);
    }

    private void readGoAway(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (length < 8) {
            throw Http2.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(length));
        }
        if (streamId != 0) {
            throw Http2.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int lastStreamId = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
        int errorCodeInt = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source);
        int opaqueDataLength = length - 8;
        ErrorCode errorCode = ErrorCode.fromHttp2(errorCodeInt);
        if (errorCode == null) {
            throw Http2.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(errorCodeInt));
        }
        ByteString debugData = safedk_getSField_ByteString_EMPTY_6b45773c62fc1f12deab3374d78e1bba();
        if (opaqueDataLength > 0) {
            debugData = safedk_BufferedSource_readByteString_45b4e4a57751b579f4b587bbf19e005d(this.source, opaqueDataLength);
        }
        handler.goAway(lastStreamId, errorCode, debugData);
    }

    private void readWindowUpdate(Handler handler, int length, byte flags, int streamId) throws IOException {
        if (length != 4) {
            throw Http2.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(length));
        }
        long increment = ((long) safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source)) & 2147483647L;
        if (increment == 0) {
            throw Http2.ioException("windowSizeIncrement was 0", Long.valueOf(increment));
        }
        handler.windowUpdate(streamId, increment);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        safedk_BufferedSource_close_2af71e1c935a5260ea889570f9938b31(this.source);
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ContinuationSource implements Source {
        byte flags;
        int left;
        int length;
        short padding;
        private final BufferedSource source;
        int streamId;

        public static byte safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(BufferedSource p0) throws IOException {
            com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByte()B");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (byte) 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByte()B");
            byte b = p0.readByte();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readByte()B");
            return b;
        }

        public static int safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(BufferedSource p0) throws IOException {
            com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readInt()I");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readInt()I");
            int i = p0.readInt();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readInt()I");
            return i;
        }

        public static long safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(BufferedSource p0, Buffer p1, long p2) {
            com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
            return j;
        }

        public static void safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(BufferedSource p0, long p1) throws IOException {
            com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->skip(J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/BufferedSource;->skip(J)V");
            }
        }

        public static Timeout safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(BufferedSource p0) {
            com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->timeout()Lokio/Timeout;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->timeout()Lokio/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->timeout()Lokio/Timeout;");
            return timeout;
        }

        public ContinuationSource(BufferedSource source) {
            this.source = source;
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            while (this.left == 0) {
                safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(this.source, this.padding);
                this.padding = (short) 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
            long read = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(this.source, sink, Math.min(byteCount, this.left));
            if (read == -1) {
                return -1L;
            }
            this.left = (int) (((long) this.left) - read);
            return read;
        }

        @Override // okio.Source
        public Timeout timeout() {
            return safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(this.source);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        private void readContinuationHeader() throws IOException {
            int previousStreamId = this.streamId;
            int medium = Http2Reader.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            byte type = (byte) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255);
            this.flags = (byte) (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255);
            if (Http2Reader.logger.isLoggable(Level.FINE)) {
                Http2Reader.logger.fine(Http2.frameLog(true, this.streamId, this.length, type, this.flags));
            }
            this.streamId = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(this.source) & Integer.MAX_VALUE;
            if (type != 9) {
                throw Http2.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(type));
            }
            if (this.streamId != previousStreamId) {
                throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static int readMedium(BufferedSource source) throws IOException {
        return ((safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(source) & 255) << 16) | ((safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(source) & 255) << 8) | (safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(source) & 255);
    }

    static int lengthWithoutPadding(int length, byte flags, short padding) throws IOException {
        if ((flags & 8) != 0) {
            length--;
        }
        if (padding > length) {
            throw Http2.ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(padding), Integer.valueOf(length));
        }
        return (short) (length - padding);
    }
}
