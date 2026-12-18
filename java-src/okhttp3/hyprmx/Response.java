package okhttp3.hyprmx;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.c;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.http.HttpHeaders;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class Response implements Closeable {
    final Request a;
    final Protocol b;
    final int c;
    final String d;

    @Nullable
    final Handshake e;
    final Headers f;

    @Nullable
    final ResponseBody g;

    @Nullable
    final Response h;

    @Nullable
    final Response i;

    @Nullable
    final Response j;
    final long k;
    final long l;
    private volatile CacheControl m;

    public static void safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->clear()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->clear()V");
            p0.clear();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->clear()V");
        }
    }

    public static Buffer safedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->clone()Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->clone()Lokio/hyprmx/Buffer;");
        Buffer bufferClone = p0.clone();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->clone()Lokio/hyprmx/Buffer;");
        return bufferClone;
    }

    public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
        return buffer;
    }

    public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
        long size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
        return size;
    }

    public static void safedk_Buffer_write_459952ca9a03c441e464b8e3f88562ab(Buffer p0, Buffer p1, long p2) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
            p0.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
        }
    }

    public static Buffer safedk_BufferedSource_buffer_6c29597801b23c0bac97f94debf4678c(BufferedSource p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->buffer()Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->buffer()Lokio/hyprmx/Buffer;");
        Buffer buffer = p0.buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->buffer()Lokio/hyprmx/Buffer;");
        return buffer;
    }

    public static boolean safedk_BufferedSource_request_71d46599d2b8995908eeaf2d73395d02(BufferedSource p0, long p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->request(J)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->request(J)Z");
        boolean zRequest = p0.request(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->request(J)Z");
        return zRequest;
    }

    Response(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f.build();
        this.g = builder.g;
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
        this.k = builder.k;
        this.l = builder.l;
    }

    public final Request request() {
        return this.a;
    }

    public final Protocol protocol() {
        return this.b;
    }

    public final int code() {
        return this.c;
    }

    public final boolean isSuccessful() {
        return this.c >= 200 && this.c < 300;
    }

    public final String message() {
        return this.d;
    }

    public final Handshake handshake() {
        return this.e;
    }

    public final List<String> headers(String name) {
        return this.f.values(name);
    }

    @Nullable
    public final String header(String name) {
        return header(name, null);
    }

    @Nullable
    public final String header(String name, @Nullable String defaultValue) {
        String defaultValue2 = this.f.get(name);
        return defaultValue2 != null ? defaultValue2 : defaultValue;
    }

    public final Headers headers() {
        return this.f;
    }

    public final ResponseBody peekBody(long byteCount) throws IOException {
        Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740;
        BufferedSource bufferedSourceSource = this.g.source();
        safedk_BufferedSource_request_71d46599d2b8995908eeaf2d73395d02(bufferedSourceSource, byteCount);
        Buffer bufferSafedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961 = safedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961(safedk_BufferedSource_buffer_6c29597801b23c0bac97f94debf4678c(bufferedSourceSource));
        if (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961) > byteCount) {
            bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
            safedk_Buffer_write_459952ca9a03c441e464b8e3f88562ab(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, bufferSafedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961, byteCount);
            safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(bufferSafedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961);
        } else {
            bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = bufferSafedk_Buffer_clone_005208e5867c6ae8d9b6d7cb61f4f961;
        }
        return ResponseBody.create(this.g.contentType(), safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740), bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
    }

    @Nullable
    public final ResponseBody body() {
        return this.g;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final boolean isRedirect() {
        switch (this.c) {
            case c.a /* 300 */:
            case 301:
            case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
            case 303:
            case 307:
            case 308:
                return true;
            case 304:
            case IronSourceConstants.OFFERWALL_OPENED /* 305 */:
            case 306:
            default:
                return false;
        }
    }

    @Nullable
    public final Response networkResponse() {
        return this.h;
    }

    @Nullable
    public final Response cacheResponse() {
        return this.i;
    }

    @Nullable
    public final Response priorResponse() {
        return this.j;
    }

    public final List<Challenge> challenges() {
        String str;
        if (this.c == 401) {
            str = "WWW-Authenticate";
        } else if (this.c == 407) {
            str = "Proxy-Authenticate";
        } else {
            return Collections.emptyList();
        }
        return HttpHeaders.parseChallenges(headers(), str);
    }

    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.m;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.parse(this.f);
        this.m = cacheControl2;
        return cacheControl2;
    }

    public final long sentRequestAtMillis() {
        return this.k;
    }

    public final long receivedResponseAtMillis() {
        return this.l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        this.g.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.c + ", message=" + this.d + ", url=" + this.a.url() + '}';
    }

    public static class Builder {
        Request a;
        Protocol b;
        int c;
        String d;

        @Nullable
        Handshake e;
        Headers.Builder f;
        ResponseBody g;
        Response h;
        Response i;
        Response j;
        long k;
        long l;

        public Builder() {
            this.c = -1;
            this.f = new Headers.Builder();
        }

        Builder(Response response) {
            this.c = -1;
            this.a = response.a;
            this.b = response.b;
            this.c = response.c;
            this.d = response.d;
            this.e = response.e;
            this.f = response.f.newBuilder();
            this.g = response.g;
            this.h = response.h;
            this.i = response.i;
            this.j = response.j;
            this.k = response.k;
            this.l = response.l;
        }

        public Builder request(Request request) {
            this.a = request;
            return this;
        }

        public Builder protocol(Protocol protocol) {
            this.b = protocol;
            return this;
        }

        public Builder code(int code) {
            this.c = code;
            return this;
        }

        public Builder message(String message) {
            this.d = message;
            return this;
        }

        public Builder handshake(@Nullable Handshake handshake) {
            this.e = handshake;
            return this;
        }

        public Builder header(String name, String value) {
            this.f.set(name, value);
            return this;
        }

        public Builder addHeader(String name, String value) {
            this.f.add(name, value);
            return this;
        }

        public Builder removeHeader(String name) {
            this.f.removeAll(name);
            return this;
        }

        public Builder headers(Headers headers) {
            this.f = headers.newBuilder();
            return this;
        }

        public Builder body(@Nullable ResponseBody body) {
            this.g = body;
            return this;
        }

        public Builder networkResponse(@Nullable Response networkResponse) {
            if (networkResponse != null) {
                a("networkResponse", networkResponse);
            }
            this.h = networkResponse;
            return this;
        }

        public Builder cacheResponse(@Nullable Response cacheResponse) {
            if (cacheResponse != null) {
                a("cacheResponse", cacheResponse);
            }
            this.i = cacheResponse;
            return this;
        }

        private static void a(String str, Response response) {
            if (response.g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (response.h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (response.i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (response.j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        public Builder priorResponse(@Nullable Response priorResponse) {
            if (priorResponse == null || priorResponse.g == null) {
                this.j = priorResponse;
                return this;
            }
            throw new IllegalArgumentException("priorResponse.body != null");
        }

        public Builder sentRequestAtMillis(long sentRequestAtMillis) {
            this.k = sentRequestAtMillis;
            return this;
        }

        public Builder receivedResponseAtMillis(long receivedResponseAtMillis) {
            this.l = receivedResponseAtMillis;
            return this;
        }

        public Response build() {
            if (this.a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.c < 0) {
                throw new IllegalStateException("code < 0: " + this.c);
            }
            if (this.d == null) {
                throw new IllegalStateException("message == null");
            }
            return new Response(this);
        }
    }
}
