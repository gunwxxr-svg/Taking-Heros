package com.google.android.gms.auth.api.accounttransfer;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class AccountTransfer {
    public static final String ACTION_ACCOUNT_EXPORT_DATA_AVAILABLE = "com.google.android.gms.auth.ACCOUNT_EXPORT_DATA_AVAILABLE";
    public static final String ACTION_ACCOUNT_IMPORT_DATA_AVAILABLE = "com.google.android.gms.auth.ACCOUNT_IMPORT_DATA_AVAILABLE";
    public static final String ACTION_START_ACCOUNT_EXPORT = "com.google.android.gms.auth.START_ACCOUNT_EXPORT";
    public static final String KEY_EXTRA_ACCOUNT_TYPE = "key_extra_account_type";
    private static final Api.ClientKey<com.google.android.gms.internal.auth.zzu> zzaj = null;
    private static final Api.AbstractClientBuilder<com.google.android.gms.internal.auth.zzu, zzn> zzak = null;
    private static final Api<zzn> zzal = null;

    @Deprecated
    private static final zzb zzam = null;
    private static final zzq zzan = null;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/accounttransfer/AccountTransfer;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/accounttransfer/AccountTransfer;-><clinit>()V");
        safedk_AccountTransfer_clinit_159905de8f4174581388831197790a05();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/accounttransfer/AccountTransfer;-><clinit>()V");
    }

    public static AccountTransferClient getAccountTransferClient(@NonNull Activity activity) {
        return new AccountTransferClient(activity);
    }

    public static AccountTransferClient getAccountTransferClient(@NonNull Context context) {
        return new AccountTransferClient(context);
    }

    private AccountTransfer() {
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.auth.api.accounttransfer.zzb, com.google.android.gms.internal.auth.zzt] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.auth.api.accounttransfer.zzq, com.google.android.gms.internal.auth.zzt] */
    static void safedk_AccountTransfer_clinit_159905de8f4174581388831197790a05() {
        zzaj = new Api.ClientKey<>();
        zzak = new zza();
        zzal = new Api<>("AccountTransfer.ACCOUNT_TRANSFER_API", zzak, zzaj);
        zzam = new com.google.android.gms.internal.auth.zzt();
        zzan = new com.google.android.gms.internal.auth.zzt();
    }
}
