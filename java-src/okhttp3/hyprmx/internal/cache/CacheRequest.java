package okhttp3.hyprmx.internal.cache;

import java.io.IOException;
import okio.hyprmx.Sink;

/* JADX INFO: loaded from: classes4.dex */
public interface CacheRequest {
    void abort();

    Sink body() throws IOException;
}
