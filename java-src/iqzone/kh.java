package iqzone;

import android.content.Context;
import android.net.Uri;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.squareup.okhttp.Cache;
import com.squareup.okhttp.CacheControl;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: OkHttpDownloader.java */
/* JADX INFO: loaded from: classes4.dex */
public class kh implements jx {
    private final OkHttpClient a;

    private static OkHttpClient a() {
        OkHttpClient client = new OkHttpClient();
        client.setConnectTimeout(MTGInterstitialActivity.WEB_LOAD_TIME, TimeUnit.MILLISECONDS);
        client.setReadTimeout(20000L, TimeUnit.MILLISECONDS);
        client.setWriteTimeout(20000L, TimeUnit.MILLISECONDS);
        return client;
    }

    public kh(Context context) {
        this(kt.b(context));
    }

    public kh(File cacheDir) {
        this(cacheDir, kt.a(cacheDir));
    }

    public kh(File cacheDir, long maxSize) {
        this(a());
        try {
            this.a.setCache(new Cache(cacheDir, maxSize));
        } catch (IOException e) {
        }
    }

    public kh(OkHttpClient client) {
        this.a = client;
    }

    @Override // iqzone.jx
    public jx.a a(Uri uri, int networkPolicy) throws IOException {
        CacheControl cacheControl = null;
        if (networkPolicy != 0) {
            if (kf.c(networkPolicy)) {
                cacheControl = CacheControl.FORCE_CACHE;
            } else {
                CacheControl.Builder builder = new CacheControl.Builder();
                if (!kf.a(networkPolicy)) {
                    builder.noCache();
                }
                if (!kf.b(networkPolicy)) {
                    builder.noStore();
                }
                cacheControl = builder.build();
            }
        }
        Request.Builder builder2 = new Request.Builder().url(uri.toString());
        if (cacheControl != null) {
            builder2.cacheControl(cacheControl);
        }
        Response response = (Response) IQzoneNetworkBridge.okhttpCallExecute(this.a.newCall(builder2.build()));
        int responseCode = response.code();
        if (responseCode >= 300) {
            response.body().close();
            throw new jx.b(responseCode + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + response.message(), networkPolicy, responseCode);
        }
        boolean fromCache = response.cacheResponse() != null;
        ResponseBody responseBody = response.body();
        return new jx.a(responseBody.byteStream(), fromCache, responseBody.contentLength());
    }
}
