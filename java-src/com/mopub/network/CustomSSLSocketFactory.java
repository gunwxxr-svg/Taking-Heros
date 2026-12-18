package com.mopub.network;

import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Reflection;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class CustomSSLSocketFactory extends SSLSocketFactory {

    @Nullable
    private SSLSocketFactory mCertificateSocketFactory;

    private CustomSSLSocketFactory() {
    }

    @NonNull
    public static CustomSSLSocketFactory getDefault(int handshakeTimeoutMillis) {
        CustomSSLSocketFactory factory = new CustomSSLSocketFactory();
        factory.mCertificateSocketFactory = SSLCertificateSocketFactory.getDefault(handshakeTimeoutMillis, null);
        return factory;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        Socket socket = MoPubNetworkBridge.socketFactoryCreateSocket(this.mCertificateSocketFactory);
        enableTlsIfAvailable(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String host, int i) throws IOException {
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        Socket socket = MoPubNetworkBridge.socketFactoryCreateSocket(this.mCertificateSocketFactory, host, i);
        enableTlsIfAvailable(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String host, int port, InetAddress localhost, int localPort) throws IOException {
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        Socket socket = MoPubNetworkBridge.socketFactoryCreateSocket(this.mCertificateSocketFactory, host, port, localhost, localPort);
        enableTlsIfAvailable(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress address, int port) throws IOException {
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        Socket socket = MoPubNetworkBridge.socketFactoryCreateSocket(this.mCertificateSocketFactory, address, port);
        enableTlsIfAvailable(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress address, int port, InetAddress localhost, int localPort) throws IOException {
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        Socket socket = MoPubNetworkBridge.socketFactoryCreateSocket(this.mCertificateSocketFactory, address, port, localhost, localPort);
        enableTlsIfAvailable(socket);
        return socket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.mCertificateSocketFactory == null ? new String[0] : this.mCertificateSocketFactory.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.mCertificateSocketFactory == null ? new String[0] : this.mCertificateSocketFactory.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socketParam, String host, int port, boolean autoClose) throws IOException {
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (autoClose && socketParam != null) {
                socketParam.close();
            }
            Socket socket = MoPubNetworkBridge.socketFactoryCreateSocket(this.mCertificateSocketFactory, InetAddressUtils.getInetAddressByName(host), port);
            enableTlsIfAvailable(socket);
            doManualServerNameIdentification(socket, host);
            return socket;
        }
        Socket socket2 = this.mCertificateSocketFactory.createSocket(socketParam, host, port, autoClose);
        enableTlsIfAvailable(socket2);
        return socket2;
    }

    private void doManualServerNameIdentification(@NonNull Socket socket, @Nullable String host) throws IOException {
        Preconditions.checkNotNull(socket);
        if (this.mCertificateSocketFactory == null) {
            throw new SocketException("SSLSocketFactory was null. Unable to create socket.");
        }
        if (socket instanceof SSLSocket) {
            SSLSocket sslSocket = (SSLSocket) socket;
            setHostnameOnSocket((SSLCertificateSocketFactory) this.mCertificateSocketFactory, sslSocket, host);
            verifyServerName(sslSocket, host);
        }
    }

    @VisibleForTesting
    static void setHostnameOnSocket(@NonNull SSLCertificateSocketFactory certificateSocketFactory, @NonNull SSLSocket sslSocket, @Nullable String host) {
        Preconditions.checkNotNull(certificateSocketFactory);
        Preconditions.checkNotNull(sslSocket);
        if (Build.VERSION.SDK_INT >= 17) {
            certificateSocketFactory.setHostname(sslSocket, host);
            return;
        }
        try {
            new Reflection.MethodBuilder(sslSocket, "setHostname").addParam(String.class, host).execute();
        } catch (Exception e) {
            MoPubLog.d("Unable to call setHostname() on the socket");
        }
    }

    @VisibleForTesting
    static void verifyServerName(@NonNull SSLSocket sslSocket, @Nullable String host) throws IOException {
        Preconditions.checkNotNull(sslSocket);
        sslSocket.startHandshake();
        HostnameVerifier hostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
        if (!hostnameVerifier.verify(host, sslSocket.getSession())) {
            throw new SSLHandshakeException("Server Name Identification failed.");
        }
    }

    private void enableTlsIfAvailable(@Nullable Socket socket) {
        if (socket instanceof SSLSocket) {
            SSLSocket sslSocket = (SSLSocket) socket;
            String[] supportedProtocols = sslSocket.getSupportedProtocols();
            sslSocket.setEnabledProtocols(supportedProtocols);
        }
    }

    @VisibleForTesting
    @Deprecated
    void setCertificateSocketFactory(@NonNull SSLSocketFactory sslSocketFactory) {
        this.mCertificateSocketFactory = sslSocketFactory;
    }
}
