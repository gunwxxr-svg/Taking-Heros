package com.smaato.soma.video.utilities;

import android.content.Context;
import android.os.AsyncTask;
import android.os.StatFs;
import com.safedk.android.internal.partials.SmaatoSOMASDKFilesBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.utilities.Converter;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class DiskCacheService {
    private static final int APP_VERSION = 1;
    private static final int DISK_CACHE_INDEX = 0;
    private static final int MAX_DISK_CACHE_SIZE = 104857600;
    private static final int MIN_DISK_CACHE_SIZE = 31457280;
    static final String TAG = "DiskCacheService";
    static final String UNIQUE_CACHE_NAME = "smaato-cache";
    private static final int VALUE_COUNT = 1;
    private static DiskLruCache sDiskLruCache;

    /* JADX INFO: loaded from: classes2.dex */
    public interface DiskLruCacheGetListener {
        void onComplete(String str, byte[] bArr);
    }

    public static boolean initializeDiskCache(final Context context) {
        if (context == null) {
            return false;
        }
        if (sDiskLruCache == null) {
            return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.video.utilities.DiskCacheService.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.smaato.soma.CrashReportTemplate
                public Boolean process() throws Exception {
                    File cacheDirectory = DiskCacheService.getDiskCacheDirectory(context);
                    if (cacheDirectory == null) {
                        return false;
                    }
                    long diskCacheSizeBytes = DiskCacheService.diskCacheSizeBytes(cacheDirectory);
                    try {
                        DiskLruCache unused = DiskCacheService.sDiskLruCache = DiskLruCache.open(cacheDirectory, 1, 1, diskCacheSizeBytes);
                    } catch (IOException e) {
                        Debugger.showLog(new LogMessage(DiskCacheService.TAG, "DiskCacheServiceUnable to create DiskLruCache.", 1, DebugCategory.DEBUG));
                    }
                    return true;
                }
            }.execute().booleanValue();
        }
        return true;
    }

    public static void initialize(Context context) {
        initializeDiskCache(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File getDiskCacheDirectory(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String cachePath = SmaatoSOMASDKFilesBridge.fileGetPath(cacheDir);
        return new File(cachePath + File.separator + UNIQUE_CACHE_NAME);
    }

    public static long diskCacheSizeBytes(File dir) {
        return diskCacheSizeBytes(dir, 31457280L);
    }

    public static long diskCacheSizeBytes(File dir, long minSize) {
        long size = minSize;
        try {
            StatFs statFs = new StatFs(dir.getAbsolutePath());
            long availableBytes = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            size = availableBytes / 50;
        } catch (IllegalArgumentException e) {
            Debugger.showLog(new LogMessage(TAG, "DiskCacheServiceUnable to calculate 2% of available disk space, defaulting to minimum", 1, DebugCategory.DEBUG));
        }
        return Math.max(Math.min(size, 104857600L), 31457280L);
    }

    public static String createValidDiskCacheKey(String key) {
        return Converter.getInstance().SHA1(key);
    }

    public static boolean containsKeyDiskCache(String key) {
        if (sDiskLruCache == null) {
            return false;
        }
        try {
            DiskLruCache.Snapshot snapshot = sDiskLruCache.get(createValidDiskCacheKey(key));
            return snapshot != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static String getFilePathDiskCache(String key) {
        if (sDiskLruCache == null) {
            return null;
        }
        return sDiskLruCache.getDirectory() + File.separator + createValidDiskCacheKey(key) + ".0";
    }

    public static byte[] getFromDiskCache(String key) {
        if (sDiskLruCache == null) {
            return null;
        }
        byte[] bytes = null;
        DiskLruCache.Snapshot snapshot = null;
        try {
            try {
                DiskLruCache.Snapshot snapshot2 = sDiskLruCache.get(createValidDiskCacheKey(key));
                if (snapshot2 == null) {
                    if (snapshot2 != null) {
                        snapshot2.close();
                    }
                    return null;
                }
                InputStream in = snapshot2.getInputStream(0);
                if (in != null) {
                    bytes = new byte[(int) snapshot2.getLength(0)];
                    BufferedInputStream buffIn = new BufferedInputStream(in);
                    try {
                        Streams.readStream(buffIn, bytes);
                        Streams.closeStream(buffIn);
                    } catch (Throwable th) {
                        Streams.closeStream(buffIn);
                        throw th;
                    }
                }
                if (snapshot2 == null) {
                    return bytes;
                }
                snapshot2.close();
                return bytes;
            } catch (Throwable th2) {
                if (0 != 0) {
                    snapshot.close();
                }
                throw th2;
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "DiskCacheServiceUnable to get from DiskLruCache.", 1, DebugCategory.DEBUG));
            if (0 == 0) {
                return null;
            }
            snapshot.close();
            return null;
        }
    }

    public static void getFromDiskCacheAsync(String key, DiskLruCacheGetListener diskLruCacheGetListener) {
        SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DiskLruCacheGetTask(key, diskLruCacheGetListener), new Void[0]);
    }

    public static boolean putToDiskCache(String key, byte[] content) {
        return putToDiskCache(key, new ByteArrayInputStream(content));
    }

    public static boolean putToDiskCache(String key, InputStream content) {
        if (sDiskLruCache == null) {
            return false;
        }
        DiskLruCache.Editor editor = null;
        try {
            editor = sDiskLruCache.edit(createValidDiskCacheKey(key));
            if (editor == null) {
                return false;
            }
            OutputStream outputStream = new BufferedOutputStream(editor.newOutputStream(0));
            Streams.copyContent(content, outputStream);
            outputStream.flush();
            outputStream.close();
            sDiskLruCache.flush();
            editor.commit();
            return true;
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "DiskCacheServiceUnable to put to DiskLruCache", 1, DebugCategory.DEBUG));
            if (editor == null) {
                return false;
            }
            try {
                editor.abort();
                return false;
            } catch (IOException e2) {
                return false;
            }
        }
    }

    public static void putToDiskCacheAsync(String key, byte[] content) {
        SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DiskLruCachePutTask(key, content), new Void[0]);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class DiskLruCacheGetTask extends AsyncTask<Void, Void, byte[]> {
        private final DiskLruCacheGetListener mDiskLruCacheGetListener;
        private final String mKey;

        DiskLruCacheGetTask(String key, DiskLruCacheGetListener diskLruCacheGetListener) {
            this.mDiskLruCacheGetListener = diskLruCacheGetListener;
            this.mKey = key;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public byte[] doInBackground(Void... voids) {
            return DiskCacheService.getFromDiskCache(this.mKey);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(byte[] bytes) {
            if (isCancelled()) {
                onCancelled();
            } else if (this.mDiskLruCacheGetListener != null) {
                this.mDiskLruCacheGetListener.onComplete(this.mKey, bytes);
            }
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            if (this.mDiskLruCacheGetListener != null) {
                this.mDiskLruCacheGetListener.onComplete(this.mKey, null);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class DiskLruCachePutTask extends AsyncTask<Void, Void, Void> {
        private final byte[] mContent;
        private final String mKey;

        DiskLruCachePutTask(String key, byte[] content) {
            this.mKey = key;
            this.mContent = content;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voids) {
            DiskCacheService.putToDiskCache(this.mKey, this.mContent);
            return null;
        }
    }

    @Deprecated
    public static void clearAndNullCaches() {
        if (sDiskLruCache != null) {
            try {
                sDiskLruCache.delete();
                sDiskLruCache = null;
            } catch (IOException e) {
                sDiskLruCache = null;
            }
        }
    }

    @Deprecated
    public static DiskLruCache getDiskLruCache() {
        return sDiskLruCache;
    }
}
