package okhttp3.hyprmx.internal.cache;

import java.io.IOException;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;

/* JADX INFO: loaded from: classes3.dex */
public interface InternalCache {
    Response get(Request request) throws IOException;

    CacheRequest put(Response response) throws IOException;

    void remove(Request request) throws IOException;

    void trackConditionalCacheHit();

    void trackResponse(CacheStrategy cacheStrategy);

    void update(Response response, Response response2);
}
