package com.facebook.ads.internal.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.Nullable;
import android.util.Log;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.v.a.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static final String a = null;
    private static d b;
    private final Context c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/h/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/h/d;-><clinit>()V");
            safedk_d_clinit_72eea4b86d8fa09b9e83ce6ecbc3213e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/h/d;-><clinit>()V");
        }
    }

    private d(Context context) {
        this.c = context;
    }

    private Bitmap a(String str) {
        byte[] bArrD = com.facebook.ads.internal.w.e.d.a(this.c).a(str, (p) null).d();
        return BitmapFactory.decodeByteArray(bArrD, 0, bArrD.length);
    }

    public static d a(Context context) {
        if (b == null) {
            Context applicationContext = context.getApplicationContext();
            synchronized (d.class) {
                if (b == null) {
                    b = new d(applicationContext);
                }
            }
        }
        return b;
    }

    private static void a(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.ByteArrayOutputStream, java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.graphics.Bitmap] */
    private void a(String str, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        if (bitmap == 0) {
            a((Throwable) null);
            return;
        }
        File cacheDir = this.c.getCacheDir();
        ?? byteArrayOutputStream = ".png";
        ?? r1 = str.hashCode() + ".png";
        File file = new File(cacheDir, (String) r1);
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    if (byteArrayOutputStream.size() >= 3145728) {
                        Log.d(a, "Bitmap size exceeds max size for storage");
                        a((Closeable) byteArrayOutputStream);
                        a((Closeable) null);
                        return;
                    }
                    fileOutputStreamFileOutputStreamCtor = FacebookAudienceNetworkFilesBridge.fileOutputStreamCtor(file);
                    try {
                        byteArrayOutputStream.writeTo(fileOutputStreamFileOutputStreamCtor);
                        fileOutputStreamFileOutputStreamCtor.flush();
                        a((Closeable) byteArrayOutputStream);
                        a(fileOutputStreamFileOutputStreamCtor);
                        r1 = fileOutputStreamFileOutputStreamCtor;
                        byteArrayOutputStream = byteArrayOutputStream;
                    } catch (FileNotFoundException e) {
                        e = e;
                        Log.e(a, "Bad output destination (file=" + file.getAbsolutePath() + ").", e);
                        a(e);
                        a((Closeable) byteArrayOutputStream);
                        a(fileOutputStreamFileOutputStreamCtor);
                        r1 = fileOutputStreamFileOutputStreamCtor;
                        byteArrayOutputStream = byteArrayOutputStream;
                    } catch (IOException e2) {
                        e = e2;
                        a(e);
                        Log.e(a, "Unable to write bitmap to file (url=" + str + ").", e);
                        a((Closeable) byteArrayOutputStream);
                        a(fileOutputStreamFileOutputStreamCtor);
                        r1 = fileOutputStreamFileOutputStreamCtor;
                        byteArrayOutputStream = byteArrayOutputStream;
                    } catch (OutOfMemoryError e3) {
                        e = e3;
                        a(e);
                        Log.e(a, "Unable to write bitmap to output stream", e);
                        a((Closeable) byteArrayOutputStream);
                        a(fileOutputStreamFileOutputStreamCtor);
                        r1 = fileOutputStreamFileOutputStreamCtor;
                        byteArrayOutputStream = byteArrayOutputStream;
                    }
                } catch (FileNotFoundException e4) {
                    e = e4;
                    fileOutputStreamFileOutputStreamCtor = null;
                } catch (IOException e5) {
                    e = e5;
                    fileOutputStreamFileOutputStreamCtor = null;
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    fileOutputStreamFileOutputStreamCtor = null;
                } catch (Throwable th) {
                    th = th;
                    r1 = 0;
                    a((Closeable) byteArrayOutputStream);
                    a((Closeable) r1);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
            fileOutputStreamFileOutputStreamCtor = null;
            byteArrayOutputStream = 0;
        } catch (IOException e8) {
            e = e8;
            fileOutputStreamFileOutputStreamCtor = null;
            byteArrayOutputStream = 0;
        } catch (OutOfMemoryError e9) {
            e = e9;
            fileOutputStreamFileOutputStreamCtor = null;
            byteArrayOutputStream = 0;
        } catch (Throwable th3) {
            th = th3;
            r1 = 0;
            byteArrayOutputStream = 0;
        }
        Log.e(a, "Bad output destination (file=" + file.getAbsolutePath() + ").", e);
        a(e);
        a((Closeable) byteArrayOutputStream);
        a(fileOutputStreamFileOutputStreamCtor);
        r1 = fileOutputStreamFileOutputStreamCtor;
        byteArrayOutputStream = byteArrayOutputStream;
    }

    private void a(Throwable th) {
        com.facebook.ads.internal.w.h.a.b(this.c, "image", com.facebook.ads.internal.w.h.b.S, new com.facebook.ads.internal.protocol.b(AdErrorType.IMAGE_CACHE_ERROR, AdErrorType.IMAGE_CACHE_ERROR.getDefaultErrorMessage(), th));
    }

    private boolean a(int i, int i2) {
        return i > 0 && i2 > 0 && com.facebook.ads.internal.r.a.l(this.c);
    }

    @Nullable
    private Bitmap b(String str, int i, int i2) throws Throwable {
        try {
            Bitmap bitmapA = a(i, i2) ? com.facebook.ads.internal.w.c.c.a(str.substring("file://".length()), i, i2) : BitmapFactory.decodeStream(FacebookAudienceNetworkFilesBridge.fileInputStreamCtor(str.substring("file://".length())), null, null);
            a(str, bitmapA);
            return bitmapA;
        } catch (IOException e) {
            Log.e(a, "Failed to copy local image into cache (url=" + str + ").", e);
            return null;
        }
    }

    @Nullable
    private Bitmap c(String str, int i, int i2) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        Bitmap bitmapA = null;
        try {
            if (str.startsWith("asset:///")) {
                try {
                    inputStreamOpen = this.c.getAssets().open(str.substring(9, str.length()));
                    try {
                        bitmapA = a(i, i2) ? com.facebook.ads.internal.w.c.c.a(inputStreamOpen, i, i2) : BitmapFactory.decodeStream(inputStreamOpen);
                        if (inputStreamOpen != null) {
                            a(inputStreamOpen);
                        }
                    } catch (IOException e) {
                        e = e;
                        a(e);
                        if (inputStreamOpen != null) {
                            a(inputStreamOpen);
                        }
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        a(e);
                        if (inputStreamOpen != null) {
                            a(inputStreamOpen);
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStreamOpen = null;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    inputStreamOpen = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        a((Closeable) null);
                    }
                    throw th;
                }
            } else if (a(i, i2)) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) FacebookAudienceNetworkNetworkBridge.urlOpenConnection(new URL(str));
                    httpURLConnection.setDoInput(true);
                    FacebookAudienceNetworkNetworkBridge.urlConnectionConnect(httpURLConnection);
                    InputStream inputStreamUrlConnectionGetInputStream = FacebookAudienceNetworkNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                    bitmapA = com.facebook.ads.internal.w.c.c.a(inputStreamUrlConnectionGetInputStream, i, i2);
                    a(inputStreamUrlConnectionGetInputStream);
                } catch (IOException e5) {
                    a(e5);
                    bitmapA = a(str);
                }
            } else {
                bitmapA = a(str);
            }
            a(str, bitmapA);
            return bitmapA;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static void safedk_d_clinit_72eea4b86d8fa09b9e83ce6ecbc3213e() {
        a = d.class.getSimpleName();
    }

    @Nullable
    public Bitmap a(String str, int i, int i2) {
        File file = new File(this.c.getCacheDir(), str.hashCode() + ".png");
        if (FacebookAudienceNetworkFilesBridge.fileExists(file)) {
            return a(i, i2) ? com.facebook.ads.internal.w.c.c.a(file.getAbsolutePath(), i, i2) : BitmapFactory.decodeFile(file.getAbsolutePath());
        }
        return str.startsWith("file://") ? b(str, i, i2) : c(str, i, i2);
    }
}
