package android.support.v4.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.util.Log;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TypefaceCompatUtil {
    private static final String CACHE_FILE_PREFIX = ".font";
    private static final String TAG = "TypefaceCompatUtil";

    private TypefaceCompatUtil() {
    }

    @Nullable
    public static File getTempFile(Context context) {
        String prefix = CACHE_FILE_PREFIX + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(context.getCacheDir(), prefix + i);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException e) {
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: IOException -> 0x0024, TRY_LEAVE, TryCatch #3 {IOException -> 0x0024, blocks: (B:3:0x0001, B:8:0x001b, B:14:0x0027, B:11:0x0020, B:22:0x0033, B:26:0x003c, B:25:0x0038, B:23:0x0036), top: B:32:0x0001, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @RequiresApi(19)
    @Nullable
    private static ByteBuffer mmap(File file) throws Throwable {
        Throwable th;
        try {
            FileInputStream fis = new FileInputStream(file);
            Throwable th2 = null;
            try {
                FileChannel channel = fis.getChannel();
                long size = channel.size();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, size);
                if (fis == null) {
                    return map;
                }
                if (0 == 0) {
                    fis.close();
                    return map;
                }
                try {
                    fis.close();
                    return map;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    return map;
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    th = th5;
                    th = th4;
                    if (fis != null) {
                        if (th != null) {
                            fis.close();
                        } else {
                            fis.close();
                        }
                    }
                    throw th;
                }
            }
        } catch (IOException e) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0080 A[Catch: Throwable -> 0x0057, all -> 0x0067, TRY_LEAVE, TryCatch #4 {all -> 0x0067, blocks: (B:17:0x0024, B:22:0x0042, B:41:0x0063, B:31:0x0053, B:53:0x0077, B:57:0x0080, B:56:0x007c, B:54:0x007a), top: B:71:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0089 A[Catch: IOException -> 0x001d, TRY_LEAVE, TryCatch #9 {IOException -> 0x001d, blocks: (B:3:0x0005, B:8:0x0013, B:15:0x0020, B:12:0x0019, B:25:0x0049, B:45:0x006b, B:28:0x004e, B:39:0x005f, B:61:0x0089, B:60:0x0085, B:40:0x0062), top: B:78:0x0005, inners: #2, #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @RequiresApi(19)
    @Nullable
    public static ByteBuffer mmap(Context context, CancellationSignal cancellationSignal, Uri uri) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        ContentResolver resolver = context.getContentResolver();
        try {
            ParcelFileDescriptor pfd = resolver.openFileDescriptor(uri, CampaignEx.JSON_KEY_AD_R, cancellationSignal);
            Throwable th4 = null;
            if (pfd == null) {
                if (pfd != null) {
                    if (0 != 0) {
                        try {
                            pfd.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    } else {
                        pfd.close();
                    }
                }
                return null;
            }
            try {
                try {
                    FileInputStream fis = new FileInputStream(pfd.getFileDescriptor());
                    Throwable th6 = null;
                    try {
                        FileChannel channel = fis.getChannel();
                        long size = channel.size();
                        MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, size);
                        if (fis != null) {
                            if (0 != 0) {
                                try {
                                    fis.close();
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                }
                            } else {
                                fis.close();
                            }
                        }
                        if (pfd == null) {
                            return map;
                        }
                        if (0 == 0) {
                            pfd.close();
                            return map;
                        }
                        try {
                            pfd.close();
                            return map;
                        } catch (Throwable th8) {
                            th4.addSuppressed(th8);
                            return map;
                        }
                    } catch (Throwable th9) {
                        th2 = th9;
                        th3 = null;
                        if (fis != null) {
                            if (th3 != null) {
                                fis.close();
                            } else {
                                fis.close();
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    th = null;
                    if (pfd != null) {
                        if (th != null) {
                            try {
                                pfd.close();
                            } catch (Throwable th11) {
                                th.addSuppressed(th11);
                            }
                        } else {
                            pfd.close();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th12) {
                try {
                    throw th12;
                } catch (Throwable th13) {
                    th = th13;
                    th = th12;
                    if (pfd != null) {
                        if (th != null) {
                            pfd.close();
                        } else {
                            pfd.close();
                        }
                    }
                    throw th;
                }
            }
        } catch (IOException e) {
            return null;
        }
        return null;
    }

    @RequiresApi(19)
    @Nullable
    public static ByteBuffer copyToDirectBuffer(Context context, Resources res, int id) {
        ByteBuffer byteBufferMmap = null;
        File tmpFile = getTempFile(context);
        if (tmpFile != null) {
            try {
                if (copyToFile(tmpFile, res, id)) {
                    byteBufferMmap = mmap(tmpFile);
                }
            } finally {
                tmpFile.delete();
            }
        }
        return byteBufferMmap;
    }

    public static boolean copyToFile(File file, InputStream is) throws Throwable {
        boolean z = false;
        FileOutputStream os = null;
        try {
            try {
                FileOutputStream os2 = new FileOutputStream(file, false);
                try {
                    byte[] buffer = new byte[1024];
                    while (true) {
                        int readLen = is.read(buffer);
                        if (readLen == -1) {
                            break;
                        }
                        os2.write(buffer, 0, readLen);
                    }
                    z = true;
                    closeQuietly(os2);
                    os = os2;
                } catch (IOException e) {
                    e = e;
                    os = os2;
                    Log.e(TAG, "Error copying resource contents to temp file: " + e.getMessage());
                    closeQuietly(os);
                } catch (Throwable th) {
                    th = th;
                    os = os2;
                    closeQuietly(os);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        return z;
    }

    public static boolean copyToFile(File file, Resources res, int id) {
        InputStream is = null;
        try {
            is = res.openRawResource(id);
            return copyToFile(file, is);
        } finally {
            closeQuietly(is);
        }
    }

    public static void closeQuietly(Closeable c) {
        if (c != null) {
            try {
                c.close();
            } catch (IOException e) {
            }
        }
    }
}
