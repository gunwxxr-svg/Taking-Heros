package com.google.android.bee7.repackaged.exoplayer.util;

import android.os.Handler;
import android.os.Looper;
import com.google.android.bee7.repackaged.exoplayer.upstream.Loader;
import com.google.android.bee7.repackaged.exoplayer.upstream.UriDataSource;
import com.google.android.bee7.repackaged.exoplayer.upstream.UriLoadable;
import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public class ManifestFetcher<T> implements Loader.Callback {
    private UriLoadable<T> currentLoadable;
    private int enabledCount;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private IOException loadException;
    private int loadExceptionCount;
    private long loadExceptionTimestamp;
    private Loader loader;
    private volatile T manifest;
    private volatile long manifestLoadTimestamp;
    volatile String manifestUrl;
    private final UriLoadable.Parser<T> parser;
    private final UriDataSource uriDataSource;

    /* JADX INFO: loaded from: classes3.dex */
    public interface EventListener {
        void onManifestError(IOException iOException);

        void onManifestRefreshStarted();

        void onManifestRefreshed();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface ManifestCallback<T> {
        void onSingleManifest(T t);

        void onSingleManifestError(IOException iOException);
    }

    public ManifestFetcher(String manifestUrl, UriDataSource uriDataSource, UriLoadable.Parser<T> parser) {
        this(manifestUrl, uriDataSource, parser, null, null);
    }

    public ManifestFetcher(String manifestUrl, UriDataSource uriDataSource, UriLoadable.Parser<T> parser, Handler eventHandler, EventListener eventListener) {
        this.parser = parser;
        this.manifestUrl = manifestUrl;
        this.uriDataSource = uriDataSource;
        this.eventHandler = eventHandler;
        this.eventListener = eventListener;
    }

    public void singleLoad(Looper callbackLooper, ManifestCallback<T> callback) {
        ManifestFetcher<T>.SingleFetchHelper fetchHelper = new SingleFetchHelper(new UriLoadable(this.manifestUrl, this.uriDataSource, this.parser), callbackLooper, callback);
        fetchHelper.startLoading();
    }

    public T getManifest() {
        return this.manifest;
    }

    public IOException getError() {
        if (this.loadExceptionCount <= 1) {
            return null;
        }
        return this.loadException;
    }

    public void enable() {
        int i = this.enabledCount;
        this.enabledCount = i + 1;
        if (i == 0) {
            this.loadExceptionCount = 0;
            this.loadException = null;
        }
    }

    public void disable() {
        int i = this.enabledCount - 1;
        this.enabledCount = i;
        if (i == 0 && this.loader != null) {
            this.loader.release();
            this.loader = null;
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadCompleted(Loader.Loadable loadable) {
        if (this.currentLoadable == loadable) {
            this.manifest = this.currentLoadable.getResult();
            this.manifestLoadTimestamp = android.os.SystemClock.elapsedRealtime();
            this.loadExceptionCount = 0;
            this.loadException = null;
            notifyManifestRefreshed();
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadCanceled(Loader.Loadable loadable) {
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadError(Loader.Loadable loadable, IOException exception) {
        if (this.currentLoadable == loadable) {
            this.loadExceptionCount++;
            this.loadExceptionTimestamp = android.os.SystemClock.elapsedRealtime();
            this.loadException = new IOException(exception);
            notifyManifestError(this.loadException);
        }
    }

    void onSingleFetchCompleted(T result) {
        this.manifest = result;
        this.manifestLoadTimestamp = android.os.SystemClock.elapsedRealtime();
    }

    private void notifyManifestRefreshed() {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.util.ManifestFetcher.1
                @Override // java.lang.Runnable
                public void run() {
                    ManifestFetcher.this.eventListener.onManifestRefreshed();
                }
            });
        }
    }

    private void notifyManifestError(final IOException e) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.util.ManifestFetcher.2
                @Override // java.lang.Runnable
                public void run() {
                    ManifestFetcher.this.eventListener.onManifestError(e);
                }
            });
        }
    }

    private class SingleFetchHelper implements Loader.Callback {
        private final Looper callbackLooper;
        private final UriLoadable<T> singleUseLoadable;
        private final Loader singleUseLoader = new Loader("manifestLoader:single");
        private final ManifestCallback<T> wrappedCallback;

        public SingleFetchHelper(UriLoadable<T> singleUseLoadable, Looper callbackLooper, ManifestCallback<T> wrappedCallback) {
            this.singleUseLoadable = singleUseLoadable;
            this.callbackLooper = callbackLooper;
            this.wrappedCallback = wrappedCallback;
        }

        public void startLoading() {
            this.singleUseLoader.startLoading(this.callbackLooper, this.singleUseLoadable, this);
        }

        @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
        public void onLoadCompleted(Loader.Loadable loadable) {
            try {
                T result = this.singleUseLoadable.getResult();
                ManifestFetcher.this.onSingleFetchCompleted(result);
                this.wrappedCallback.onSingleManifest(result);
            } finally {
                releaseLoader();
            }
        }

        @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
        public void onLoadCanceled(Loader.Loadable loadable) {
            try {
                IOException exception = new IOException("Load cancelled", new CancellationException());
                this.wrappedCallback.onSingleManifestError(exception);
            } finally {
                releaseLoader();
            }
        }

        @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
        public void onLoadError(Loader.Loadable loadable, IOException exception) {
            try {
                this.wrappedCallback.onSingleManifestError(exception);
            } finally {
                releaseLoader();
            }
        }

        private void releaseLoader() {
            this.singleUseLoader.release();
        }
    }
}
