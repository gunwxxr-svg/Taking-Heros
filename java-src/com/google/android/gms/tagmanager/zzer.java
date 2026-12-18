package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzrs;
import com.google.android.gms.internal.measurement.zzsd;
import com.google.android.gms.internal.measurement.zzse;
import com.google.android.gms.internal.measurement.zzsf;
import com.google.android.gms.internal.measurement.zzzg;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
final class zzer implements Runnable {
    private final String zzazf;
    private volatile String zzbaf;
    private final zzse zzbee;
    private final String zzbef;
    private zzdh<com.google.android.gms.internal.measurement.zzo> zzbeg;
    private volatile zzal zzbeh;
    private volatile String zzbei;
    private final Context zzri;

    public zzer(Context context, String str, zzal zzalVar) {
        this(context, str, new zzse(), zzalVar);
    }

    @VisibleForTesting
    private zzer(Context context, String str, zzse zzseVar, zzal zzalVar) {
        this.zzri = context;
        this.zzbee = zzseVar;
        this.zzazf = str;
        this.zzbeh = zzalVar;
        String strValueOf = String.valueOf("/r?id=");
        String strValueOf2 = String.valueOf(str);
        this.zzbef = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        this.zzbaf = this.zzbef;
        this.zzbei = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String strConcat;
        if (this.zzbeg == null) {
            throw new IllegalStateException("callback must be set before execute");
        }
        this.zzbeg.zzno();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zzri.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            zzdi.v("...no network connectivity");
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.zzbeg.zzt(zzcz.zzbcu);
            return;
        }
        zzdi.v("Start loading resource from network ...");
        String strZznv = this.zzbeh.zznv();
        String str = this.zzbaf;
        String string = new StringBuilder(String.valueOf(strZznv).length() + 12 + String.valueOf(str).length()).append(strZznv).append(str).append("&v=a65833898").toString();
        if (this.zzbei != null && !this.zzbei.trim().equals("")) {
            String strValueOf = String.valueOf(string);
            String str2 = this.zzbei;
            string = new StringBuilder(String.valueOf(strValueOf).length() + 4 + String.valueOf(str2).length()).append(strValueOf).append("&pv=").append(str2).toString();
        }
        if (zzeh.zzpc().zzpd().equals(zzeh.zza.CONTAINER_DEBUG)) {
            String strValueOf2 = String.valueOf(string);
            String strValueOf3 = String.valueOf("&gtm_debug=x");
            strConcat = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
        } else {
            strConcat = string;
        }
        zzsd zzsdVarZzsx = zzse.zzsx();
        InputStream inputStreamZzev = null;
        try {
            try {
                try {
                    inputStreamZzev = zzsdVarZzsx.zzev(strConcat);
                } catch (IOException e) {
                    String message = e.getMessage();
                    zzdi.zzb(new StringBuilder(String.valueOf(strConcat).length() + 40 + String.valueOf(message).length()).append("Error when loading resources from url: ").append(strConcat).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(message).toString(), e);
                    this.zzbeg.zzt(zzcz.zzbcv);
                    zzsdVarZzsx.close();
                    return;
                }
            } catch (zzsf e2) {
                String strValueOf4 = String.valueOf(strConcat);
                zzdi.zzab(strValueOf4.length() != 0 ? "Error when loading resource for url: ".concat(strValueOf4) : new String("Error when loading resource for url: "));
                this.zzbeg.zzt(zzcz.zzbcx);
            } catch (FileNotFoundException e3) {
                String str3 = this.zzazf;
                zzdi.zzab(new StringBuilder(String.valueOf(strConcat).length() + 79 + String.valueOf(str3).length()).append("No data is retrieved from the given url: ").append(strConcat).append(". Make sure container_id: ").append(str3).append(" is correct.").toString());
                this.zzbeg.zzt(zzcz.zzbcw);
                zzsdVarZzsx.close();
                return;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzrs.zza(inputStreamZzev, byteArrayOutputStream);
                com.google.android.gms.internal.measurement.zzo zzoVar = (com.google.android.gms.internal.measurement.zzo) zzzg.zza(new com.google.android.gms.internal.measurement.zzo(), byteArrayOutputStream.toByteArray());
                String strValueOf5 = String.valueOf(zzoVar);
                zzdi.v(new StringBuilder(String.valueOf(strValueOf5).length() + 43).append("Successfully loaded supplemented resource: ").append(strValueOf5).toString());
                if (zzoVar.zzqg == null && zzoVar.zzqf.length == 0) {
                    String strValueOf6 = String.valueOf(this.zzazf);
                    zzdi.v(strValueOf6.length() != 0 ? "No change for container: ".concat(strValueOf6) : new String("No change for container: "));
                }
                this.zzbeg.onSuccess(zzoVar);
                zzsdVarZzsx.close();
                zzdi.v("Load resource from network finished.");
            } catch (IOException e4) {
                String message2 = e4.getMessage();
                zzdi.zzb(new StringBuilder(String.valueOf(strConcat).length() + 51 + String.valueOf(message2).length()).append("Error when parsing downloaded resources from url: ").append(strConcat).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(message2).toString(), e4);
                this.zzbeg.zzt(zzcz.zzbcw);
                zzsdVarZzsx.close();
            }
        } catch (Throwable th) {
            zzsdVarZzsx.close();
            throw th;
        }
    }

    final void zza(zzdh<com.google.android.gms.internal.measurement.zzo> zzdhVar) {
        this.zzbeg = zzdhVar;
    }

    @VisibleForTesting
    final void zzdc(String str) {
        if (str == null) {
            this.zzbaf = this.zzbef;
            return;
        }
        String strValueOf = String.valueOf(str);
        zzdi.zzdj(strValueOf.length() != 0 ? "Setting CTFE URL path: ".concat(strValueOf) : new String("Setting CTFE URL path: "));
        this.zzbaf = str;
    }

    @VisibleForTesting
    final void zzdu(String str) {
        String strValueOf = String.valueOf(str);
        zzdi.zzdj(strValueOf.length() != 0 ? "Setting previous container version: ".concat(strValueOf) : new String("Setting previous container version: "));
        this.zzbei = str;
    }
}
