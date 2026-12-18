package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.ByteString;
import okio.hyprmx.Okio;
import okio.hyprmx.Source;

/* JADX INFO: loaded from: classes.dex */
public abstract class RequestBody {
    @Nullable
    public abstract MediaType contentType();

    public abstract void writeTo(BufferedSink bufferedSink) throws IOException;

    public long contentLength() throws IOException {
        return -1L;
    }

    public static RequestBody create(@Nullable MediaType contentType, String content) {
        Charset charset = Util.UTF_8;
        if (contentType != null && (charset = contentType.charset()) == null) {
            charset = Util.UTF_8;
            contentType = MediaType.parse(contentType + "; charset=utf-8");
        }
        return create(contentType, content.getBytes(charset));
    }

    public static RequestBody create(@Nullable final MediaType contentType, final ByteString content) {
        return new RequestBody() { // from class: okhttp3.hyprmx.RequestBody.1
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

            public static int safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(ByteString p0) {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->size()I");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return 0;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->size()I");
                int size = p0.size();
                startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->size()I");
                return size;
            }

            @Override // okhttp3.hyprmx.RequestBody
            @Nullable
            public final MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.hyprmx.RequestBody
            public final long contentLength() throws IOException {
                return safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(content);
            }

            @Override // okhttp3.hyprmx.RequestBody
            public final void writeTo(BufferedSink sink) throws IOException {
                safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(sink, content);
            }
        };
    }

    public static RequestBody create(@Nullable MediaType contentType, byte[] content) {
        return create(contentType, content, 0, content.length);
    }

    public static RequestBody create(@Nullable final MediaType contentType, final byte[] content, final int offset, final int byteCount) {
        if (content == null) {
            throw new NullPointerException("content == null");
        }
        Util.checkOffsetAndCount(content.length, offset, byteCount);
        return new RequestBody() { // from class: okhttp3.hyprmx.RequestBody.2
            public static BufferedSink safedk_BufferedSink_write_504f945398b0138d84d217e64c8eca90(BufferedSink p0, byte[] p1, int p2, int p3) throws IOException {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write([BII)Lokio/hyprmx/BufferedSink;");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write([BII)Lokio/hyprmx/BufferedSink;");
                BufferedSink bufferedSinkWrite = p0.write(p1, p2, p3);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write([BII)Lokio/hyprmx/BufferedSink;");
                return bufferedSinkWrite;
            }

            @Override // okhttp3.hyprmx.RequestBody
            @Nullable
            public final MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.hyprmx.RequestBody
            public final long contentLength() {
                return byteCount;
            }

            @Override // okhttp3.hyprmx.RequestBody
            public final void writeTo(BufferedSink sink) throws IOException {
                safedk_BufferedSink_write_504f945398b0138d84d217e64c8eca90(sink, content, offset, byteCount);
            }
        };
    }

    public static RequestBody create(@Nullable final MediaType contentType, final File file) {
        if (file == null) {
            throw new NullPointerException("content == null");
        }
        return new RequestBody() { // from class: okhttp3.hyprmx.RequestBody.3
            public static long safedk_BufferedSink_writeAll_9a3798b7e196b31482f7166feff0fd62(BufferedSink p0, Source p1) throws IOException {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeAll(Lokio/hyprmx/Source;)J");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return 0L;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeAll(Lokio/hyprmx/Source;)J");
                long jWriteAll = p0.writeAll(p1);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeAll(Lokio/hyprmx/Source;)J");
                return jWriteAll;
            }

            public static Source safedk_Okio_source_808bf89ac6232a1b58411eb269e0ef1b(File p0) throws FileNotFoundException {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->source(Ljava/io/File;)Lokio/hyprmx/Source;");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->source(Ljava/io/File;)Lokio/hyprmx/Source;");
                Source source = Okio.source(p0);
                startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->source(Ljava/io/File;)Lokio/hyprmx/Source;");
                return source;
            }

            @Override // okhttp3.hyprmx.RequestBody
            @Nullable
            public final MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.hyprmx.RequestBody
            public final long contentLength() {
                return OkHttpFilesBridge.fileLength(file);
            }

            @Override // okhttp3.hyprmx.RequestBody
            public final void writeTo(BufferedSink sink) throws IOException {
                Source sourceSafedk_Okio_source_808bf89ac6232a1b58411eb269e0ef1b = null;
                try {
                    sourceSafedk_Okio_source_808bf89ac6232a1b58411eb269e0ef1b = safedk_Okio_source_808bf89ac6232a1b58411eb269e0ef1b(file);
                    safedk_BufferedSink_writeAll_9a3798b7e196b31482f7166feff0fd62(sink, sourceSafedk_Okio_source_808bf89ac6232a1b58411eb269e0ef1b);
                } finally {
                    Util.closeQuietly(sourceSafedk_Okio_source_808bf89ac6232a1b58411eb269e0ef1b);
                }
            }
        };
    }
}
