package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.cache.CacheRequest;
import okhttp3.hyprmx.internal.cache.CacheStrategy;
import okhttp3.hyprmx.internal.cache.DiskLruCache;
import okhttp3.hyprmx.internal.cache.InternalCache;
import okhttp3.hyprmx.internal.http.HttpHeaders;
import okhttp3.hyprmx.internal.http.HttpMethod;
import okhttp3.hyprmx.internal.http.StatusLine;
import okhttp3.hyprmx.internal.io.FileSystem;
import okhttp3.hyprmx.internal.platform.Platform;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.ForwardingSink;
import okio.hyprmx.ForwardingSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;

/* JADX INFO: loaded from: classes.dex */
public final class Cache implements Closeable, Flushable {
    final InternalCache a;
    final DiskLruCache b;
    int c;
    int d;
    private int e;
    private int f;
    private int g;

    public static long safedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readDecimalLong()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readDecimalLong()J");
        long decimalLong = p0.readDecimalLong();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readDecimalLong()J");
        return decimalLong;
    }

    public static String safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        String utf8LineStrict = p0.readUtf8LineStrict();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        return utf8LineStrict;
    }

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

    public static String safedk_ByteString_hex_3f9480348bb5be902c1e04df8bf47d2a(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
        String strHex = p0.hex();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
        return strHex;
    }

    public static ByteString safedk_ByteString_md5_ccd9bad0a7835931b2fbd6a4465d4c8b(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->md5()Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->md5()Lokio/hyprmx/ByteString;");
        ByteString byteStringMd5 = p0.md5();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->md5()Lokio/hyprmx/ByteString;");
        return byteStringMd5;
    }

    public Cache(File directory, long maxSize) {
        this(directory, maxSize, FileSystem.SYSTEM);
    }

    private Cache(File directory, long maxSize, FileSystem fileSystem) {
        this.a = new InternalCache() { // from class: okhttp3.hyprmx.Cache.1
            @Override // okhttp3.hyprmx.internal.cache.InternalCache
            public final Response get(Request request) throws IOException {
                return Cache.this.a(request);
            }

            @Override // okhttp3.hyprmx.internal.cache.InternalCache
            public final CacheRequest put(Response response) throws IOException {
                return Cache.this.a(response);
            }

            @Override // okhttp3.hyprmx.internal.cache.InternalCache
            public final void remove(Request request) throws IOException {
                Cache.this.b(request);
            }

            @Override // okhttp3.hyprmx.internal.cache.InternalCache
            public final void trackConditionalCacheHit() {
                Cache.this.a();
            }

            @Override // okhttp3.hyprmx.internal.cache.InternalCache
            public final void trackResponse(CacheStrategy cacheStrategy) {
                Cache.this.a(cacheStrategy);
            }

            @Override // okhttp3.hyprmx.internal.cache.InternalCache
            public final void update(Response cached, Response network) {
                c cVar = new c(network);
                DiskLruCache.Editor editorEdit = null;
                try {
                    editorEdit = ((b) cached.body()).a.edit();
                    if (editorEdit != null) {
                        cVar.a(editorEdit);
                        editorEdit.commit();
                    }
                } catch (IOException e) {
                    Cache.a(editorEdit);
                }
            }
        };
        this.b = DiskLruCache.create(fileSystem, directory, 201105, 2, maxSize);
    }

    public static String key(HttpUrl url) {
        return safedk_ByteString_hex_3f9480348bb5be902c1e04df8bf47d2a(safedk_ByteString_md5_ccd9bad0a7835931b2fbd6a4465d4c8b(safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(url.toString())));
    }

    @Nullable
    final Response a(Request request) {
        boolean z = false;
        try {
            DiskLruCache.Snapshot snapshot = this.b.get(key(request.url()));
            if (snapshot == null) {
                return null;
            }
            try {
                c cVar = new c(snapshot.getSource(0));
                String str = cVar.g.get("Content-Type");
                String str2 = cVar.g.get("Content-Length");
                Response responseBuild = new Response.Builder().request(new Request.Builder().url(cVar.a).method(cVar.c, null).headers(cVar.b).build()).protocol(cVar.d).code(cVar.e).message(cVar.f).headers(cVar.g).body(new b(snapshot, str, str2)).handshake(cVar.h).sentRequestAtMillis(cVar.i).receivedResponseAtMillis(cVar.j).build();
                if (cVar.a.equals(request.url().toString()) && cVar.c.equals(request.method()) && HttpHeaders.varyMatches(responseBuild, cVar.b, request)) {
                    z = true;
                }
                if (z) {
                    return responseBuild;
                }
                Util.closeQuietly(responseBuild.body());
                return null;
            } catch (IOException e) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException e2) {
            return null;
        }
    }

    @Nullable
    final CacheRequest a(Response response) {
        DiskLruCache.Editor editor;
        String strMethod = response.request().method();
        if (HttpMethod.invalidatesCache(response.request().method())) {
            try {
                b(response.request());
                return null;
            } catch (IOException e) {
                return null;
            }
        }
        if (!strMethod.equals(Values.GET) || HttpHeaders.hasVaryAll(response)) {
            return null;
        }
        c cVar = new c(response);
        try {
            DiskLruCache.Editor editorEdit = this.b.edit(key(response.request().url()));
            if (editorEdit == null) {
                return null;
            }
            try {
                cVar.a(editorEdit);
                return new a(editorEdit);
            } catch (IOException e2) {
                editor = editorEdit;
                a(editor);
                return null;
            }
        } catch (IOException e3) {
            editor = null;
        }
    }

    final void b(Request request) throws IOException {
        this.b.remove(key(request.url()));
    }

    static void a(@Nullable DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException e) {
            }
        }
    }

    public final void initialize() throws IOException {
        this.b.initialize();
    }

    public final void delete() throws IOException {
        this.b.delete();
    }

    public final void evictAll() throws IOException {
        this.b.evictAll();
    }

    public final Iterator<String> urls() throws IOException {
        return new Iterator<String>() { // from class: okhttp3.hyprmx.Cache.2
            final Iterator<DiskLruCache.Snapshot> a;

            @Nullable
            String b;
            boolean c;

            public static String safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(BufferedSource p0) throws IOException {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
                String utf8LineStrict = p0.readUtf8LineStrict();
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
                return utf8LineStrict;
            }

            public static BufferedSource safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(Source p0) {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
                BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
                startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
                return bufferedSourceBuffer;
            }

            {
                this.a = Cache.this.b.snapshots();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.b != null) {
                    return true;
                }
                this.c = false;
                while (this.a.hasNext()) {
                    DiskLruCache.Snapshot next = this.a.next();
                    try {
                        this.b = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(next.getSource(0)));
                        next.close();
                        return true;
                    } catch (IOException e) {
                        next.close();
                    } catch (Throwable th) {
                        next.close();
                        throw th;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (!this.c) {
                    throw new IllegalStateException("remove() before next()");
                }
                this.a.remove();
            }

            @Override // java.util.Iterator
            public final /* synthetic */ String next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                String str = this.b;
                this.b = null;
                this.c = true;
                return str;
            }
        };
    }

    public final synchronized int writeAbortCount() {
        return this.d;
    }

    public final synchronized int writeSuccessCount() {
        return this.c;
    }

    public final long size() throws IOException {
        return this.b.size();
    }

    public final long maxSize() {
        return this.b.getMaxSize();
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    public final File directory() {
        return this.b.getDirectory();
    }

    public final boolean isClosed() {
        return this.b.isClosed();
    }

    final synchronized void a(CacheStrategy cacheStrategy) {
        this.g++;
        if (cacheStrategy.networkRequest != null) {
            this.e++;
        } else if (cacheStrategy.cacheResponse != null) {
            this.f++;
        }
    }

    final synchronized void a() {
        this.f++;
    }

    public final synchronized int networkCount() {
        return this.e;
    }

    public final synchronized int hitCount() {
        return this.f;
    }

    public final synchronized int requestCount() {
        return this.g;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class a implements CacheRequest {
        boolean a;
        private final DiskLruCache.Editor c;
        private Sink d;
        private Sink e;

        a(final DiskLruCache.Editor editor) {
            this.c = editor;
            this.d = editor.newSink(1);
            this.e = new ForwardingSink(this.d) { // from class: okhttp3.hyprmx.Cache.a.1
                public static void safedk_ForwardingSink_close_c6e076c5607dbe71d38c366bdc90e4d4(ForwardingSink p0) throws IOException {
                    Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSink;->close()V");
                    if (DexBridge.isSDKEnabled("com.hyprmx")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSink;->close()V");
                        super.close();
                        startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSink;->close()V");
                    }
                }

                @Override // okio.hyprmx.ForwardingSink, okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    synchronized (Cache.this) {
                        if (!a.this.a) {
                            a.this.a = true;
                            Cache.this.c++;
                            safedk_ForwardingSink_close_c6e076c5607dbe71d38c366bdc90e4d4(this);
                            editor.commit();
                        }
                    }
                }
            };
        }

        @Override // okhttp3.hyprmx.internal.cache.CacheRequest
        public final void abort() {
            synchronized (Cache.this) {
                if (!this.a) {
                    this.a = true;
                    Cache.this.d++;
                    Util.closeQuietly(this.d);
                    try {
                        this.c.abort();
                    } catch (IOException e) {
                    }
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.cache.CacheRequest
        public final Sink body() {
            return this.e;
        }
    }

    private static final class c {
        private static final String k = null;
        private static final String l = null;
        final String a;
        final Headers b;
        final String c;
        final Protocol d;
        final int e;
        final String f;
        final Headers g;

        @Nullable
        final Handshake h;
        final long i;
        final long j;

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/Cache$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Cache$c;-><clinit>()V");
                safedk_Cache$c_clinit_fe2b1553e31b8b08edf1ddab8b208f9d();
                startTimeStats.stopMeasure("Lokhttp3/hyprmx/Cache$c;-><clinit>()V");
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

        public static InputStream safedk_Buffer_inputStream_e2a5ae5b27a35debc8ef6cc8c53b7a09(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->inputStream()Ljava/io/InputStream;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->inputStream()Ljava/io/InputStream;");
            InputStream inputStream = p0.inputStream();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->inputStream()Ljava/io/InputStream;");
            return inputStream;
        }

        public static Buffer safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(Buffer p0, ByteString p1) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
            Buffer bufferWrite = p0.write(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
            return bufferWrite;
        }

        public static void safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(BufferedSink p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->close()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->close()V");
            }
        }

        public static BufferedSink safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(BufferedSink p0, int p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
            BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
            return bufferedSinkWriteByte;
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

        public static boolean safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(BufferedSource p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->exhausted()Z");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->exhausted()Z");
            boolean zExhausted = p0.exhausted();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->exhausted()Z");
            return zExhausted;
        }

        public static String safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(BufferedSource p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            String utf8LineStrict = p0.readUtf8LineStrict();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            return utf8LineStrict;
        }

        public static String safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(ByteString p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
            String strBase64 = p0.base64();
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
            return strBase64;
        }

        public static ByteString safedk_ByteString_decodeBase64_85a5f7ce64b81c1be1de5449bb2cf621(String p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            ByteString byteStringDecodeBase64 = ByteString.decodeBase64(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            return byteStringDecodeBase64;
        }

        public static ByteString safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(byte[] p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
            ByteString byteStringOf = ByteString.of(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
            return byteStringOf;
        }

        public static BufferedSource safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(Source p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            return bufferedSourceBuffer;
        }

        public static BufferedSink safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(Sink p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Sink;)Lokio/hyprmx/BufferedSink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Sink;)Lokio/hyprmx/BufferedSink;");
            BufferedSink bufferedSinkBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Sink;)Lokio/hyprmx/BufferedSink;");
            return bufferedSinkBuffer;
        }

        public static void safedk_Source_close_caef1b495d0cc55b4aa22e3f6c31d3cd(Source p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Source;->close()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Source;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokio/hyprmx/Source;->close()V");
            }
        }

        static void safedk_Cache$c_clinit_fe2b1553e31b8b08edf1ddab8b208f9d() {
            k = Platform.get().getPrefix() + "-Sent-Millis";
            l = Platform.get().getPrefix() + "-Received-Millis";
        }

        c(Source source) throws IOException {
            TlsVersion tlsVersionForJavaName;
            try {
                BufferedSource bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389 = safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(source);
                this.a = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                this.c = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                Headers.Builder builder = new Headers.Builder();
                int iA = Cache.a(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                for (int i = 0; i < iA; i++) {
                    builder.a(safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389));
                }
                this.b = builder.build();
                StatusLine statusLine = StatusLine.parse(safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389));
                this.d = statusLine.protocol;
                this.e = statusLine.code;
                this.f = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int iA2 = Cache.a(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                for (int i2 = 0; i2 < iA2; i2++) {
                    builder2.a(safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389));
                }
                String str = builder2.get(k);
                String str2 = builder2.get(l);
                builder2.removeAll(k);
                builder2.removeAll(l);
                this.i = str != null ? Long.parseLong(str) : 0L;
                this.j = str2 != null ? Long.parseLong(str2) : 0L;
                this.g = builder2.build();
                if (a()) {
                    String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                    if (strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c + "\"");
                    }
                    CipherSuite cipherSuiteForJavaName = CipherSuite.forJavaName(safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389));
                    List<Certificate> listA = a(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                    List<Certificate> listA2 = a(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                    if (!safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389)) {
                        tlsVersionForJavaName = TlsVersion.forJavaName(safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389));
                    } else {
                        tlsVersionForJavaName = TlsVersion.SSL_3_0;
                    }
                    this.h = Handshake.get(tlsVersionForJavaName, cipherSuiteForJavaName, listA, listA2);
                } else {
                    this.h = null;
                }
                safedk_Source_close_caef1b495d0cc55b4aa22e3f6c31d3cd(source);
            } catch (Throwable th) {
                safedk_Source_close_caef1b495d0cc55b4aa22e3f6c31d3cd(source);
                throw th;
            }
        }

        c(Response response) {
            this.a = response.request().url().toString();
            this.b = HttpHeaders.varyHeaders(response);
            this.c = response.request().method();
            this.d = response.protocol();
            this.e = response.code();
            this.f = response.message();
            this.g = response.headers();
            this.h = response.handshake();
            this.i = response.sentRequestAtMillis();
            this.j = response.receivedResponseAtMillis();
        }

        public final void a(DiskLruCache.Editor editor) throws IOException {
            BufferedSink bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(editor.newSink(0));
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.a), 10);
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.c), 10);
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.b.size()), 10);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.b.name(i)), ": "), this.b.value(i)), 10);
            }
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, new StatusLine(this.d, this.e, this.f).toString()), 10);
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.g.size() + 2), 10);
            int size2 = this.g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.g.name(i2)), ": "), this.g.value(i2)), 10);
            }
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, k), ": "), this.i), 10);
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, l), ": "), this.j), 10);
            if (a()) {
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, 10);
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.h.cipherSuite().javaName()), 10);
                a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.h.peerCertificates());
                a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.h.localCertificates());
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.h.tlsVersion().javaName()), 10);
            }
            safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
        }

        private boolean a() {
            return this.a.startsWith("https://");
        }

        private static List<Certificate> a(BufferedSource bufferedSource) throws IOException {
            int iA = Cache.a(bufferedSource);
            if (iA == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iA);
                for (int i = 0; i < iA; i++) {
                    String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSource);
                    Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                    safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, safedk_ByteString_decodeBase64_85a5f7ce64b81c1be1de5449bb2cf621(strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c));
                    arrayList.add(certificateFactory.generateCertificate(safedk_Buffer_inputStream_e2a5ae5b27a35debc8ef6cc8c53b7a09(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740)));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private static void a(BufferedSink bufferedSink, List<Certificate> list) throws IOException {
            try {
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(bufferedSink, list.size()), 10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSink, safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(list.get(i).getEncoded()))), 10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }
    }

    static int a(BufferedSource bufferedSource) throws IOException {
        try {
            long jSafedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f = safedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f(bufferedSource);
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSource);
            if (jSafedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f < 0 || jSafedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f > 2147483647L || !strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c.isEmpty()) {
                throw new IOException("expected an int but was \"" + jSafedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c + "\"");
            }
            return (int) jSafedk_BufferedSource_readDecimalLong_efe077db8f3847f1dfed1c606cbb656f;
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    private static class b extends ResponseBody {
        final DiskLruCache.Snapshot a;
        private final BufferedSource b;

        @Nullable
        private final String c;

        @Nullable
        private final String d;

        public static BufferedSource safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(Source p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            return bufferedSourceBuffer;
        }

        b(final DiskLruCache.Snapshot snapshot, String str, String str2) {
            this.a = snapshot;
            this.c = str;
            this.d = str2;
            this.b = safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(new ForwardingSource(snapshot.getSource(1)) { // from class: okhttp3.hyprmx.Cache.b.1
                public static void safedk_ForwardingSource_close_bdffebc9962391deaa2838b529b22377(ForwardingSource p0) throws IOException {
                    Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSource;->close()V");
                    if (DexBridge.isSDKEnabled("com.hyprmx")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSource;->close()V");
                        super.close();
                        startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSource;->close()V");
                    }
                }

                @Override // okio.hyprmx.ForwardingSource, okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    snapshot.close();
                    safedk_ForwardingSource_close_bdffebc9962391deaa2838b529b22377(this);
                }
            });
        }

        @Override // okhttp3.hyprmx.ResponseBody
        public final MediaType contentType() {
            if (this.c != null) {
                return MediaType.parse(this.c);
            }
            return null;
        }

        @Override // okhttp3.hyprmx.ResponseBody
        public final long contentLength() {
            try {
                if (this.d != null) {
                    return Long.parseLong(this.d);
                }
                return -1L;
            } catch (NumberFormatException e) {
                return -1L;
            }
        }

        @Override // okhttp3.hyprmx.ResponseBody
        public final BufferedSource source() {
            return this.b;
        }
    }
}
