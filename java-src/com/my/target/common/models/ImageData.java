package com.my.target.common.models;

import android.graphics.Bitmap;
import android.os.Build;
import android.support.annotation.AnyThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.LruCache;
import com.my.target.ag;
import com.my.target.g;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageData extends ag<Bitmap> {
    private static final int DEFAULT_CACHE_SIZE = 31457280;
    private static final int MIN_CACHE_SIZE = 5242880;

    @NonNull
    private static volatile LruCache<ImageData, Bitmap> memcache;
    private volatile boolean useCache;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/common/models/ImageData;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/common/models/ImageData;-><clinit>()V");
            safedk_ImageData_clinit_e84452ed6f970f1d93ec61495ac2c920();
            startTimeStats.stopMeasure("Lcom/my/target/common/models/ImageData;-><clinit>()V");
        }
    }

    static void safedk_ImageData_clinit_e84452ed6f970f1d93ec61495ac2c920() {
        memcache = new BitmapCache(DEFAULT_CACHE_SIZE);
    }

    @AnyThread
    public static void setCacheSize(int sizeInBytes) {
        if (sizeInBytes < MIN_CACHE_SIZE) {
            g.a("setting cache size ignored: size should be >=5242880");
        } else if (Build.VERSION.SDK_INT >= 21) {
            memcache.resize(sizeInBytes);
        } else {
            memcache = new BitmapCache(sizeInBytes);
        }
    }

    @NonNull
    public static ImageData newImageData(@NonNull String url) {
        return new ImageData(url);
    }

    @NonNull
    public static ImageData newImageData(@NonNull String url, int width, int height) {
        return new ImageData(url, width, height);
    }

    public boolean isUseCache() {
        return this.useCache;
    }

    @Nullable
    public Bitmap getBitmap() {
        return getData();
    }

    public void setBitmap(@Nullable Bitmap bitmap) {
        setData(bitmap);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.my.target.ag
    @Nullable
    public Bitmap getData() {
        return this.useCache ? memcache.get(this) : (Bitmap) super.getData();
    }

    @Override // com.my.target.ag
    public void setData(@Nullable Bitmap data) {
        if (this.useCache) {
            if (data == null) {
                memcache.remove(this);
                return;
            } else {
                memcache.put(this, data);
                return;
            }
        }
        super.setData(data);
    }

    private ImageData(@NonNull String url) {
        super(url);
    }

    private ImageData(@NonNull String url, int width, int height) {
        super(url);
        this.width = width;
        this.height = height;
    }

    public void useCache(boolean use) {
        if (use != this.useCache) {
            this.useCache = use;
            if (use) {
                Bitmap bitmap = (Bitmap) super.getData();
                if (bitmap != null) {
                    super.setData((Object) null);
                    memcache.put(this, bitmap);
                    return;
                }
                return;
            }
            super.setData(memcache.remove(this));
        }
    }

    @NonNull
    public String toString() {
        return "ImageData{url='" + this.url + "', width=" + this.width + ", height=" + this.height + ", bitmap=" + getData() + '}';
    }

    private static class BitmapCache extends LruCache<ImageData, Bitmap> {
        public BitmapCache(int maxSize) {
            super(maxSize);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(ImageData key, Bitmap value) {
            return Build.VERSION.SDK_INT >= 19 ? value.getAllocationByteCount() : value.getByteCount();
        }
    }
}
