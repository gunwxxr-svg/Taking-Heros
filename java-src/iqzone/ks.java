package iqzone;

import android.content.Context;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import android.os.Build;
import com.outfit7.talkingtom.food.buy.FoodBuyState;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: UrlConnectionDownloader.java */
/* JADX INFO: loaded from: classes4.dex */
public class ks implements jx {
    static volatile Object a;
    private static final Object b = null;
    private static final ThreadLocal<StringBuilder> c = null;
    private final Context d;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ks;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ks;-><clinit>()V");
            safedk_ks_clinit_bcfa57a8442e229cbdd54882ca88654e();
            startTimeStats.stopMeasure("Liqzone/ks;-><clinit>()V");
        }
    }

    static void safedk_ks_clinit_bcfa57a8442e229cbdd54882ca88654e() {
        b = new Object();
        c = new ThreadLocal<StringBuilder>() { // from class: iqzone.ks.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public StringBuilder initialValue() {
                return new StringBuilder();
            }
        };
    }

    public ks(Context context) {
        this.d = context.getApplicationContext();
    }

    protected HttpURLConnection a(Uri path) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(new URL(path.toString()));
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(FoodBuyState.LOADING_CLIP_TIMEOUT);
        return connection;
    }

    @Override // iqzone.jx
    public jx.a a(Uri uri, int networkPolicy) throws IOException {
        String headerValue;
        if (Build.VERSION.SDK_INT >= 14) {
            a(this.d);
        }
        HttpURLConnection connection = a(uri);
        connection.setUseCaches(true);
        if (networkPolicy != 0) {
            if (kf.c(networkPolicy)) {
                headerValue = "only-if-cached,max-age=2147483647";
            } else {
                StringBuilder builder = c.get();
                builder.setLength(0);
                if (!kf.a(networkPolicy)) {
                    builder.append("no-cache");
                }
                if (!kf.b(networkPolicy)) {
                    if (builder.length() > 0) {
                        builder.append(',');
                    }
                    builder.append("no-store");
                }
                headerValue = builder.toString();
            }
            connection.setRequestProperty("Cache-Control", headerValue);
        }
        int responseCode = IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection);
        if (responseCode >= 300) {
            IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
            throw new jx.b(responseCode + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + IQzoneNetworkBridge.httpUrlConnectionGetResponseMessage(connection), networkPolicy, responseCode);
        }
        long contentLength = connection.getHeaderFieldInt("Content-Length", -1);
        boolean fromCache = kt.a(connection.getHeaderField("X-Android-Response-Source"));
        return new jx.a(IQzoneNetworkBridge.urlConnectionGetInputStream(connection), fromCache, contentLength);
    }

    private static void a(Context context) {
        if (a == null) {
            try {
                synchronized (b) {
                    try {
                        if (a == null) {
                            a = a.a(context);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IOException e) {
            }
        }
    }

    /* JADX INFO: compiled from: UrlConnectionDownloader.java */
    static class a {
        static Object a(Context context) throws IOException {
            File cacheDir = kt.b(context);
            HttpResponseCache cache = HttpResponseCache.getInstalled();
            if (cache == null) {
                long maxSize = kt.a(cacheDir);
                return HttpResponseCache.install(cacheDir, maxSize);
            }
            return cache;
        }
    }
}
