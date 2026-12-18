package okhttp3.hyprmx.internal.platform;

import android.util.Log;
import com.google.android.gms.games.GamesStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.tls.CertificateChainCleaner;
import okhttp3.hyprmx.internal.tls.TrustRootIndex;
import okio.hyprmx.Buffer;

/* JADX INFO: loaded from: classes.dex */
final class a extends Platform {
    private final Class<?> a;
    private final d<Socket> b;
    private final d<Socket> c;
    private final d<Socket> d;
    private final d<Socket> e;
    private final c f = c.a();

    public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
        return buffer;
    }

    public static byte[] safedk_Buffer_readByteArray_b8f07b8e92c5050d935395bbbbfc8d2a(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readByteArray()[B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readByteArray()[B");
        byte[] byteArray = p0.readByteArray();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readByteArray()[B");
        return byteArray;
    }

    public static Buffer safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(Buffer p0, int p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeByte(I)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeByte(I)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeByte(I)Lokio/hyprmx/Buffer;");
        return bufferWriteByte;
    }

    public static Buffer safedk_Buffer_writeUtf8_2f7661c5707939eee3fe519f27655b0f(Buffer p0, String p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/Buffer;");
        return bufferWriteUtf8;
    }

    private a(Class<?> cls, d<Socket> dVar, d<Socket> dVar2, d<Socket> dVar3, d<Socket> dVar4) {
        this.a = cls;
        this.b = dVar;
        this.c = dVar2;
        this.d = dVar3;
        this.e = dVar4;
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final void connectSocket(Socket socket, InetSocketAddress address, int connectTimeout) throws IOException {
        try {
            OkHttpNetworkBridge.socketConnect(socket, address, connectTimeout);
        } catch (AssertionError e) {
            if (!Util.isAndroidGetsocknameError(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (SecurityException e2) {
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e2);
            throw iOException;
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final X509TrustManager trustManager(SSLSocketFactory sslSocketFactory) {
        Object objA;
        Object objA2 = a(sslSocketFactory, this.a, "sslParameters");
        if (objA2 == null) {
            try {
                objA = a(sslSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sslSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException e) {
                return super.trustManager(sslSocketFactory);
            }
        } else {
            objA = objA2;
        }
        X509TrustManager x509TrustManager = (X509TrustManager) a(objA, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) a(objA, X509TrustManager.class, "trustManager");
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final void configureTlsExtensions(SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
        if (hostname != null) {
            this.b.a(sslSocket, true);
            this.c.a(sslSocket, hostname);
        }
        if (this.e != null && this.e.a(sslSocket)) {
            Object[] objArr = new Object[1];
            Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
            int size = protocols.size();
            for (int i = 0; i < size; i++) {
                Protocol protocol = protocols.get(i);
                if (protocol != Protocol.HTTP_1_0) {
                    safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, protocol.toString().length());
                    safedk_Buffer_writeUtf8_2f7661c5707939eee3fe519f27655b0f(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, protocol.toString());
                }
            }
            objArr[0] = safedk_Buffer_readByteArray_b8f07b8e92c5050d935395bbbbfc8d2a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
            this.e.b(sslSocket, objArr);
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final String getSelectedProtocol(SSLSocket socket) {
        byte[] bArr;
        if (this.d != null && this.d.a(socket) && (bArr = (byte[]) this.d.b(socket, new Object[0])) != null) {
            return new String(bArr, Util.UTF_8);
        }
        return null;
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final void log(int level, String message, Throwable t) {
        int iMin;
        int i = level == 5 ? 5 : 3;
        if (t != null) {
            message = message + '\n' + Log.getStackTraceString(t);
        }
        int i2 = 0;
        int length = message.length();
        while (i2 < length) {
            int iIndexOf = message.indexOf(10, i2);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i2 + GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
                Log.println(i, "OkHttp", message.substring(i2, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i2 = iMin;
                }
            }
            i2 = iMin + 1;
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final Object getStackTraceForCloseable(String closer) {
        return this.f.a(closer);
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final void logCloseableLeak(String message, Object stackTrace) {
        if (!this.f.a(stackTrace)) {
            log(5, message, null);
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final boolean isCleartextTrafficPermitted(String hostname) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return a(hostname, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException e) {
            return super.isCleartextTrafficPermitted(hostname);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw Util.assertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw Util.assertionError("unable to determine cleartext support", e);
        } catch (NoSuchMethodException e4) {
            return super.isCleartextTrafficPermitted(hostname);
        } catch (InvocationTargetException e5) {
            e = e5;
            throw Util.assertionError("unable to determine cleartext support", e);
        }
    }

    private boolean a(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException e) {
            return b(str, cls, obj);
        }
    }

    private boolean b(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException e) {
            return super.isCleartextTrafficPermitted(str);
        }
    }

    private static boolean b() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager trustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0327a(cls.getConstructor(X509TrustManager.class).newInstance(trustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception e) {
            return super.buildCertificateChainCleaner(trustManager);
        }
    }

    public static Platform a() {
        Class<?> cls;
        d dVar;
        d dVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException e) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            d dVar3 = new d(null, "setUseSessionTickets", Boolean.TYPE);
            d dVar4 = new d(null, "setHostname", String.class);
            if (b()) {
                dVar2 = new d(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                dVar = new d(null, "setAlpnProtocols", byte[].class);
            } else {
                dVar = null;
                dVar2 = null;
            }
            return new a(cls, dVar3, dVar4, dVar2, dVar);
        } catch (ClassNotFoundException e2) {
            return null;
        }
    }

    @Override // okhttp3.hyprmx.internal.platform.Platform
    public final TrustRootIndex buildTrustRootIndex(X509TrustManager trustManager) {
        try {
            Method declaredMethod = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(trustManager, declaredMethod);
        } catch (NoSuchMethodException e) {
            return super.buildTrustRootIndex(trustManager);
        }
    }

    /* JADX INFO: renamed from: okhttp3.hyprmx.internal.platform.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C0327a extends CertificateChainCleaner {
        private final Object a;
        private final Method b;

        C0327a(Object obj, Method method) {
            this.a = obj;
            this.b = method;
        }

        @Override // okhttp3.hyprmx.internal.tls.CertificateChainCleaner
        public final List<Certificate> clean(List<Certificate> chain, String hostname) throws SSLPeerUnverifiedException {
            try {
                return (List) this.b.invoke(this.a, (X509Certificate[]) chain.toArray(new X509Certificate[chain.size()]), "RSA", hostname);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public final boolean equals(Object other) {
            return other instanceof C0327a;
        }

        public final int hashCode() {
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class c {
        private final Method a;
        private final Method b;
        private final Method c;

        private c(Method method, Method method2, Method method3) {
            this.a = method;
            this.b = method2;
            this.c = method3;
        }

        final Object a(String str) {
            if (this.a != null) {
                try {
                    Object objInvoke = this.a.invoke(null, new Object[0]);
                    this.b.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception e) {
                }
            }
            return null;
        }

        final boolean a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        static c a() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method3 = cls.getMethod("get", new Class[0]);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception e) {
                method = null;
                method2 = null;
                method3 = null;
            }
            return new c(method3, method2, method);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class b implements TrustRootIndex {
        private final X509TrustManager a;
        private final Method b;

        b(X509TrustManager x509TrustManager, Method method) {
            this.b = method;
            this.a = x509TrustManager;
        }

        @Override // okhttp3.hyprmx.internal.tls.TrustRootIndex
        public final X509Certificate findByIssuerAndSignature(X509Certificate cert) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.b.invoke(this.a, cert);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw Util.assertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException e2) {
                return null;
            }
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && this.b.equals(bVar.b);
        }

        public final int hashCode() {
            return this.a.hashCode() + (this.b.hashCode() * 31);
        }
    }
}
