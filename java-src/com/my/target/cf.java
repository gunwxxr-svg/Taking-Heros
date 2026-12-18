package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: DiskCache.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cf {
    private static final String jQ = "mytargetcache";
    private static final String jR = "mytrg_";
    private static final String jS = ".img";
    private static final String jT = ".mp4";
    private static final String jU = ".json";
    private static final int jV = 10;
    private static final int jW = 8192;
    private static final long jX = 604800000;

    @NonNull
    private static final FilenameFilter jY = null;

    @NonNull
    private static final FilenameFilter jZ = null;

    @Nullable
    private static volatile cf ka;

    @NonNull
    private final File kb;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cf;-><clinit>()V");
            safedk_cf_clinit_225b63beaded35624eadaa97ff38e90f();
            startTimeStats.stopMeasure("Lcom/my/target/cf;-><clinit>()V");
        }
    }

    static void safedk_cf_clinit_225b63beaded35624eadaa97ff38e90f() {
        jY = new FilenameFilter() { // from class: com.my.target.cf.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String filename) {
                return filename.startsWith(cf.jR);
            }
        };
        jZ = new FilenameFilter() { // from class: com.my.target.cf.2
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String filename) {
                return filename.endsWith(".mp4");
            }
        };
    }

    @WorkerThread
    @Nullable
    public static cf t(@NonNull Context context) {
        cf cfVar = ka;
        if (cfVar == null) {
            synchronized (cf.class) {
                cf cfVar2 = ka;
                if (cfVar2 == null) {
                    File cacheDir = context.getCacheDir();
                    boolean zFileMkdir = true;
                    if (cacheDir != null && !myTargetFilesBridge.fileExists(cacheDir)) {
                        zFileMkdir = myTargetFilesBridge.fileMkdir(cacheDir);
                    }
                    if (!zFileMkdir) {
                        g.c("DiskCache: unable to create cache dir");
                        return null;
                    }
                    File file = new File(cacheDir, jQ);
                    if (!myTargetFilesBridge.fileExists(file)) {
                        zFileMkdir = myTargetFilesBridge.fileMkdir(file);
                    }
                    if (!zFileMkdir) {
                        g.c("DiskCache: unable to create cache dir");
                        return null;
                    }
                    if (file.isDirectory() && myTargetFilesBridge.fileCanWrite(file)) {
                        cfVar2 = new cf(file);
                        ka = cfVar2;
                    }
                }
                return cfVar2;
            }
        }
        return cfVar;
    }

    @Nullable
    public static cf by() {
        return ka;
    }

    private cf(@NonNull File file) {
        this.kb = file;
    }

    @WorkerThread
    public synchronized void sync() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.kb.lastModified() + jX < jCurrentTimeMillis) {
                File[] fileArrFileListFiles = myTargetFilesBridge.fileListFiles(this.kb, jY);
                if (fileArrFileListFiles != null) {
                    for (File file : fileArrFileListFiles) {
                        if (file.isFile() && file.lastModified() + jX < jCurrentTimeMillis) {
                            g.a("DiskCache: remove expired file " + myTargetFilesBridge.fileGetPath(file));
                            if (!myTargetFilesBridge.fileDelete(file)) {
                                g.a("DiskCache: unable to delete file " + file.getAbsolutePath());
                            }
                        }
                    }
                }
                if (!myTargetFilesBridge.fileSetLastModified(this.kb, jCurrentTimeMillis)) {
                    g.a("DiskCache: unable to set last modified to dir " + this.kb.getAbsolutePath());
                }
            }
            File[] fileArrFileListFiles2 = myTargetFilesBridge.fileListFiles(this.kb, jZ);
            if (fileArrFileListFiles2 != null && fileArrFileListFiles2.length > 10) {
                Arrays.sort(fileArrFileListFiles2, new Comparator<File>() { // from class: com.my.target.cf.3
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        return Long.valueOf(file3.lastModified()).compareTo(Long.valueOf(file2.lastModified()));
                    }
                });
                for (int length = fileArrFileListFiles2.length - 1; length >= 10; length--) {
                    String strFileGetPath = myTargetFilesBridge.fileGetPath(fileArrFileListFiles2[length]);
                    g.a("DiskCache: remove redundant video " + strFileGetPath);
                    if (!myTargetFilesBridge.fileDelete(fileArrFileListFiles2[length])) {
                        g.a("DiskCache: unable to remove file " + strFileGetPath);
                    }
                }
            }
        } catch (Exception e) {
            g.c("DiskCache exception: " + e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @WorkerThread
    @Nullable
    public synchronized File a(@NonNull InputStream inputStream, @NonNull String str) {
        ?? r2;
        File fileI;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        try {
            sync();
            fileI = i(str, jS);
            g.a("DiskCache save image: " + myTargetFilesBridge.fileGetPath(fileI));
            try {
                fileOutputStreamFileOutputStreamCtor = myTargetFilesBridge.fileOutputStreamCtor(fileI);
                try {
                    a(inputStream, fileOutputStreamFileOutputStreamCtor);
                    r2 = fileOutputStreamFileOutputStreamCtor;
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                            r2 = fileOutputStreamFileOutputStreamCtor;
                        } catch (Exception e) {
                            StringBuilder sbAppend = new StringBuilder().append("DiskCache exception: ");
                            g.c(sbAppend.append(e).toString());
                            r2 = sbAppend;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    g.c("DiskCache exception: " + e);
                    Object obj = fileOutputStreamFileOutputStreamCtor;
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                            obj = fileOutputStreamFileOutputStreamCtor;
                        } catch (Exception e3) {
                            StringBuilder sbAppend2 = new StringBuilder().append("DiskCache exception: ");
                            g.c(sbAppend2.append(e3).toString());
                            obj = sbAppend2;
                        }
                    }
                    fileI = null;
                    r2 = obj;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStreamFileOutputStreamCtor = null;
            } catch (Throwable th) {
                th = th;
                r2 = 0;
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (Exception e5) {
                        g.c("DiskCache exception: " + e5);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return fileI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @WorkerThread
    @Nullable
    public synchronized File b(@NonNull InputStream inputStream, @NonNull String str) {
        ?? r2;
        File fileI;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        try {
            sync();
            fileI = i(str, ".mp4");
            g.a("DiskCache save video: " + myTargetFilesBridge.fileGetPath(fileI));
            try {
                fileOutputStreamFileOutputStreamCtor = myTargetFilesBridge.fileOutputStreamCtor(fileI);
                try {
                    a(inputStream, fileOutputStreamFileOutputStreamCtor);
                    r2 = fileOutputStreamFileOutputStreamCtor;
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                            r2 = fileOutputStreamFileOutputStreamCtor;
                        } catch (IOException e) {
                            StringBuilder sbAppend = new StringBuilder().append("DiskCache exception: ");
                            g.c(sbAppend.append(e).toString());
                            r2 = sbAppend;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    g.c("DiskCache exception: " + e);
                    Object obj = fileOutputStreamFileOutputStreamCtor;
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                            obj = fileOutputStreamFileOutputStreamCtor;
                        } catch (IOException e3) {
                            StringBuilder sbAppend2 = new StringBuilder().append("DiskCache exception: ");
                            g.c(sbAppend2.append(e3).toString());
                            obj = sbAppend2;
                        }
                    }
                    fileI = null;
                    r2 = obj;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStreamFileOutputStreamCtor = null;
            } catch (Throwable th) {
                th = th;
                r2 = 0;
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (IOException e5) {
                        g.c("DiskCache exception: " + e5);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return fileI;
    }

    @WorkerThread
    @Nullable
    public synchronized File a(int i, @NonNull String str, boolean z) {
        OutputStreamWriter outputStreamWriter;
        File file;
        sync();
        File fileI = i(Integer.toString(i), jU);
        g.a("DiskCache save text: " + myTargetFilesBridge.fileGetPath(fileI));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (myTargetFilesBridge.fileExists(fileI) && z) {
            jCurrentTimeMillis = fileI.lastModified();
        }
        try {
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(myTargetFilesBridge.fileOutputStreamCtor(fileI), Charset.forName("UTF-8").newEncoder());
            try {
                outputStreamWriter2.write(str);
                outputStreamWriter2.close();
                if (!myTargetFilesBridge.fileSetLastModified(fileI, jCurrentTimeMillis)) {
                    g.a("DiskCache: unable to set last modified to file " + myTargetFilesBridge.fileGetPath(fileI));
                }
                file = fileI;
            } catch (Exception e) {
                e = e;
                outputStreamWriter = outputStreamWriter2;
                g.c("DiskCache exception: " + e);
                if (outputStreamWriter != null) {
                    try {
                        outputStreamWriter.close();
                    } catch (IOException e2) {
                    }
                }
                file = null;
            }
        } catch (Exception e3) {
            e = e3;
            outputStreamWriter = null;
        }
        return file;
    }

    @WorkerThread
    @Nullable
    public String O(@NonNull String str) {
        return h(str, ".mp4");
    }

    @WorkerThread
    @Nullable
    public synchronized String h(@NonNull String str, @NonNull String str2) {
        String absolutePath;
        sync();
        File fileI = i(str, str2);
        if (myTargetFilesBridge.fileExists(fileI)) {
            g.a("DiskCache get path: " + myTargetFilesBridge.fileGetPath(fileI));
            try {
                absolutePath = fileI.getAbsolutePath();
            } catch (Exception e) {
                g.c("DiskCache exception: " + e);
                absolutePath = null;
                return absolutePath;
            }
        } else {
            absolutePath = null;
        }
        return absolutePath;
    }

    @WorkerThread
    @Nullable
    public synchronized Bitmap getBitmap(@NonNull String url) {
        Bitmap bitmapDecodeFile;
        sync();
        File fileI = i(url, jS);
        if (myTargetFilesBridge.fileExists(fileI)) {
            g.a("DiskCache get image: " + myTargetFilesBridge.fileGetPath(fileI));
            try {
                bitmapDecodeFile = BitmapFactory.decodeFile(fileI.getAbsolutePath());
            } catch (Exception e) {
                g.c("DiskCache exception: " + e);
                bitmapDecodeFile = null;
            } catch (OutOfMemoryError e2) {
                System.gc();
                g.c("DiskCache OOME, trying once again");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    bitmapDecodeFile = BitmapFactory.decodeFile(fileI.getAbsolutePath(), options);
                } catch (OutOfMemoryError e3) {
                    g.c("DiskCache OOME, called twice: " + e2);
                    bitmapDecodeFile = null;
                }
            }
        } else {
            bitmapDecodeFile = null;
        }
        return bitmapDecodeFile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileInputStream] */
    @WorkerThread
    @Nullable
    public synchronized String a(int i, long j) {
        Throwable th;
        ?? r2;
        FileInputStream fileInputStreamFileInputStreamCtor;
        String string = null;
        synchronized (this) {
            sync();
            File fileI = i(Integer.toString(i), jU);
            if (myTargetFilesBridge.fileExists(fileI)) {
                boolean zIsFile = fileI.isFile();
                ?? r3 = zIsFile;
                if (zIsFile) {
                    int i2 = ((fileI.lastModified() + j) > System.currentTimeMillis() ? 1 : ((fileI.lastModified() + j) == System.currentTimeMillis() ? 0 : -1));
                    r3 = i2;
                    if (i2 < 0) {
                        g.a("DiskCache: remove expired file " + myTargetFilesBridge.fileGetPath(fileI));
                        if (!myTargetFilesBridge.fileDelete(fileI)) {
                            g.a("DiskCache: unable to delete file " + fileI.getAbsolutePath());
                        }
                    }
                }
                try {
                    g.a("DiskCache get text: " + myTargetFilesBridge.fileGetPath(fileI));
                    try {
                        fileInputStreamFileInputStreamCtor = myTargetFilesBridge.fileInputStreamCtor(fileI);
                        try {
                            StringBuilder sb = new StringBuilder();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamFileInputStreamCtor, "UTF-8"));
                            char[] cArr = new char[1024];
                            while (true) {
                                int i3 = bufferedReader.read(cArr);
                                if (i3 == -1) {
                                    break;
                                }
                                sb.append(new String(cArr, 0, i3));
                            }
                            if (sb.length() == 0) {
                                g.a("DiskCache error: cache file is empty");
                                if (fileInputStreamFileInputStreamCtor != null) {
                                    try {
                                        fileInputStreamFileInputStreamCtor.close();
                                    } catch (IOException e) {
                                        g.c("DiskCache exception: " + e);
                                    }
                                }
                            } else {
                                string = sb.toString();
                                if (fileInputStreamFileInputStreamCtor != null) {
                                    try {
                                        fileInputStreamFileInputStreamCtor.close();
                                    } catch (IOException e2) {
                                        g.c("DiskCache exception: " + e2);
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            g.c("DiskCache exception: " + e);
                            if (fileInputStreamFileInputStreamCtor != null) {
                                try {
                                    fileInputStreamFileInputStreamCtor.close();
                                } catch (IOException e4) {
                                    g.c("DiskCache exception: " + e4);
                                }
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        fileInputStreamFileInputStreamCtor = null;
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = 0;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e6) {
                                g.c("DiskCache exception: " + e6);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r2 = r3;
                }
            }
        }
        return string;
    }

    private int a(@NonNull InputStream inputStream, @NonNull OutputStream outputStream) throws Exception {
        int i = 0;
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
        while (true) {
            try {
                int i2 = bufferedInputStream.read(bArr, 0, 8192);
                if (i2 == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i2);
                i += i2;
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (IOException e) {
                    g.a(e.getMessage());
                }
                try {
                    bufferedInputStream.close();
                    throw th;
                } catch (IOException e2) {
                    g.a(e2.getMessage());
                    throw th;
                }
            }
        }
        bufferedOutputStream.flush();
        try {
            bufferedOutputStream.close();
        } catch (IOException e3) {
            g.a(e3.getMessage());
        }
        try {
            bufferedInputStream.close();
        } catch (IOException e4) {
            g.a(e4.getMessage());
        }
        return i;
    }

    @NonNull
    private File i(@NonNull String str, @NonNull String str2) {
        return new File(this.kb.getAbsolutePath() + File.separator + (jR + cg.P(str) + str2));
    }
}
