package okhttp3.hyprmx.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import okhttp3.hyprmx.ConnectionSpec;
import okhttp3.hyprmx.internal.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectionSpecSelector {
    private final List<ConnectionSpec> a;
    private int b = 0;
    private boolean c;
    private boolean d;

    public ConnectionSpecSelector(List<ConnectionSpec> connectionSpecs) {
        this.a = connectionSpecs;
    }

    public final ConnectionSpec configureSecureSocket(SSLSocket sslSocket) throws IOException {
        ConnectionSpec connectionSpec;
        int i = this.b;
        int size = this.a.size();
        int i2 = i;
        while (true) {
            if (i2 >= size) {
                connectionSpec = null;
                break;
            }
            connectionSpec = this.a.get(i2);
            if (!connectionSpec.isCompatible(sslSocket)) {
                i2++;
            } else {
                this.b = i2 + 1;
                break;
            }
        }
        if (connectionSpec == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + this.a + ", supported protocols=" + Arrays.toString(sslSocket.getEnabledProtocols()));
        }
        this.c = a(sslSocket);
        Internal.instance.apply(connectionSpec, sslSocket, this.d);
        return connectionSpec;
    }

    public final boolean connectionFailed(IOException e) {
        this.d = true;
        if (!this.c || (e instanceof ProtocolException) || (e instanceof InterruptedIOException)) {
            return false;
        }
        if (((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return (e instanceof SSLHandshakeException) || (e instanceof SSLProtocolException);
    }

    private boolean a(SSLSocket sSLSocket) {
        int i = this.b;
        while (true) {
            int i2 = i;
            if (i2 < this.a.size()) {
                if (!this.a.get(i2).isCompatible(sSLSocket)) {
                    i = i2 + 1;
                } else {
                    return true;
                }
            } else {
                return false;
            }
        }
    }
}
