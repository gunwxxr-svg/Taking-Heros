package com.hyprmx.android.sdk.utility;

import com.appnext.base.b.c;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public final class DiskLruCache implements Closeable {
    static final Pattern a = null;
    private static final OutputStream q = null;
    private final File c;
    private final File d;
    private final File e;
    private final File f;
    private final int g;
    private long h;
    private final int i;
    private Writer k;
    private int m;
    private final boolean n;
    private long j = 0;
    private final LinkedHashMap<String, a> l = new LinkedHashMap<>(0, 0.75f, true);
    private long o = 0;
    final ThreadPoolExecutor b = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final Callable<Void> p = new Callable<Void>() { // from class: com.hyprmx.android.sdk.utility.DiskLruCache.1
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.k != null) {
                    DiskLruCache.this.g();
                    if (DiskLruCache.this.e()) {
                        DiskLruCache.this.d();
                        DiskLruCache.e(DiskLruCache.this);
                    }
                }
            }
            return null;
        }
    };

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/DiskLruCache;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/DiskLruCache;-><clinit>()V");
            safedk_DiskLruCache_clinit_6df655cf9156000fd52add93b2447e50();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/DiskLruCache;-><clinit>()V");
        }
    }

    static /* synthetic */ int e(DiskLruCache diskLruCache) {
        diskLruCache.m = 0;
        return 0;
    }

    static void safedk_DiskLruCache_clinit_6df655cf9156000fd52add93b2447e50() {
        a = Pattern.compile("[a-z0-9_-]{1,120}");
        q = new OutputStream() { // from class: com.hyprmx.android.sdk.utility.DiskLruCache.2
            @Override // java.io.OutputStream
            public final void write(int b) throws IOException {
            }
        };
    }

    private DiskLruCache(File directory, int appVersion, int valueCount, long maxSize) {
        this.c = directory;
        this.g = appVersion;
        this.d = new File(directory, "journal");
        this.e = new File(directory, "journal.tmp");
        this.f = new File(directory, "journal.bkp");
        this.i = valueCount;
        this.h = maxSize;
        if (maxSize <= 0) {
            this.n = false;
        } else {
            this.n = true;
        }
    }

    public static DiskLruCache open(File directory, int appVersion, int valueCount, long maxSize) throws IOException {
        if (valueCount <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file = new File(directory, "journal.bkp");
        if (HyprMXFilesBridge.fileExists(file)) {
            File file2 = new File(directory, "journal");
            if (HyprMXFilesBridge.fileExists(file2)) {
                HyprMXFilesBridge.fileDelete(file);
            } else {
                a(file, file2, false);
            }
        }
        DiskLruCache diskLruCache = new DiskLruCache(directory, appVersion, valueCount, maxSize);
        if (HyprMXFilesBridge.fileExists(diskLruCache.d)) {
            try {
                diskLruCache.b();
                diskLruCache.c();
                return diskLruCache;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + directory + " is corrupt: " + e.getMessage() + ", removing");
                diskLruCache.delete();
            }
        }
        HyprMXFilesBridge.fileMkdirs(directory);
        DiskLruCache diskLruCache2 = new DiskLruCache(directory, appVersion, valueCount, maxSize);
        diskLruCache2.d();
        return diskLruCache2;
    }

    private void b() throws IOException {
        String strSubstring;
        com.hyprmx.android.sdk.utility.a aVar = new com.hyprmx.android.sdk.utility.a(HyprMXFilesBridge.fileInputStreamCtor(this.d), b.a);
        try {
            String strA = aVar.a();
            String strA2 = aVar.a();
            String strA3 = aVar.a();
            String strA4 = aVar.a();
            String strA5 = aVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.g).equals(strA3) || !Integer.toString(this.i).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + Constants.RequestParameters.RIGHT_BRACKETS);
            }
            int i = 0;
            while (true) {
                try {
                    String strA6 = aVar.a();
                    int iIndexOf = strA6.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: " + strA6);
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strA6.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        String strSubstring2 = strA6.substring(i2);
                        if (iIndexOf == 6 && strA6.startsWith("REMOVE")) {
                            this.l.remove(strSubstring2);
                        } else {
                            strSubstring = strSubstring2;
                        }
                        i++;
                    } else {
                        strSubstring = strA6.substring(i2, iIndexOf2);
                    }
                    a aVar2 = this.l.get(strSubstring);
                    if (aVar2 == null) {
                        aVar2 = new a(this, strSubstring, (byte) 0);
                        this.l.put(strSubstring, aVar2);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strA6.startsWith("CLEAN")) {
                        String[] strArrSplit = strA6.substring(iIndexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        aVar2.c = true;
                        aVar2.d = null;
                        aVar2.a(strArrSplit);
                    } else if (iIndexOf2 != -1 || iIndexOf != 5 || !strA6.startsWith("DIRTY")) {
                        if (iIndexOf2 != -1 || iIndexOf != 4 || !strA6.startsWith("READ")) {
                            throw new IOException("unexpected journal line: " + strA6);
                        }
                    } else {
                        aVar2.d = new Editor(this, aVar2, (byte) 0);
                    }
                    i++;
                } catch (EOFException e) {
                    this.m = i - this.l.size();
                    if (aVar.b == -1) {
                        d();
                    } else {
                        this.k = new BufferedWriter(new OutputStreamWriter(HyprMXFilesBridge.fileOutputStreamCtor(this.d, true), b.a));
                    }
                    b.a(aVar);
                    return;
                }
            }
        } catch (Throwable th) {
            b.a(aVar);
            throw th;
        }
    }

    private void c() throws IOException {
        a(this.e);
        Iterator<a> it = this.l.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.d == null) {
                for (int i = 0; i < this.i; i++) {
                    this.j += next.b[i];
                }
            } else {
                next.d = null;
                for (int i2 = 0; i2 < this.i; i2++) {
                    a(next.a(i2));
                    a(next.b(i2));
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d() throws IOException {
        if (this.k != null) {
            this.k.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(HyprMXFilesBridge.fileOutputStreamCtor(this.e), b.a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.i));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (a aVar : this.l.values()) {
                if (aVar.d != null) {
                    bufferedWriter.write("DIRTY " + aVar.a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + aVar.a + aVar.a() + '\n');
                }
            }
            bufferedWriter.close();
            if (HyprMXFilesBridge.fileExists(this.d)) {
                a(this.d, this.f, true);
            }
            a(this.e, this.d, false);
            HyprMXFilesBridge.fileDelete(this.f);
            this.k = new BufferedWriter(new OutputStreamWriter(HyprMXFilesBridge.fileOutputStreamCtor(this.d, true), b.a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    private static void a(File file) throws IOException {
        if (HyprMXFilesBridge.fileExists(file) && !HyprMXFilesBridge.fileDelete(file)) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!HyprMXFilesBridge.fileRenameTo(file, file2)) {
            throw new IOException();
        }
    }

    public final synchronized Snapshot get(String key) throws IOException {
        Snapshot snapshot = null;
        synchronized (this) {
            try {
                f();
                a(key);
                a aVar = this.l.get(key);
                if (aVar != null && aVar.c) {
                    InputStream[] inputStreamArr = new InputStream[this.i];
                    for (int i = 0; i < this.i; i++) {
                        try {
                            inputStreamArr[i] = HyprMXFilesBridge.fileInputStreamCtor(aVar.a(i));
                        } catch (FileNotFoundException e) {
                            for (int i2 = 0; i2 < this.i && inputStreamArr[i2] != null; i2++) {
                                b.a(inputStreamArr[i2]);
                            }
                        }
                    }
                    this.m++;
                    this.k.append((CharSequence) ("READ " + key + '\n'));
                    if (e()) {
                        this.b.submit(this.p);
                    }
                    snapshot = new Snapshot(this, key, aVar.e, inputStreamArr, aVar.b, (byte) 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return snapshot;
    }

    public final Editor edit(String key) throws IOException {
        return a(key, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Editor a(String str, long j) throws IOException {
        a aVar;
        Editor editor;
        f();
        a(str);
        a aVar2 = this.l.get(str);
        if (j == -1 || (aVar2 != null && aVar2.e == j)) {
            if (aVar2 == null) {
                a aVar3 = new a(this, str, (byte) 0);
                this.l.put(str, aVar3);
                aVar = aVar3;
            } else if (aVar2.d != null) {
                editor = null;
            } else {
                aVar = aVar2;
            }
            editor = new Editor(this, aVar, (byte) 0);
            aVar.d = editor;
            this.k.write("DIRTY " + str + '\n');
            this.k.flush();
        } else {
            editor = null;
        }
        return editor;
    }

    public final File getDirectory() {
        return this.c;
    }

    public final synchronized long getMaxSize() {
        return this.h;
    }

    public final synchronized void setMaxSize(long maxSize) {
        this.h = maxSize;
        this.b.submit(this.p);
    }

    public final synchronized long size() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0060 A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007d A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8 A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1 A[Catch: all -> 0x0010, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x000a, B:7:0x000f, B:12:0x0015, B:15:0x001a, B:17:0x001e, B:19:0x0026, B:20:0x003d, B:21:0x003e, B:23:0x0048, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x0060, B:34:0x007a, B:35:0x007d, B:36:0x0081, B:38:0x008f, B:40:0x00b8, B:41:0x00c1, B:43:0x00ca, B:45:0x00d2, B:47:0x00d8, B:48:0x00e1), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x007a A[SYNTHETIC] */
    public synchronized void a(Editor editor, boolean z) throws IOException {
        File fileB;
        synchronized (this) {
            a aVar = editor.b;
            if (aVar.d != editor) {
                throw new IllegalStateException();
            }
            if (z && !aVar.c) {
                for (int i = 0; i < this.i; i++) {
                    if (!editor.c[i]) {
                        editor.abort();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!HyprMXFilesBridge.fileExists(aVar.b(i))) {
                        editor.abort();
                    }
                }
                for (int i2 = 0; i2 < this.i; i2++) {
                    fileB = aVar.b(i2);
                    if (z) {
                        if (HyprMXFilesBridge.fileExists(fileB)) {
                            File fileA = aVar.a(i2);
                            HyprMXFilesBridge.fileRenameTo(fileB, fileA);
                            long j = aVar.b[i2];
                            long jFileLength = HyprMXFilesBridge.fileLength(fileA);
                            aVar.b[i2] = jFileLength;
                            this.j = (this.j - j) + jFileLength;
                        }
                    } else {
                        a(fileB);
                    }
                }
                this.m++;
                aVar.d = null;
                if (aVar.c | z) {
                    this.l.remove(aVar.a);
                    this.k.write("REMOVE " + aVar.a + '\n');
                } else {
                    aVar.c = true;
                    this.k.write("CLEAN " + aVar.a + aVar.a() + '\n');
                    if (z) {
                        long j2 = this.o;
                        this.o = 1 + j2;
                        aVar.e = j2;
                    }
                }
                this.k.flush();
                if (this.n) {
                    this.b.submit(this.p);
                }
            } else {
                while (i2 < this.i) {
                    fileB = aVar.b(i2);
                    if (z) {
                        if (HyprMXFilesBridge.fileExists(fileB)) {
                            File fileA2 = aVar.a(i2);
                            HyprMXFilesBridge.fileRenameTo(fileB, fileA2);
                            long j3 = aVar.b[i2];
                            long jFileLength2 = HyprMXFilesBridge.fileLength(fileA2);
                            aVar.b[i2] = jFileLength2;
                            this.j = (this.j - j3) + jFileLength2;
                        }
                    } else {
                        a(fileB);
                    }
                }
                this.m++;
                aVar.d = null;
                if (aVar.c | z) {
                    this.l.remove(aVar.a);
                    this.k.write("REMOVE " + aVar.a + '\n');
                } else {
                    aVar.c = true;
                    this.k.write("CLEAN " + aVar.a + aVar.a() + '\n');
                    if (z) {
                        long j4 = this.o;
                        this.o = 1 + j4;
                        aVar.e = j4;
                    }
                }
                this.k.flush();
                if (this.n && (this.j > this.h || e())) {
                    this.b.submit(this.p);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        return this.m >= 2000 && this.m >= this.l.size();
    }

    public final synchronized boolean remove(String key) throws IOException {
        boolean z;
        synchronized (this) {
            f();
            a(key);
            a aVar = this.l.get(key);
            if (aVar == null || aVar.d != null) {
                z = false;
            } else {
                for (int i = 0; i < this.i; i++) {
                    File fileA = aVar.a(i);
                    if (HyprMXFilesBridge.fileExists(fileA) && !HyprMXFilesBridge.fileDelete(fileA)) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    this.j -= aVar.b[i];
                    aVar.b[i] = 0;
                }
                this.m++;
                this.k.append((CharSequence) ("REMOVE " + key + '\n'));
                this.l.remove(key);
                if (e()) {
                    this.b.submit(this.p);
                }
                z = true;
            }
        }
        return z;
    }

    public final synchronized boolean isClosed() {
        return this.k == null;
    }

    private void f() {
        if (this.k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void flush() throws IOException {
        f();
        g();
        this.k.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.k != null) {
            for (a aVar : new ArrayList(this.l.values())) {
                if (aVar.d != null) {
                    aVar.d.abort();
                }
            }
            g();
            this.k.close();
            this.k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() throws IOException {
        if (this.n) {
            while (this.j > this.h) {
                remove(this.l.entrySet().iterator().next().getKey());
            }
        }
    }

    public final void delete() throws IOException {
        close();
        b.a(this.c);
    }

    private static void a(String str) {
        if (!a.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    public final class Snapshot implements Closeable {
        private final String b;
        private final long c;
        private final InputStream[] d;
        private final long[] e;

        /* synthetic */ Snapshot(DiskLruCache x0, String x1, long x2, InputStream[] x3, long[] x4, byte b) {
            this(x1, x2, x3, x4);
        }

        private Snapshot(String key, long sequenceNumber, InputStream[] ins, long[] lengths) {
            this.b = key;
            this.c = sequenceNumber;
            this.d = ins;
            this.e = lengths;
        }

        public final Editor edit() throws IOException {
            return DiskLruCache.this.a(this.b, this.c);
        }

        public final InputStream getInputStream(int index) {
            return this.d[index];
        }

        public final String getString(int index) throws IOException {
            return DiskLruCache.a(getInputStream(index));
        }

        public final long getLength(int index) {
            return this.e[index];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.d) {
                b.a(inputStream);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public final class Editor {
        private final a b;
        private final boolean[] c;
        private boolean d;
        private boolean e;

        /* synthetic */ Editor(DiskLruCache x0, a x1, byte b) {
            this(x1);
        }

        static /* synthetic */ boolean c(Editor editor) {
            editor.d = true;
            return true;
        }

        private Editor(a entry) {
            this.b = entry;
            this.c = entry.c ? null : new boolean[DiskLruCache.this.i];
        }

        public final InputStream newInputStream(int index) throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.b.d != this) {
                    throw new IllegalStateException();
                }
                if (!this.b.c) {
                    return null;
                }
                try {
                    return HyprMXFilesBridge.fileInputStreamCtor(this.b.a(index));
                } catch (FileNotFoundException e) {
                    return null;
                }
            }
        }

        public final String getString(int index) throws IOException {
            InputStream inputStreamNewInputStream = newInputStream(index);
            if (inputStreamNewInputStream != null) {
                return DiskLruCache.a(inputStreamNewInputStream);
            }
            return null;
        }

        public final OutputStream newOutputStream(int index) throws IOException {
            OutputStream aVar;
            FileOutputStream fileOutputStreamFileOutputStreamCtor;
            if (index < 0 || index >= DiskLruCache.this.i) {
                throw new IllegalArgumentException("Expected index " + index + " to be greater than 0 and less than the maximum value count of " + DiskLruCache.this.i);
            }
            synchronized (DiskLruCache.this) {
                if (this.b.d != this) {
                    throw new IllegalStateException();
                }
                if (!this.b.c) {
                    this.c[index] = true;
                }
                File fileB = this.b.b(index);
                try {
                    fileOutputStreamFileOutputStreamCtor = HyprMXFilesBridge.fileOutputStreamCtor(fileB);
                } catch (FileNotFoundException e) {
                    HyprMXFilesBridge.fileMkdirs(DiskLruCache.this.c);
                    try {
                        fileOutputStreamFileOutputStreamCtor = HyprMXFilesBridge.fileOutputStreamCtor(fileB);
                    } catch (FileNotFoundException e2) {
                        aVar = DiskLruCache.q;
                    }
                }
                aVar = new a(this, fileOutputStreamFileOutputStreamCtor, (byte) 0);
            }
            return aVar;
        }

        public final void set(int index, String value) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            try {
                outputStreamWriter = new OutputStreamWriter(newOutputStream(index), b.b);
                try {
                    outputStreamWriter.write(value);
                    b.a(outputStreamWriter);
                } catch (Throwable th) {
                    th = th;
                    b.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter = null;
            }
        }

        public final void commit() throws IOException {
            if (this.d) {
                DiskLruCache.this.a(this, false);
                DiskLruCache.this.remove(this.b.a);
            } else {
                DiskLruCache.this.a(this, true);
            }
            this.e = true;
        }

        public final void abort() throws IOException {
            DiskLruCache.this.a(this, false);
        }

        public final void abortUnlessCommitted() {
            if (!this.e) {
                try {
                    abort();
                } catch (IOException e) {
                }
            }
        }

        public final boolean hasErrors() {
            return this.d;
        }

        /* JADX INFO: loaded from: classes4.dex */
        private class a extends FilterOutputStream {
            /* synthetic */ a(Editor editor, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            private a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int oneByte) {
                try {
                    this.out.write(oneByte);
                } catch (IOException e) {
                    Editor.c(Editor.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] buffer, int offset, int length) {
                try {
                    this.out.write(buffer, offset, length);
                } catch (IOException e) {
                    Editor.c(Editor.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    this.out.close();
                } catch (IOException e) {
                    Editor.c(Editor.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    this.out.flush();
                } catch (IOException e) {
                    Editor.c(Editor.this);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class a {
        final String a;
        final long[] b;
        boolean c;
        Editor d;
        long e;

        /* synthetic */ a(DiskLruCache diskLruCache, String str, byte b) {
            this(str);
        }

        private a(String str) {
            this.a = str;
            this.b = new long[DiskLruCache.this.i];
        }

        public final String a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ').append(j);
            }
            return sb.toString();
        }

        final void a(String[] strArr) throws IOException {
            if (strArr.length != DiskLruCache.this.i) {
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

        private static IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final File a(int i) {
            return new File(DiskLruCache.this.c, this.a + "." + i);
        }

        public final File b(int i) {
            return new File(DiskLruCache.this.c, this.a + "." + i + c.jh);
        }
    }

    static /* synthetic */ String a(InputStream inputStream) throws IOException {
        return b.a((Reader) new InputStreamReader(inputStream, b.b));
    }
}
