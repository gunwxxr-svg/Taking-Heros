package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.util.Printer;
import com.avocarrot.sdk.base.InFeedCapacity;
import com.avocarrot.sdk.mediation.ResponseStatus;
import com.avocarrot.sdk.mediation.StandaloneVisibilityChecker;
import com.avocarrot.sdk.nativead.listeners.NativeAdCallback;
import com.avocarrot.sdk.nativead.mediation.PhasedLoadable;
import com.avocarrot.sdk.utils.ConnectionPolicy;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class StreamAdSource implements NativeAdCallback, PhasedLoadable.Listener {

    @NonNull
    private static final EntityComparator COMPARATOR = null;
    private static final HashMap<String, StreamAdSource> INSTANCES = null;

    @NonNull
    private final NativeAdCallbacks adCallbacks;

    @NonNull
    private final String adUnitId;
    private boolean dynamicTemplate;

    @VisibleForTesting
    @NonNull
    List<Entity> entries;

    @NonNull
    private final Handler handler;

    @NonNull
    private final LinkedList<WeakReference<Listener>> listenerRefs;

    @NonNull
    private final Runnable loadAdRunnable;

    @VisibleForTesting
    @NonNull
    private final Deque<NativeAdImpl> loadingNativeAds;

    @Nullable
    private NativeAdConfig nativeAdConfig;

    @VisibleForTesting
    @NonNull
    Settings settings;

    @VisibleForTesting
    private int threadCount;

    @VisibleForTesting
    @Nullable
    WeakReference<Context> weekContext;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Listener {
        void onAdsAvailable();
    }

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/StreamAdSource;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/StreamAdSource;-><clinit>()V");
            safedk_StreamAdSource_clinit_5de57a4efdc87af4e0d68c930958d76b();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/StreamAdSource;-><clinit>()V");
        }
    }

    static void safedk_StreamAdSource_clinit_5de57a4efdc87af4e0d68c930958d76b() {
        INSTANCES = new HashMap<>();
        COMPARATOR = new EntityComparator();
    }

    @UiThread
    private StreamAdSource(@NonNull String adUnitId) {
        this(adUnitId, new Settings.Builder().build(), new ArrayDeque(), new Handler());
    }

    @UiThread
    @VisibleForTesting
    StreamAdSource(@NonNull String adUnitId, @NonNull Settings settings, @NonNull Deque<NativeAdImpl> loadingNativeAds, @NonNull Handler handler) {
        this.adCallbacks = new NativeAdCallbacks();
        this.listenerRefs = new LinkedList<>();
        this.handler = handler;
        this.adUnitId = adUnitId;
        this.entries = new ArrayList(settings.capacity.max);
        this.settings = settings;
        this.loadingNativeAds = loadingNativeAds;
        this.loadAdRunnable = new Runnable() { // from class: com.avocarrot.sdk.nativead.StreamAdSource.1
            @Override // java.lang.Runnable
            public void run() {
                StreamAdSource.this.performLoadAd();
            }
        };
    }

    @NonNull
    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static synchronized StreamAdSource getInstance(@NonNull Context context, @NonNull String adUnitId) {
        StreamAdSource streamAdSource;
        streamAdSource = INSTANCES.get(adUnitId);
        if (streamAdSource == null) {
            streamAdSource = new StreamAdSource(adUnitId);
            INSTANCES.put(adUnitId, streamAdSource);
        }
        streamAdSource.setContext(context);
        return streamAdSource;
    }

    @Keep
    @NonNull
    static synchronized StreamAdSource removeInstance(@NonNull String adUnitId) {
        return INSTANCES.remove(adUnitId);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
    public synchronized void onAdLoaded(@NonNull NativeAd ad) {
        NativeAdImpl loadingNativeAd = findLoadingAd((NativeAdImpl) ad);
        if (loadingNativeAd != null) {
            if (loadingNativeAd.isReady()) {
                if (!this.entries.isEmpty()) {
                    Entity entity = (Entity) Collections.max(this.entries, COMPARATOR);
                    if (entity.impressionRecorded || entity.isTtlExpired()) {
                        entity.nativeAd.isCached = false;
                        this.entries.remove(entity);
                    }
                }
                loadingNativeAd.isCached = true;
                this.entries.add(new Entity(loadingNativeAd, this.settings.ttlMillis));
            } else {
                loadingNativeAd.destroy();
            }
            this.loadingNativeAds.remove(loadingNativeAd);
            tryLoadAd();
            if (this.entries.size() >= this.settings.capacity.min) {
                notifyAdsAvailable();
            }
            this.adCallbacks.onAdLoaded(ad);
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
    public synchronized void onAdFailed(@NonNull NativeAd ad, @NonNull ResponseStatus responseStatus) {
        NativeAdImpl loadingNativeAd = findLoadingAd((NativeAdImpl) ad);
        if (loadingNativeAd != null) {
            loadingNativeAd.onActivityDestroyed();
            this.loadingNativeAds.remove(loadingNativeAd);
            this.adCallbacks.onAdFailed(ad, responseStatus);
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
    public synchronized void onAdOpened(@NonNull NativeAd ad) {
        NativeAdImpl nativeAd = (NativeAdImpl) ad;
        for (Entity entry : this.entries) {
            if (nativeAd.id.equals(entry.nativeAd.id)) {
                entry.impressionRecorded = true;
                tryLoadAd();
                break;
            }
        }
        this.adCallbacks.onAdOpened(ad);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
    public synchronized void onAdClicked(@NonNull NativeAd ad) {
        NativeAdImpl nativeAd = (NativeAdImpl) ad;
        for (Entity entry : this.entries) {
            if (nativeAd.id.equals(entry.nativeAd.id) && !entry.impressionRecorded) {
                onAdOpened(ad);
                break;
            }
        }
        this.adCallbacks.onAdClicked(ad);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
    public synchronized void onAdClosed(@NonNull NativeAd ad) {
        this.adCallbacks.onAdClosed(ad);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
    public synchronized void onAdCompleted(@NonNull NativeAd ad) {
        this.adCallbacks.onAdCompleted(ad);
    }

    @VisibleForTesting
    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    synchronized void setContext(@NonNull Context context) {
        this.weekContext = new WeakReference<>(context);
        this.threadCount = ConnectionPolicy.adjustCount(context, this.settings.capacity.max);
    }

    void clear() {
        if (this.weekContext != null) {
            this.weekContext.clear();
        }
        for (Entity entity : this.entries) {
            entity.nativeAd.onActivityDestroyed();
        }
    }

    public synchronized void loadAd(@Nullable NativeAdCallback callback, @Nullable Listener listener) {
        this.listenerRefs.add(new WeakReference<>(listener));
        this.adCallbacks.add(callback);
        if (!this.entries.isEmpty()) {
            notifyAdsAvailable();
        }
        tryLoadAd();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public synchronized void setSettings(@Nullable Long ttlMillis, @Nullable InFeedCapacity capacity) {
        this.settings = new Settings.Builder().setTtlMillis(ttlMillis).setInFeedCapacity(capacity).build();
        Context context = this.weekContext == null ? null : this.weekContext.get();
        if (context != null) {
            this.threadCount = ConnectionPolicy.adjustCount(context, this.settings.capacity.max);
        }
    }

    @Nullable
    public synchronized NativeAdImpl dequeueAd() {
        Entity entity;
        NativeAdImpl nativeAdImpl = null;
        synchronized (this) {
            tryLoadAd();
            if (!this.entries.isEmpty() && (entity = this.entries.remove(0)) != null && !entity.isTtlExpired()) {
                entity.hitCount++;
                this.entries.add(entity);
                nativeAdImpl = entity.nativeAd;
            }
        }
        return nativeAdImpl;
    }

    private void tryLoadAd() {
        this.handler.post(this.loadAdRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void performLoadAd() {
        synchronized (this) {
            Context context = this.weekContext != null ? this.weekContext.get() : null;
            if (context != null && this.loadingNativeAds.isEmpty()) {
                int required = this.settings.capacity.max - this.entries.size();
                if (required <= 0) {
                    int count = 0;
                    for (Entity entity : this.entries) {
                        if (entity.impressionRecorded || entity.isTtlExpired()) {
                            count++;
                        }
                    }
                    required = count;
                }
                int availableCount = this.threadCount - this.loadingNativeAds.size();
                if (required > availableCount) {
                    required = availableCount;
                }
                if (required > 0) {
                    for (int i = 0; i < required; i++) {
                        NativeAdImpl loadingNativeAd = new NativeAdImpl(context.getApplicationContext(), this.adUnitId, null, null, new StandaloneVisibilityChecker(), this, this.nativeAdConfig, this.dynamicTemplate);
                        loadingNativeAd.setCallback(this);
                        if (this.loadingNativeAds.add(loadingNativeAd)) {
                            loadingNativeAd.loadMediation();
                        }
                    }
                }
            }
        }
    }

    public synchronized void setDynamicTemplate(boolean dynamicTemplate) {
        this.dynamicTemplate = dynamicTemplate;
    }

    public synchronized void setNativeAdConfig(@Nullable NativeAdConfig nativeAdConfig) {
        this.nativeAdConfig = nativeAdConfig;
    }

    public synchronized boolean hasAd(@NonNull NativeAdImpl nativeAd) {
        boolean z;
        for (Entity entity : this.entries) {
            if (nativeAd.id.equals(entity.nativeAd.id)) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Nullable
    private NativeAdImpl findLoadingAd(@NonNull NativeAdImpl nativeAd) {
        for (NativeAdImpl loadingNativeAd : this.loadingNativeAds) {
            if (nativeAd.id.equals(loadingNativeAd.id)) {
                return loadingNativeAd;
            }
        }
        return null;
    }

    private synchronized void notifyAdsAvailable() {
        for (WeakReference<Listener> listenerRef : this.listenerRefs) {
            Listener listener = listenerRef.get();
            if (listener != null) {
                listener.onAdsAvailable();
            }
        }
    }

    public void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "StreamAdSource (adUnitId:" + this.adUnitId + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
        pw.println(prefix + "  loadingNativeAds:");
        for (NativeAdImpl nativeAd : this.loadingNativeAds) {
            nativeAd.dump(pw, prefix + "    ");
        }
        pw.println(prefix + "  entries:");
        for (Entity entity : this.entries) {
            entity.nativeAd.dump(pw, prefix + "    ");
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable.Listener
    public synchronized void onResourcesLoaded(@NonNull PhasedLoadable loadable) {
        if (!loadable.isVideoAllowed()) {
            loadable.completeLoading();
        } else if (getAvailableVideosCount(loadable) < this.settings.capacity.maxVideo) {
            loadable.checkVideoAvailable(this);
        } else {
            loadable.setVideoAvailable(false);
            loadable.completeLoading();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable.Listener
    public synchronized void onVideoChecked(boolean available, @NonNull PhasedLoadable loadable) {
        boolean z;
        if (!available) {
            z = false;
            loadable.setVideoAvailable(z);
            loadable.completeLoading();
        } else {
            if (getAvailableVideosCount(loadable) < this.settings.capacity.maxVideo) {
                z = true;
            } else {
                z = false;
            }
            loadable.setVideoAvailable(z);
            loadable.completeLoading();
        }
        throw th;
    }

    private synchronized int getAvailableVideosCount(@NonNull PhasedLoadable phasedLoadable) {
        int cachedVideos;
        PhasedLoadable loadable;
        cachedVideos = 0;
        for (Entity entity : this.entries) {
            if (!entity.impressionRecorded && (entity.nativeAd.adapter instanceof PhasedLoadable) && (loadable = (PhasedLoadable) entity.nativeAd.adapter) != phasedLoadable && loadable.isVideoAvailable()) {
                cachedVideos++;
            }
        }
        return cachedVideos;
    }

    private static class NativeAdCallbacks implements NativeAdCallback {

        @NonNull
        private final LinkedList<WeakReference<NativeAdCallback>> list;

        private NativeAdCallbacks() {
            this.list = new LinkedList<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void add(@Nullable NativeAdCallback callback) {
            this.list.add(new WeakReference<>(callback));
        }

        @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
        public synchronized void onAdLoaded(@NonNull NativeAd ad) {
            for (WeakReference<NativeAdCallback> listenerRef : this.list) {
                NativeAdCallback listener = listenerRef.get();
                if (listener != null) {
                    listener.onAdLoaded(ad);
                }
            }
        }

        @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
        public synchronized void onAdFailed(@NonNull NativeAd ad, @NonNull ResponseStatus responseStatus) {
            for (WeakReference<NativeAdCallback> listenerRef : this.list) {
                NativeAdCallback listener = listenerRef.get();
                if (listener != null) {
                    listener.onAdFailed(ad, responseStatus);
                }
            }
        }

        @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
        public synchronized void onAdOpened(@NonNull NativeAd ad) {
            for (WeakReference<NativeAdCallback> listenerRef : this.list) {
                NativeAdCallback listener = listenerRef.get();
                if (listener != null) {
                    listener.onAdOpened(ad);
                }
            }
        }

        @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
        public synchronized void onAdClicked(@NonNull NativeAd ad) {
            for (WeakReference<NativeAdCallback> listenerRef : this.list) {
                NativeAdCallback listener = listenerRef.get();
                if (listener != null) {
                    listener.onAdClicked(ad);
                }
            }
        }

        @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
        public synchronized void onAdClosed(@NonNull NativeAd ad) {
            for (WeakReference<NativeAdCallback> listenerRef : this.list) {
                NativeAdCallback listener = listenerRef.get();
                if (listener != null) {
                    listener.onAdClosed(ad);
                }
            }
        }

        @Override // com.avocarrot.sdk.nativead.listeners.NativeAdCallback
        public synchronized void onAdCompleted(@NonNull NativeAd ad) {
            for (WeakReference<NativeAdCallback> listenerRef : this.list) {
                NativeAdCallback listener = listenerRef.get();
                if (listener != null) {
                    listener.onAdCompleted(ad);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @VisibleForTesting
    static class Entity {
        int hitCount;
        boolean impressionRecorded;

        @NonNull
        final NativeAdImpl nativeAd;
        long ttlExpiresAtMillis;

        Entity(@NonNull NativeAdImpl nativeAd, long ttlMillis) {
            this(nativeAd, false, 0, ttlMillis);
        }

        Entity(@NonNull NativeAdImpl nativeAd, boolean impressionRecorded, int hitCount, long ttlMillis) {
            this.nativeAd = nativeAd;
            this.impressionRecorded = impressionRecorded;
            this.hitCount = hitCount;
            this.ttlExpiresAtMillis = SystemClock.elapsedRealtime() + ttlMillis;
        }

        boolean isTtlExpired() {
            return this.ttlExpiresAtMillis <= SystemClock.elapsedRealtime();
        }
    }

    static class EntityComparator implements Comparator<Entity> {
        EntityComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Entity lhsEntity, Entity rhsEntity) {
            if (lhsEntity.impressionRecorded && !rhsEntity.impressionRecorded) {
                return 1;
            }
            if (!lhsEntity.impressionRecorded && rhsEntity.impressionRecorded) {
                return -1;
            }
            if (lhsEntity.isTtlExpired() && !rhsEntity.isTtlExpired()) {
                return 1;
            }
            if ((lhsEntity.isTtlExpired() || !rhsEntity.isTtlExpired()) && lhsEntity.hitCount >= rhsEntity.hitCount) {
                return lhsEntity.hitCount <= rhsEntity.hitCount ? 0 : 1;
            }
            return -1;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static final class Settings {

        @NonNull
        final Capacity capacity;
        final long ttlMillis;

        private Settings(@NonNull Capacity capacity, long ttlMillis) {
            this.capacity = capacity;
            this.ttlMillis = ttlMillis;
        }

        /* JADX INFO: loaded from: classes3.dex */
        static class Builder {
            static final long DEFAULT_TTL_MILLIS = 1800000;

            @Nullable
            private Capacity.Builder capacity;

            @Nullable
            private Long ttlMillis;

            Builder() {
            }

            @NonNull
            Builder setInFeedCapacity(@Nullable InFeedCapacity inFeedCapacity) {
                this.capacity = inFeedCapacity == null ? null : new Capacity.Builder(inFeedCapacity);
                return this;
            }

            @NonNull
            Builder setTtlMillis(@Nullable Long ttlMillis) {
                this.ttlMillis = ttlMillis;
                return this;
            }

            @NonNull
            public Settings build() {
                if (this.capacity == null) {
                    this.capacity = new Capacity.Builder();
                }
                if (this.ttlMillis == null) {
                    this.ttlMillis = 1800000L;
                }
                return new Settings(this.capacity.build(), this.ttlMillis.longValue());
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @VisibleForTesting
        static final class Capacity {
            final int max;
            final int maxVideo;
            final int min;

            private Capacity(int min, int max, int maxVideo) {
                this.min = min;
                this.max = max;
                this.maxVideo = maxVideo;
            }

            @VisibleForTesting
            static class Builder {
                static final int DEFAULT_MAX = 3;
                static final int DEFAULT_MAX_VIDEO = 2;
                static final int DEFAULT_MIN = 1;

                @Nullable
                private Integer max;

                @Nullable
                private Integer maxVideo;

                @Nullable
                private Integer min;

                Builder() {
                }

                Builder(@NonNull InFeedCapacity capacity) {
                    this.min = capacity.min;
                    this.max = capacity.max;
                    this.maxVideo = capacity.maxVideo;
                }

                @NonNull
                public Capacity build() {
                    if (this.min == null) {
                        this.min = 1;
                    }
                    if (this.max == null) {
                        this.max = 3;
                    }
                    if (this.maxVideo == null) {
                        this.maxVideo = 2;
                    }
                    return new Capacity(this.min.intValue(), this.max.intValue(), this.maxVideo.intValue());
                }
            }
        }
    }
}
