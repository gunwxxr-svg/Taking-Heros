package okhttp3.hyprmx.internal.cache;

import com.appnext.base.b.c;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.io.FileSystem;
import okhttp3.hyprmx.internal.platform.Platform;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public final class DiskLruCache implements Closeable, Flushable {
    static final Pattern a = null;
    static final /* synthetic */ boolean m = false;
    final FileSystem b;
    final File c;
    final int d;
    BufferedSink e;
    int g;
    boolean h;
    boolean i;
    boolean j;
    boolean k;
    boolean l;
    private final File n;
    private final File o;
    private final File p;
    private final int q;
    private long r;
    private final Executor u;
    private long s = 0;
    final LinkedHashMap<String, a> f = new LinkedHashMap<>(0, 0.75f, true);
    private long t = 0;
    private final Runnable v = new Runnable() { // from class: okhttp3.hyprmx.internal.cache.DiskLruCache.1
        public static Sink safedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231() {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->blackhole()Lokio/hyprmx/Sink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->blackhole()Lokio/hyprmx/Sink;");
            Sink sinkBlackhole = Okio.blackhole();
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->blackhole()Lokio/hyprmx/Sink;");
            return sinkBlackhole;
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

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (DiskLruCache.this) {
                if (!((DiskLruCache.this.i ? false : true) | DiskLruCache.this.j)) {
                    try {
                        DiskLruCache.this.c();
                    } catch (IOException e) {
                        DiskLruCache.this.k = true;
                    }
                    try {
                        if (DiskLruCache.this.b()) {
                            DiskLruCache.this.a();
                            DiskLruCache.this.g = 0;
                        }
                    } catch (IOException e2) {
                        DiskLruCache.this.l = true;
                        DiskLruCache.this.e = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(safedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231());
                    }
                }
            }
        }
    };

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/cache/DiskLruCache;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/cache/DiskLruCache;-><clinit>()V");
            safedk_DiskLruCache_clinit_36c50e83ae56abb44df026276668b331();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/cache/DiskLruCache;-><clinit>()V");
        }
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

    public static void safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(BufferedSink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->flush()V");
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

    static void safedk_DiskLruCache_clinit_36c50e83ae56abb44df026276668b331() {
        m = !DiskLruCache.class.desiredAssertionStatus();
        a = Pattern.compile("[a-z0-9_-]{1,120}");
    }

    private DiskLruCache(FileSystem fileSystem, File directory, int appVersion, int valueCount, long maxSize, Executor executor) {
        this.b = fileSystem;
        this.c = directory;
        this.q = appVersion;
        this.n = new File(directory, "journal");
        this.o = new File(directory, "journal.tmp");
        this.p = new File(directory, "journal.bkp");
        this.d = valueCount;
        this.r = maxSize;
        this.u = executor;
    }

    public final synchronized void initialize() throws IOException {
        if (!m && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.i) {
            if (this.b.exists(this.p)) {
                if (this.b.exists(this.n)) {
                    this.b.delete(this.p);
                } else {
                    this.b.rename(this.p, this.n);
                }
            }
            if (this.b.exists(this.n)) {
                try {
                    d();
                    f();
                    this.i = true;
                } catch (IOException e) {
                    Platform.get().log(5, "DiskLruCache " + this.c + " is corrupt: " + e.getMessage() + ", removing", e);
                    try {
                        delete();
                        this.j = false;
                        a();
                        this.i = true;
                    } catch (Throwable th) {
                        this.j = false;
                        throw th;
                    }
                }
            } else {
                a();
                this.i = true;
            }
        }
    }

    public static DiskLruCache create(FileSystem fileSystem, File directory, int appVersion, int valueCount, long maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (valueCount <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        return new DiskLruCache(fileSystem, directory, appVersion, valueCount, maxSize, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory("OkHttp DiskLruCache", true)));
    }

    private void d() throws IOException {
        String strSubstring;
        BufferedSource bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389 = safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(this.b.source(this.n));
        try {
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c2 = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c3 = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c4 = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c5 = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
            if (!"libcore.io.DiskLruCache".equals(strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c) || !"1".equals(strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c2) || !Integer.toString(this.q).equals(strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c3) || !Integer.toString(this.d).equals(strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c4) || !"".equals(strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c5)) {
                throw new IOException("unexpected journal header: [" + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c + ", " + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c2 + ", " + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c4 + ", " + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c5 + Constants.RequestParameters.RIGHT_BRACKETS);
            }
            int i = 0;
            while (true) {
                try {
                    String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6 = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                    int iIndexOf = strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: " + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6);
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        String strSubstring2 = strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.substring(i2);
                        if (iIndexOf == 6 && strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.startsWith("REMOVE")) {
                            this.f.remove(strSubstring2);
                        } else {
                            strSubstring = strSubstring2;
                        }
                        i++;
                    } else {
                        strSubstring = strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.substring(i2, iIndexOf2);
                    }
                    a aVar = this.f.get(strSubstring);
                    if (aVar == null) {
                        aVar = new a(strSubstring);
                        this.f.put(strSubstring, aVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.startsWith("CLEAN")) {
                        String[] strArrSplit = strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.substring(iIndexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        aVar.e = true;
                        aVar.f = null;
                        aVar.a(strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.startsWith("DIRTY")) {
                        aVar.f = new Editor(aVar);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6.startsWith("READ")) {
                        throw new IOException("unexpected journal line: " + strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c6);
                    }
                    i++;
                } catch (EOFException e) {
                    this.g = i - this.f.size();
                    if (!safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389)) {
                        a();
                    } else {
                        this.e = e();
                    }
                    Util.closeQuietly(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
                    return;
                }
            }
        } catch (Throwable th) {
            Util.closeQuietly(bufferedSourceSafedk_Okio_buffer_449dd847d996df27084aaefef31ab389);
            throw th;
        }
    }

    private BufferedSink e() throws FileNotFoundException {
        return safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(new okhttp3.hyprmx.internal.cache.a(this.b.appendingSink(this.n)) { // from class: okhttp3.hyprmx.internal.cache.DiskLruCache.2
            static final /* synthetic */ boolean a = false;

            static {
                Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/cache/DiskLruCache$2;-><clinit>()V");
                if (DexBridge.isSDKEnabled("okhttp3")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/cache/DiskLruCache$2;-><clinit>()V");
                    safedk_DiskLruCache$2_clinit_81ffc5a22ab57d136958b0008d6fa02f();
                    startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/cache/DiskLruCache$2;-><clinit>()V");
                }
            }

            static void safedk_DiskLruCache$2_clinit_81ffc5a22ab57d136958b0008d6fa02f() {
                a = !DiskLruCache.class.desiredAssertionStatus();
            }

            @Override // okhttp3.hyprmx.internal.cache.a
            protected final void a() {
                if (!a && !Thread.holdsLock(DiskLruCache.this)) {
                    throw new AssertionError();
                }
                DiskLruCache.this.h = true;
            }
        });
    }

    private void f() throws IOException {
        this.b.delete(this.o);
        Iterator<a> it = this.f.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f == null) {
                for (int i = 0; i < this.d; i++) {
                    this.s += next.b[i];
                }
            } else {
                next.f = null;
                for (int i2 = 0; i2 < this.d; i2++) {
                    this.b.delete(next.c[i2]);
                    this.b.delete(next.d[i2]);
                }
                it.remove();
            }
        }
    }

    final synchronized void a() throws IOException {
        try {
            if (this.e != null) {
                safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(this.e);
            }
            BufferedSink bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(this.b.sink(this.o));
            try {
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, "libcore.io.DiskLruCache"), 10);
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, "1"), 10);
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.q), 10);
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, this.d), 10);
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, 10);
                for (a aVar : this.f.values()) {
                    if (aVar.f != null) {
                        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, "DIRTY"), 32);
                        safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, aVar.a);
                        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, 10);
                    } else {
                        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, "CLEAN"), 32);
                        safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, aVar.a);
                        aVar.a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, 10);
                    }
                }
                safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                if (this.b.exists(this.n)) {
                    this.b.rename(this.n, this.p);
                }
                this.b.rename(this.o, this.n);
                this.b.delete(this.p);
                this.e = e();
                this.h = false;
                this.l = false;
            } catch (Throwable th) {
                safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized Snapshot get(String key) throws IOException {
        Snapshot snapshotA;
        initialize();
        g();
        a(key);
        a aVar = this.f.get(key);
        if (aVar == null || !aVar.e || (snapshotA = aVar.a()) == null) {
            snapshotA = null;
        } else {
            this.g++;
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "READ"), 32), key), 10);
            if (b()) {
                OkHttpThreadBridge.executorExecute(this.u, this.v);
            }
        }
        return snapshotA;
    }

    @Nullable
    public final Editor edit(String key) throws IOException {
        return a(key, -1L);
    }

    final synchronized Editor a(String str, long j) throws IOException {
        Editor editor;
        a aVar;
        initialize();
        g();
        a(str);
        a aVar2 = this.f.get(str);
        if (j != -1 && (aVar2 == null || aVar2.g != j)) {
            editor = null;
        } else if (aVar2 != null && aVar2.f != null) {
            editor = null;
        } else if (this.k || this.l) {
            OkHttpThreadBridge.executorExecute(this.u, this.v);
            editor = null;
        } else {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "DIRTY"), 32), str), 10);
            safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.e);
            if (this.h) {
                editor = null;
            } else {
                if (aVar2 == null) {
                    a aVar3 = new a(str);
                    this.f.put(str, aVar3);
                    aVar = aVar3;
                } else {
                    aVar = aVar2;
                }
                editor = new Editor(aVar);
                aVar.f = editor;
            }
        }
        return editor;
    }

    public final File getDirectory() {
        return this.c;
    }

    public final synchronized long getMaxSize() {
        return this.r;
    }

    public final synchronized void setMaxSize(long maxSize) {
        this.r = maxSize;
        if (this.i) {
            OkHttpThreadBridge.executorExecute(this.u, this.v);
        }
    }

    public final synchronized long size() throws IOException {
        initialize();
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0052 A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0060 A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0081 A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6 A[Catch: all -> 0x000e, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00df A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000d, B:12:0x0013, B:15:0x0018, B:17:0x001c, B:19:0x0022, B:20:0x0039, B:21:0x003a, B:23:0x0046, B:27:0x004e, B:29:0x0052, B:31:0x0058, B:33:0x0060, B:34:0x007e, B:35:0x0081, B:36:0x0087, B:38:0x0095, B:40:0x00ba, B:41:0x00c3, B:43:0x00d0, B:45:0x00d6, B:46:0x00df), top: B:48:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x007e A[SYNTHETIC] */
    final synchronized void a(Editor editor, boolean z) throws IOException {
        File file;
        synchronized (this) {
            a aVar = editor.a;
            if (aVar.f != editor) {
                throw new IllegalStateException();
            }
            if (z && !aVar.e) {
                for (int i = 0; i < this.d; i++) {
                    if (!editor.b[i]) {
                        editor.abort();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!this.b.exists(aVar.d[i])) {
                        editor.abort();
                    }
                }
                for (int i2 = 0; i2 < this.d; i2++) {
                    file = aVar.d[i2];
                    if (z) {
                        if (this.b.exists(file)) {
                            File file2 = aVar.c[i2];
                            this.b.rename(file, file2);
                            long j = aVar.b[i2];
                            long size = this.b.size(file2);
                            aVar.b[i2] = size;
                            this.s = (this.s - j) + size;
                        }
                    } else {
                        this.b.delete(file);
                    }
                }
                this.g++;
                aVar.f = null;
                if (aVar.e | z) {
                    aVar.e = true;
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "CLEAN"), 32);
                    safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, aVar.a);
                    aVar.a(this.e);
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.e, 10);
                    if (z) {
                        long j2 = this.t;
                        this.t = 1 + j2;
                        aVar.g = j2;
                    }
                } else {
                    this.f.remove(aVar.a);
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "REMOVE"), 32);
                    safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, aVar.a);
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.e, 10);
                }
                safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.e);
                if (this.s <= this.r) {
                    OkHttpThreadBridge.executorExecute(this.u, this.v);
                } else {
                    OkHttpThreadBridge.executorExecute(this.u, this.v);
                }
            } else {
                while (i2 < this.d) {
                    file = aVar.d[i2];
                    if (z) {
                        if (this.b.exists(file)) {
                            File file3 = aVar.c[i2];
                            this.b.rename(file, file3);
                            long j3 = aVar.b[i2];
                            long size2 = this.b.size(file3);
                            aVar.b[i2] = size2;
                            this.s = (this.s - j3) + size2;
                        }
                    } else {
                        this.b.delete(file);
                    }
                }
                this.g++;
                aVar.f = null;
                if (aVar.e | z) {
                    aVar.e = true;
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "CLEAN"), 32);
                    safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, aVar.a);
                    aVar.a(this.e);
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.e, 10);
                    if (z) {
                        long j4 = this.t;
                        this.t = 1 + j4;
                        aVar.g = j4;
                    }
                } else {
                    this.f.remove(aVar.a);
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "REMOVE"), 32);
                    safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, aVar.a);
                    safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(this.e, 10);
                }
                safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.e);
                if (this.s <= this.r || b()) {
                    OkHttpThreadBridge.executorExecute(this.u, this.v);
                }
            }
        }
    }

    final boolean b() {
        return this.g >= 2000 && this.g >= this.f.size();
    }

    public final synchronized boolean remove(String key) throws IOException {
        boolean z;
        initialize();
        g();
        a(key);
        a aVar = this.f.get(key);
        if (aVar == null) {
            z = false;
        } else {
            a(aVar);
            if (this.s <= this.r) {
                this.k = false;
            }
            z = true;
        }
        return z;
    }

    final boolean a(a aVar) throws IOException {
        if (aVar.f != null) {
            aVar.f.a();
        }
        for (int i = 0; i < this.d; i++) {
            this.b.delete(aVar.c[i]);
            this.s -= aVar.b[i];
            aVar.b[i] = 0;
        }
        this.g++;
        safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.e, "REMOVE"), 32), aVar.a), 10);
        this.f.remove(aVar.a);
        if (b()) {
            OkHttpThreadBridge.executorExecute(this.u, this.v);
            return true;
        }
        return true;
    }

    public final synchronized boolean isClosed() {
        return this.j;
    }

    private synchronized void g() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() throws IOException {
        if (this.i) {
            g();
            c();
            safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (!this.i || this.j) {
            this.j = true;
        } else {
            for (a aVar : (a[]) this.f.values().toArray(new a[this.f.size()])) {
                if (aVar.f != null) {
                    aVar.f.abort();
                }
            }
            c();
            safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(this.e);
            this.e = null;
            this.j = true;
        }
    }

    final void c() throws IOException {
        while (this.s > this.r) {
            a(this.f.values().iterator().next());
        }
        this.k = false;
    }

    public final void delete() throws IOException {
        close();
        this.b.deleteContents(this.c);
    }

    public final synchronized void evictAll() throws IOException {
        synchronized (this) {
            initialize();
            for (a aVar : (a[]) this.f.values().toArray(new a[this.f.size()])) {
                a(aVar);
            }
            this.k = false;
        }
    }

    private static void a(String str) {
        if (!a.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    public final synchronized Iterator<Snapshot> snapshots() throws IOException {
        initialize();
        return new Iterator<Snapshot>() { // from class: okhttp3.hyprmx.internal.cache.DiskLruCache.3
            final Iterator<a> a;
            Snapshot b;
            Snapshot c;

            {
                this.a = new ArrayList(DiskLruCache.this.f.values()).iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                boolean z;
                if (this.b != null) {
                    return true;
                }
                synchronized (DiskLruCache.this) {
                    if (DiskLruCache.this.j) {
                        z = false;
                    } else {
                        while (this.a.hasNext()) {
                            Snapshot snapshotA = this.a.next().a();
                            if (snapshotA != null) {
                                this.b = snapshotA;
                                z = true;
                            }
                        }
                        z = false;
                    }
                }
                return z;
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (this.c == null) {
                    throw new IllegalStateException("remove() before next()");
                }
                try {
                    DiskLruCache.this.remove(this.c.b);
                } catch (IOException e) {
                } finally {
                    this.c = null;
                }
            }

            @Override // java.util.Iterator
            public final /* synthetic */ Snapshot next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.c = this.b;
                this.b = null;
                return this.c;
            }
        };
    }

    public final class Snapshot implements Closeable {
        private final String b;
        private final long c;
        private final Source[] d;
        private final long[] e;

        Snapshot(String key, long sequenceNumber, Source[] sources, long[] lengths) {
            this.b = key;
            this.c = sequenceNumber;
            this.d = sources;
            this.e = lengths;
        }

        public final String key() {
            return this.b;
        }

        @Nullable
        public final Editor edit() throws IOException {
            return DiskLruCache.this.a(this.b, this.c);
        }

        public final Source getSource(int index) {
            return this.d[index];
        }

        public final long getLength(int index) {
            return this.e[index];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (Source source : this.d) {
                Util.closeQuietly(source);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public final class Editor {
        final a a;
        final boolean[] b;
        private boolean d;

        public static Sink safedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231() {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->blackhole()Lokio/hyprmx/Sink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->blackhole()Lokio/hyprmx/Sink;");
            Sink sinkBlackhole = Okio.blackhole();
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->blackhole()Lokio/hyprmx/Sink;");
            return sinkBlackhole;
        }

        Editor(a entry) {
            this.a = entry;
            this.b = entry.e ? null : new boolean[DiskLruCache.this.d];
        }

        final void a() {
            if (this.a.f == this) {
                for (int i = 0; i < DiskLruCache.this.d; i++) {
                    try {
                        DiskLruCache.this.b.delete(this.a.d[i]);
                    } catch (IOException e) {
                    }
                }
                this.a.f = null;
            }
        }

        public final Source newSource(int index) {
            Source source = null;
            synchronized (DiskLruCache.this) {
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.e && this.a.f == this) {
                    try {
                        source = DiskLruCache.this.b.source(this.a.c[index]);
                    } catch (FileNotFoundException e) {
                    }
                }
                return source;
            }
        }

        public final Sink newSink(int index) {
            Sink sinkSafedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231;
            synchronized (DiskLruCache.this) {
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.f != this) {
                    sinkSafedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231 = safedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231();
                } else {
                    if (!this.a.e) {
                        this.b[index] = true;
                    }
                    try {
                        sinkSafedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231 = new okhttp3.hyprmx.internal.cache.a(DiskLruCache.this.b.sink(this.a.d[index])) { // from class: okhttp3.hyprmx.internal.cache.DiskLruCache.Editor.1
                            @Override // okhttp3.hyprmx.internal.cache.a
                            protected final void a() {
                                synchronized (DiskLruCache.this) {
                                    Editor.this.a();
                                }
                            }
                        };
                    } catch (FileNotFoundException e) {
                        sinkSafedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231 = safedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231();
                    }
                }
                return sinkSafedk_Okio_blackhole_da31ad461a9915d6469fa9398d0ba231;
            }
        }

        public final void commit() throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.f == this) {
                    DiskLruCache.this.a(this, true);
                }
                this.d = true;
            }
        }

        public final void abort() throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.f == this) {
                    DiskLruCache.this.a(this, false);
                }
                this.d = true;
            }
        }

        public final void abortUnlessCommitted() {
            synchronized (DiskLruCache.this) {
                if (!this.d && this.a.f == this) {
                    try {
                        DiskLruCache.this.a(this, false);
                    } catch (IOException e) {
                    }
                }
            }
        }
    }

    private final class a {
        final String a;
        final long[] b;
        final File[] c;
        final File[] d;
        boolean e;
        Editor f;
        long g;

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

        a(String str) {
            this.a = str;
            this.b = new long[DiskLruCache.this.d];
            this.c = new File[DiskLruCache.this.d];
            this.d = new File[DiskLruCache.this.d];
            StringBuilder sbAppend = new StringBuilder(str).append('.');
            int length = sbAppend.length();
            for (int i = 0; i < DiskLruCache.this.d; i++) {
                sbAppend.append(i);
                this.c[i] = new File(DiskLruCache.this.c, sbAppend.toString());
                sbAppend.append(c.jh);
                this.d[i] = new File(DiskLruCache.this.c, sbAppend.toString());
                sbAppend.setLength(length);
            }
        }

        final void a(String[] strArr) throws IOException {
            if (strArr.length != DiskLruCache.this.d) {
                throw b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException e) {
                    throw b(strArr);
                }
            }
        }

        final void a(BufferedSink bufferedSink) throws IOException {
            for (long j : this.b) {
                safedk_BufferedSink_writeDecimalLong_8a378ed9ac7d69d0d46d226f201aae37(safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSink, 32), j);
            }
        }

        private static IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        final Snapshot a() {
            if (!Thread.holdsLock(DiskLruCache.this)) {
                throw new AssertionError();
            }
            Source[] sourceArr = new Source[DiskLruCache.this.d];
            long[] jArr = (long[]) this.b.clone();
            for (int i = 0; i < DiskLruCache.this.d; i++) {
                try {
                    sourceArr[i] = DiskLruCache.this.b.source(this.c[i]);
                } catch (FileNotFoundException e) {
                    for (int i2 = 0; i2 < DiskLruCache.this.d && sourceArr[i2] != null; i2++) {
                        Util.closeQuietly(sourceArr[i2]);
                    }
                    try {
                        DiskLruCache.this.a(this);
                    } catch (IOException e2) {
                    }
                    return null;
                }
            }
            return DiskLruCache.this.new Snapshot(this.a, this.g, sourceArr, jArr);
        }
    }
}
