package okhttp3.hyprmx.internal.connection;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class RouteException extends RuntimeException {
    private static final Method a = null;
    private IOException b;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/connection/RouteException;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/connection/RouteException;-><clinit>()V");
            safedk_RouteException_clinit_3d0b09022f2bab50d5e71e22be43929d();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/connection/RouteException;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RouteException(IOException cause) {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V");
    }

    public final void addConnectException(IOException e) {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/connection/RouteException;->addConnectException(Ljava/io/IOException;)V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/connection/RouteException;->addConnectException(Ljava/io/IOException;)V");
            safedk_RouteException_addConnectException_f6230ad27c4247117de600574560889a(e);
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/connection/RouteException;->addConnectException(Ljava/io/IOException;)V");
        }
    }

    public final IOException getLastConnectException() {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/connection/RouteException;->getLastConnectException()Ljava/io/IOException;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (IOException) DexBridge.generateEmptyObject("Ljava/io/IOException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/connection/RouteException;->getLastConnectException()Ljava/io/IOException;");
        IOException iOExceptionSafedk_RouteException_getLastConnectException_c15bbc3dec017d6c593775a979296c7b = safedk_RouteException_getLastConnectException_c15bbc3dec017d6c593775a979296c7b();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/connection/RouteException;->getLastConnectException()Ljava/io/IOException;");
        return iOExceptionSafedk_RouteException_getLastConnectException_c15bbc3dec017d6c593775a979296c7b;
    }

    static void safedk_RouteException_clinit_3d0b09022f2bab50d5e71e22be43929d() {
        Method declaredMethod;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception e) {
            declaredMethod = null;
        }
        a = declaredMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RouteException(IOException p1, StartTimeStats p2) {
        super("SafeDK: SDK okhttp3 has been disabled");
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("okhttp3|Lokhttp3/hyprmx/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V")) {
        } else {
            super(p1);
            this.b = p1;
        }
    }

    public IOException safedk_RouteException_getLastConnectException_c15bbc3dec017d6c593775a979296c7b() {
        return this.b;
    }

    public void safedk_RouteException_addConnectException_f6230ad27c4247117de600574560889a(IOException p0) {
        IOException iOException = this.b;
        if (a != null) {
            try {
                a.invoke(p0, iOException);
            } catch (IllegalAccessException e) {
            } catch (InvocationTargetException e2) {
            }
        }
        this.b = p0;
    }
}
