package com.hyprmx.android.sdk.utility;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.internal.partials.HyprMXThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;

/* JADX INFO: loaded from: classes5.dex */
public class ImageCacheManager {
    public static final String IMAGE_CACHE_MANAGER_THREAD_NAME = "image_cache_manager_thread";
    private static ImageCacheManager e;
    private final ExecutorService a;
    private final a b = new a(this, 0);
    private final e c = new e();
    private final Context d;

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnImageLoadedListener {
        void onImageLoaded(String str, Object obj);

        void onLoadFailure(String str, Object obj);
    }

    public static InputStream safedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f(ResponseBody p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
        InputStream inputStreamByteStream = p0.byteStream();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
        return inputStreamByteStream;
    }

    public static ResponseBody safedk_Response_body_708483bc5944fb9604194b2b86407e17(Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        ResponseBody responseBodyBody = p0.body();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        return responseBodyBody;
    }

    public static boolean safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->isSuccessful()Z");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->isSuccessful()Z");
        boolean zIsSuccessful = p0.isSuccessful();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->isSuccessful()Z");
        return zIsSuccessful;
    }

    public static ImageCacheManager getInstance() {
        Utils.assertRunningOnMainThread();
        if (e == null) {
            e = new ImageCacheManager(HyprMXHelper.getContext());
        }
        return e;
    }

    private ImageCacheManager(Context context) {
        Utils.assertRunningOnMainThread();
        this.a = BaseThreadPoolExecutor.newFixedThreadPool(IMAGE_CACHE_MANAGER_THREAD_NAME, 1);
        this.d = context;
    }

    private boolean a(String str) {
        Utils.assertRunningOnMainThread();
        File fileB = null;
        try {
            fileB = b(str);
        } catch (FileNotFoundException e2) {
        }
        return this.b.a(str) || (fileB != null && HyprMXFilesBridge.fileExists(fileB));
    }

    private File b(String str) throws FileNotFoundException {
        return c(Utils.a(str));
    }

    private File c(String str) throws FileNotFoundException {
        File cacheDir = this.d.getCacheDir();
        if (cacheDir != null) {
            return new File(cacheDir, str);
        }
        throw new FileNotFoundException();
    }

    public Bitmap getBitmapFromCache(String url) {
        Bitmap bitmapB = this.b.b(url);
        if (bitmapB == null) {
            return d(url);
        }
        return bitmapB;
    }

    private Bitmap d(String str) {
        try {
            return a(HyprMXFilesBridge.fileInputStreamCtor(b(str).getAbsolutePath()));
        } catch (FileNotFoundException e2) {
            return null;
        }
    }

    private static Bitmap a(InputStream inputStream) {
        Bitmap bitmapDecodeStream = null;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
            inputStream.close();
            return bitmapDecodeStream;
        } catch (IOException e2) {
            HyprMXLog.w("IOException while decoding bitmap stream", e2);
            return bitmapDecodeStream;
        } catch (OutOfMemoryError e3) {
            HyprMXLog.w("Out of memory while decoding bitmap stream", e3);
            System.gc();
            return bitmapDecodeStream;
        }
    }

    public void fetchAndNotify(String imageUrl, OnImageLoadedListener listener, Object opaqueData) {
        boolean z;
        boolean z2;
        byte b2 = 0;
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("fetching [" + imageUrl + Constants.RequestParameters.RIGHT_BRACKETS);
        if (a(imageUrl)) {
            if (listener != null) {
                listener.onImageLoaded(imageUrl, opaqueData);
                return;
            }
            return;
        }
        synchronized (this.c.a) {
            try {
                z = false;
                for (c cVar : this.c.a) {
                    if (cVar.a.equals(imageUrl)) {
                        HyprMXLog.d(" - already queued, adding listener");
                        b bVar = new b(listener, opaqueData);
                        Utils.assertRunningOnMainThread();
                        synchronized (cVar.c) {
                            cVar.c.add(bVar);
                        }
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    z = z2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            HyprMXLog.d(" - new request");
            c cVar2 = new c(imageUrl, new b(listener, opaqueData));
            synchronized (this.c.a) {
                this.c.a.add(cVar2);
                this.c.a.notifyAll();
            }
            HyprMXThreadBridge.executorExecute(this.a, new d(this, b2));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class e {
        final ConcurrentLinkedQueue<c> a = new ConcurrentLinkedQueue<>();

        e() {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class b {
        final Object a;
        private final OnImageLoadedListener b;

        public b(OnImageLoadedListener onImageLoadedListener, Object obj) {
            Utils.assertRunningOnMainThread();
            this.b = onImageLoadedListener;
            this.a = obj;
        }

        public final OnImageLoadedListener a() {
            Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
            return this.b;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class c {
        public final String a;
        public final boolean b = true;
        final List<b> c = new ArrayList();

        public c(String str, b bVar) {
            Utils.assertRunningOnMainThread();
            this.a = str;
            this.c.add(bVar);
        }

        public final boolean a() {
            boolean z;
            Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
            synchronized (this.c) {
                z = !this.c.isEmpty();
            }
            return z;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class d implements Runnable {
        private d() {
        }

        /* synthetic */ d(ImageCacheManager imageCacheManager, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVarPeek;
            Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
            while (true) {
                try {
                    if (ImageCacheManager.this.c.a.isEmpty()) {
                        synchronized (ImageCacheManager.this.c.a) {
                            ImageCacheManager.this.c.a.wait();
                        }
                    }
                    if (!ImageCacheManager.this.c.a.isEmpty()) {
                        synchronized (ImageCacheManager.this.c.a) {
                            try {
                                cVarPeek = ImageCacheManager.this.c.a.peek();
                            } catch (Exception e) {
                            }
                        }
                        Bitmap bitmapFromCache = ImageCacheManager.this.getBitmapFromCache(cVarPeek.a);
                        if (bitmapFromCache == null) {
                            bitmapFromCache = ImageCacheManager.this.a(cVarPeek);
                        }
                        if (bitmapFromCache != null) {
                            ImageCacheManager.this.b.b(cVarPeek.a, bitmapFromCache);
                        }
                        if (cVarPeek.a()) {
                            Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
                            synchronized (cVarPeek.c) {
                                for (b bVar : cVarPeek.c) {
                                    HyprMXLog.d("Listener [" + bVar + Constants.RequestParameters.RIGHT_BRACKETS);
                                    if (bVar.a() != null) {
                                        OnImageLoadedListener onImageLoadedListenerA = bVar.a();
                                        String str = cVarPeek.a;
                                        Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
                                        onImageLoadedListenerA.onImageLoaded(str, bVar.a);
                                    }
                                }
                                cVarPeek.c.clear();
                            }
                        }
                        synchronized (ImageCacheManager.this.c.a) {
                            ImageCacheManager.this.c.a.remove(cVarPeek);
                        }
                    }
                    if (Thread.interrupted()) {
                        return;
                    }
                } catch (InterruptedException e2) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Bitmap a(c cVar) {
        int i;
        Bitmap bitmapDecodeStream;
        Bitmap bitmap;
        Utils.assertRunningOnThreadName(IMAGE_CACHE_MANAGER_THREAD_NAME);
        HyprMXLog.d("---fetchBitmap(" + cVar.a + ")");
        int i2 = 3;
        InputStream inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f = null;
        Bitmap bitmapB = null;
        while (true) {
            try {
                String str = cVar.a;
                Utils.assertRunningOnThreadName(IMAGE_CACHE_MANAGER_THREAD_NAME);
                Response responseExecute = HttpRequest.createGet(str).execute();
                if (!safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(responseExecute)) {
                    throw new IOException("Unexpected response from ImageCacheManager fetch: " + responseExecute);
                }
                inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f = safedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f(safedk_Response_body_708483bc5944fb9604194b2b86407e17(responseExecute));
                cVar.getClass();
                try {
                    String str2 = cVar.a;
                    Utils.assertRunningOnThreadName(IMAGE_CACHE_MANAGER_THREAD_NAME);
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f);
                        try {
                            this.b.a(str2, bitmapDecodeStream);
                            bitmap = bitmapDecodeStream;
                        } catch (OutOfMemoryError e2) {
                            HyprMXLog.d("writeToExternalStorage - Out of memory");
                            System.gc();
                            bitmap = bitmapDecodeStream;
                        }
                    } catch (OutOfMemoryError e3) {
                        bitmapDecodeStream = null;
                    }
                    if (bitmap != null) {
                        String strA = Utils.a(str2);
                        Utils.assertRunningOnThreadName(IMAGE_CACHE_MANAGER_THREAD_NAME);
                        try {
                            if (HyprMXFilesBridge.fileExists(c(strA))) {
                            }
                        } catch (FileNotFoundException e4) {
                            Utils.assertRunningOnThreadName(IMAGE_CACHE_MANAGER_THREAD_NAME);
                            try {
                                HyprMXFilesBridge.fileCreateNewFile(c(strA));
                            } catch (IOException e5) {
                                HyprMXLog.e("File creation failed for filename: " + strA, e5);
                            }
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(HyprMXFilesBridge.fileOutputStreamCtor(c(strA)), 65535);
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, bufferedOutputStream);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                    }
                    inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f.close();
                } catch (Exception e6) {
                    HyprMXLog.e("error in fetching bitmap", e6);
                }
                HyprMXLog.d("fetchBitmap - getting bitmap from cache");
                bitmapB = this.b.b(cVar.a);
                getBitmapFromCache(cVar.a);
                if (inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f != null) {
                    try {
                        inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f.close();
                    } catch (IOException e7) {
                        HyprMXLog.e("error in fetching bitmap", e7);
                    }
                }
                i = i2 - 1;
                if (i > 0 || bitmapB != null) {
                    return bitmapB;
                }
                i2 = i;
            } catch (Exception e8) {
                HyprMXLog.e("fetchDrawable - Exception: " + cVar.a, e8);
            }
            HyprMXLog.e("fetchDrawable - Exception: " + cVar.a, e8);
            if (inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f != null) {
                inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f.close();
            }
            i = i2 - 1;
            if (i > 0) {
            }
            return bitmapB;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class a {
        final ConcurrentHashMap<String, SoftReference<Bitmap>> a;

        private a() {
            this.a = new ConcurrentHashMap<>();
        }

        /* synthetic */ a(ImageCacheManager imageCacheManager, byte b) {
            this();
        }

        final boolean a(String str) {
            try {
                return b(str) != null;
            } catch (NullPointerException e) {
                return false;
            }
        }

        final synchronized Bitmap b(String str) {
            Bitmap bitmap;
            try {
                bitmap = !this.a.containsKey(str) ? null : this.a.get(str).get();
            } catch (NullPointerException e) {
                bitmap = null;
            }
            return bitmap;
        }

        final synchronized void a(String str, Bitmap bitmap) {
            Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
            try {
                this.a.put(str, new SoftReference<>(bitmap));
            } catch (NullPointerException e) {
                HyprMXLog.e(e);
            }
        }

        final synchronized void b(String str, Bitmap bitmap) {
            Utils.assertRunningOnThreadName(ImageCacheManager.IMAGE_CACHE_MANAGER_THREAD_NAME);
            try {
                if (!a(str)) {
                    a(str, bitmap);
                }
            } catch (Exception e) {
                HyprMXLog.e(e);
            }
        }
    }
}
