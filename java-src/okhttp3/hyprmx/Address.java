package okhttp3.hyprmx;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mopub.common.Constants;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class Address {
    final HttpUrl a;
    final Dns b;
    final SocketFactory c;
    final Authenticator d;
    final List<Protocol> e;
    final List<ConnectionSpec> f;
    final ProxySelector g;

    @Nullable
    final Proxy h;

    @Nullable
    final SSLSocketFactory i;

    @Nullable
    final HostnameVerifier j;

    @Nullable
    final CertificatePinner k;

    public Address(String uriHost, int uriPort, Dns dns, SocketFactory socketFactory, @Nullable SSLSocketFactory sslSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner certificatePinner, Authenticator proxyAuthenticator, @Nullable Proxy proxy, List<Protocol> protocols, List<ConnectionSpec> connectionSpecs, ProxySelector proxySelector) {
        this.a = new HttpUrl.Builder().scheme(sslSocketFactory != null ? "https" : Constants.HTTP).host(uriHost).port(uriPort).build();
        if (dns == null) {
            throw new NullPointerException("dns == null");
        }
        this.b = dns;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.c = socketFactory;
        if (proxyAuthenticator == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.d = proxyAuthenticator;
        if (protocols == null) {
            throw new NullPointerException("protocols == null");
        }
        this.e = Util.immutableList(protocols);
        if (connectionSpecs == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f = Util.immutableList(connectionSpecs);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.g = proxySelector;
        this.h = proxy;
        this.i = sslSocketFactory;
        this.j = hostnameVerifier;
        this.k = certificatePinner;
    }

    public final HttpUrl url() {
        return this.a;
    }

    public final Dns dns() {
        return this.b;
    }

    public final SocketFactory socketFactory() {
        return this.c;
    }

    public final Authenticator proxyAuthenticator() {
        return this.d;
    }

    public final List<Protocol> protocols() {
        return this.e;
    }

    public final List<ConnectionSpec> connectionSpecs() {
        return this.f;
    }

    public final ProxySelector proxySelector() {
        return this.g;
    }

    @Nullable
    public final Proxy proxy() {
        return this.h;
    }

    @Nullable
    public final SSLSocketFactory sslSocketFactory() {
        return this.i;
    }

    @Nullable
    public final HostnameVerifier hostnameVerifier() {
        return this.j;
    }

    @Nullable
    public final CertificatePinner certificatePinner() {
        return this.k;
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof Address) && this.a.equals(((Address) other).a) && a((Address) other);
    }

    public final int hashCode() {
        return (((this.j != null ? this.j.hashCode() : 0) + (((this.i != null ? this.i.hashCode() : 0) + (((this.h != null ? this.h.hashCode() : 0) + ((((((((((((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31)) * 31)) * 31)) * 31) + (this.k != null ? this.k.hashCode() : 0);
    }

    final boolean a(Address address) {
        return this.b.equals(address.b) && this.d.equals(address.d) && this.e.equals(address.e) && this.f.equals(address.f) && this.g.equals(address.g) && Util.equal(this.h, address.h) && Util.equal(this.i, address.i) && Util.equal(this.j, address.j) && Util.equal(this.k, address.k) && url().port() == address.url().port();
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder("Address{").append(this.a.host()).append(":").append(this.a.port());
        if (this.h != null) {
            sbAppend.append(", proxy=").append(this.h);
        } else {
            sbAppend.append(", proxySelector=").append(this.g);
        }
        sbAppend.append("}");
        return sbAppend.toString();
    }
}
