package okhttp3.hyprmx;

import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes3.dex */
public final class Challenge {
    private final String a;
    private final String b;
    private final Charset c;

    public Challenge(String scheme, String realm) {
        this(scheme, realm, Util.ISO_8859_1);
    }

    private Challenge(String scheme, String realm, Charset charset) {
        if (scheme == null) {
            throw new NullPointerException("scheme == null");
        }
        if (realm == null) {
            throw new NullPointerException("realm == null");
        }
        if (charset == null) {
            throw new NullPointerException("charset == null");
        }
        this.a = scheme;
        this.b = realm;
        this.c = charset;
    }

    public final Challenge withCharset(Charset charset) {
        return new Challenge(this.a, this.b, charset);
    }

    public final String scheme() {
        return this.a;
    }

    public final String realm() {
        return this.b;
    }

    public final Charset charset() {
        return this.c;
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof Challenge) && ((Challenge) other).a.equals(this.a) && ((Challenge) other).b.equals(this.b) && ((Challenge) other).c.equals(this.c);
    }

    public final int hashCode() {
        return ((((this.b.hashCode() + 899) * 31) + this.a.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return this.a + " realm=\"" + this.b + "\" charset=\"" + this.c + "\"";
    }
}
