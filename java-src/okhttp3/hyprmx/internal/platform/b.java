package okhttp3.hyprmx.internal.platform;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes.dex */
final class b extends Platform {
    final Method a;
    final Method b;

    private b(Method method, Method method2) {
        this.a = method;
        this.b = method2;
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final void configureTlsExtensions(SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
        try {
            SSLParameters sSLParameters = sslSocket.getSSLParameters();
            List<String> listAlpnProtocolNames = alpnProtocolNames(protocols);
            this.a.invoke(sSLParameters, listAlpnProtocolNames.toArray(new String[listAlpnProtocolNames.size()]));
            sslSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw Util.assertionError("unable to set ssl parameters", e);
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final String getSelectedProtocol(SSLSocket socket) {
        try {
            String str = (String) this.b.invoke(socket, new Object[0]);
            if (str == null || str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw Util.assertionError("unable to get selected protocols", e);
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final X509TrustManager trustManager(SSLSocketFactory sslSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    public static b a() {
        try {
            return new b(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException e) {
            return null;
        }
    }
}
