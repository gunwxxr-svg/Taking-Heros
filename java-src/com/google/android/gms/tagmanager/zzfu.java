package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.google.android.gms.common.util.VisibleForTesting;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class zzfu implements zzbe {
    private final String zzabl;
    private final zzfx zzbgb;
    private final zzfw zzbgc;
    private final Context zzri;

    @VisibleForTesting
    private zzfu(zzfx zzfxVar, Context context, zzfw zzfwVar) {
        String string = null;
        this.zzbgb = zzfxVar;
        this.zzri = context.getApplicationContext();
        this.zzbgc = zzfwVar;
        String str = Build.VERSION.RELEASE;
        Locale locale = Locale.getDefault();
        if (locale != null && locale.getLanguage() != null && locale.getLanguage().length() != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(locale.getLanguage().toLowerCase());
            if (locale.getCountry() != null && locale.getCountry().length() != 0) {
                sb.append("-").append(locale.getCountry().toLowerCase());
            }
            string = sb.toString();
        }
        this.zzabl = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleTagManager", "4.00", str, string, Build.MODEL, Build.ID);
    }

    @VisibleForTesting
    zzfu(Context context, zzfw zzfwVar) {
        this(new zzfv(), context, zzfwVar);
    }

    @Override // com.google.android.gms.tagmanager.zzbe
    public final boolean zzod() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zzri.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzdi.v("...no network connectivity");
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbe
    public final void zze(List<zzbw> list) {
        boolean z;
        int iMin = Math.min(list.size(), 40);
        boolean z2 = true;
        int i = 0;
        while (i < iMin) {
            zzbw zzbwVar = list.get(i);
            URL urlZzd = zzd(zzbwVar);
            if (urlZzd == null) {
                zzdi.zzab("No destination: discarding hit.");
                this.zzbgc.zzb(zzbwVar);
                z = z2;
            } else {
                InputStream inputStream = null;
                try {
                    HttpURLConnection httpURLConnectionZzc = this.zzbgb.zzc(urlZzd);
                    if (z2) {
                        try {
                            zzdn.zzv(this.zzri);
                            z2 = false;
                        } catch (Throwable th) {
                            if (0 != 0) {
                                inputStream.close();
                            }
                            httpURLConnectionZzc.disconnect();
                            throw th;
                        }
                    }
                    httpURLConnectionZzc.setRequestProperty(Values.USER_AGENT, this.zzabl);
                    int responseCode = httpURLConnectionZzc.getResponseCode();
                    InputStream inputStream2 = httpURLConnectionZzc.getInputStream();
                    if (responseCode != 200) {
                        zzdi.zzab(new StringBuilder(25).append("Bad response: ").append(responseCode).toString());
                        this.zzbgc.zzc(zzbwVar);
                    } else {
                        this.zzbgc.zza(zzbwVar);
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    httpURLConnectionZzc.disconnect();
                    z = z2;
                } catch (IOException e) {
                    boolean z3 = z2;
                    String strValueOf = String.valueOf(e.getClass().getSimpleName());
                    zzdi.zzab(strValueOf.length() != 0 ? "Exception sending hit: ".concat(strValueOf) : new String("Exception sending hit: "));
                    zzdi.zzab(e.getMessage());
                    this.zzbgc.zzc(zzbwVar);
                    z = z3;
                }
            }
            i++;
            z2 = z;
        }
    }

    @VisibleForTesting
    private static URL zzd(zzbw zzbwVar) {
        try {
            return new URL(zzbwVar.zzoo());
        } catch (MalformedURLException e) {
            zzdi.e("Error trying to parse the GTM url.");
            return null;
        }
    }
}
