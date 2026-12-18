package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ConnectionShutdownException extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ConnectionShutdownException() {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/ConnectionShutdownException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/ConnectionShutdownException;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ConnectionShutdownException(StartTimeStats p1) {
        super("SafeDK: SDK okhttp3 has been disabled");
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/ConnectionShutdownException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("okhttp3|Lokhttp3/hyprmx/internal/http2/ConnectionShutdownException;-><init>()V")) {
            return;
        }
    }
}
