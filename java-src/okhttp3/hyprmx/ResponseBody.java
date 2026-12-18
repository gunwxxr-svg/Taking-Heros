package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResponseBody implements Closeable {
    private Reader a;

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

    public static Buffer safedk_Buffer_writeString_6136e9cda2221a87caf2e28268886d33(Buffer p0, String p1, Charset p2) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteString = p0.writeString(p1, p2);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/hyprmx/Buffer;");
        return bufferWriteString;
    }

    public static Buffer safedk_Buffer_write_13a43571114eb9f181399cd785aee2b3(Buffer p0, byte[] p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write([B)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write([B)Lokio/hyprmx/Buffer;");
        Buffer bufferWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write([B)Lokio/hyprmx/Buffer;");
        return bufferWrite;
    }

    public static InputStream safedk_BufferedSource_inputStream_ccc348e2c9b7b9a4cf2f50e9f5f7eb7e(BufferedSource p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->inputStream()Ljava/io/InputStream;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->inputStream()Ljava/io/InputStream;");
        InputStream inputStream = p0.inputStream();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->inputStream()Ljava/io/InputStream;");
        return inputStream;
    }

    public static byte[] safedk_BufferedSource_readByteArray_93a680ff60f9bbc92bf68652e9d38a43(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByteArray()[B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByteArray()[B");
        byte[] byteArray = p0.readByteArray();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByteArray()[B");
        return byteArray;
    }

    public static String safedk_BufferedSource_readString_cb52e716ede5ff54452ea6123dacbf83(BufferedSource p0, Charset p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readString(Ljava/nio/charset/Charset;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readString(Ljava/nio/charset/Charset;)Ljava/lang/String;");
        String string = p0.readString(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readString(Ljava/nio/charset/Charset;)Ljava/lang/String;");
        return string;
    }

    public abstract long contentLength();

    @Nullable
    public abstract MediaType contentType();

    public abstract BufferedSource source();

    public final InputStream byteStream() {
        return safedk_BufferedSource_inputStream_ccc348e2c9b7b9a4cf2f50e9f5f7eb7e(source());
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        BufferedSource bufferedSourceSource = source();
        try {
            byte[] bArrSafedk_BufferedSource_readByteArray_93a680ff60f9bbc92bf68652e9d38a43 = safedk_BufferedSource_readByteArray_93a680ff60f9bbc92bf68652e9d38a43(bufferedSourceSource);
            Util.closeQuietly(bufferedSourceSource);
            if (jContentLength != -1 && jContentLength != bArrSafedk_BufferedSource_readByteArray_93a680ff60f9bbc92bf68652e9d38a43.length) {
                throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + bArrSafedk_BufferedSource_readByteArray_93a680ff60f9bbc92bf68652e9d38a43.length + ") disagree");
            }
            return bArrSafedk_BufferedSource_readByteArray_93a680ff60f9bbc92bf68652e9d38a43;
        } catch (Throwable th) {
            Util.closeQuietly(bufferedSourceSource);
            throw th;
        }
    }

    public final Reader charStream() {
        Reader reader = this.a;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(source(), a());
        this.a = aVar;
        return aVar;
    }

    public final String string() throws IOException {
        BufferedSource bufferedSourceSource = source();
        try {
            return safedk_BufferedSource_readString_cb52e716ede5ff54452ea6123dacbf83(bufferedSourceSource, Util.bomAwareCharset(bufferedSourceSource, a()));
        } finally {
            Util.closeQuietly(bufferedSourceSource);
        }
    }

    private Charset a() {
        MediaType mediaTypeContentType = contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(Util.UTF_8) : Util.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public static ResponseBody create(@Nullable MediaType contentType, String content) {
        Charset charset = Util.UTF_8;
        if (contentType != null && (charset = contentType.charset()) == null) {
            charset = Util.UTF_8;
            contentType = MediaType.parse(contentType + "; charset=utf-8");
        }
        Buffer bufferSafedk_Buffer_writeString_6136e9cda2221a87caf2e28268886d33 = safedk_Buffer_writeString_6136e9cda2221a87caf2e28268886d33(safedk_Buffer_init_c9449b1820444d37ced900168b184740(), content, charset);
        return create(contentType, safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_Buffer_writeString_6136e9cda2221a87caf2e28268886d33), bufferSafedk_Buffer_writeString_6136e9cda2221a87caf2e28268886d33);
    }

    public static ResponseBody create(@Nullable MediaType contentType, byte[] content) {
        return create(contentType, content.length, safedk_Buffer_write_13a43571114eb9f181399cd785aee2b3(safedk_Buffer_init_c9449b1820444d37ced900168b184740(), content));
    }

    public static ResponseBody create(@Nullable final MediaType contentType, final long contentLength, final BufferedSource content) {
        if (content == null) {
            throw new NullPointerException("source == null");
        }
        return new ResponseBody() { // from class: okhttp3.hyprmx.ResponseBody.1
            @Override // okhttp3.hyprmx.ResponseBody
            @Nullable
            public final MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.hyprmx.ResponseBody
            public final long contentLength() {
                return contentLength;
            }

            @Override // okhttp3.hyprmx.ResponseBody
            public final BufferedSource source() {
                return content;
            }
        };
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class a extends Reader {
        private final BufferedSource a;
        private final Charset b;
        private boolean c;
        private Reader d;

        public static void safedk_BufferedSource_close_b9480e4d38fb1221a73cd0ad0a7b4c12(BufferedSource p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->close()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->close()V");
            }
        }

        public static InputStream safedk_BufferedSource_inputStream_ccc348e2c9b7b9a4cf2f50e9f5f7eb7e(BufferedSource p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->inputStream()Ljava/io/InputStream;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->inputStream()Ljava/io/InputStream;");
            InputStream inputStream = p0.inputStream();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->inputStream()Ljava/io/InputStream;");
            return inputStream;
        }

        a(BufferedSource bufferedSource, Charset charset) {
            this.a = bufferedSource;
            this.b = charset;
        }

        @Override // java.io.Reader
        public final int read(char[] cbuf, int off, int len) throws IOException {
            if (this.c) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.d;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(safedk_BufferedSource_inputStream_ccc348e2c9b7b9a4cf2f50e9f5f7eb7e(this.a), Util.bomAwareCharset(this.a, this.b));
                this.d = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, off, len);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.c = true;
            if (this.d != null) {
                this.d.close();
            } else {
                safedk_BufferedSource_close_b9480e4d38fb1221a73cd0ad0a7b4c12(this.a);
            }
        }
    }
}
