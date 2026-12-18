package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface Downloader {
    Response load(Uri uri, int i) throws IOException;

    void shutdown();

    /* JADX INFO: loaded from: classes.dex */
    public static class ResponseException extends IOException {
        final boolean localCacheOnly;
        final int responseCode;

        /* JADX WARN: Illegal instructions before constructor call */
        public ResponseException(String message, int networkPolicy, int responseCode) {
            Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/Downloader$ResponseException;-><init>(Ljava/lang/String;II)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(message, networkPolicy, responseCode, startTimeStats);
            startTimeStats.stopMeasure("Lcom/squareup/picasso/Downloader$ResponseException;-><init>(Ljava/lang/String;II)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ResponseException(String p1, int p2, int p3, StartTimeStats p4) {
            super("SafeDK: SDK com.squareup.picasso has been disabled");
            Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/Downloader$ResponseException;-><init>(Ljava/lang/String;II)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.squareup.picasso|Lcom/squareup/picasso/Downloader$ResponseException;-><init>(Ljava/lang/String;II)V")) {
                return;
            }
            super(p1);
            this.localCacheOnly = NetworkPolicy.isOfflineOnly(p2);
            this.responseCode = p3;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Response {
        final Bitmap bitmap;
        final boolean cached;
        final long contentLength;
        final InputStream stream;

        @Deprecated
        public Response(Bitmap bitmap, boolean loadedFromCache) {
            if (bitmap == null) {
                throw new IllegalArgumentException("Bitmap may not be null.");
            }
            this.stream = null;
            this.bitmap = bitmap;
            this.cached = loadedFromCache;
            this.contentLength = -1L;
        }

        @Deprecated
        public Response(InputStream stream, boolean loadedFromCache) {
            this(stream, loadedFromCache, -1L);
        }

        @Deprecated
        public Response(Bitmap bitmap, boolean loadedFromCache, long contentLength) {
            this(bitmap, loadedFromCache);
        }

        public Response(InputStream stream, boolean loadedFromCache, long contentLength) {
            if (stream == null) {
                throw new IllegalArgumentException("Stream may not be null.");
            }
            this.stream = stream;
            this.bitmap = null;
            this.cached = loadedFromCache;
            this.contentLength = contentLength;
        }

        public InputStream getInputStream() {
            return this.stream;
        }

        @Deprecated
        public Bitmap getBitmap() {
            return this.bitmap;
        }

        public long getContentLength() {
            return this.contentLength;
        }
    }
}
