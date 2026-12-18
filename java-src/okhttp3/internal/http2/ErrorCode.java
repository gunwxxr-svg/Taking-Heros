package okhttp3.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorCode {
    private static final /* synthetic */ ErrorCode[] $VALUES = null;
    public static final ErrorCode CANCEL = null;
    public static final ErrorCode FLOW_CONTROL_ERROR = null;
    public static final ErrorCode INTERNAL_ERROR = null;
    public static final ErrorCode NO_ERROR = null;
    public static final ErrorCode PROTOCOL_ERROR = null;
    public static final ErrorCode REFUSED_STREAM = null;
    public final int httpCode;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/ErrorCode;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/ErrorCode;-><clinit>()V");
        safedk_ErrorCode_clinit_6fa7ca7cd205d4e3b37f0c266ce3bad0();
        startTimeStats.stopMeasure("Lokhttp3/internal/http2/ErrorCode;-><clinit>()V");
    }

    public static ErrorCode valueOf(String name) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, name);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    static void safedk_ErrorCode_clinit_6fa7ca7cd205d4e3b37f0c266ce3bad0() {
        NO_ERROR = new ErrorCode("NO_ERROR", 0, 0);
        PROTOCOL_ERROR = new ErrorCode("PROTOCOL_ERROR", 1, 1);
        INTERNAL_ERROR = new ErrorCode("INTERNAL_ERROR", 2, 2);
        FLOW_CONTROL_ERROR = new ErrorCode("FLOW_CONTROL_ERROR", 3, 3);
        REFUSED_STREAM = new ErrorCode("REFUSED_STREAM", 4, 7);
        CANCEL = new ErrorCode("CANCEL", 5, 8);
        $VALUES = new ErrorCode[]{NO_ERROR, PROTOCOL_ERROR, INTERNAL_ERROR, FLOW_CONTROL_ERROR, REFUSED_STREAM, CANCEL};
    }

    private ErrorCode(String str, int i, int httpCode) {
        super(str, i);
        this.httpCode = httpCode;
    }

    public static ErrorCode fromHttp2(int code) {
        for (ErrorCode errorCode : values()) {
            if (errorCode.httpCode == code) {
                return errorCode;
            }
        }
        return null;
    }
}
