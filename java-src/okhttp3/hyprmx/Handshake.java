package okhttp3.hyprmx;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class Handshake {
    private final TlsVersion a;
    private final CipherSuite b;
    private final List<Certificate> c;
    private final List<Certificate> d;

    private Handshake(TlsVersion tlsVersion, CipherSuite cipherSuite, List<Certificate> peerCertificates, List<Certificate> localCertificates) {
        this.a = tlsVersion;
        this.b = cipherSuite;
        this.c = peerCertificates;
        this.d = localCertificates;
    }

    public static Handshake get(SSLSession session) {
        Certificate[] peerCertificates;
        List listEmptyList;
        List listEmptyList2;
        String cipherSuite = session.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        CipherSuite cipherSuiteForJavaName = CipherSuite.forJavaName(cipherSuite);
        String protocol = session.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        TlsVersion tlsVersionForJavaName = TlsVersion.forJavaName(protocol);
        try {
            peerCertificates = session.getPeerCertificates();
        } catch (SSLPeerUnverifiedException e) {
            peerCertificates = null;
        }
        if (peerCertificates != null) {
            listEmptyList = Util.immutableList(peerCertificates);
        } else {
            listEmptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = session.getLocalCertificates();
        if (localCertificates != null) {
            listEmptyList2 = Util.immutableList(localCertificates);
        } else {
            listEmptyList2 = Collections.emptyList();
        }
        return new Handshake(tlsVersionForJavaName, cipherSuiteForJavaName, listEmptyList, listEmptyList2);
    }

    public static Handshake get(TlsVersion tlsVersion, CipherSuite cipherSuite, List<Certificate> peerCertificates, List<Certificate> localCertificates) {
        if (tlsVersion == null) {
            throw new NullPointerException("tlsVersion == null");
        }
        if (cipherSuite == null) {
            throw new NullPointerException("cipherSuite == null");
        }
        return new Handshake(tlsVersion, cipherSuite, Util.immutableList(peerCertificates), Util.immutableList(localCertificates));
    }

    public final TlsVersion tlsVersion() {
        return this.a;
    }

    public final CipherSuite cipherSuite() {
        return this.b;
    }

    public final List<Certificate> peerCertificates() {
        return this.c;
    }

    @Nullable
    public final Principal peerPrincipal() {
        if (!this.c.isEmpty()) {
            return ((X509Certificate) this.c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public final List<Certificate> localCertificates() {
        return this.d;
    }

    @Nullable
    public final Principal localPrincipal() {
        if (!this.d.isEmpty()) {
            return ((X509Certificate) this.d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public final boolean equals(@Nullable Object other) {
        if (!(other instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake) other;
        return this.a.equals(handshake.a) && this.b.equals(handshake.b) && this.c.equals(handshake.c) && this.d.equals(handshake.d);
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }
}
