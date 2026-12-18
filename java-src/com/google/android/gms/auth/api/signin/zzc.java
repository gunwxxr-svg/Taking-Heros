package com.google.android.gms.auth.api.signin;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzc {
    static final /* synthetic */ int[] zzat = null;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/zzc;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/zzc;-><clinit>()V");
        safedk_zzc_clinit_3288aaaece5b2090e886d1fb0e56c014();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/zzc;-><clinit>()V");
    }

    static void safedk_zzc_clinit_3288aaaece5b2090e886d1fb0e56c014() {
        zzat = new int[GoogleSignInClient.zzd.values$50KLMJ33DTMIUPRFDTJMOP9FC5N68SJFD5I2UPRDECNM2TBKD0NM2S395TPMIPRED5N2UHRFDTJMOPAJD5JMSIBE8DM6IPBEEGI4IRBGDHIMQPBEEHGN8QBFDOTG____0().length];
        try {
            zzat[GoogleSignInClient.zzd.zzaw - 1] = 1;
        } catch (NoSuchFieldError e) {
        }
        try {
            zzat[GoogleSignInClient.zzd.zzax - 1] = 2;
        } catch (NoSuchFieldError e2) {
        }
    }
}
