package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class MultipartBody extends RequestBody {
    public static final MediaType ALTERNATIVE = null;
    private static final byte[] COLONSPACE = null;
    private static final byte[] CRLF = null;
    private static final byte[] DASHDASH = null;
    public static final MediaType DIGEST = null;
    public static final MediaType FORM = null;
    public static final MediaType MIXED = null;
    public static final MediaType PARALLEL = null;
    private final ByteString boundary;
    private long contentLength = -1;
    private final MediaType contentType;
    private final MediaType originalType;
    private final List<Part> parts;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/MultipartBody;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody;-><clinit>()V");
            safedk_MultipartBody_clinit_16293f876ae15746d7a5201a6fc80ecc();
            startTimeStats.stopMeasure("Lokhttp3/MultipartBody;-><clinit>()V");
        }
    }

    public static void safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->clear()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->clear()V");
            p0.clear();
            startTimeStats.stopMeasure("Lokio/Buffer;->clear()V");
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

    public static BufferedSink safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(BufferedSink p0, long p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeDecimalLong(J)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeDecimalLong(J)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteDecimalLong = p0.writeDecimalLong(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeDecimalLong(J)Lokio/BufferedSink;");
        return bufferedSinkWriteDecimalLong;
    }

    public static BufferedSink safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(BufferedSink p0, String p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
        return bufferedSinkWriteUtf8;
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

    public static String safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    static void safedk_MultipartBody_clinit_16293f876ae15746d7a5201a6fc80ecc() {
        MIXED = MediaType.parse("multipart/mixed");
        ALTERNATIVE = MediaType.parse("multipart/alternative");
        DIGEST = MediaType.parse("multipart/digest");
        PARALLEL = MediaType.parse("multipart/parallel");
        FORM = MediaType.parse("multipart/form-data");
        COLONSPACE = new byte[]{58, 32};
        CRLF = new byte[]{13, 10};
        DASHDASH = new byte[]{45, 45};
    }

    MultipartBody(ByteString boundary, MediaType type, List<Part> parts) {
        this.boundary = boundary;
        this.originalType = type;
        this.contentType = MediaType.parse(type + "; boundary=" + safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(boundary));
        this.parts = Util.immutableList(parts);
    }

    public MediaType type() {
        return this.originalType;
    }

    public String boundary() {
        return safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(this.boundary);
    }

    public int size() {
        return this.parts.size();
    }

    public List<Part> parts() {
        return this.parts;
    }

    public Part part(int index) {
        return this.parts.get(index);
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.contentType;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        long result = this.contentLength;
        if (result != -1) {
            return result;
        }
        long result2 = writeOrCountBytes(null, true);
        this.contentLength = result2;
        return result2;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink sink) throws IOException {
        writeOrCountBytes(sink, false);
    }

    private long writeOrCountBytes(BufferedSink sink, boolean countBytes) throws IOException {
        long byteCount = 0;
        Buffer byteCountBuffer = null;
        if (countBytes) {
            byteCountBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
            sink = byteCountBuffer;
        }
        int partCount = this.parts.size();
        for (int p = 0; p < partCount; p++) {
            Part part = this.parts.get(p);
            Headers headers = part.headers;
            RequestBody body = part.body;
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, DASHDASH);
            safedk_BufferedSink_write_fe694b3ed706f1212acdf48125d5f453(sink, this.boundary);
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, CRLF);
            if (headers != null) {
                int headerCount = headers.size();
                for (int h = 0; h < headerCount; h++) {
                    safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, headers.name(h)), COLONSPACE), headers.value(h)), CRLF);
                }
            }
            MediaType contentType = body.contentType();
            if (contentType != null) {
                safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, "Content-Type: "), contentType.toString()), CRLF);
            }
            long contentLength = body.contentLength();
            if (contentLength != -1) {
                safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, "Content-Length: "), contentLength), CRLF);
            } else if (countBytes) {
                safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(byteCountBuffer);
                return -1L;
            }
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, CRLF);
            if (countBytes) {
                byteCount += contentLength;
            } else {
                body.writeTo(sink);
            }
            safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, CRLF);
        }
        safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, DASHDASH);
        safedk_BufferedSink_write_fe694b3ed706f1212acdf48125d5f453(sink, this.boundary);
        safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, DASHDASH);
        safedk_BufferedSink_write_49d31dc9b479cfaa063537352b5035bb(sink, CRLF);
        if (countBytes) {
            byteCount += safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(byteCountBuffer);
            safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(byteCountBuffer);
        }
        return byteCount;
    }

    static StringBuilder appendQuotedString(StringBuilder target, String key) {
        target.append('\"');
        int len = key.length();
        for (int i = 0; i < len; i++) {
            char ch = key.charAt(i);
            switch (ch) {
                case '\n':
                    target.append("%0A");
                    break;
                case '\r':
                    target.append("%0D");
                    break;
                case '\"':
                    target.append("%22");
                    break;
                default:
                    target.append(ch);
                    break;
            }
        }
        target.append('\"');
        return target;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Part {
        final RequestBody body;
        final Headers headers;

        public static Part create(RequestBody body) {
            return create(null, body);
        }

        public static Part create(Headers headers, RequestBody body) {
            if (body == null) {
                throw new NullPointerException("body == null");
            }
            if (headers != null && headers.get("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (headers != null && headers.get("Content-Length") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new Part(headers, body);
        }

        public static Part createFormData(String name, String value) {
            return createFormData(name, null, RequestBody.create((MediaType) null, value));
        }

        public static Part createFormData(String name, String filename, RequestBody body) {
            if (name == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder disposition = new StringBuilder("form-data; name=");
            MultipartBody.appendQuotedString(disposition, name);
            if (filename != null) {
                disposition.append("; filename=");
                MultipartBody.appendQuotedString(disposition, filename);
            }
            return create(Headers.of("Content-Disposition", disposition.toString()), body);
        }

        private Part(Headers headers, RequestBody body) {
            this.headers = headers;
            this.body = body;
        }

        public Headers headers() {
            return this.headers;
        }

        public RequestBody body() {
            return this.body;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {
        private final ByteString boundary;
        private final List<Part> parts;
        private MediaType type;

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

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        public Builder(String boundary) {
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
            this.boundary = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(boundary);
        }

        public Builder setType(MediaType type) {
            if (type == null) {
                throw new NullPointerException("type == null");
            }
            if (!type.type().equals("multipart")) {
                throw new IllegalArgumentException("multipart != " + type);
            }
            this.type = type;
            return this;
        }

        public Builder addPart(RequestBody body) {
            return addPart(Part.create(body));
        }

        public Builder addPart(Headers headers, RequestBody body) {
            return addPart(Part.create(headers, body));
        }

        public Builder addFormDataPart(String name, String value) {
            return addPart(Part.createFormData(name, value));
        }

        public Builder addFormDataPart(String name, String filename, RequestBody body) {
            return addPart(Part.createFormData(name, filename, body));
        }

        public Builder addPart(Part part) {
            if (part == null) {
                throw new NullPointerException("part == null");
            }
            this.parts.add(part);
            return this;
        }

        public MultipartBody build() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this.boundary, this.type, this.parts);
        }
    }
}
