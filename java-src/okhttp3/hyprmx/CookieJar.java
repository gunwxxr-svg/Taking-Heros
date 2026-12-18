package okhttp3.hyprmx;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface CookieJar {
    public static final CookieJar NO_COOKIES = new CookieJar() { // from class: okhttp3.hyprmx.CookieJar.1
        @Override // okhttp3.hyprmx.CookieJar
        public final void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
        }

        @Override // okhttp3.hyprmx.CookieJar
        public final List<Cookie> loadForRequest(HttpUrl url) {
            return Collections.emptyList();
        }
    };

    List<Cookie> loadForRequest(HttpUrl httpUrl);

    void saveFromResponse(HttpUrl httpUrl, List<Cookie> list);
}
