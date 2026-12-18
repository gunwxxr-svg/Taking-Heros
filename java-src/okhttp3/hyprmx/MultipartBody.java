package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class MultipartBody extends RequestBody {
    public static final MediaType ALTERNATIVE = null;
    public static final MediaType DIGEST = null;
    public static final MediaType FORM = null;
    public static final MediaType MIXED = null;
    public static final MediaType PARALLEL = null;
    private static final byte[] a = null;
    private static final byte[] b = null;
    private static final byte[] c = null;
    private final ByteString d;
    private final MediaType e;
    private final MediaType f;
    private final List<Part> g;
    private long h = -1;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/MultipartBody;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/MultipartBody;-><clinit>()V");
            safedk_MultipartBody_clinit_a25673835b43ada28a20e81ac4c70ec1();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/MultipartBody;-><clinit>()V");
        }
    }

    public static void safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->clear()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->clear()V");
            p0.clear();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->clear()V");
        }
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

    public static BufferedSink safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(BufferedSink p0, long p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeDecimalLong(J)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeDecimalLong(J)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteDecimalLong = p0.writeDecimalLong(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeDecimalLong(J)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteDecimalLong;
    }

    public static BufferedSink safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(BufferedSink p0, String p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteUtf8;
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

    public static String safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    static void safedk_MultipartBody_clinit_a25673835b43ada28a20e81ac4c70ec1() {
        MIXED = MediaType.parse("multipart/mixed");
        ALTERNATIVE = MediaType.parse("multipart/alternative");
        DIGEST = MediaType.parse("multipart/digest");
        PARALLEL = MediaType.parse("multipart/parallel");
        FORM = MediaType.parse("multipart/form-data");
        a = new byte[]{58, 32};
        b = new byte[]{13, 10};
        c = new byte[]{45, 45};
    }

    MultipartBody(ByteString boundary, MediaType type, List<Part> parts) {
        this.d = boundary;
        this.e = type;
        this.f = MediaType.parse(type + "; boundary=" + safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(boundary));
        this.g = Util.immutableList(parts);
    }

    public final MediaType type() {
        return this.e;
    }

    public final String boundary() {
        return safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(this.d);
    }

    public final int size() {
        return this.g.size();
    }

    public final List<Part> parts() {
        return this.g;
    }

    public final Part part(int index) {
        return this.g.get(index);
    }

    @Override // okhttp3.hyprmx.RequestBody
    public final MediaType contentType() {
        return this.f;
    }

    @Override // okhttp3.hyprmx.RequestBody
    public final long contentLength() throws IOException {
        long j = this.h;
        if (j != -1) {
            return j;
        }
        long jA = a((BufferedSink) null, true);
        this.h = jA;
        return jA;
    }

    @Override // okhttp3.hyprmx.RequestBody
    public final void writeTo(BufferedSink sink) throws IOException {
        a(sink, false);
    }

    private long a(@Nullable BufferedSink bufferedSink, boolean z) throws IOException {
        Buffer buffer;
        long j = 0;
        if (!z) {
            buffer = null;
        } else {
            Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
            buffer = bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740;
            bufferedSink = bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740;
        }
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            Part part = this.g.get(i);
            Headers headers = part.a;
            RequestBody requestBody = part.b;
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, c);
            safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(bufferedSink, this.d);
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, b);
            if (headers != null) {
                int size2 = headers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSink, headers.name(i2)), a), headers.value(i2)), b);
                }
            }
            MediaType mediaTypeContentType = requestBody.contentType();
            if (mediaTypeContentType != null) {
                safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSink, "Content-Type: "), mediaTypeContentType.toString()), b);
            }
            long jContentLength = requestBody.contentLength();
            if (jContentLength != -1) {
                safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSink, "Content-Length: "), jContentLength), b);
            } else if (z) {
                safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(buffer);
                return -1L;
            }
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, b);
            if (z) {
                j += jContentLength;
            } else {
                requestBody.writeTo(bufferedSink);
            }
            safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, b);
        }
        safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, c);
        safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(bufferedSink, this.d);
        safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, c);
        safedk_BufferedSink_write_5413cb996a60263b14a6a9c229c23f1a(bufferedSink, b);
        if (z) {
            long jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a = j + safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(buffer);
            safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(buffer);
            return jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a;
        }
        return j;
    }

    static StringBuilder a(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            switch (cCharAt) {
                case '\n':
                    sb.append("%0A");
                    break;
                case '\r':
                    sb.append("%0D");
                    break;
                case '\"':
                    sb.append("%22");
                    break;
                default:
                    sb.append(cCharAt);
                    break;
            }
        }
        sb.append('\"');
        return sb;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Part {

        @Nullable
        final Headers a;
        final RequestBody b;

        public static Part create(RequestBody body) {
            return create(null, body);
        }

        public static Part create(@Nullable Headers headers, RequestBody body) {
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

        public static Part createFormData(String name, @Nullable String filename, RequestBody body) {
            if (name == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            MultipartBody.a(sb, name);
            if (filename != null) {
                sb.append("; filename=");
                MultipartBody.a(sb, filename);
            }
            return create(Headers.of("Content-Disposition", sb.toString()), body);
        }

        private Part(@Nullable Headers headers, RequestBody body) {
            this.a = headers;
            this.b = body;
        }

        @Nullable
        public final Headers headers() {
            return this.a;
        }

        public final RequestBody body() {
            return this.b;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {
        private final ByteString a;
        private MediaType b;
        private final List<Part> c;

        public static ByteString safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(String p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            return byteStringEncodeUtf8;
        }

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        public Builder(String boundary) {
            this.b = MultipartBody.MIXED;
            this.c = new ArrayList();
            this.a = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(boundary);
        }

        public final Builder setType(MediaType type) {
            if (type == null) {
                throw new NullPointerException("type == null");
            }
            if (!type.type().equals("multipart")) {
                throw new IllegalArgumentException("multipart != " + type);
            }
            this.b = type;
            return this;
        }

        public final Builder addPart(RequestBody body) {
            return addPart(Part.create(body));
        }

        public final Builder addPart(@Nullable Headers headers, RequestBody body) {
            return addPart(Part.create(headers, body));
        }

        public final Builder addFormDataPart(String name, String value) {
            return addPart(Part.createFormData(name, value));
        }

        public final Builder addFormDataPart(String name, @Nullable String filename, RequestBody body) {
            return addPart(Part.createFormData(name, filename, body));
        }

        public final Builder addPart(Part part) {
            if (part == null) {
                throw new NullPointerException("part == null");
            }
            this.c.add(part);
            return this;
        }

        public final MultipartBody build() {
            if (this.c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this.a, this.b, this.c);
        }
    }
}
