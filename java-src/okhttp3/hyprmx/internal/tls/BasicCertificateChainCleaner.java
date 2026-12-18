package okhttp3.hyprmx.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes2.dex */
public final class BasicCertificateChainCleaner extends CertificateChainCleaner {
    private final TrustRootIndex a;

    public BasicCertificateChainCleaner(TrustRootIndex trustRootIndex) {
        this.a = trustRootIndex;
    }

    @Override // okhttp3.hyprmx.internal.tls.CertificateChainCleaner
    public final List<Certificate> clean(List<Certificate> chain, String hostname) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        boolean z = false;
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        arrayList.add(arrayDeque.removeFirst());
        int i = 0;
        while (true) {
            boolean z2 = z;
            if (i < 9) {
                X509Certificate x509Certificate2 = (X509Certificate) arrayList.get(arrayList.size() - 1);
                X509Certificate x509CertificateFindByIssuerAndSignature = this.a.findByIssuerAndSignature(x509Certificate2);
                if (x509CertificateFindByIssuerAndSignature != null) {
                    if (arrayList.size() > 1 || !x509Certificate2.equals(x509CertificateFindByIssuerAndSignature)) {
                        arrayList.add(x509CertificateFindByIssuerAndSignature);
                    }
                    if (a(x509CertificateFindByIssuerAndSignature, x509CertificateFindByIssuerAndSignature)) {
                        return arrayList;
                    }
                    z = true;
                } else {
                    Iterator it = arrayDeque.iterator();
                    do {
                        if (it.hasNext()) {
                            x509Certificate = (X509Certificate) it.next();
                        } else {
                            if (z2) {
                                return arrayList;
                            }
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate2);
                        }
                    } while (!a(x509Certificate2, x509Certificate));
                    it.remove();
                    arrayList.add(x509Certificate);
                    z = z2;
                }
                i++;
            } else {
                throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
            }
        }
    }

    private static boolean a(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException e) {
            return false;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof BasicCertificateChainCleaner) && ((BasicCertificateChainCleaner) other).a.equals(this.a);
    }
}
