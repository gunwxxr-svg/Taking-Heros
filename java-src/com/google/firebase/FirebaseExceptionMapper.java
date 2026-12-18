package com.google.firebase;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseExceptionMapper implements StatusExceptionMapper {
    public static int safedk_Status_getStatusCode_b57986864221f09332a58accc1e73845(Status p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->getStatusCode()I");
        if (p0 == null) {
            return 0;
        }
        return p0.getStatusCode();
    }

    public static String safedk_Status_zzp_5489e317cbb500e08baf46ed5643d4b8(Status p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->zzp()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.zzp();
    }

    @Override // com.google.android.gms.common.api.internal.StatusExceptionMapper
    public Exception getException(Status status) {
        return safedk_Status_getStatusCode_b57986864221f09332a58accc1e73845(status) == 8 ? new FirebaseException(safedk_Status_zzp_5489e317cbb500e08baf46ed5643d4b8(status)) : new FirebaseApiNotAvailableException(safedk_Status_zzp_5489e317cbb500e08baf46ed5643d4b8(status));
    }
}
