package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public StreamResetException(ErrorCode errorCode) {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/StreamResetException;-><init>(Lokhttp3/hyprmx/internal/http2/ErrorCode;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(errorCode, startTimeStats);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/StreamResetException;-><init>(Lokhttp3/hyprmx/internal/http2/ErrorCode;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StreamResetException(ErrorCode p1, StartTimeStats p2) {
        super("SafeDK: SDK okhttp3 has been disabled");
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/StreamResetException;-><init>(Lokhttp3/hyprmx/internal/http2/ErrorCode;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("okhttp3|Lokhttp3/hyprmx/internal/http2/StreamResetException;-><init>(Lokhttp3/hyprmx/internal/http2/ErrorCode;)V")) {
        } else {
            super("stream was reset: " + p1);
            this.errorCode = p1;
        }
    }
}
