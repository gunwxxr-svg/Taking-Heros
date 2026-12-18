package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResponseBody implements Closeable {
    private Reader reader;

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

    public static Buffer safedk_Buffer_writeString_dd933aaa823d535a99cdf3898ec64518(Buffer p0, String p1, Charset p2) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/Buffer;");
        Buffer bufferWriteString = p0.writeString(p1, p2);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/Buffer;");
        return bufferWriteString;
    }

    public static Buffer safedk_Buffer_write_641d93c49010c741cde7b9478a57c133(Buffer p0, byte[] p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write([B)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->write([B)Lokio/Buffer;");
        Buffer bufferWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->write([B)Lokio/Buffer;");
        return bufferWrite;
    }

    public static InputStream safedk_BufferedSource_inputStream_fe87750f2c959624580576fb78406ff2(BufferedSource p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;");
        InputStream inputStream = p0.inputStream();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;");
        return inputStream;
    }

    public static byte[] safedk_BufferedSource_readByteArray_933fdea6c46b5a3334007da09a735bf8(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByteArray()[B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByteArray()[B");
        byte[] byteArray = p0.readByteArray();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readByteArray()[B");
        return byteArray;
    }

    public static String safedk_BufferedSource_readString_3f3804f7070ba0f1c04ed4e9b414ab7b(BufferedSource p0, Charset p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readString(Ljava/nio/charset/Charset;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readString(Ljava/nio/charset/Charset;)Ljava/lang/String;");
        String string = p0.readString(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readString(Ljava/nio/charset/Charset;)Ljava/lang/String;");
        return string;
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract BufferedSource source();

    public final InputStream byteStream() {
        return safedk_BufferedSource_inputStream_fe87750f2c959624580576fb78406ff2(OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this));
    }

    public final byte[] bytes() throws IOException {
        long contentLength = contentLength();
        if (contentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + contentLength);
        }
        BufferedSource source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this);
        try {
            byte[] bytes = safedk_BufferedSource_readByteArray_933fdea6c46b5a3334007da09a735bf8(source);
            Util.closeQuietly(source);
            if (contentLength != -1 && contentLength != bytes.length) {
                throw new IOException("Content-Length (" + contentLength + ") and stream length (" + bytes.length + ") disagree");
            }
            return bytes;
        } catch (Throwable th) {
            Util.closeQuietly(source);
            throw th;
        }
    }

    public final Reader charStream() {
        Reader r = this.reader;
        if (r != null) {
            return r;
        }
        Reader r2 = new BomAwareReader(OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this), charset());
        this.reader = r2;
        return r2;
    }

    public final String string() throws IOException {
        BufferedSource source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this);
        try {
            Charset charset = Util.bomAwareCharset(source, charset());
            return safedk_BufferedSource_readString_3f3804f7070ba0f1c04ed4e9b414ab7b(source, charset);
        } finally {
            Util.closeQuietly(source);
        }
    }

    private Charset charset() {
        MediaType contentType = contentType();
        return contentType != null ? contentType.charset(Util.UTF_8) : Util.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this));
    }

    public static ResponseBody create(MediaType contentType, String content) {
        Charset charset = Util.UTF_8;
        if (contentType != null && (charset = contentType.charset()) == null) {
            charset = Util.UTF_8;
            contentType = MediaType.parse(contentType + "; charset=utf-8");
        }
        Buffer buffer = safedk_Buffer_writeString_dd933aaa823d535a99cdf3898ec64518(safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465(), content, charset);
        return create(contentType, safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(buffer), buffer);
    }

    public static ResponseBody create(MediaType contentType, byte[] content) {
        Buffer buffer = safedk_Buffer_write_641d93c49010c741cde7b9478a57c133(safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465(), content);
        return create(contentType, content.length, buffer);
    }

    public static ResponseBody create(final MediaType contentType, final long contentLength, final BufferedSource content) {
        if (content == null) {
            throw new NullPointerException("source == null");
        }
        return new ResponseBody() { // from class: okhttp3.ResponseBody.1
            @Override // okhttp3.ResponseBody
            public MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.ResponseBody
            public long contentLength() {
                return contentLength;
            }

            @Override // okhttp3.ResponseBody
            public BufferedSource source() {
                return content;
            }
        };
    }

    static final class BomAwareReader extends Reader {
        private final Charset charset;
        private boolean closed;
        private Reader delegate;
        private final BufferedSource source;

        public static void safedk_BufferedSource_close_2af71e1c935a5260ea889570f9938b31(BufferedSource p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->close()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokio/BufferedSource;->close()V");
            }
        }

        public static InputStream safedk_BufferedSource_inputStream_fe87750f2c959624580576fb78406ff2(BufferedSource p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;");
            InputStream inputStream = p0.inputStream();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;");
            return inputStream;
        }

        BomAwareReader(BufferedSource source, Charset charset) {
            this.source = source;
            this.charset = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int off, int len) throws IOException {
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader delegate = this.delegate;
            if (delegate == null) {
                Charset charset = Util.bomAwareCharset(this.source, this.charset);
                delegate = new InputStreamReader(safedk_BufferedSource_inputStream_fe87750f2c959624580576fb78406ff2(this.source), charset);
                this.delegate = delegate;
            }
            return delegate.read(cbuf, off, len);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.closed = true;
            if (this.delegate != null) {
                this.delegate.close();
            } else {
                safedk_BufferedSource_close_2af71e1c935a5260ea889570f9938b31(this.source);
            }
        }
    }
}
