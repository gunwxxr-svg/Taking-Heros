package okhttp3.internal.cache;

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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.Util;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
public final class DiskLruCache implements Closeable, Flushable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final long ANY_SEQUENCE_NUMBER = -1;
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    static final String JOURNAL_FILE = "journal";
    static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    static final String JOURNAL_FILE_TEMP = "journal.tmp";
    static final Pattern LEGAL_KEY_PATTERN = null;
    static final String MAGIC = "libcore.io.DiskLruCache";
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    static final String VERSION_1 = "1";
    private final int appVersion;
    boolean closed;
    final File directory;
    private final Executor executor;
    final FileSystem fileSystem;
    boolean hasJournalErrors;
    boolean initialized;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    BufferedSink journalWriter;
    private long maxSize;
    boolean mostRecentRebuildFailed;
    boolean mostRecentTrimFailed;
    int redundantOpCount;
    final int valueCount;
    private long size = 0;
    final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap<>(0, 0.75f, true);
    private long nextSequenceNumber = 0;
    private final Runnable cleanupRunnable = new Runnable() { // from class: okhttp3.internal.cache.DiskLruCache.1
        public static Sink safedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84() {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->blackhole()Lokio/Sink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->blackhole()Lokio/Sink;");
            Sink sinkBlackhole = Okio.blackhole();
            startTimeStats.stopMeasure("Lokio/Okio;->blackhole()Lokio/Sink;");
            return sinkBlackhole;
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

        @Override // java.lang.Runnable
        public void run() {
            synchronized (DiskLruCache.this) {
                if (!((DiskLruCache.this.initialized ? false : true) | DiskLruCache.this.closed)) {
                    try {
                        DiskLruCache.this.trimToSize();
                    } catch (IOException e) {
                        DiskLruCache.this.mostRecentTrimFailed = true;
                    }
                    try {
                        if (DiskLruCache.this.journalRebuildRequired()) {
                            DiskLruCache.this.rebuildJournal();
                            DiskLruCache.this.redundantOpCount = 0;
                        }
                    } catch (IOException e2) {
                        DiskLruCache.this.mostRecentRebuildFailed = true;
                        DiskLruCache.this.journalWriter = safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(safedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84());
                    }
                }
            }
        }
    };

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/cache/DiskLruCache;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/cache/DiskLruCache;-><clinit>()V");
            safedk_DiskLruCache_clinit_24b0f92e1288c491537dd8184b9e88ac();
            startTimeStats.stopMeasure("Lokhttp3/internal/cache/DiskLruCache;-><clinit>()V");
        }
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

    public static void safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(BufferedSink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->flush()V");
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

    static void safedk_DiskLruCache_clinit_24b0f92e1288c491537dd8184b9e88ac() {
        $assertionsDisabled = !DiskLruCache.class.desiredAssertionStatus();
        LEGAL_KEY_PATTERN = Pattern.compile("[a-z0-9_-]{1,120}");
    }

    DiskLruCache(FileSystem fileSystem, File directory, int appVersion, int valueCount, long maxSize, Executor executor) {
        this.fileSystem = fileSystem;
        this.directory = directory;
        this.appVersion = appVersion;
        this.journalFile = new File(directory, JOURNAL_FILE);
        this.journalFileTmp = new File(directory, JOURNAL_FILE_TEMP);
        this.journalFileBackup = new File(directory, JOURNAL_FILE_BACKUP);
        this.valueCount = valueCount;
        this.maxSize = maxSize;
        this.executor = executor;
    }

    public synchronized void initialize() throws IOException {
        if (!$assertionsDisabled && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.initialized) {
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.rename(this.journalFileBackup, this.journalFile);
                }
            }
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                } catch (IOException journalIsCorrupt) {
                    Platform.get().log(5, "DiskLruCache " + this.directory + " is corrupt: " + journalIsCorrupt.getMessage() + ", removing", journalIsCorrupt);
                    try {
                        delete();
                        this.closed = false;
                        rebuildJournal();
                        this.initialized = true;
                    } catch (Throwable th) {
                        this.closed = false;
                        throw th;
                    }
                }
            } else {
                rebuildJournal();
                this.initialized = true;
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
        Executor executor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory("OkHttp DiskLruCache", true));
        return new DiskLruCache(fileSystem, directory, appVersion, valueCount, maxSize, executor);
    }

    private void readJournal() throws IOException {
        BufferedSource source = safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(this.fileSystem.source(this.journalFile));
        try {
            String magic = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
            String version = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
            String appVersionString = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
            String valueCountString = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
            String blank = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source);
            if (!MAGIC.equals(magic) || !"1".equals(version) || !Integer.toString(this.appVersion).equals(appVersionString) || !Integer.toString(this.valueCount).equals(valueCountString) || !"".equals(blank)) {
                throw new IOException("unexpected journal header: [" + magic + ", " + version + ", " + valueCountString + ", " + blank + Constants.RequestParameters.RIGHT_BRACKETS);
            }
            int lineCount = 0;
            while (true) {
                try {
                    readJournalLine(safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(source));
                    lineCount++;
                } catch (EOFException e) {
                    this.redundantOpCount = lineCount - this.lruEntries.size();
                    if (!safedk_BufferedSource_exhausted_43b5fd7ab2756518d86d9cbb6feb177d(source)) {
                        rebuildJournal();
                    } else {
                        this.journalWriter = newJournalWriter();
                    }
                    Util.closeQuietly(source);
                    return;
                }
            }
        } catch (Throwable th) {
            Util.closeQuietly(source);
            throw th;
        }
    }

    private BufferedSink newJournalWriter() throws FileNotFoundException {
        Sink fileSink = this.fileSystem.appendingSink(this.journalFile);
        Sink faultHidingSink = new FaultHidingSink(fileSink) { // from class: okhttp3.internal.cache.DiskLruCache.2
            static final /* synthetic */ boolean $assertionsDisabled = false;

            static {
                Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/cache/DiskLruCache$2;-><clinit>()V");
                if (DexBridge.isSDKEnabled("okhttp3")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/cache/DiskLruCache$2;-><clinit>()V");
                    safedk_DiskLruCache$2_clinit_de1fa27a19128a4af74d07d51c983163();
                    startTimeStats.stopMeasure("Lokhttp3/internal/cache/DiskLruCache$2;-><clinit>()V");
                }
            }

            static void safedk_DiskLruCache$2_clinit_de1fa27a19128a4af74d07d51c983163() {
                $assertionsDisabled = !DiskLruCache.class.desiredAssertionStatus();
            }

            @Override // okhttp3.internal.cache.FaultHidingSink
            protected void onException(IOException e) {
                if (!$assertionsDisabled && !Thread.holdsLock(DiskLruCache.this)) {
                    throw new AssertionError();
                }
                DiskLruCache.this.hasJournalErrors = true;
            }
        };
        return safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(faultHidingSink);
    }

    private void readJournalLine(String line) throws IOException {
        String key;
        int firstSpace = line.indexOf(32);
        if (firstSpace == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int keyBegin = firstSpace + 1;
        int secondSpace = line.indexOf(32, keyBegin);
        if (secondSpace == -1) {
            key = line.substring(keyBegin);
            if (firstSpace == REMOVE.length() && line.startsWith(REMOVE)) {
                this.lruEntries.remove(key);
                return;
            }
        } else {
            key = line.substring(keyBegin, secondSpace);
        }
        Entry entry = this.lruEntries.get(key);
        if (entry == null) {
            entry = new Entry(key);
            this.lruEntries.put(key, entry);
        }
        if (secondSpace != -1 && firstSpace == CLEAN.length() && line.startsWith(CLEAN)) {
            String[] parts = line.substring(secondSpace + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            entry.readable = true;
            entry.currentEditor = null;
            entry.setLengths(parts);
            return;
        }
        if (secondSpace == -1 && firstSpace == DIRTY.length() && line.startsWith(DIRTY)) {
            entry.currentEditor = new Editor(entry);
        } else if (secondSpace != -1 || firstSpace != READ.length() || !line.startsWith(READ)) {
            throw new IOException("unexpected journal line: " + line);
        }
    }

    private void processJournal() throws IOException {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator<Entry> i = this.lruEntries.values().iterator();
        while (i.hasNext()) {
            Entry entry = i.next();
            if (entry.currentEditor == null) {
                for (int t = 0; t < this.valueCount; t++) {
                    this.size += entry.lengths[t];
                }
            } else {
                entry.currentEditor = null;
                for (int t2 = 0; t2 < this.valueCount; t2++) {
                    this.fileSystem.delete(entry.cleanFiles[t2]);
                    this.fileSystem.delete(entry.dirtyFiles[t2]);
                }
                i.remove();
            }
        }
    }

    synchronized void rebuildJournal() throws IOException {
        try {
            if (this.journalWriter != null) {
                safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(this.journalWriter);
            }
            BufferedSink writer = safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(this.fileSystem.sink(this.journalFileTmp));
            try {
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(writer, MAGIC), 10);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(writer, "1"), 10);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(writer, this.appVersion), 10);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(writer, this.valueCount), 10);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(writer, 10);
                for (Entry entry : this.lruEntries.values()) {
                    if (entry.currentEditor != null) {
                        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(writer, DIRTY), 32);
                        safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(writer, entry.key);
                        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(writer, 10);
                    } else {
                        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(writer, CLEAN), 32);
                        safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(writer, entry.key);
                        entry.writeLengths(writer);
                        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(writer, 10);
                    }
                }
                safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(writer);
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.rename(this.journalFile, this.journalFileBackup);
                }
                this.fileSystem.rename(this.journalFileTmp, this.journalFile);
                this.fileSystem.delete(this.journalFileBackup);
                this.journalWriter = newJournalWriter();
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
            } catch (Throwable th) {
                safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(writer);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized Snapshot get(String key) throws IOException {
        Snapshot snapshot;
        initialize();
        checkNotClosed();
        validateKey(key);
        Entry entry = this.lruEntries.get(key);
        if (entry == null || !entry.readable || (snapshot = entry.snapshot()) == null) {
            snapshot = null;
        } else {
            this.redundantOpCount++;
            safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, READ), 32), key), 10);
            if (journalRebuildRequired()) {
                OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
            }
        }
        return snapshot;
    }

    public Editor edit(String key) throws IOException {
        return edit(key, -1L);
    }

    synchronized Editor edit(String key, long expectedSequenceNumber) throws IOException {
        Editor editor = null;
        synchronized (this) {
            initialize();
            checkNotClosed();
            validateKey(key);
            Entry entry = this.lruEntries.get(key);
            if ((expectedSequenceNumber == -1 || (entry != null && entry.sequenceNumber == expectedSequenceNumber)) && (entry == null || entry.currentEditor == null)) {
                if (this.mostRecentTrimFailed || this.mostRecentRebuildFailed) {
                    OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
                } else {
                    safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, DIRTY), 32), key), 10);
                    safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.journalWriter);
                    if (!this.hasJournalErrors) {
                        if (entry == null) {
                            entry = new Entry(key);
                            this.lruEntries.put(key, entry);
                        }
                        editor = new Editor(entry);
                        entry.currentEditor = editor;
                    }
                }
            }
        }
        return editor;
    }

    public File getDirectory() {
        return this.directory;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public synchronized void setMaxSize(long maxSize) {
        this.maxSize = maxSize;
        if (this.initialized) {
            OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
        }
    }

    public synchronized long size() throws IOException {
        initialize();
        return this.size;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0098 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2 A[Catch: all -> 0x000d, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:11:0x0012, B:14:0x0017, B:16:0x001b, B:18:0x0021, B:19:0x003c, B:20:0x003d, B:22:0x0049, B:27:0x0052, B:29:0x0056, B:31:0x005c, B:33:0x0064, B:34:0x0081, B:35:0x0084, B:36:0x008a, B:38:0x0098, B:40:0x00bd, B:41:0x00c6, B:43:0x00d3, B:45:0x00d9, B:46:0x00e2), top: B:48:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0081 A[SYNTHETIC] */
    synchronized void completeEdit(Editor editor, boolean success) throws IOException {
        int i;
        File dirty;
        Entry entry = editor.entry;
        if (entry.currentEditor != editor) {
            throw new IllegalStateException();
        }
        if (success && !entry.readable) {
            for (int i2 = 0; i2 < this.valueCount; i2++) {
                if (!editor.written[i2]) {
                    editor.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                }
                if (!this.fileSystem.exists(entry.dirtyFiles[i2])) {
                    editor.abort();
                }
            }
            for (i = 0; i < this.valueCount; i++) {
                dirty = entry.dirtyFiles[i];
                if (success) {
                    if (this.fileSystem.exists(dirty)) {
                        File clean = entry.cleanFiles[i];
                        this.fileSystem.rename(dirty, clean);
                        long oldLength = entry.lengths[i];
                        long newLength = this.fileSystem.size(clean);
                        entry.lengths[i] = newLength;
                        this.size = (this.size - oldLength) + newLength;
                    }
                } else {
                    this.fileSystem.delete(dirty);
                }
            }
            this.redundantOpCount++;
            entry.currentEditor = null;
            if (entry.readable | success) {
                entry.readable = true;
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, CLEAN), 32);
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, entry.key);
                entry.writeLengths(this.journalWriter);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.journalWriter, 10);
                if (success) {
                    long j = this.nextSequenceNumber;
                    this.nextSequenceNumber = 1 + j;
                    entry.sequenceNumber = j;
                }
            } else {
                this.lruEntries.remove(entry.key);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, REMOVE), 32);
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, entry.key);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.journalWriter, 10);
            }
            safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.journalWriter);
            if (this.size <= this.maxSize) {
                OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
            } else {
                OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
            }
        } else {
            while (i < this.valueCount) {
                dirty = entry.dirtyFiles[i];
                if (success) {
                    if (this.fileSystem.exists(dirty)) {
                        File clean2 = entry.cleanFiles[i];
                        this.fileSystem.rename(dirty, clean2);
                        long oldLength2 = entry.lengths[i];
                        long newLength2 = this.fileSystem.size(clean2);
                        entry.lengths[i] = newLength2;
                        this.size = (this.size - oldLength2) + newLength2;
                    }
                } else {
                    this.fileSystem.delete(dirty);
                }
            }
            this.redundantOpCount++;
            entry.currentEditor = null;
            if (entry.readable | success) {
                entry.readable = true;
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, CLEAN), 32);
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, entry.key);
                entry.writeLengths(this.journalWriter);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.journalWriter, 10);
                if (success) {
                    long j2 = this.nextSequenceNumber;
                    this.nextSequenceNumber = 1 + j2;
                    entry.sequenceNumber = j2;
                }
            } else {
                this.lruEntries.remove(entry.key);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, REMOVE), 32);
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, entry.key);
                safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(this.journalWriter, 10);
            }
            safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.journalWriter);
            if (this.size <= this.maxSize || journalRebuildRequired()) {
                OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
            }
        }
    }

    boolean journalRebuildRequired() {
        return this.redundantOpCount >= 2000 && this.redundantOpCount >= this.lruEntries.size();
    }

    public synchronized boolean remove(String key) throws IOException {
        boolean removed = false;
        synchronized (this) {
            initialize();
            checkNotClosed();
            validateKey(key);
            Entry entry = this.lruEntries.get(key);
            if (entry != null && (removed = removeEntry(entry)) && this.size <= this.maxSize) {
                this.mostRecentTrimFailed = false;
            }
        }
        return removed;
    }

    boolean removeEntry(Entry entry) throws IOException {
        if (entry.currentEditor != null) {
            entry.currentEditor.detach();
        }
        for (int i = 0; i < this.valueCount; i++) {
            this.fileSystem.delete(entry.cleanFiles[i]);
            this.size -= entry.lengths[i];
            entry.lengths[i] = 0;
        }
        this.redundantOpCount++;
        safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.journalWriter, REMOVE), 32), entry.key), 10);
        this.lruEntries.remove(entry.key);
        if (journalRebuildRequired()) {
            OkHttpThreadBridge.executorExecute(this.executor, this.cleanupRunnable);
            return true;
        }
        return true;
    }

    public synchronized boolean isClosed() {
        return this.closed;
    }

    private synchronized void checkNotClosed() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.initialized) {
            checkNotClosed();
            trimToSize();
            safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.journalWriter);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!this.initialized || this.closed) {
            this.closed = true;
        } else {
            for (Entry entry : (Entry[]) this.lruEntries.values().toArray(new Entry[this.lruEntries.size()])) {
                if (entry.currentEditor != null) {
                    entry.currentEditor.abort();
                }
            }
            trimToSize();
            safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(this.journalWriter);
            this.journalWriter = null;
            this.closed = true;
        }
    }

    void trimToSize() throws IOException {
        while (this.size > this.maxSize) {
            Entry toEvict = this.lruEntries.values().iterator().next();
            removeEntry(toEvict);
        }
        this.mostRecentTrimFailed = false;
    }

    public void delete() throws IOException {
        close();
        this.fileSystem.deleteContents(this.directory);
    }

    public synchronized void evictAll() throws IOException {
        synchronized (this) {
            initialize();
            for (Entry entry : (Entry[]) this.lruEntries.values().toArray(new Entry[this.lruEntries.size()])) {
                removeEntry(entry);
            }
            this.mostRecentTrimFailed = false;
        }
    }

    private void validateKey(String key) {
        Matcher matcher = LEGAL_KEY_PATTERN.matcher(key);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + key + "\"");
        }
    }

    public synchronized Iterator<Snapshot> snapshots() throws IOException {
        initialize();
        return new Iterator<Snapshot>() { // from class: okhttp3.internal.cache.DiskLruCache.3
            final Iterator<Entry> delegate;
            Snapshot nextSnapshot;
            Snapshot removeSnapshot;

            {
                this.delegate = new ArrayList(DiskLruCache.this.lruEntries.values()).iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                boolean z = true;
                if (this.nextSnapshot == null) {
                    synchronized (DiskLruCache.this) {
                        if (DiskLruCache.this.closed) {
                            z = false;
                        } else {
                            while (this.delegate.hasNext()) {
                                Entry entry = this.delegate.next();
                                Snapshot snapshot = entry.snapshot();
                                if (snapshot != null) {
                                    this.nextSnapshot = snapshot;
                                }
                            }
                            z = false;
                        }
                    }
                }
                return z;
            }

            @Override // java.util.Iterator
            public Snapshot next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.removeSnapshot = this.nextSnapshot;
                this.nextSnapshot = null;
                return this.removeSnapshot;
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.removeSnapshot == null) {
                    throw new IllegalStateException("remove() before next()");
                }
                try {
                    DiskLruCache.this.remove(this.removeSnapshot.key);
                } catch (IOException e) {
                } finally {
                    this.removeSnapshot = null;
                }
            }
        };
    }

    /* JADX INFO: loaded from: classes4.dex */
    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final Source[] sources;

        Snapshot(String key, long sequenceNumber, Source[] sources, long[] lengths) {
            this.key = key;
            this.sequenceNumber = sequenceNumber;
            this.sources = sources;
            this.lengths = lengths;
        }

        public String key() {
            return this.key;
        }

        public Editor edit() throws IOException {
            return DiskLruCache.this.edit(this.key, this.sequenceNumber);
        }

        public Source getSource(int index) {
            return this.sources[index];
        }

        public long getLength(int index) {
            return this.lengths[index];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (Source in : this.sources) {
                Util.closeQuietly(in);
            }
        }
    }

    public final class Editor {
        private boolean done;
        final Entry entry;
        final boolean[] written;

        public static Sink safedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84() {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->blackhole()Lokio/Sink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->blackhole()Lokio/Sink;");
            Sink sinkBlackhole = Okio.blackhole();
            startTimeStats.stopMeasure("Lokio/Okio;->blackhole()Lokio/Sink;");
            return sinkBlackhole;
        }

        Editor(Entry entry) {
            this.entry = entry;
            this.written = entry.readable ? null : new boolean[DiskLruCache.this.valueCount];
        }

        void detach() {
            if (this.entry.currentEditor == this) {
                for (int i = 0; i < DiskLruCache.this.valueCount; i++) {
                    try {
                        DiskLruCache.this.fileSystem.delete(this.entry.dirtyFiles[i]);
                    } catch (IOException e) {
                    }
                }
                this.entry.currentEditor = null;
            }
        }

        public Source newSource(int index) {
            Source source = null;
            synchronized (DiskLruCache.this) {
                if (this.done) {
                    throw new IllegalStateException();
                }
                if (this.entry.readable && this.entry.currentEditor == this) {
                    try {
                        source = DiskLruCache.this.fileSystem.source(this.entry.cleanFiles[index]);
                    } catch (FileNotFoundException e) {
                    }
                }
                return source;
            }
        }

        public Sink newSink(int index) {
            Sink sinkSafedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84;
            synchronized (DiskLruCache.this) {
                if (this.done) {
                    throw new IllegalStateException();
                }
                if (this.entry.currentEditor != this) {
                    sinkSafedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84 = safedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84();
                } else {
                    if (!this.entry.readable) {
                        this.written[index] = true;
                    }
                    File dirtyFile = this.entry.dirtyFiles[index];
                    try {
                        Sink sink = DiskLruCache.this.fileSystem.sink(dirtyFile);
                        sinkSafedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84 = new FaultHidingSink(sink) { // from class: okhttp3.internal.cache.DiskLruCache.Editor.1
                            @Override // okhttp3.internal.cache.FaultHidingSink
                            protected void onException(IOException e) {
                                synchronized (DiskLruCache.this) {
                                    Editor.this.detach();
                                }
                            }
                        };
                    } catch (FileNotFoundException e) {
                        sinkSafedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84 = safedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84();
                    }
                }
                return sinkSafedk_Okio_blackhole_5498bd12e7adfd1e280562008f146c84;
            }
        }

        public void commit() throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.done) {
                    throw new IllegalStateException();
                }
                if (this.entry.currentEditor == this) {
                    DiskLruCache.this.completeEdit(this, true);
                }
                this.done = true;
            }
        }

        public void abort() throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.done) {
                    throw new IllegalStateException();
                }
                if (this.entry.currentEditor == this) {
                    DiskLruCache.this.completeEdit(this, false);
                }
                this.done = true;
            }
        }

        public void abortUnlessCommitted() {
            synchronized (DiskLruCache.this) {
                if (!this.done && this.entry.currentEditor == this) {
                    try {
                        DiskLruCache.this.completeEdit(this, false);
                    } catch (IOException e) {
                    }
                }
            }
        }
    }

    private final class Entry {
        final File[] cleanFiles;
        Editor currentEditor;
        final File[] dirtyFiles;
        final String key;
        final long[] lengths;
        boolean readable;
        long sequenceNumber;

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

        Entry(String key) {
            this.key = key;
            this.lengths = new long[DiskLruCache.this.valueCount];
            this.cleanFiles = new File[DiskLruCache.this.valueCount];
            this.dirtyFiles = new File[DiskLruCache.this.valueCount];
            StringBuilder fileBuilder = new StringBuilder(key).append('.');
            int truncateTo = fileBuilder.length();
            for (int i = 0; i < DiskLruCache.this.valueCount; i++) {
                fileBuilder.append(i);
                this.cleanFiles[i] = new File(DiskLruCache.this.directory, fileBuilder.toString());
                fileBuilder.append(c.jh);
                this.dirtyFiles[i] = new File(DiskLruCache.this.directory, fileBuilder.toString());
                fileBuilder.setLength(truncateTo);
            }
        }

        void setLengths(String[] strings) throws IOException {
            if (strings.length != DiskLruCache.this.valueCount) {
                throw invalidLengths(strings);
            }
            for (int i = 0; i < strings.length; i++) {
                try {
                    this.lengths[i] = Long.parseLong(strings[i]);
                } catch (NumberFormatException e) {
                    throw invalidLengths(strings);
                }
            }
        }

        void writeLengths(BufferedSink writer) throws IOException {
            for (long length : this.lengths) {
                safedk_BufferedSink_writeDecimalLong_7118b9ba2bf0fa411811416e993b7b1b(safedk_BufferedSink_writeByte_03388a23ac4b72d5c961fed51e10345e(writer, 32), length);
            }
        }

        private IOException invalidLengths(String[] strings) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strings));
        }

        Snapshot snapshot() {
            if (!Thread.holdsLock(DiskLruCache.this)) {
                throw new AssertionError();
            }
            Source[] sources = new Source[DiskLruCache.this.valueCount];
            long[] lengths = (long[]) this.lengths.clone();
            for (int i = 0; i < DiskLruCache.this.valueCount; i++) {
                try {
                    sources[i] = DiskLruCache.this.fileSystem.source(this.cleanFiles[i]);
                } catch (FileNotFoundException e) {
                    for (int i2 = 0; i2 < DiskLruCache.this.valueCount && sources[i2] != null; i2++) {
                        Util.closeQuietly(sources[i2]);
                    }
                    try {
                        DiskLruCache.this.removeEntry(this);
                    } catch (IOException e2) {
                    }
                    return null;
                }
            }
            return DiskLruCache.this.new Snapshot(this.key, this.sequenceNumber, sources, lengths);
        }
    }
}
