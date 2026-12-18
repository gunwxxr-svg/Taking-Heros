package okhttp3.internal.platform;

import com.hyprmx.android.sdk.ApiHelperImpl;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import okio.Buffer;

/* JADX INFO: loaded from: classes4.dex */
public class Platform {
    public static final int INFO = 4;
    private static final Platform PLATFORM = null;
    public static final int WARN = 5;
    private static final Logger logger = null;

    static {
        com.safedk.android.utils.Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/platform/Platform;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/platform/Platform;-><clinit>()V");
            safedk_Platform_clinit_47caa97a786a0828008439d8d5f97cb5();
            startTimeStats.stopMeasure("Lokhttp3/internal/platform/Platform;-><clinit>()V");
        }
    }

    public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
        return buffer;
    }

    public static byte[] safedk_Buffer_readByteArray_8fd35965dc6db75d0e79dd3e0f990590(Buffer p0) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readByteArray()[B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readByteArray()[B");
        byte[] byteArray = p0.readByteArray();
        startTimeStats.stopMeasure("Lokio/Buffer;->readByteArray()[B");
        return byteArray;
    }

    public static Buffer safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(Buffer p0, int p1) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
        Buffer bufferWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
        return bufferWriteByte;
    }

    public static Buffer safedk_Buffer_writeUtf8_0628e094c8639929b3cbf4cff4af8d8f(Buffer p0, String p1) {
        com.safedk.android.utils.Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;");
        return bufferWriteUtf8;
    }

    static void safedk_Platform_clinit_47caa97a786a0828008439d8d5f97cb5() {
        PLATFORM = findPlatform();
        logger = Logger.getLogger(OkHttpClient.class.getName());
    }

    public static Platform get() {
        return PLATFORM;
    }

    public String getPrefix() {
        return "OkHttp";
    }

    public X509TrustManager trustManager(SSLSocketFactory sslSocketFactory) {
        try {
            Class<?> sslContextClass = Class.forName("sun.security.ssl.SSLContextImpl");
            Object context = readFieldOrNull(sslSocketFactory, sslContextClass, ApiHelperImpl.PARAM_CONTEXT);
            if (context == null) {
                return null;
            }
            return (X509TrustManager) readFieldOrNull(context, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException e) {
            return null;
        }
    }

    public void configureTlsExtensions(SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
    }

    public void afterHandshake(SSLSocket sslSocket) {
    }

    public String getSelectedProtocol(SSLSocket socket) {
        return null;
    }

    public void connectSocket(Socket socket, InetSocketAddress address, int connectTimeout) throws IOException {
        OkHttpNetworkBridge.socketConnect(socket, address, connectTimeout);
    }

    public void log(int level, String message, Throwable t) {
        Level logLevel = level == 5 ? Level.WARNING : Level.INFO;
        logger.log(logLevel, message, t);
    }

    public boolean isCleartextTrafficPermitted(String hostname) {
        return true;
    }

    public Object getStackTraceForCloseable(String closer) {
        if (logger.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }

    public void logCloseableLeak(String message, Object stackTrace) {
        if (stackTrace == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        log(5, message, (Throwable) stackTrace);
    }

    public static List<String> alpnProtocolNames(List<Protocol> protocols) {
        List<String> names = new ArrayList<>(protocols.size());
        int size = protocols.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = protocols.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                names.add(protocol.toString());
            }
        }
        return names;
    }

    public CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager trustManager) {
        return new BasicCertificateChainCleaner(TrustRootIndex.get(trustManager));
    }

    private static Platform findPlatform() {
        Platform android2 = AndroidPlatform.buildIfSupported();
        if (android2 == null) {
            Platform jdk9 = Jdk9Platform.buildIfSupported();
            if (jdk9 != null) {
                return jdk9;
            }
            Platform jdkWithJettyBoot = JdkWithJettyBootPlatform.buildIfSupported();
            return jdkWithJettyBoot != null ? jdkWithJettyBoot : new Platform();
        }
        return android2;
    }

    static byte[] concatLengthPrefixed(List<Protocol> protocols) {
        Buffer result = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        int size = protocols.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = protocols.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(result, protocol.toString().length());
                safedk_Buffer_writeUtf8_0628e094c8639929b3cbf4cff4af8d8f(result, protocol.toString());
            }
        }
        return safedk_Buffer_readByteArray_8fd35965dc6db75d0e79dd3e0f990590(result);
    }

    static <T> T readFieldOrNull(Object obj, Class<T> cls, String str) {
        Object fieldOrNull;
        T t = null;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 != null && cls.isInstance(obj2)) {
                    return cls.cast(obj2);
                }
                return t;
            } catch (IllegalAccessException e) {
                throw new AssertionError();
            } catch (NoSuchFieldException e2) {
            }
        }
        return (str.equals("delegate") || (fieldOrNull = readFieldOrNull(obj, Object.class, "delegate")) == null) ? t : (T) readFieldOrNull(fieldOrNull, cls, str);
    }
}
