package com.bee7.sdk.common.assets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.communication.Bee7HttpClient;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7FilesBridge;
import com.safedk.android.internal.partials.Bee7ThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class AssetsManager {
    private static final String CACHE_LOCAL_DIR = ".Bee7PublisherImgCache";
    private static final String DEFAULT_DRAWABLE_ICON_URL_120 = "https://storage.googleapis.com/bee7/gamewall.default.icon/icon120.png";
    private static final String DEFAULT_DRAWABLE_ICON_URL_240 = "https://storage.googleapis.com/bee7/gamewall.default.icon/icon240.png";
    static final String TAG = null;
    private static AssetsManager instance;
    private File cacheDir;
    private final Set<URL> currDownloads = new HashSet();

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/assets/AssetsManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/assets/AssetsManager;-><clinit>()V");
            safedk_AssetsManager_clinit_af5bccfdfb987dadb839e7d978cf5295();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/assets/AssetsManager;-><clinit>()V");
        }
    }

    static void safedk_AssetsManager_clinit_af5bccfdfb987dadb839e7d978cf5295() {
        TAG = AssetsManager.class.getSimpleName();
    }

    public void cachedBitmaps(Context context, final Map<String, URL> sizeIconUrls, final Map<String, URL> sizeVirtualCurrencyIconUrls) {
        if (sizeIconUrls != null && sizeIconUrls.containsKey("large")) {
            AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(sizeIconUrls.get("large"), context) { // from class: com.bee7.sdk.common.assets.AssetsManager.1
                @Override // com.bee7.sdk.common.assets.AssetsManagerSetBitmapTask
                public void bitmapLoadedPost(Bitmap bitmap) {
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "getCachedIconUrl: " + AssetsManager.getInstance().getCachedBitmapUrl(getContext(), (URL) sizeIconUrls.get("large")), new Object[0]);
                }
            };
            getDrawable(task);
        }
        if (sizeVirtualCurrencyIconUrls != null && sizeVirtualCurrencyIconUrls.containsKey("large")) {
            AssetsManagerSetBitmapTask task2 = new AssetsManagerSetBitmapTask(sizeVirtualCurrencyIconUrls.get("large"), context) { // from class: com.bee7.sdk.common.assets.AssetsManager.2
                @Override // com.bee7.sdk.common.assets.AssetsManagerSetBitmapTask
                public void bitmapLoadedPost(Bitmap bitmap) {
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "getCachedVcIconUrl: " + AssetsManager.getInstance().getCachedBitmapUrl(getContext(), (URL) sizeVirtualCurrencyIconUrls.get("large")), new Object[0]);
                }
            };
            getDrawable(task2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class IconUrlSize implements NonObfuscatable {
        private static final /* synthetic */ IconUrlSize[] $VALUES = null;
        public static final IconUrlSize LARGE = null;
        public static final IconUrlSize SMALL = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/assets/AssetsManager$IconUrlSize;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/assets/AssetsManager$IconUrlSize;-><clinit>()V");
            safedk_AssetsManager$IconUrlSize_clinit_1b3d85757f9cca24ce73adc3ef55bbfb();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/assets/AssetsManager$IconUrlSize;-><clinit>()V");
        }

        private IconUrlSize(String str, int i) {
            super(str, i);
        }

        public static IconUrlSize valueOf(String name) {
            return (IconUrlSize) Enum.valueOf(IconUrlSize.class, name);
        }

        public static IconUrlSize[] values() {
            return (IconUrlSize[]) $VALUES.clone();
        }

        static void safedk_AssetsManager$IconUrlSize_clinit_1b3d85757f9cca24ce73adc3ef55bbfb() {
            SMALL = new IconUrlSize("SMALL", 0);
            LARGE = new IconUrlSize("LARGE", 1);
            $VALUES = new IconUrlSize[]{SMALL, LARGE};
        }
    }

    private AssetsManager() {
    }

    public static AssetsManager getInstance() {
        if (instance == null) {
            instance = new AssetsManager();
        }
        return instance;
    }

    private String md5(String s) {
        try {
            return Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.MD5, s);
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] download(URL thumbLink) {
        Bee7HttpClient httpClient = new Bee7HttpClient();
        try {
            Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(thumbLink.toString());
            Bee7HttpClient.HttpResponse response = httpClient.execute(request);
            if (response != null && response.getStatusCode() == 200) {
                return response.getByteArray();
            }
            return null;
        } catch (Exception e) {
            try {
                com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to download url {0}", thumbLink.toString());
                return null;
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.error(TAG, e2, "Failed to download url {0}", thumbLink.toString());
                return null;
            }
        }
    }

    public Bitmap makeBitmap(byte[] ba, Context context, int density) throws Throwable {
        Bitmap bm;
        if (ba == null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Cached bitmap not provided for makeBitmap", new Object[0]);
            return null;
        }
        ByteArrayInputStream is = null;
        try {
            try {
                ByteArrayInputStream is2 = new ByteArrayInputStream(ba);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPurgeable = true;
                    options.inInputShareable = true;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    options.inDither = true;
                    Bitmap bm2 = BitmapFactory.decodeStream(is2, null, options);
                    float r = context.getResources().getDisplayMetrics().densityDpi / density;
                    bm = Bitmap.createScaledBitmap(bm2, (int) (bm2.getWidth() * r), (int) (bm2.getHeight() * r), true);
                    if (is2 != null) {
                        try {
                            is2.close();
                        } catch (IOException e) {
                        }
                    }
                } catch (Exception e2) {
                    ex = e2;
                    is = is2;
                    com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to make bitmap", new Object[0]);
                    if (is != null) {
                        try {
                            is.close();
                        } catch (IOException e3) {
                        }
                    }
                    bm = null;
                } catch (Throwable th) {
                    th = th;
                    is = is2;
                    if (is != null) {
                        try {
                            is.close();
                        } catch (IOException e4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            ex = e5;
        }
        return bm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap makeEndCreativeBitmap(byte[] data, int targetWidth, int targetHeight, Context context) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(data, 0, data.length, options);
        int imageHeight = options.outHeight;
        int imageWidth = options.outWidth;
        if (targetWidth != 0 || targetHeight != 0) {
            options.inSampleSize = Math.max(imageWidth / targetWidth, imageHeight / targetHeight);
        }
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        return BitmapFactory.decodeByteArray(data, 0, data.length, options);
    }

    private synchronized Bitmap getDrawable(final AssetsManagerSetBitmapTask task) {
        Bitmap bm;
        URL thumbLink = task.getIconURL();
        byte[] data = getCachedBitmap(task.getContext(), task.getIconURL());
        if (data != null) {
            try {
                bm = makeBitmap(data, task.getContext(), task.getSourceImageDPI().getDensity());
                if (bm == null) {
                    deleteFromDisk(thumbLink);
                    com.bee7.sdk.common.util.Logger.debug(TAG, "Adding download icon: {0}", task.getIconURL());
                    Bee7ThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.3
                        @Override // java.lang.Runnable
                        public void run() {
                            URL thumbLink2 = task.getIconURL();
                            com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading task started: {0}", task.getIconURL());
                            byte[] data2 = AssetsManager.this.getCachedBitmap(task.getContext(), task.getIconURL());
                            if (data2 == null) {
                                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading icon: {0}", task.getIconURL());
                                AssetsManager.this.cacheBitmap(thumbLink2);
                                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Done downloading icon: {0}", task.getIconURL());
                                data2 = AssetsManager.this.getCachedBitmap(task.getContext(), task.getIconURL());
                                if (data2 == null) {
                                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Can't get icon {0}", task.getIconURL());
                                    try {
                                        URL defaultDrawableUrl = new URL(AssetsManager.DEFAULT_DRAWABLE_ICON_URL_120);
                                        byte[] defaultDataIcon = AssetsManager.this.getCachedBitmap(task.getContext(), defaultDrawableUrl);
                                        if (defaultDataIcon == null) {
                                            com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading icon: {0}", defaultDrawableUrl);
                                            AssetsManager.this.cacheBitmap(defaultDrawableUrl);
                                            com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Done downloading icon: {0}", defaultDrawableUrl);
                                            defaultDataIcon = AssetsManager.this.getCachedBitmap(task.getContext(), defaultDrawableUrl);
                                            if (defaultDataIcon == null) {
                                            }
                                        } else {
                                            com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Already downloaded: {0}", defaultDrawableUrl);
                                        }
                                        AssetsManager.this.makeAndApplyBitmap(defaultDataIcon, task, defaultDrawableUrl);
                                        return;
                                    } catch (MalformedURLException e) {
                                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, e, "DEFAULT_DRAWABLE_ICON_URL = " + AssetsManager.DEFAULT_DRAWABLE_ICON_URL_120, new Object[0]);
                                        return;
                                    }
                                }
                            } else {
                                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Already downloaded: {0}", task.getIconURL());
                            }
                            AssetsManager.this.makeAndApplyBitmap(data2, task, thumbLink2);
                        }
                    }));
                    bm = null;
                }
            } catch (OutOfMemoryError e) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to get bitmap {0}", task.getIconURL());
            } catch (Throwable e2) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e2, "Failed to get bitmap {0}", task.getIconURL());
                deleteFromDisk(thumbLink);
            }
        } else {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Adding download icon: {0}", task.getIconURL());
            Bee7ThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.3
                @Override // java.lang.Runnable
                public void run() {
                    URL thumbLink2 = task.getIconURL();
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading task started: {0}", task.getIconURL());
                    byte[] data2 = AssetsManager.this.getCachedBitmap(task.getContext(), task.getIconURL());
                    if (data2 == null) {
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading icon: {0}", task.getIconURL());
                        AssetsManager.this.cacheBitmap(thumbLink2);
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Done downloading icon: {0}", task.getIconURL());
                        data2 = AssetsManager.this.getCachedBitmap(task.getContext(), task.getIconURL());
                        if (data2 == null) {
                            com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Can't get icon {0}", task.getIconURL());
                            try {
                                URL defaultDrawableUrl = new URL(AssetsManager.DEFAULT_DRAWABLE_ICON_URL_120);
                                byte[] defaultDataIcon = AssetsManager.this.getCachedBitmap(task.getContext(), defaultDrawableUrl);
                                if (defaultDataIcon == null) {
                                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading icon: {0}", defaultDrawableUrl);
                                    AssetsManager.this.cacheBitmap(defaultDrawableUrl);
                                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Done downloading icon: {0}", defaultDrawableUrl);
                                    defaultDataIcon = AssetsManager.this.getCachedBitmap(task.getContext(), defaultDrawableUrl);
                                    if (defaultDataIcon == null) {
                                    }
                                } else {
                                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Already downloaded: {0}", defaultDrawableUrl);
                                }
                                AssetsManager.this.makeAndApplyBitmap(defaultDataIcon, task, defaultDrawableUrl);
                                return;
                            } catch (MalformedURLException e3) {
                                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, e3, "DEFAULT_DRAWABLE_ICON_URL = " + AssetsManager.DEFAULT_DRAWABLE_ICON_URL_120, new Object[0]);
                                return;
                            }
                        }
                    } else {
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Already downloaded: {0}", task.getIconURL());
                    }
                    AssetsManager.this.makeAndApplyBitmap(data2, task, thumbLink2);
                }
            }));
            bm = null;
        }
        return bm;
    }

    private Bitmap getEndScreenDrawable(final AssetsManagerSetBitmapTask task, final int videoViewWidth, final int videoViewHeight, final float scale, final int radius) {
        Bee7ThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.4
            @Override // java.lang.Runnable
            public void run() {
                URL creativeURL = task.getIconURL();
                byte[] data = AssetsManager.this.getCachedBitmap(task.getContext(), task.getIconURL());
                if (data != null) {
                    try {
                        Bitmap bm = AssetsManager.this.makeEndCreativeBitmap(data, videoViewWidth, videoViewHeight, task.getContext());
                        if (bm == null) {
                            AssetsManager.this.deleteFromDisk(creativeURL);
                        } else {
                            final Bitmap bm2 = BlurBuilder.fastblur(bm, scale, radius);
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    task.bitmapLoadedPost(bm2);
                                }
                            });
                            return;
                        }
                    } catch (OutOfMemoryError e) {
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, e, "Failed to get bitmap {0}", task.getIconURL());
                    } catch (Throwable e2) {
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, e2, "Failed to get bitmap {0}", task.getIconURL());
                        AssetsManager.this.deleteFromDisk(creativeURL);
                    }
                }
                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Adding download creative: {0}", creativeURL);
                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading task started: {0}", creativeURL);
                byte[] data2 = AssetsManager.this.getCachedBitmap(task.getContext(), creativeURL);
                if (data2 == null) {
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Downloading creative: {0}", creativeURL);
                    data2 = AssetsManager.this.download(creativeURL);
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Done downloading creative: {0}", creativeURL);
                    if (data2 != null) {
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Caching creative: {0}", creativeURL);
                        AssetsManager.this.storeToDisk(data2, creativeURL);
                    } else {
                        return;
                    }
                } else {
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Already downloaded: {0}", task.getIconURL());
                }
                Bitmap bitmap = AssetsManager.this.makeEndCreativeBitmap(data2, videoViewWidth, videoViewHeight, task.getContext());
                com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Done scaling creative: {0}", creativeURL);
                try {
                    if (bitmap == null) {
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Can't make bitmap icon {0}", task.getIconURL());
                        AssetsManager.this.deleteFromDisk(creativeURL);
                    } else {
                        final Bitmap bm3 = BlurBuilder.fastblur(bitmap, scale, radius);
                        com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Applying icon: {0}", task.getIconURL());
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                task.bitmapLoadedPost(bm3);
                            }
                        });
                    }
                } catch (OutOfMemoryError e3) {
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, e3, "Failed to make bitmap {0}", task.getIconURL());
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Got null for {0}", task.getIconURL());
                } catch (Throwable e4) {
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, e4, "Failed to make bitmap {0}", task.getIconURL());
                    AssetsManager.this.deleteFromDisk(creativeURL);
                    com.bee7.sdk.common.util.Logger.debug(AssetsManager.TAG, "Got null for {0}", task.getIconURL());
                }
            }
        }));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeAndApplyBitmap(byte[] data, final AssetsManagerSetBitmapTask task, URL thumbLink) {
        try {
            final Bitmap bm = makeBitmap(data, task.getContext(), task.getSourceImageDPI().getDensity());
            if (bm == null) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Can't make bitmap icon {0}", task.getIconURL());
                deleteFromDisk(thumbLink);
            } else {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Applying icon: {0}", task.getIconURL());
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.5
                    @Override // java.lang.Runnable
                    public void run() {
                        task.bitmapLoadedPost(bm);
                    }
                });
            }
        } catch (OutOfMemoryError e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to make bitmap {0}", task.getIconURL());
            com.bee7.sdk.common.util.Logger.debug(TAG, "Got null for {0}", task.getIconURL());
        } catch (Throwable e2) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e2, "Failed to make bitmap {0}", task.getIconURL());
            deleteFromDisk(thumbLink);
            com.bee7.sdk.common.util.Logger.debug(TAG, "Got null for {0}", task.getIconURL());
        }
    }

    public synchronized byte[] getCachedBitmap(Context context, URL thumbLink) {
        byte[] fromDisk;
        if (this.cacheDir == null) {
            this.cacheDir = new File(context.getCacheDir(), CACHE_LOCAL_DIR);
            if (!Bee7FilesBridge.fileExists(this.cacheDir)) {
                Bee7FilesBridge.fileMkdirs(this.cacheDir);
            }
        }
        if (thumbLink == null) {
            fromDisk = null;
        } else {
            File thumbFile = new File(this.cacheDir, md5(thumbLink.toString()));
            fromDisk = readFromDisk(thumbFile);
        }
        return fromDisk;
    }

    public String getCachedBitmapUrl(Context context, URL url) {
        if (this.cacheDir == null) {
            this.cacheDir = new File(context.getCacheDir(), CACHE_LOCAL_DIR);
            if (!Bee7FilesBridge.fileExists(this.cacheDir)) {
                Bee7FilesBridge.fileMkdirs(this.cacheDir);
            }
        }
        if (url == null) {
            return null;
        }
        File thumbFile = new File(this.cacheDir, md5(url.toString()));
        return thumbFile.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cacheBitmap(URL thumbLink) {
        synchronized (this.currDownloads) {
            while (this.currDownloads.contains(thumbLink)) {
                try {
                    this.currDownloads.wait();
                } catch (InterruptedException e) {
                }
            }
            this.currDownloads.add(thumbLink);
        }
        try {
            if (haveCachedBitmap(thumbLink)) {
                synchronized (this.currDownloads) {
                    this.currDownloads.remove(thumbLink);
                    this.currDownloads.notifyAll();
                }
                return;
            }
            byte[] data = download(thumbLink);
            if (data != null) {
                storeToDisk(data, thumbLink);
            }
            synchronized (this.currDownloads) {
                this.currDownloads.remove(thumbLink);
                this.currDownloads.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this.currDownloads) {
                this.currDownloads.remove(thumbLink);
                this.currDownloads.notifyAll();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void storeToDisk(byte[] ba, URL thumbLink) {
        if (isCacheValid()) {
            File thumbFile = new File(this.cacheDir, md5(thumbLink.toString()));
            try {
                OutputStream os = new BufferedOutputStream(Bee7FilesBridge.fileOutputStreamCtor(thumbFile));
                try {
                    try {
                        os.write(ba);
                        os.close();
                    } catch (Exception e) {
                        com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to store {0}", thumbFile.toString());
                        os.close();
                    }
                } catch (Throwable th) {
                    os.close();
                    throw th;
                }
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e2, "Failed to store {0}", thumbFile.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void deleteFromDisk(URL thumbLink) {
        File thumbFile = new File(this.cacheDir, md5(thumbLink.toString()));
        Bee7FilesBridge.fileDelete(thumbFile);
    }

    private synchronized boolean haveCachedBitmap(URL thumbLink) {
        File thumbFile;
        thumbFile = new File(this.cacheDir, md5(thumbLink.toString()));
        return Bee7FilesBridge.fileExists(thumbFile);
    }

    private synchronized byte[] readFromDisk(File thumbFile) {
        byte[] ba;
        if (Bee7FilesBridge.fileExists(thumbFile)) {
            ba = null;
            try {
                InputStream is = new BufferedInputStream(Bee7FilesBridge.fileInputStreamCtor(thumbFile));
                try {
                    ba = new byte[(int) Bee7FilesBridge.fileLength(thumbFile)];
                    int offset = 0;
                    int count = ba.length;
                    while (count != 0) {
                        int read = is.read(ba, offset, count);
                        if (read == -1) {
                            break;
                        }
                        offset += read;
                        count -= read;
                    }
                } catch (Exception e) {
                    com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to read file {0}", thumbFile.toString());
                } finally {
                    is.close();
                }
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e2, "Failed to read file {0}", thumbFile.toString());
            }
        } else {
            ba = null;
        }
        return ba;
    }

    private boolean isCacheValid() {
        return this.cacheDir != null && Bee7FilesBridge.fileExists(this.cacheDir) && this.cacheDir.isDirectory();
    }

    public void runBlurryEndScreenTask(final AssetsManagerSetBitmapTask task, int videoViewWidth, int videoViewHeight, float scale, int radius) {
        final Bitmap bitmap = getEndScreenDrawable(task, videoViewWidth, videoViewHeight, scale, radius);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.sdk.common.assets.AssetsManager.6
            @Override // java.lang.Runnable
            public void run() {
                task.bitmapLoadedPost(bitmap);
            }
        });
    }
}
