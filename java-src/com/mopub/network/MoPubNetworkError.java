package com.mopub.network;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.volley.NetworkResponse;
import com.mopub.volley.VolleyError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MoPubNetworkError extends VolleyError {

    @NonNull
    private final Reason mReason;

    @Nullable
    private final Integer mRefreshTimeMillis;

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubNetworkError(@NonNull Reason reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/network/MoPubNetworkError$Reason;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubNetworkError(@NonNull NetworkResponse networkResponse, @NonNull Reason reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/volley/NetworkResponse;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(networkResponse, reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/volley/NetworkResponse;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubNetworkError(@NonNull String message, @NonNull Reason reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubNetworkError(@NonNull String message, @NonNull Reason reason, @Nullable Integer refreshTimeMillis) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;Ljava/lang/Integer;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, reason, refreshTimeMillis, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;Ljava/lang/Integer;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubNetworkError(@NonNull String message, @NonNull Throwable cause, @NonNull Reason reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, cause, reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubNetworkError(@NonNull Throwable cause, @NonNull Reason reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
    }

    @NonNull
    public Reason getReason() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;->getReason()Lcom/mopub/network/MoPubNetworkError$Reason;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Reason) DexBridge.generateEmptyObject("Lcom/mopub/network/MoPubNetworkError$Reason;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/MoPubNetworkError;->getReason()Lcom/mopub/network/MoPubNetworkError$Reason;");
        Reason reasonSafedk_MoPubNetworkError_getReason_6f83e85e47685fa37258201aca7d36d2 = safedk_MoPubNetworkError_getReason_6f83e85e47685fa37258201aca7d36d2();
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;->getReason()Lcom/mopub/network/MoPubNetworkError$Reason;");
        return reasonSafedk_MoPubNetworkError_getReason_6f83e85e47685fa37258201aca7d36d2;
    }

    @Nullable
    public Integer getRefreshTimeMillis() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;->getRefreshTimeMillis()Ljava/lang/Integer;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Integer) DexBridge.generateEmptyObject("Ljava/lang/Integer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/MoPubNetworkError;->getRefreshTimeMillis()Ljava/lang/Integer;");
        Integer numSafedk_MoPubNetworkError_getRefreshTimeMillis_47615735ea69973f0b0dd9cb54d03218 = safedk_MoPubNetworkError_getRefreshTimeMillis_47615735ea69973f0b0dd9cb54d03218();
        startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError;->getRefreshTimeMillis()Ljava/lang/Integer;");
        return numSafedk_MoPubNetworkError_getRefreshTimeMillis_47615735ea69973f0b0dd9cb54d03218;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class Reason {
        private static final /* synthetic */ Reason[] $VALUES = null;
        public static final Reason BAD_BODY = null;
        public static final Reason BAD_HEADER_DATA = null;
        public static final Reason NO_FILL = null;
        public static final Reason TRACKING_FAILURE = null;
        public static final Reason UNSPECIFIED = null;
        public static final Reason WARMING_UP = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError$Reason;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/MoPubNetworkError$Reason;-><clinit>()V");
            safedk_MoPubNetworkError$Reason_clinit_e889460382dfb540b5ff60639d98bbce();
            startTimeStats.stopMeasure("Lcom/mopub/network/MoPubNetworkError$Reason;-><clinit>()V");
        }

        private Reason(String str, int i) {
            super(str, i);
        }

        public static Reason valueOf(String name) {
            return (Reason) Enum.valueOf(Reason.class, name);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static void safedk_MoPubNetworkError$Reason_clinit_e889460382dfb540b5ff60639d98bbce() {
            WARMING_UP = new Reason("WARMING_UP", 0);
            NO_FILL = new Reason("NO_FILL", 1);
            BAD_HEADER_DATA = new Reason("BAD_HEADER_DATA", 2);
            BAD_BODY = new Reason("BAD_BODY", 3);
            TRACKING_FAILURE = new Reason("TRACKING_FAILURE", 4);
            UNSPECIFIED = new Reason("UNSPECIFIED", 5);
            $VALUES = new Reason[]{WARMING_UP, NO_FILL, BAD_HEADER_DATA, BAD_BODY, TRACKING_FAILURE, UNSPECIFIED};
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubNetworkError(Reason p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/network/MoPubNetworkError$Reason;)V")) {
        } else {
            this.mReason = p1;
            this.mRefreshTimeMillis = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubNetworkError(NetworkResponse p1, Reason p2, StartTimeStats p3) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/volley/NetworkResponse;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/network/MoPubNetworkError;-><init>(Lcom/mopub/volley/NetworkResponse;Lcom/mopub/network/MoPubNetworkError$Reason;)V")) {
            return;
        }
        super(p1);
        this.mReason = p2;
        this.mRefreshTimeMillis = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubNetworkError(Throwable p1, Reason p2, StartTimeStats p3) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V")) {
            return;
        }
        super(p1);
        this.mReason = p2;
        this.mRefreshTimeMillis = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubNetworkError(String p1, Reason p2, StartTimeStats p3) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;)V")) {
            this(p1, p2, (Integer) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubNetworkError(String p1, Throwable p2, Reason p3, StartTimeStats p4) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mopub/network/MoPubNetworkError$Reason;)V")) {
            return;
        }
        super(p1, p2);
        this.mReason = p3;
        this.mRefreshTimeMillis = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubNetworkError(String p1, Reason p2, Integer p3, StartTimeStats p4) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;Ljava/lang/Integer;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/network/MoPubNetworkError;-><init>(Ljava/lang/String;Lcom/mopub/network/MoPubNetworkError$Reason;Ljava/lang/Integer;)V")) {
            return;
        }
        super(p1);
        this.mReason = p2;
        this.mRefreshTimeMillis = p3;
    }

    @NonNull
    public Reason safedk_MoPubNetworkError_getReason_6f83e85e47685fa37258201aca7d36d2() {
        return this.mReason;
    }

    @Nullable
    public Integer safedk_MoPubNetworkError_getRefreshTimeMillis_47615735ea69973f0b0dd9cb54d03218() {
        return this.mRefreshTimeMillis;
    }
}
