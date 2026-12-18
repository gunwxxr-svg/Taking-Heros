package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes4.dex */
public class zzat {
    private final zzaw zzvy;

    protected zzat(zzaw zzawVar) {
        Preconditions.checkNotNull(zzawVar);
        this.zzvy = zzawVar;
    }

    public final zzaw zzbw() {
        return this.zzvy;
    }

    protected final Clock zzbx() {
        return this.zzvy.zzbx();
    }

    protected final Context getContext() {
        return this.zzvy.getContext();
    }

    protected final zzcp zzby() {
        return this.zzvy.zzby();
    }

    protected final zzbx zzbz() {
        return this.zzvy.zzbz();
    }

    protected final com.google.android.gms.analytics.zzk zzca() {
        return this.zzvy.zzca();
    }

    public final GoogleAnalytics zzcb() {
        return this.zzvy.zzco();
    }

    protected final zzal zzcc() {
        return this.zzvy.zzcc();
    }

    protected final zzcc zzcd() {
        return this.zzvy.zzcd();
    }

    protected final zzdh zzce() {
        return this.zzvy.zzce();
    }

    protected final zzct zzcf() {
        return this.zzvy.zzcf();
    }

    protected final zzbo zzcg() {
        return this.zzvy.zzcr();
    }

    protected final zzak zzch() {
        return this.zzvy.zzcq();
    }

    protected final zzbh zzci() {
        return this.zzvy.zzci();
    }

    protected final zzcb zzcj() {
        return this.zzvy.zzcj();
    }

    public final void zzq(String str) {
        zza(2, str, null, null, null);
    }

    public final void zza(String str, Object obj) {
        zza(2, str, obj, null, null);
    }

    public final void zza(String str, Object obj, Object obj2) {
        zza(2, str, obj, obj2, null);
    }

    public final void zzr(String str) {
        zza(3, str, null, null, null);
    }

    public final void zzb(String str, Object obj) {
        zza(3, str, obj, null, null);
    }

    public final void zzb(String str, Object obj, Object obj2) {
        zza(3, str, obj, obj2, null);
    }

    public final void zza(String str, Object obj, Object obj2, Object obj3) {
        zza(3, str, obj, obj2, obj3);
    }

    public final void zzs(String str) {
        zza(4, str, null, null, null);
    }

    public final void zzc(String str, Object obj) {
        zza(4, str, obj, null, null);
    }

    public final void zzt(String str) {
        zza(5, str, null, null, null);
    }

    public final void zzd(String str, Object obj) {
        zza(5, str, obj, null, null);
    }

    public final void zzc(String str, Object obj, Object obj2) {
        zza(5, str, obj, obj2, null);
    }

    public final void zzb(String str, Object obj, Object obj2, Object obj3) {
        zza(5, str, obj, obj2, obj3);
    }

    public final void zzu(String str) {
        zza(6, str, null, null, null);
    }

    public final void zze(String str, Object obj) {
        zza(6, str, obj, null, null);
    }

    public final void zzd(String str, Object obj, Object obj2) {
        zza(6, str, obj, obj2, null);
    }

    public static boolean zzck() {
        return Log.isLoggable(zzcf.zzyx.get(), 2);
    }

    private final void zza(int i, String str, Object obj, Object obj2, Object obj3) {
        zzcp zzcpVarZzcn = null;
        if (this.zzvy != null) {
            zzcpVarZzcn = this.zzvy.zzcn();
        }
        if (zzcpVarZzcn != null) {
            String str2 = zzcf.zzyx.get();
            if (Log.isLoggable(str2, i)) {
                Log.println(i, str2, zzcp.zzc(str, obj, obj2, obj3));
            }
            if (i >= 5) {
                zzcpVarZzcn.zzb(i, str, obj, obj2, obj3);
                return;
            }
            return;
        }
        String str3 = zzcf.zzyx.get();
        if (Log.isLoggable(str3, i)) {
            Log.println(i, str3, zzc(str, obj, obj2, obj3));
        }
    }

    protected static String zzc(String str, Object obj, Object obj2, Object obj3) {
        if (str == null) {
            str = "";
        }
        String strZzb = zzb(obj);
        String strZzb2 = zzb(obj2);
        String strZzb3 = zzb(obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(strZzb)) {
            sb.append(str2);
            sb.append(strZzb);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(strZzb2)) {
            sb.append(str2);
            sb.append(strZzb2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(strZzb3)) {
            sb.append(str2);
            sb.append(strZzb3);
        }
        return sb.toString();
    }

    private static String zzb(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            return obj == Boolean.TRUE ? "true" : "false";
        }
        if (obj instanceof Throwable) {
            return ((Throwable) obj).toString();
        }
        return obj.toString();
    }
}
