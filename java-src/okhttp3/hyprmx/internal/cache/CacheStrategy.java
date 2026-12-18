package okhttp3.hyprmx.internal.cache;

import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.internal.c;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.hyprmx.CacheControl;
import okhttp3.hyprmx.Headers;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.http.HttpDate;
import okhttp3.hyprmx.internal.http.HttpHeaders;

/* JADX INFO: loaded from: classes.dex */
public final class CacheStrategy {

    @Nullable
    public final Response cacheResponse;

    @Nullable
    public final Request networkRequest;

    CacheStrategy(Request networkRequest, Response cacheResponse) {
        this.networkRequest = networkRequest;
        this.cacheResponse = cacheResponse;
    }

    public static boolean isCacheable(Response response, Request request) {
        switch (response.code()) {
            case 200:
            case 203:
            case AppLovinErrorCodes.NO_FILL /* 204 */:
            case c.a /* 300 */:
            case 301:
            case 308:
            case 404:
            case IronSourceConstants.BANNER_AD_OPENED /* 405 */:
            case 410:
            case IronSourceConstants.BANNER_PLACEMENT_CAPPED /* 414 */:
            case IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE /* 501 */:
                break;
            case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
            case 307:
                if (response.header("Expires") == null && response.cacheControl().maxAgeSeconds() == -1 && !response.cacheControl().isPublic() && !response.cacheControl().isPrivate()) {
                    return false;
                }
                break;
            default:
                return false;
        }
        return (response.cacheControl().noStore() || request.cacheControl().noStore()) ? false : true;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Factory {
        final long a;
        final Request b;
        final Response c;
        private Date d;
        private String e;
        private Date f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public Factory(long nowMillis, Request request, Response cacheResponse) {
            this.l = -1;
            this.a = nowMillis;
            this.b = request;
            this.c = cacheResponse;
            if (cacheResponse != null) {
                this.i = cacheResponse.sentRequestAtMillis();
                this.j = cacheResponse.receivedResponseAtMillis();
                Headers headers = cacheResponse.headers();
                int size = headers.size();
                for (int i = 0; i < size; i++) {
                    String strName = headers.name(i);
                    String strValue = headers.value(i);
                    if ("Date".equalsIgnoreCase(strName)) {
                        this.d = HttpDate.parse(strValue);
                        this.e = strValue;
                    } else if ("Expires".equalsIgnoreCase(strName)) {
                        this.h = HttpDate.parse(strValue);
                    } else if ("Last-Modified".equalsIgnoreCase(strName)) {
                        this.f = HttpDate.parse(strValue);
                        this.g = strValue;
                    } else if ("ETag".equalsIgnoreCase(strName)) {
                        this.k = strValue;
                    } else if ("Age".equalsIgnoreCase(strName)) {
                        this.l = HttpHeaders.parseSeconds(strValue, -1);
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0071  */
        public CacheStrategy get() {
            CacheStrategy cacheStrategy;
            long jMax;
            long time;
            long time2;
            long time3;
            String str;
            String str2;
            if (this.c == null) {
                cacheStrategy = new CacheStrategy(this.b, null);
            } else if ((this.b.isHttps() && this.c.handshake() == null) || !CacheStrategy.isCacheable(this.c, this.b)) {
                cacheStrategy = new CacheStrategy(this.b, null);
            } else {
                CacheControl cacheControl = this.b.cacheControl();
                if (!cacheControl.noCache()) {
                    Request request = this.b;
                    if ((request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) ? false : true) {
                        cacheStrategy = new CacheStrategy(this.b, null);
                    } else {
                        CacheControl cacheControl2 = this.c.cacheControl();
                        if (cacheControl2.immutable()) {
                            cacheStrategy = new CacheStrategy(null, this.c);
                        } else {
                            if (this.d != null) {
                                jMax = Math.max(0L, this.j - this.d.getTime());
                            } else {
                                jMax = 0;
                            }
                            if (this.l != -1) {
                                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(this.l));
                            }
                            long j = jMax + (this.j - this.i) + (this.a - this.j);
                            CacheControl cacheControl3 = this.c.cacheControl();
                            if (cacheControl3.maxAgeSeconds() != -1) {
                                time = TimeUnit.SECONDS.toMillis(cacheControl3.maxAgeSeconds());
                            } else if (this.h != null) {
                                if (this.d != null) {
                                    time3 = this.d.getTime();
                                } else {
                                    time3 = this.j;
                                }
                                time = this.h.getTime() - time3;
                                if (time <= 0) {
                                    time = 0;
                                }
                            } else if (this.f != null && this.c.request().url().query() == null) {
                                if (this.d != null) {
                                    time2 = this.d.getTime();
                                } else {
                                    time2 = this.i;
                                }
                                long time4 = time2 - this.f.getTime();
                                time = time4 > 0 ? time4 / 10 : 0L;
                            } else {
                                time = 0;
                            }
                            if (cacheControl.maxAgeSeconds() != -1) {
                                time = Math.min(time, TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds()));
                            }
                            long millis = 0;
                            if (cacheControl.minFreshSeconds() != -1) {
                                millis = TimeUnit.SECONDS.toMillis(cacheControl.minFreshSeconds());
                            }
                            long millis2 = 0;
                            if (!cacheControl2.mustRevalidate() && cacheControl.maxStaleSeconds() != -1) {
                                millis2 = TimeUnit.SECONDS.toMillis(cacheControl.maxStaleSeconds());
                            }
                            if (!cacheControl2.noCache() && j + millis < millis2 + time) {
                                Response.Builder builderNewBuilder = this.c.newBuilder();
                                if (millis + j >= time) {
                                    builderNewBuilder.addHeader("Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (j > GridManager.GRID_CHECK_INTERVAL_MILLIS) {
                                    if (this.c.cacheControl().maxAgeSeconds() == -1 && this.h == null) {
                                        builderNewBuilder.addHeader("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                    }
                                }
                                cacheStrategy = new CacheStrategy(null, builderNewBuilder.build());
                            } else {
                                if (this.k != null) {
                                    str = "If-None-Match";
                                    str2 = this.k;
                                } else if (this.f != null) {
                                    str = "If-Modified-Since";
                                    str2 = this.g;
                                } else if (this.d != null) {
                                    str = "If-Modified-Since";
                                    str2 = this.e;
                                } else {
                                    cacheStrategy = new CacheStrategy(this.b, null);
                                }
                                Headers.Builder builderNewBuilder2 = this.b.headers().newBuilder();
                                Internal.instance.addLenient(builderNewBuilder2, str, str2);
                                cacheStrategy = new CacheStrategy(this.b.newBuilder().headers(builderNewBuilder2.build()).build(), this.c);
                            }
                        }
                    }
                } else {
                    cacheStrategy = new CacheStrategy(this.b, null);
                }
            }
            if (cacheStrategy.networkRequest != null && this.b.cacheControl().onlyIfCached()) {
                return new CacheStrategy(null, null);
            }
            return cacheStrategy;
        }
    }
}
