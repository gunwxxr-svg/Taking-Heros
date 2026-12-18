package okhttp3;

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
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes5.dex */
public final class Cache implements Closeable, Flushable {
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    final DiskLruCache cache;
    private int hitCount;
    final InternalCache internalCache;
    private int networkCount;
    private int requestCount;
    int writeAbortCount;
    int writeSuccessCount;

    public static long safedk_BufferedSource_readDecimalLong_93cf8c73a0ee01bc1310e34eb39d1e7d(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readDecimalLong()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readDecimalLong()J");
        long decimalLong = p0.readDecimalLong();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readDecimalLong()J");
        return decimalLong;
    }

    public static String safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        String utf8LineStrict = p0.readUtf8LineStrict();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        return utf8LineStrict;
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

    public static String safedk_ByteString_hex_06d4cad64cb611753adfdcb10e5d5a31(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->hex()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->hex()Ljava/lang/String;");
        String strHex = p0.hex();
        startTimeStats.stopMeasure("Lokio/ByteString;->hex()Ljava/lang/String;");
        return strHex;
    }

    public static ByteString safedk_ByteString_md5_7b66bc674dedb0ab5fbe288e659369c8(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->md5()Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->md5()Lokio/ByteString;");
        ByteString byteStringMd5 = p0.md5();
        startTimeStats.stopMeasure("Lokio/ByteString;->md5()Lokio/ByteString;");
        return byteStringMd5;
    }

    public Cache(File directory, long maxSize) {
        this(directory, maxSize, FileSystem.SYSTEM);
    }

    Cache(File directory, long maxSize, FileSystem fileSystem) {
        this.internalCache = new InternalCache() { // from class: okhttp3.Cache.1
            @Override // okhttp3.internal.cache.InternalCache
            public Response get(Request request) throws IOException {
                return Cache.this.get(request);
            }

            @Override // okhttp3.internal.cache.InternalCache
            public CacheRequest put(Response response) throws IOException {
                return Cache.this.put(response);
            }

            @Override // okhttp3.internal.cache.InternalCache
            public void remove(Request request) throws IOException {
                Cache.this.remove(request);
            }

            @Override // okhttp3.internal.cache.InternalCache
            public void update(Response cached, Response network) {
                Cache.this.update(cached, network);
            }

            @Override // okhttp3.internal.cache.InternalCache
            public void trackConditionalCacheHit() {
                Cache.this.trackConditionalCacheHit();
            }

            @Override // okhttp3.internal.cache.InternalCache
            public void trackResponse(CacheStrategy cacheStrategy) {
                Cache.this.trackResponse(cacheStrategy);
            }
        };
        this.cache = DiskLruCache.create(fileSystem, directory, VERSION, 2, maxSize);
    }

    public static String key(HttpUrl url) {
        return safedk_ByteString_hex_06d4cad64cb611753adfdcb10e5d5a31(safedk_ByteString_md5_7b66bc674dedb0ab5fbe288e659369c8(safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(url.toString())));
    }

