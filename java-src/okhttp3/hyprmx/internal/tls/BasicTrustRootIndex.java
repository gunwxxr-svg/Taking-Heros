package okhttp3.hyprmx.internal.tls;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public final class BasicTrustRootIndex implements TrustRootIndex {
    private final Map<X500Principal, Set<X509Certificate>> a = new LinkedHashMap();

    public BasicTrustRootIndex(X509Certificate... caCerts) {
        for (X509Certificate x509Certificate : caCerts) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> linkedHashSet = this.a.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>(1);
                this.a.put(subjectX500Principal, linkedHashSet);
            }
            linkedHashSet.add(x509Certificate);
        }
    }

    @Override // okhttp3.hyprmx.internal.tls.TrustRootIndex
    public final X509Certificate findByIssuerAndSignature(X509Certificate cert) {
        Set<X509Certificate> set = this.a.get(cert.getIssuerX500Principal());
        if (set == null) {
            return null;
        }
        for (X509Certificate x509Certificate : set) {
            try {
                cert.verify(x509Certificate.getPublicKey());
                return x509Certificate;
            } catch (Exception e) {
            }
        }
        return null;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof BasicTrustRootIndex) && ((BasicTrustRootIndex) other).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
