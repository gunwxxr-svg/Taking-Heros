package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.GoogleAccountLoginNetworkBridge;
import com.safedk.android.internal.partials.GoogleAccountLoginThreadBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd implements Runnable {
    private static final Logger zzbd = null;
    private final String zzbe;
    private final StatusPendingResult zzbf;

    static {
        com.safedk.android.utils.Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/internal/zzd;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/internal/zzd;-><clinit>()V");
        safedk_zzd_clinit_b7750914f53388c09ac4d2303ea32b24();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/internal/zzd;-><clinit>()V");
    }

    private zzd(String str) {
        Preconditions.checkNotEmpty(str);
        this.zzbe = str;
        this.zzbf = new StatusPendingResult((GoogleApiClient) null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception e;
        IOException e2;
        Status status;
        Status status2 = Status.RESULT_INTERNAL_ERROR;
        try {
            String strValueOf = String.valueOf("https://accounts.google.com/o/oauth2/revoke?token=");
            String strValueOf2 = String.valueOf(this.zzbe);
            HttpURLConnection httpURLConnection = (HttpURLConnection) GoogleAccountLoginNetworkBridge.urlOpenConnection(new URL(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)));
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int iHttpUrlConnectionGetResponseCode = GoogleAccountLoginNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
            if (iHttpUrlConnectionGetResponseCode == 200) {
                status = Status.RESULT_SUCCESS;
            } else {
                zzbd.e("Unable to revoke access!", new Object[0]);
                status = status2;
            }
            try {
                zzbd.d(new StringBuilder(26).append("Response Code: ").append(iHttpUrlConnectionGetResponseCode).toString(), new Object[0]);
            } catch (IOException e3) {
                e2 = e3;
                status2 = status;
                Logger logger = zzbd;
                String strValueOf3 = String.valueOf(e2.toString());
                logger.e(strValueOf3.length() != 0 ? "IOException when revoking access: ".concat(strValueOf3) : new String("IOException when revoking access: "), new Object[0]);
                status = status2;
            } catch (Exception e4) {
                e = e4;
                status2 = status;
                Logger logger2 = zzbd;
                String strValueOf4 = String.valueOf(e.toString());
                logger2.e(strValueOf4.length() != 0 ? "Exception when revoking access: ".concat(strValueOf4) : new String("Exception when revoking access: "), new Object[0]);
                status = status2;
            }
        } catch (IOException e5) {
            e2 = e5;
        } catch (Exception e6) {
            e = e6;
        }
        this.zzbf.setResult(status);
    }

    public static PendingResult<Status> zzc(String str) {
        if (str == null) {
            return PendingResults.immediateFailedResult(new Status(4), null);
        }
        zzd zzdVar = new zzd(str);
        GoogleAccountLoginThreadBridge.threadStart(new Thread(zzdVar));
        return zzdVar.zzbf;
    }

    static void safedk_zzd_clinit_b7750914f53388c09ac4d2303ea32b24() {
        zzbd = new Logger("RevokeAccessOperation", new String[0]);
    }
}
