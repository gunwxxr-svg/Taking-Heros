package iqzone;

import android.graphics.Bitmap;
import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Downloader.java */
/* JADX INFO: loaded from: classes3.dex */
public interface jx {
    a a(Uri uri, int i) throws IOException;

    /* JADX INFO: compiled from: Downloader.java */
    public static class b extends IOException {
        final boolean a;
        final int b;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(String message, int networkPolicy, int responseCode) {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/jx$b;-><init>(Ljava/lang/String;II)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(message, networkPolicy, responseCode, startTimeStats);
            startTimeStats.stopMeasure("Liqzone/jx$b;-><init>(Ljava/lang/String;II)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private b(String p1, int p2, int p3, StartTimeStats p4) {
            super("SafeDK: SDK com.IQzone has been disabled");
            Logger.d("IQzone|SafeDK: Execution> Liqzone/jx$b;-><init>(Ljava/lang/String;II)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/jx$b;-><init>(Ljava/lang/String;II)V")) {
                return;
            }
            super(p1);
            this.a = kf.c(p2);
            this.b = p3;
        }
    }

    /* JADX INFO: compiled from: Downloader.java */
    /* JADX INFO: loaded from: classes.dex */
    public static class a {
        final InputStream a;
        final Bitmap b;
        final boolean c;
        final long d;

        public a(InputStream stream, boolean loadedFromCache, long contentLength) {
            if (stream == null) {
                throw new IllegalArgumentException("Stream may not be null.");
            }
            this.a = stream;
            this.b = null;
            this.c = loadedFromCache;
            this.d = contentLength;
        }

        public InputStream a() {
            return this.a;
        }

        @Deprecated
        public Bitmap b() {
            return this.b;
        }

        public long c() {
            return this.d;
        }
    }
}
