package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.http.HttpHeaders;

/* JADX INFO: loaded from: classes.dex */
public final class CacheControl {
    public static final CacheControl FORCE_CACHE = null;
    public static final CacheControl FORCE_NETWORK = null;

    @Nullable
    String a;
    private final boolean b;
    private final boolean c;
    private final int d;
    private final int e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final int j;
    private final boolean k;
    private final boolean l;
    private final boolean m;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/CacheControl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/CacheControl;-><clinit>()V");
            safedk_CacheControl_clinit_d6d9fb184fe670bdb8629362938da267();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/CacheControl;-><clinit>()V");
        }
    }

    static void safedk_CacheControl_clinit_d6d9fb184fe670bdb8629362938da267() {
        FORCE_NETWORK = new Builder().noCache().build();
        FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();
    }

    private CacheControl(boolean noCache, boolean noStore, int maxAgeSeconds, int sMaxAgeSeconds, boolean isPrivate, boolean isPublic, boolean mustRevalidate, int maxStaleSeconds, int minFreshSeconds, boolean onlyIfCached, boolean noTransform, boolean immutable, @Nullable String headerValue) {
        this.b = noCache;
        this.c = noStore;
        this.d = maxAgeSeconds;
        this.e = sMaxAgeSeconds;
        this.f = isPrivate;
        this.g = isPublic;
        this.h = mustRevalidate;
        this.i = maxStaleSeconds;
        this.j = minFreshSeconds;
        this.k = onlyIfCached;
        this.l = noTransform;
        this.m = immutable;
        this.a = headerValue;
    }

    CacheControl(Builder builder) {
        this.b = builder.a;
        this.c = builder.b;
        this.d = builder.c;
        this.e = -1;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = builder.d;
        this.j = builder.e;
        this.k = builder.f;
        this.l = builder.g;
        this.m = builder.h;
    }

    public final boolean noCache() {
        return this.b;
    }

    public final boolean noStore() {
        return this.c;
    }

    public final int maxAgeSeconds() {
        return this.d;
    }

    public final int sMaxAgeSeconds() {
        return this.e;
    }

    public final boolean isPrivate() {
        return this.f;
    }

    public final boolean isPublic() {
        return this.g;
    }

    public final boolean mustRevalidate() {
        return this.h;
    }

    public final int maxStaleSeconds() {
        return this.i;
    }

    public final int minFreshSeconds() {
        return this.j;
    }

    public final boolean onlyIfCached() {
        return this.k;
    }

    public final boolean noTransform() {
        return this.l;
    }

    public final boolean immutable() {
        return this.m;
    }

    public static CacheControl parse(Headers headers) {
        boolean z;
        String strTrim;
        boolean z2 = false;
        boolean z3 = false;
        int seconds = -1;
        int seconds2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int seconds3 = -1;
        int seconds4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = true;
        String str = null;
        int size = headers.size();
        int i = 0;
        while (i < size) {
            String strName = headers.name(i);
            String strValue = headers.value(i);
            if (strName.equalsIgnoreCase("Cache-Control")) {
                if (str != null) {
                    z10 = false;
                } else {
                    str = strValue;
                }
            } else {
                if (strName.equalsIgnoreCase("Pragma")) {
                    z10 = false;
                } else {
                    z = z2;
                }
                i++;
                z2 = z;
            }
            int iSkipUntil = 0;
            z = z2;
            while (iSkipUntil < strValue.length()) {
                int iSkipUntil2 = HttpHeaders.skipUntil(strValue, iSkipUntil, "=,;");
                String strTrim2 = strValue.substring(iSkipUntil, iSkipUntil2).trim();
                if (iSkipUntil2 == strValue.length() || strValue.charAt(iSkipUntil2) == ',' || strValue.charAt(iSkipUntil2) == ';') {
                    iSkipUntil = iSkipUntil2 + 1;
                    strTrim = null;
                } else {
                    int iSkipWhitespace = HttpHeaders.skipWhitespace(strValue, iSkipUntil2 + 1);
                    if (iSkipWhitespace < strValue.length() && strValue.charAt(iSkipWhitespace) == '\"') {
                        int i2 = iSkipWhitespace + 1;
                        int iSkipUntil3 = HttpHeaders.skipUntil(strValue, i2, "\"");
                        strTrim = strValue.substring(i2, iSkipUntil3);
                        iSkipUntil = iSkipUntil3 + 1;
                    } else {
                        iSkipUntil = HttpHeaders.skipUntil(strValue, iSkipWhitespace, ",;");
                        strTrim = strValue.substring(iSkipWhitespace, iSkipUntil).trim();
                    }
                }
                if ("no-cache".equalsIgnoreCase(strTrim2)) {
                    z = true;
                } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                    seconds = HttpHeaders.parseSeconds(strTrim, -1);
                } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                    seconds2 = HttpHeaders.parseSeconds(strTrim, -1);
                } else if ("private".equalsIgnoreCase(strTrim2)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(strTrim2)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                    seconds3 = HttpHeaders.parseSeconds(strTrim, Integer.MAX_VALUE);
                } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                    seconds4 = HttpHeaders.parseSeconds(strTrim, -1);
                } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                    z9 = true;
                }
            }
            i++;
            z2 = z;
        }
        return new CacheControl(z2, z3, seconds, seconds2, z4, z5, z6, seconds3, seconds4, z7, z8, z9, !z10 ? null : str);
    }

    public final String toString() {
        String string = this.a;
        if (string == null) {
            StringBuilder sb = new StringBuilder();
            if (this.b) {
                sb.append("no-cache, ");
            }
            if (this.c) {
                sb.append("no-store, ");
            }
            if (this.d != -1) {
                sb.append("max-age=").append(this.d).append(", ");
            }
            if (this.e != -1) {
                sb.append("s-maxage=").append(this.e).append(", ");
            }
            if (this.f) {
                sb.append("private, ");
            }
            if (this.g) {
                sb.append("public, ");
            }
            if (this.h) {
                sb.append("must-revalidate, ");
            }
            if (this.i != -1) {
                sb.append("max-stale=").append(this.i).append(", ");
            }
            if (this.j != -1) {
                sb.append("min-fresh=").append(this.j).append(", ");
            }
            if (this.k) {
                sb.append("only-if-cached, ");
            }
            if (this.l) {
                sb.append("no-transform, ");
            }
            if (this.m) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                string = "";
            } else {
                sb.delete(sb.length() - 2, sb.length());
                string = sb.toString();
            }
            this.a = string;
        }
        return string;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {
        boolean a;
        boolean b;
        int c = -1;
        int d = -1;
        int e = -1;
        boolean f;
        boolean g;
        boolean h;

        public final Builder noCache() {
            this.a = true;
            return this;
        }

        public final Builder noStore() {
            this.b = true;
            return this;
        }

        public final Builder maxAge(int maxAge, TimeUnit timeUnit) {
            int i;
            if (maxAge < 0) {
                throw new IllegalArgumentException("maxAge < 0: " + maxAge);
            }
            long seconds = timeUnit.toSeconds(maxAge);
            if (seconds > 2147483647L) {
                i = Integer.MAX_VALUE;
            } else {
                i = (int) seconds;
            }
            this.c = i;
            return this;
        }

        public final Builder maxStale(int maxStale, TimeUnit timeUnit) {
            int i;
            if (maxStale < 0) {
                throw new IllegalArgumentException("maxStale < 0: " + maxStale);
            }
            long seconds = timeUnit.toSeconds(maxStale);
            if (seconds > 2147483647L) {
                i = Integer.MAX_VALUE;
            } else {
                i = (int) seconds;
            }
            this.d = i;
            return this;
        }

        public final Builder minFresh(int minFresh, TimeUnit timeUnit) {
            int i;
            if (minFresh < 0) {
                throw new IllegalArgumentException("minFresh < 0: " + minFresh);
            }
            long seconds = timeUnit.toSeconds(minFresh);
            if (seconds > 2147483647L) {
                i = Integer.MAX_VALUE;
            } else {
                i = (int) seconds;
            }
            this.e = i;
            return this;
        }

        public final Builder onlyIfCached() {
            this.f = true;
            return this;
        }

        public final Builder noTransform() {
            this.g = true;
            return this;
        }

        public final Builder immutable() {
            this.h = true;
            return this;
        }

        public final CacheControl build() {
            return new CacheControl(this);
        }
    }
}
