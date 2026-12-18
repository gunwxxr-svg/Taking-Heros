package com.google.android.gms.auth.api.accounttransfer;

import android.support.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class AccountTransferException extends ApiException {
    /* JADX WARN: Illegal instructions before constructor call */
    public AccountTransferException(@NonNull Status status) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/accounttransfer/AccountTransferException;-><init>(Lcom/google/android/gms/common/api/Status;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(status, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/accounttransfer/AccountTransferException;-><init>(Lcom/google/android/gms/common/api/Status;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AccountTransferException(Status p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/accounttransfer/AccountTransferException;-><init>(Lcom/google/android/gms/common/api/Status;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/api/accounttransfer/AccountTransferException;-><init>(Lcom/google/android/gms/common/api/Status;)V")) {
            super(p1);
        }
    }
}
