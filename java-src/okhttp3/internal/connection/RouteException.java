package okhttp3.internal.connection;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class RouteException extends RuntimeException {
    private static final Method addSuppressedExceptionMethod = null;
    private IOException lastException;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/connection/RouteException;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/connection/RouteException;-><clinit>()V");
            safedk_RouteException_clinit_fa31963daa717413ded8115635d8b066();
            startTimeStats.stopMeasure("Lokhttp3/internal/connection/RouteException;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RouteException(IOException cause) {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lokhttp3/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V");
    }

    private void addSuppressedIfPossible(IOException e, IOException suppressed) {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/connection/RouteException;->addSuppressedIfPossible(Ljava/io/IOException;Ljava/io/IOException;)V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/connection/RouteException;->addSuppressedIfPossible(Ljava/io/IOException;Ljava/io/IOException;)V");
            safedk_RouteException_addSuppressedIfPossible_5a85e1fe93cfcfcc2731fde1c56e7081(e, suppressed);
            startTimeStats.stopMeasure("Lokhttp3/internal/connection/RouteException;->addSuppressedIfPossible(Ljava/io/IOException;Ljava/io/IOException;)V");
        }
    }

    public void addConnectException(IOException e) {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/connection/RouteException;->addConnectException(Ljava/io/IOException;)V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/connection/RouteException;->addConnectException(Ljava/io/IOException;)V");
            safedk_RouteException_addConnectException_2595a8a49668fb483139eb5e50a2c022(e);
            startTimeStats.stopMeasure("Lokhttp3/internal/connection/RouteException;->addConnectException(Ljava/io/IOException;)V");
        }
    }

    public IOException getLastConnectException() {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/connection/RouteException;->getLastConnectException()Ljava/io/IOException;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (IOException) DexBridge.generateEmptyObject("Ljava/io/IOException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/connection/RouteException;->getLastConnectException()Ljava/io/IOException;");
        IOException iOExceptionSafedk_RouteException_getLastConnectException_23ff5ce4e1a85814f85f51f5b324af27 = safedk_RouteException_getLastConnectException_23ff5ce4e1a85814f85f51f5b324af27();
        startTimeStats.stopMeasure("Lokhttp3/internal/connection/RouteException;->getLastConnectException()Ljava/io/IOException;");
        return iOExceptionSafedk_RouteException_getLastConnectException_23ff5ce4e1a85814f85f51f5b324af27;
    }

    static void safedk_RouteException_clinit_fa31963daa717413ded8115635d8b066() {
        Method m;
        try {
            m = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception e) {
            m = null;
        }
        addSuppressedExceptionMethod = m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RouteException(IOException p1, StartTimeStats p2) {
        super("SafeDK: SDK okhttp3 has been disabled");
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("okhttp3|Lokhttp3/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V")) {
        } else {
            super(p1);
            this.lastException = p1;
        }
    }

    public IOException safedk_RouteException_getLastConnectException_23ff5ce4e1a85814f85f51f5b324af27() {
        return this.lastException;
    }

    public void safedk_RouteException_addConnectException_2595a8a49668fb483139eb5e50a2c022(IOException p0) {
        addSuppressedIfPossible(p0, this.lastException);
        this.lastException = p0;
    }

    private void safedk_RouteException_addSuppressedIfPossible_5a85e1fe93cfcfcc2731fde1c56e7081(IOException p0, IOException p1) {
        if (addSuppressedExceptionMethod != null) {
            try {
                addSuppressedExceptionMethod.invoke(p0, p1);
            } catch (IllegalAccessException e) {
            } catch (InvocationTargetException e2) {
            }
        }
    }
}