    Response get(Request request) {
        String key = key(request.url());
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(key);
            if (snapshot == null) {
                return null;
            }
            try {
                Entry entry = new Entry(snapshot.getSource(0));
                Response response = entry.response(snapshot);
                if (!entry.matches(request, response)) {
                    Util.closeQuietly(response.body());
                    return null;
                }
                return response;
            } catch (IOException e) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException e2) {
            return null;
        }
    }

    CacheRequest put(Response response) {
        String requestMethod = response.request().method();
        if (HttpMethod.invalidatesCache(response.request().method())) {
            try {
                remove(response.request());
                return null;
            } catch (IOException e) {
                return null;
            }
        }
        if (!requestMethod.equals(Values.GET) || HttpHeaders.hasVaryAll(response)) {
            return null;
        }
        Entry entry = new Entry(response);
        DiskLruCache.Editor editor = null;
        try {
            editor = this.cache.edit(key(response.request().url()));
            if (editor == null) {
                return null;
            }
            entry.writeTo(editor);
            return new CacheRequestImpl(editor);
        } catch (IOException e2) {
            abortQuietly(editor);
            return null;
        }
    }

    void remove(Request request) throws IOException {
        this.cache.remove(key(request.url()));
    }

    void update(Response cached, Response network) {
        Entry entry = new Entry(network);
        DiskLruCache.Snapshot snapshot = ((CacheResponseBody) cached.body()).snapshot;
        DiskLruCache.Editor editor = null;
        try {
            editor = snapshot.edit();
            if (editor != null) {
                entry.writeTo(editor);
                editor.commit();
            }
        } catch (IOException e) {
            abortQuietly(editor);
        }
    }

    private void abortQuietly(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException e) {
            }
        }
    }

    public void initialize() throws IOException {
        this.cache.initialize();
    }

    public void delete() throws IOException {
        this.cache.delete();
    }

    public void evictAll() throws IOException {
        this.cache.evictAll();
    }

    public Iterator<String> urls() throws IOException {
        return new Iterator<String>() { // from class: okhttp3.Cache.2
            boolean canRemove;
            final Iterator<DiskLruCache.Snapshot> delegate;
            String nextUrl;

            public static String safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(BufferedSource p0) throws IOException {
                Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("okio")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
                String utf8LineStrict = p0.readUtf8LineStrict();
                startTimeStats.stopMeasure("Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
                return utf8LineStrict;
            }

            public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
                Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
                if (!DexBridge.isSDKEnabled("okio")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
                BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
                startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
                return bufferedSourceBuffer;
            }

            {
                this.delegate = Cache.this.cache.snapshots();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.nextUrl != null) {
                    return true;
                }
                this.canRemove = false;
                while (this.delegate.hasNext()) {
                    DiskLruCache.Snapshot snapshot = this.delegate.next();
                    try {
                        BufferedSource metadata = safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(snapshot.getSource(0));
                        this.nextUrl = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(metadata);
                        snapshot.close();
                        return true;
                    } catch (IOException e) {
                        snapshot.close();
                    } catch (Throwable th) {
                        snapshot.close();
                        throw th;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public String next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                String result = this.nextUrl;
                this.nextUrl = null;
                this.canRemove = true;
                return result;
            }

            @Override // java.util.Iterator
            public void remove() {
                if (!this.canRemove) {
                    throw new IllegalStateException("remove() before next()");
                }
                this.delegate.remove();
            }
        };
    }

    public synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    public long size() throws IOException {
        return this.cache.size();
    }

    public long maxSize() {
        return this.cache.getMaxSize();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.cache.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cache.close();
    }

    public File directory() {
        return this.cache.getDirectory();
    }

    public boolean isClosed() {
        return this.cache.isClosed();
    }

    synchronized void trackResponse(CacheStrategy cacheStrategy) {
        this.requestCount++;
        if (cacheStrategy.networkRequest != null) {
            this.networkCount++;
        } else if (cacheStrategy.cacheResponse != null) {
            this.hitCount++;
        }
    }

    synchronized void trackConditionalCacheHit() {
        this.hitCount++;
    }

    public synchronized int networkCount() {
        return this.networkCount;
    }

    public synchronized int hitCount() {
        return this.hitCount;
    }

    public synchronized int requestCount() {
        return this.requestCount;
    }

    private final class CacheRequestImpl implements CacheRequest {
        private Sink body;
        private Sink cacheOut;
        boolean done;
        private final DiskLruCache.Editor editor;

        public CacheRequestImpl(final DiskLruCache.Editor editor) {
            this.editor = editor;
            this.cacheOut = editor.newSink(1);
            this.body = new ForwardingSink(this.cacheOut) { // from class: okhttp3.Cache.CacheRequestImpl.1
                public static void safedk_ForwardingSink_close_5d1a55062805865e7f01d28f71e05fbd(ForwardingSink p0) throws IOException {
                    Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSink;->close()V");
                    if (DexBridge.isSDKEnabled("okio")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okio", "Lokio/ForwardingSink;->close()V");
                        super.close();
                        startTimeStats.stopMeasure("Lokio/ForwardingSink;->close()V");
                    }
                }

                @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (Cache.this) {
                        if (!CacheRequestImpl.this.done) {
                            CacheRequestImpl.this.done = true;
                            Cache.this.writeSuccessCount++;
                            safedk_ForwardingSink_close_5d1a55062805865e7f01d28f71e05fbd(this);
                            editor.commit();
                        }
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() {
            synchronized (Cache.this) {
                if (!this.done) {
                    this.done = true;
                    Cache.this.writeAbortCount++;
                    Util.closeQuietly(this.cacheOut);
                    try {
                        this.editor.abort();
                    } catch (IOException e) {
                    }
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public Sink body() {
            return this.body;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class Entry {
        private static final String RECEIVED_MILLIS = null;
        private static final String SENT_MILLIS = null;
        private final int code;
        private final Handshake handshake;
        private final String message;
        private final Protocol protocol;
        private final long receivedResponseMillis;
        private final String requestMethod;
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        private final String url;
        private final Headers varyHeaders;

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/Cache$Entry;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Cache$Entry;-><clinit>()V");
                safedk_Cache$Entry_clinit_99c8f2bcd3d85780d346beb2fd9790b0();
                startTimeStats.stopMeasure("Lokhttp3/Cache$Entry;-><clinit>()V");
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

        public static InputStream safedk_Buffer_inputStream_1d1e2c1302a15002cb6975a055319c25(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->inputStream()Ljava/io/InputStream;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->inputStream()Ljava/io/InputStream;");
            InputStream inputStream = p0.inputStream();
            startTimeStats.stopMeasure("Lokio/Buffer;->inputStream()Ljava/io/InputStream;");
            return inputStream;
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

        public static void safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(BufferedSink p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->close()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokio/BufferedSink;->close()V");
            }
        }

        public static BufferedSink safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(BufferedSink p0, int p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
            BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;");
            return bufferedSinkWriteByte;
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

        public static boolean safedk_BufferedSource_exhausted_43b5fd7ab2756518d86d9cbb6feb177d(BufferedSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->exhausted()Z");
            if (!DexBridge.isSDKEnabled("okio")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->exhausted()Z");
            boolean zExhausted = p0.exhausted();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->exhausted()Z");
            return zExhausted;
        }

        public static String safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(BufferedSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            String utf8LineStrict = p0.readUtf8LineStrict();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            return utf8LineStrict;
        }

        public static String safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(ByteString p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->base64()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->base64()Ljava/lang/String;");
            String strBase64 = p0.base64();
            startTimeStats.stopMeasure("Lokio/ByteString;->base64()Ljava/lang/String;");
            return strBase64;
        }

        public static ByteString safedk_ByteString_decodeBase64_ca0d39868dcf59741149a7c36bb03ea8(String p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/ByteString;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/ByteString;");
            ByteString byteStringDecodeBase64 = ByteString.decodeBase64(p0);
            startTimeStats.stopMeasure("Lokio/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/ByteString;");
            return byteStringDecodeBase64;
        }

        public static ByteString safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(byte[] p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->of([B)Lokio/ByteString;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->of([B)Lokio/ByteString;");
            ByteString byteStringOf = ByteString.of(p0);
            startTimeStats.stopMeasure("Lokio/ByteString;->of([B)Lokio/ByteString;");
            return byteStringOf;
        }

        public static BufferedSink safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(Sink p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;");
            BufferedSink bufferedSinkBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;");
            return bufferedSinkBuffer;
        }

        public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            return bufferedSourceBuffer;
        }

        public static void safedk_Source_close_c06f8fa073651c795e2d591f0159480b(Source p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/Source;->close()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Source;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokio/Source;->close()V");
            }
        }

        static void safedk_Cache$Entry_clinit_99c8f2bcd3d85780d346beb2fd9790b0() {
            SENT_MILLIS = Platform.get().getPrefix() + "-Sent-Millis";
            RECEIVED_MILLIS = Platform.get().getPrefix() + "-Received-Millis";
        }

        public Entry(Source in) throws IOException {
            long j;
            long j2;
            TlsVersion tlsVersion;
            try {
                BufferedSource source = safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(in);
                this.url = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
                this.requestMethod = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
                Headers.Builder varyHeadersBuilder = new Headers.Builder();
                int varyRequestHeaderLineCount = Cache.readInt(source);
                for (int i = 0; i < varyRequestHeaderLineCount; i++) {
                    varyHeadersBuilder.addLenient(safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source));
                }
                this.varyHeaders = varyHeadersBuilder.build();
                StatusLine statusLine = StatusLine.parse(safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source));
                this.protocol = statusLine.protocol;
                this.code = statusLine.code;
                this.message = statusLine.message;
                Headers.Builder responseHeadersBuilder = new Headers.Builder();
                int responseHeaderLineCount = Cache.readInt(source);
                for (int i2 = 0; i2 < responseHeaderLineCount; i2++) {
                    responseHeadersBuilder.addLenient(safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source));
                }
                String sendRequestMillisString = responseHeadersBuilder.get(SENT_MILLIS);
                String receivedResponseMillisString = responseHeadersBuilder.get(RECEIVED_MILLIS);
                responseHeadersBuilder.removeAll(SENT_MILLIS);
                responseHeadersBuilder.removeAll(RECEIVED_MILLIS);
                if (sendRequestMillisString != null) {
                    j = Long.parseLong(sendRequestMillisString);
                } else {
                    j = 0;
                }
                this.sentRequestMillis = j;
                if (receivedResponseMillisString != null) {
                    j2 = Long.parseLong(receivedResponseMillisString);
                } else {
                    j2 = 0;
                }
                this.receivedResponseMillis = j2;
                this.responseHeaders = responseHeadersBuilder.build();
                if (isHttps()) {
                    String blank = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
                    if (blank.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + blank + "\"");
                    }
                    String cipherSuiteString = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
                    CipherSuite cipherSuite = CipherSuite.forJavaName(cipherSuiteString);
                    List<Certificate> peerCertificates = readCertificateList(source);
                    List<Certificate> localCertificates = readCertificateList(source);
                    if (!safedk_BufferedSource_exhausted_43b5fd7ab2756518d86d9cbb6feb177d(source)) {
                        tlsVersion = TlsVersion.forJavaName(safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source));
                    } else {
                        tlsVersion = null;
                    }
                    this.handshake = Handshake.get(tlsVersion, cipherSuite, peerCertificates, localCertificates);
                } else {
                    this.handshake = null;
                }
                safedk_Source_close_c06f8fa073651c795e2d591f0159480b(in);
            } catch (Throwable th) {
                safedk_Source_close_c06f8fa073651c795e2d591f0159480b(in);
                throw th;
            }
        }

        public Entry(Response response) {
            this.url = response.request().url().toString();
            this.varyHeaders = HttpHeaders.varyHeaders(response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }

        public void writeTo(DiskLruCache.Editor editor) throws IOException {
            BufferedSink sink = safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(editor.newSink(0));
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, this.url), 10);
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, this.requestMethod), 10);
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(sink, this.varyHeaders.size()), 10);
            int size = this.varyHeaders.size();
            for (int i = 0; i < size; i++) {
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, this.varyHeaders.name(i)), ": "), this.varyHeaders.value(i)), 10);
            }
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, new StatusLine(this.protocol, this.code, this.message).toString()), 10);
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(sink, this.responseHeaders.size() + 2), 10);
            int size2 = this.responseHeaders.size();
            for (int i2 = 0; i2 < size2; i2++) {
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, this.responseHeaders.name(i2)), ": "), this.responseHeaders.value(i2)), 10);
            }
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, SENT_MILLIS), ": "), this.sentRequestMillis), 10);
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, RECEIVED_MILLIS), ": "), this.receivedResponseMillis), 10);
            if (isHttps()) {
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(sink, 10);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, this.handshake.cipherSuite().javaName()), 10);
                writeCertList(sink, this.handshake.peerCertificates());
                writeCertList(sink, this.handshake.localCertificates());
                if (this.handshake.tlsVersion() != null) {
                    safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, this.handshake.tlsVersion().javaName()), 10);
                }
            }
            safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(sink);
        }

        private boolean isHttps() {
            return this.url.startsWith("https://");
        }

        private List<Certificate> readCertificateList(BufferedSource source) throws IOException {
            int length = Cache.readInt(source);
            if (length == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                List<Certificate> result = new ArrayList<>(length);
                for (int i = 0; i < length; i++) {
                    String line = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
                    Buffer bytes = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
                    safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(bytes, safedk_ByteString_decodeBase64_ca0d39868dcf59741149a7c36bb03ea8(line));
                    result.add(certificateFactory.generateCertificate(safedk_Buffer_inputStream_1d1e2c1302a15002cb6975a055319c25(bytes)));
                }
                return result;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private void writeCertList(BufferedSink sink, List<Certificate> certificates) throws IOException {
            try {
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(sink, certificates.size()), 10);
                int size = certificates.size();
                for (int i = 0; i < size; i++) {
                    byte[] bytes = certificates.get(i).getEncoded();
                    String line = safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(bytes));
                    safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(sink, line), 10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public boolean matches(Request request, Response response) {
            return this.url.equals(request.url().toString()) && this.requestMethod.equals(request.method()) && HttpHeaders.varyMatches(response, this.varyHeaders, request);
        }

        public Response response(DiskLruCache.Snapshot snapshot) {
            String contentType = this.responseHeaders.get("Content-Type");
            String contentLength = this.responseHeaders.get("Content-Length");
            Request cacheRequest = new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build();
            return new Response.Builder().request(cacheRequest).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(snapshot, contentType, contentLength)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }
    }

    static int readInt(BufferedSource source) throws IOException {
        try {
            long result = safedk_BufferedSource_readDecimalLong_93cf8c73a0ee01bc1310e34eb39d1e7d(source);
            String line = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
            if (result < 0 || result > 2147483647L || !line.isEmpty()) {
                throw new IOException("expected an int but was \"" + result + line + "\"");
            }
            return (int) result;
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class CacheResponseBody extends ResponseBody {
        private final BufferedSource bodySource;
        private final String contentLength;
        private final String contentType;
        final DiskLruCache.Snapshot snapshot;

        public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            return bufferedSourceBuffer;
        }

        public CacheResponseBody(final DiskLruCache.Snapshot snapshot, String contentType, String contentLength) {
            this.snapshot = snapshot;
            this.contentType = contentType;
            this.contentLength = contentLength;
            Source source = snapshot.getSource(1);
            this.bodySource = safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(new ForwardingSource(source) { // from class: okhttp3.Cache.CacheResponseBody.1
                public static void safedk_ForwardingSource_close_e98eeaeffdf9a2f0d18084389a26f2e7(ForwardingSource p0) throws IOException {
                    Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSource;->close()V");
                    if (DexBridge.isSDKEnabled("okio")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okio", "Lokio/ForwardingSource;->close()V");
                        super.close();
                        startTimeStats.stopMeasure("Lokio/ForwardingSource;->close()V");
                    }
                }

                @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    snapshot.close();
                    safedk_ForwardingSource_close_e98eeaeffdf9a2f0d18084389a26f2e7(this);
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            if (this.contentType != null) {
                return MediaType.parse(this.contentType);
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            try {
                if (this.contentLength != null) {
                    return Long.parseLong(this.contentLength);
                }
                return -1L;
            } catch (NumberFormatException e) {
                return -1L;
            }
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            return this.bodySource;
        }
    }
}
