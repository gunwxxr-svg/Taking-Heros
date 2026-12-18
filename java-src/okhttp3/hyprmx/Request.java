package okhttp3.hyprmx;

import com.mopub.volley.toolbox.HttpClientStack;
import com.smaato.soma.bannerutilities.constant.Values;
import java.net.URL;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.http.HttpMethod;

/* JADX INFO: loaded from: classes.dex */
public final class Request {
    final HttpUrl a;
    final String b;
    final Headers c;

    @Nullable
    final RequestBody d;
    final Object e;
    private volatile CacheControl f;

    Request(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c.build();
        this.d = builder.d;
        this.e = builder.e != null ? builder.e : this;
    }

    public final HttpUrl url() {
        return this.a;
    }

    public final String method() {
        return this.b;
    }

    public final Headers headers() {
        return this.c;
    }

    public final String header(String name) {
        return this.c.get(name);
    }

    public final List<String> headers(String name) {
        return this.c.values(name);
    }

    @Nullable
    public final RequestBody body() {
        return this.d;
    }

    public final Object tag() {
        return this.e;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.f;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.parse(this.c);
        this.f = cacheControl2;
        return cacheControl2;
    }

    public final boolean isHttps() {
        return this.a.isHttps();
    }

    public final String toString() {
        return "Request{method=" + this.b + ", url=" + this.a + ", tag=" + (this.e != this ? this.e : null) + '}';
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {
        HttpUrl a;
        String b;
        Headers.Builder c;
        RequestBody d;
        Object e;

        public Builder() {
            this.b = Values.GET;
            this.c = new Headers.Builder();
        }

        Builder(Request request) {
            this.a = request.a;
            this.b = request.b;
            this.d = request.d;
            this.e = request.e;
            this.c = request.c.newBuilder();
        }

        public Builder url(HttpUrl url) {
            if (url == null) {
                throw new NullPointerException("url == null");
            }
            this.a = url;
            return this;
        }

        public Builder url(String url) {
            if (url == null) {
                throw new NullPointerException("url == null");
            }
            if (url.regionMatches(true, 0, "ws:", 0, 3)) {
                url = "http:" + url.substring(3);
            } else if (url.regionMatches(true, 0, "wss:", 0, 4)) {
                url = "https:" + url.substring(4);
            }
            HttpUrl httpUrl = HttpUrl.parse(url);
            if (httpUrl == null) {
                throw new IllegalArgumentException("unexpected url: " + url);
            }
            return url(httpUrl);
        }

        public Builder url(URL url) {
            if (url == null) {
                throw new NullPointerException("url == null");
            }
            HttpUrl httpUrl = HttpUrl.get(url);
            if (httpUrl == null) {
                throw new IllegalArgumentException("unexpected url: " + url);
            }
            return url(httpUrl);
        }

        public Builder header(String name, String value) {
            this.c.set(name, value);
            return this;
        }

        public Builder addHeader(String name, String value) {
            this.c.add(name, value);
            return this;
        }

        public Builder removeHeader(String name) {
            this.c.removeAll(name);
            return this;
        }

        public Builder headers(Headers headers) {
            this.c = headers.newBuilder();
            return this;
        }

        public Builder cacheControl(CacheControl cacheControl) {
            String string = cacheControl.toString();
            return string.isEmpty() ? removeHeader("Cache-Control") : header("Cache-Control", string);
        }

        public Builder get() {
            return method(Values.GET, null);
        }

        public Builder head() {
            return method("HEAD", null);
        }

        public Builder post(RequestBody body) {
            return method(Values.POST, body);
        }

        public Builder delete(@Nullable RequestBody body) {
            return method("DELETE", body);
        }

        public Builder delete() {
            return delete(Util.EMPTY_REQUEST);
        }

        public Builder put(RequestBody body) {
            return method("PUT", body);
        }

        public Builder patch(RequestBody body) {
            return method(HttpClientStack.HttpPatch.METHOD_NAME, body);
        }

        public Builder method(String method, @Nullable RequestBody body) {
            if (method == null) {
                throw new NullPointerException("method == null");
            }
            if (method.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (body != null && !HttpMethod.permitsRequestBody(method)) {
                throw new IllegalArgumentException("method " + method + " must not have a request body.");
            }
            if (body == null && HttpMethod.requiresRequestBody(method)) {
                throw new IllegalArgumentException("method " + method + " must have a request body.");
            }
            this.b = method;
            this.d = body;
            return this;
        }

        public Builder tag(Object tag) {
            this.e = tag;
            return this;
        }

        public Request build() {
            if (this.a == null) {
                throw new IllegalStateException("url == null");
            }
            return new Request(this);
        }
    }
}
