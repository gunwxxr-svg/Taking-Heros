package com.hyprmx.android.sdk;

import android.content.Context;
import com.hyprmx.android.sdk.utility.DiskLruCache;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class DiskLruCacheHelper {
    private static DiskLruCache a;

    public static boolean initDiskCache(Context context) {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        if (context == null) {
            HyprMXLog.e("Unable to create DiskLruCache because context is null");
            return false;
        }
        if (a == null) {
            try {
                a = DiskLruCache.open(a(context), 1, 1, 0L);
            } catch (IOException e) {
                HyprMXLog.e("Unable to create DiskLruCache", e);
                return false;
            }
        }
        return true;
    }

    public static boolean containsKeyDiskCache(String key) {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        if (a == null) {
            HyprMXLog.e("DiskLruCache is null");
            return false;
        }
        try {
            return a.get(key) != null;
        } catch (Exception e) {
            HyprMXLog.e("Failed to get from DiskLruCache: " + e.getMessage());
            return false;
        }
    }

    public static void removeFromDiskCache(String key) throws IOException {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        if (a != null) {
            a.remove(key);
        } else {
            HyprMXLog.e("DiskLruCache is null");
        }
    }

    public static String getFilePathDiskCache(String key, Context context) {
        return a(context) + File.separator + key + ".0";
    }

    public static synchronized long getLength(String key) {
        long length = 0;
        synchronized (DiskLruCacheHelper.class) {
            Utils.assertRunningOnThreadName(CacheManager.VAST_DOWNLOAD_THREAD_NAME);
            if (a == null) {
                HyprMXLog.e("DiskLruCache is null");
            } else {
                DiskLruCache.Snapshot snapshot = null;
                try {
                    snapshot = a.get(key);
                    if (snapshot != null) {
                        length = snapshot.getLength(0);
                    }
                } catch (Exception e) {
                    HyprMXLog.e("Failed to get key, " + key + ", from DiskLruCache", e);
                } finally {
                    if (snapshot != null) {
                        snapshot.close();
                    }
                }
            }
        }
        return length;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[Catch: Exception -> 0x00ea, all -> 0x011f, TRY_ENTER, TryCatch #6 {Exception -> 0x00ea, blocks: (B:39:0x00c7, B:41:0x00d6, B:50:0x010b), top: B:88:0x00c5, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6 A[Catch: Exception -> 0x00ea, all -> 0x011f, TRY_LEAVE, TryCatch #6 {Exception -> 0x00ea, blocks: (B:39:0x00c7, B:41:0x00d6, B:50:0x010b), top: B:88:0x00c5, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010b A[Catch: Exception -> 0x00ea, all -> 0x011f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x00ea, blocks: (B:39:0x00c7, B:41:0x00d6, B:50:0x010b), top: B:88:0x00c5, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0127 A[Catch: all -> 0x011f, Exception -> 0x014a, TRY_ENTER, TryCatch #7 {Exception -> 0x014a, blocks: (B:58:0x0127, B:60:0x0136, B:69:0x016b), top: B:91:0x0125, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0136 A[Catch: all -> 0x011f, Exception -> 0x014a, TRY_LEAVE, TryCatch #7 {Exception -> 0x014a, blocks: (B:58:0x0127, B:60:0x0136, B:69:0x016b), top: B:91:0x0125, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x016b A[Catch: all -> 0x011f, Exception -> 0x014a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x014a, blocks: (B:58:0x0127, B:60:0x0136, B:69:0x016b), top: B:91:0x0125, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x017f A[Catch: all -> 0x011f, TRY_ENTER, TRY_LEAVE, TryCatch #14 {, blocks: (B:4:0x0005, B:6:0x000e, B:11:0x001d, B:24:0x0069, B:26:0x0078, B:29:0x008c, B:31:0x00a4, B:58:0x0127, B:60:0x0136, B:71:0x017f, B:69:0x016b, B:63:0x014b, B:65:0x0163, B:39:0x00c7, B:41:0x00d6, B:50:0x010b, B:44:0x00eb, B:46:0x0103, B:14:0x0031, B:16:0x0049), top: B:102:0x0005, inners: #0, #5, #6, #7 }] */
    public static synchronized boolean putToDiskCache(String key, InputStream content, boolean append) {
        BufferedOutputStream bufferedOutputStream;
        DiskLruCache.Editor editorEdit;
        boolean z = false;
        synchronized (DiskLruCacheHelper.class) {
            Utils.assertRunningOnThreadName(CacheManager.VAST_DOWNLOAD_THREAD_NAME);
            if (a == null) {
                HyprMXLog.e("DiskLruCache is null");
            } else {
                try {
                    editorEdit = a.edit(key);
                    if (editorEdit == null) {
                        try {
                            HyprMXLog.e("OutputStream is null. key: " + key);
                        } catch (Exception e) {
                            HyprMXLog.e("Unable to put to DiskLruCache with exception: " + e.getMessage());
                            if (editorEdit != null) {
                                try {
                                    editorEdit.abort();
                                } catch (IOException e2) {
                                }
                            }
                        }
                    } else {
                        if (append) {
                            try {
                                content = new SequenceInputStream(editorEdit.newInputStream(0), content);
                            } catch (Exception e3) {
                                e = e3;
                                bufferedOutputStream = null;
                                HyprMXLog.e("Unable to finish writing to DiskLruCache with exception: " + e.getMessage());
                                try {
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.flush();
                                        bufferedOutputStream.close();
                                        editorEdit.commit();
                                        if (editorEdit.hasErrors()) {
                                            HyprMXLog.e("There was an error during writing to the disk. key: " + key);
                                        }
                                    } else {
                                        HyprMXLog.e("OutputStream is null. key: " + key);
                                    }
                                } catch (Exception e4) {
                                    HyprMXLog.e("Unable to put to DiskLruCache with exception: " + e4.getMessage());
                                    if (editorEdit != null) {
                                        try {
                                            editorEdit.abort();
                                        } catch (IOException e5) {
                                        }
                                    }
                                }
                                return z;
                            } catch (Throwable th) {
                                th = th;
                                bufferedOutputStream = null;
                                try {
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.flush();
                                        bufferedOutputStream.close();
                                        editorEdit.commit();
                                        if (editorEdit.hasErrors()) {
                                            throw th;
                                        }
                                        HyprMXLog.e("There was an error during writing to the disk. key: " + key);
                                    } else {
                                        HyprMXLog.e("OutputStream is null. key: " + key);
                                    }
                                } catch (Exception e6) {
                                    HyprMXLog.e("Unable to put to DiskLruCache with exception: " + e6.getMessage());
                                    if (editorEdit != null) {
                                        try {
                                            editorEdit.abort();
                                        } catch (IOException e7) {
                                        }
                                    }
                                }
                            }
                        }
                        bufferedOutputStream = new BufferedOutputStream(editorEdit.newOutputStream(0));
                        try {
                            try {
                                a(content, bufferedOutputStream);
                                try {
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    editorEdit.commit();
                                    if (editorEdit.hasErrors()) {
                                        HyprMXLog.e("There was an error during writing to the disk. key: " + key);
                                    } else {
                                        z = true;
                                    }
                                } catch (Exception e8) {
                                    HyprMXLog.e("Unable to put to DiskLruCache with exception: " + e8.getMessage());
                                    if (editorEdit != null) {
                                        try {
                                            editorEdit.abort();
                                        } catch (IOException e9) {
                                        }
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                HyprMXLog.e("Unable to finish writing to DiskLruCache with exception: " + e.getMessage());
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    editorEdit.commit();
                                    if (editorEdit.hasErrors()) {
                                        HyprMXLog.e("There was an error during writing to the disk. key: " + key);
                                    }
                                } else {
                                    HyprMXLog.e("OutputStream is null. key: " + key);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                editorEdit.commit();
                                if (editorEdit.hasErrors()) {
                                    throw th;
                                }
                                HyprMXLog.e("There was an error during writing to the disk. key: " + key);
                            } else {
                                HyprMXLog.e("OutputStream is null. key: " + key);
                            }
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    bufferedOutputStream = null;
                    editorEdit = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = null;
                    editorEdit = null;
                }
            }
        }
        return z;
    }

    private static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        Utils.assertRunningOnThreadName(CacheManager.VAST_DOWNLOAD_THREAD_NAME);
        if (inputStream == null) {
            throw new IOException("Unable to copy from or to a null stream.");
        }
        byte[] bArr = new byte[15360];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                outputStream.write(bArr, 0, i);
            } else {
                return;
            }
        }
    }

    protected static boolean a() {
        Utils.assertRunningOnMainThread();
        return a != null;
    }

    private static File a(Context context) {
        return new File(HyprMXFilesBridge.fileGetPath(context.getFilesDir()) + File.separator + "hyprmx_cache");
    }

    public static boolean putToDiskCache(String key, byte[] content) {
        Utils.assertRunningOnThreadName(CacheManager.VAST_DOWNLOAD_THREAD_NAME);
        return putToDiskCache(key, new ByteArrayInputStream(content), false);
    }

    public static byte[] getFromDiskCache(String key) throws Throwable {
        DiskLruCache.Snapshot snapshot;
        byte[] bArr;
        AutoCloseable autoCloseable = null;
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        try {
            if (a == null) {
                HyprMXLog.e("DiskLruCache is null");
                return null;
            }
            try {
                snapshot = a.get(key);
                if (snapshot == null) {
                    if (snapshot != null) {
                        snapshot.close();
                    }
                    return null;
                }
                try {
                    InputStream inputStream = snapshot.getInputStream(0);
                    if (inputStream != null) {
                        bArr = new byte[(int) snapshot.getLength(0)];
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                            try {
                                a(bufferedInputStream, bArr);
                                bufferedInputStream.close();
                            } catch (Throwable th) {
                                bufferedInputStream.close();
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                            HyprMXLog.d("Failed to get key, " + key + ", from DiskLruCache with exception: " + e);
                            if (snapshot == null) {
                                return bArr;
                            }
                            snapshot.close();
                            return bArr;
                        }
                    } else {
                        bArr = null;
                    }
                    if (snapshot == null) {
                        return bArr;
                    }
                    snapshot.close();
                    return bArr;
                } catch (Exception e2) {
                    e = e2;
                    bArr = null;
                }
            } catch (Exception e3) {
                e = e3;
                snapshot = null;
                bArr = null;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    autoCloseable.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static void a(InputStream inputStream, byte[] bArr) throws IOException {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        int i = 0;
        int length = bArr.length;
        do {
            int i2 = inputStream.read(bArr, i, length);
            if (i2 != -1) {
                i += i2;
                length -= i2;
            } else {
                return;
            }
        } while (length > 0);
    }

    public static long getSize() {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        if (a != null) {
            return a.size();
        }
        return 0L;
    }

    public static synchronized void clearAllCache() {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        if (a != null) {
            try {
                a.delete();
                a = null;
            } catch (IOException e) {
                a = null;
            }
        }
    }
}
