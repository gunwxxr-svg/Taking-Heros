package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public abstract class RequestBody {
    public abstract MediaType contentType();

    public abstract void writeTo(BufferedSink bufferedSink) throws IOException;

    public long contentLength() throws IOException {
        return -1L;
    }

    public static RequestBody create(MediaType contentType, String content) {
        Charset charset = Util.UTF_8;
        if (contentType != null && (charset = contentType.charset()) == null) {
            charset = Util.UTF_8;
            contentType = MediaType.parse(contentType + "; charset=utf-8");
        }
        byte[] bytes = content.getBytes(charset);
        return create(contentType, bytes);
    }

    public static RequestBody create(final MediaType contentType, final ByteString content) {
        return new RequestBody() { // from class: okhttp3.RequestBody.1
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

            @Override // okhttp3.RequestBody
            public MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.RequestBody
            public long contentLength() throws IOException {
                return safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(content);
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) throws IOException {
                safedk_BufferedSink_write_fe694b3ed706f1212acdf48125d5f453(sink, content);
            }
        };
    }

    public static RequestBody create(MediaType contentType, byte[] content) {
        return create(contentType, content, 0, content.length);
    }

    public static RequestBody create(final MediaType contentType, final byte[] content, final int offset, final int byteCount) {
        if (content == null) {
            throw new NullPointerException("content == null");
        }
        Util.checkOffsetAndCount(content.length, offset, byteCount);
        return new RequestBody() { // from class: okhttp3.RequestBody.2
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

            @Override // okhttp3.RequestBody
            public MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.RequestBody
            public long contentLength() {
                return byteCount;
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) throws IOException {
                safedk_BufferedSink_write_b5bde26a0d1028c9c55147d7464b0f95(sink, content, offset, byteCount);
            }
        };
    }

    public static RequestBody create(final MediaType contentType, final File file) {
        if (file == null) {
            throw new NullPointerException("content == null");
        }
        return new RequestBody() { // from class: okhttp3.RequestBody.3
            public static long safedk_BufferedSink_writeAll_b8493350be62028e14f33ff89de8d96d(BufferedSink p0, Source p1) throws IOException {
                Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeAll(Lokio/Source;)J");
                if (!DexBridge.isSDKEnabled("okio")) {
                    return 0L;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeAll(Lokio/Source;)J");
                long jWriteAll = p0.writeAll(p1);
                startTimeStats.stopMeasure("Lokio/BufferedSink;->writeAll(Lokio/Source;)J");
                return jWriteAll;
            }

            public static Source safedk_Okio_source_147051e35f92f4bdd786e4d71101df2d(File p0) throws FileNotFoundException {
                Logger.d("Okio|SafeDK: Call> Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;");
                if (!DexBridge.isSDKEnabled("okio")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;");
                Source source = Okio.source(p0);
                startTimeStats.stopMeasure("Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;");
                return source;
            }

            @Override // okhttp3.RequestBody
            public MediaType contentType() {
                return contentType;
            }

            @Override // okhttp3.RequestBody
            public long contentLength() {
                return OkHttpFilesBridge.fileLength(file);
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) throws IOException {
                Source source = null;
                try {
                    source = safedk_Okio_source_147051e35f92f4bdd786e4d71101df2d(file);
                    safedk_BufferedSink_writeAll_b8493350be62028e14f33ff89de8d96d(sink, source);
                } finally {
                    Util.closeQuietly(source);
                }
            }
        };
    }
}
