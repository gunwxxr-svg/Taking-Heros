package retrofit2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public class HttpException extends Exception {
    private final int code;
    private final String message;
    private final transient Response<?> response;

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(Response<?> response) {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/HttpException;-><init>(Lretrofit2/Response;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(response, startTimeStats);
        startTimeStats.stopMeasure("Lretrofit2/HttpException;-><init>(Lretrofit2/Response;)V");
    }

    private static String getMessage(Response<?> response) {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/HttpException;->getMessage(Lretrofit2/Response;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/HttpException;->getMessage(Lretrofit2/Response;)Ljava/lang/String;");
        String strSafedk_HttpException_getMessage_fe8904f2f7c9f246785bb101b249e72d = safedk_HttpException_getMessage_fe8904f2f7c9f246785bb101b249e72d(response);
        startTimeStats.stopMeasure("Lretrofit2/HttpException;->getMessage(Lretrofit2/Response;)Ljava/lang/String;");
        return strSafedk_HttpException_getMessage_fe8904f2f7c9f246785bb101b249e72d;
    }

    public int code() {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/HttpException;->code()I");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/HttpException;->code()I");
        int iSafedk_HttpException_code_7a03900ae46fc4ffa0e3b72582faaadf = safedk_HttpException_code_7a03900ae46fc4ffa0e3b72582faaadf();
        startTimeStats.stopMeasure("Lretrofit2/HttpException;->code()I");
        return iSafedk_HttpException_code_7a03900ae46fc4ffa0e3b72582faaadf;
    }

    public String message() {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/HttpException;->message()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/HttpException;->message()Ljava/lang/String;");
        String strSafedk_HttpException_message_a56c21707a78a022e17a762781b7b318 = safedk_HttpException_message_a56c21707a78a022e17a762781b7b318();
        startTimeStats.stopMeasure("Lretrofit2/HttpException;->message()Ljava/lang/String;");
        return strSafedk_HttpException_message_a56c21707a78a022e17a762781b7b318;
    }

    public Response<?> response() {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/HttpException;->response()Lretrofit2/Response;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/HttpException;->response()Lretrofit2/Response;");
        Response<?> responseSafedk_HttpException_response_2876dced2011c3c1612cef0aab3b258a = safedk_HttpException_response_2876dced2011c3c1612cef0aab3b258a();
        startTimeStats.stopMeasure("Lretrofit2/HttpException;->response()Lretrofit2/Response;");
        return responseSafedk_HttpException_response_2876dced2011c3c1612cef0aab3b258a;
    }

    private static String safedk_HttpException_getMessage_fe8904f2f7c9f246785bb101b249e72d(Response<?> response) {
        if (response == null) {
            throw new NullPointerException("response == null");
        }
        return "HTTP " + response.code() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + response.message();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HttpException(Response p1, StartTimeStats p2) {
        super("SafeDK: SDK retrofit2 has been disabled");
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/HttpException;-><init>(Lretrofit2/Response;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("retrofit2|Lretrofit2/HttpException;-><init>(Lretrofit2/Response;)V")) {
            return;
        }
        super(getMessage(p1));
        this.code = p1.code();
        this.message = p1.message();
        this.response = p1;
    }

    public int safedk_HttpException_code_7a03900ae46fc4ffa0e3b72582faaadf() {
        return this.code;
    }

    public String safedk_HttpException_message_a56c21707a78a022e17a762781b7b318() {
        return this.message;
    }

    public Response<?> safedk_HttpException_response_2876dced2011c3c1612cef0aab3b258a() {
        return this.response;
    }
}
