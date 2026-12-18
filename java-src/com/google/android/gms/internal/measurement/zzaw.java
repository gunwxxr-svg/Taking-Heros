package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"StaticFieldLeak"})
public class zzaw {
    private static volatile zzaw zzwb;
    private final Context zzri;
    private final Clock zzrz;
    private final Context zzwc;
    private final zzbx zzwd;
    private final zzcp zzwe;
    private final com.google.android.gms.analytics.zzk zzwf;
    private final zzal zzwg;
    private final zzcc zzwh;
    private final zzdh zzwi;
    private final zzct zzwj;
    private final GoogleAnalytics zzwk;
    private final zzbo zzwl;
    private final zzak zzwm;
    private final zzbh zzwn;
    private final zzcb zzwo;

    private zzaw(zzay zzayVar) {
        Context applicationContext = zzayVar.getApplicationContext();
        Preconditions.checkNotNull(applicationContext, "Application context can't be null");
        Context contextZzcm = zzayVar.zzcm();
        Preconditions.checkNotNull(contextZzcm);
        this.zzri = applicationContext;
        this.zzwc = contextZzcm;
        this.zzrz = DefaultClock.getInstance();
        this.zzwd = new zzbx(this);
        zzcp zzcpVar = new zzcp(this);
        zzcpVar.zzq();
        this.zzwe = zzcpVar;
        zzcp zzcpVarZzby = zzby();
        String str = zzav.VERSION;
        zzcpVarZzby.zzs(new StringBuilder(String.valueOf(str).length() + TsExtractor.TS_STREAM_TYPE_SPLICE_INFO).append("Google Analytics ").append(str).append(" is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4").toString());
        zzct zzctVar = new zzct(this);
        zzctVar.zzq();
        this.zzwj = zzctVar;
        zzdh zzdhVar = new zzdh(this);
        zzdhVar.zzq();
        this.zzwi = zzdhVar;
        zzal zzalVar = new zzal(this, zzayVar);
        zzbo zzboVar = new zzbo(this);
        zzak zzakVar = new zzak(this);
        zzbh zzbhVar = new zzbh(this);
        zzcb zzcbVar = new zzcb(this);
        com.google.android.gms.analytics.zzk zzkVarZzb = com.google.android.gms.analytics.zzk.zzb(applicationContext);
        zzkVarZzb.zza(new zzax(this));
        this.zzwf = zzkVarZzb;
        GoogleAnalytics googleAnalytics = new GoogleAnalytics(this);
        zzboVar.zzq();
        this.zzwl = zzboVar;
        zzakVar.zzq();
        this.zzwm = zzakVar;
        zzbhVar.zzq();
        this.zzwn = zzbhVar;
        zzcbVar.zzq();
        this.zzwo = zzcbVar;
        zzcc zzccVar = new zzcc(this);
        zzccVar.zzq();
        this.zzwh = zzccVar;
        zzalVar.zzq();
        this.zzwg = zzalVar;
        googleAnalytics.zzq();
        this.zzwk = googleAnalytics;
        zzalVar.start();
    }

    public static zzaw zzc(Context context) {
        Preconditions.checkNotNull(context);
        if (zzwb == null) {
            synchronized (zzaw.class) {
                if (zzwb == null) {
                    Clock defaultClock = DefaultClock.getInstance();
                    long jElapsedRealtime = defaultClock.elapsedRealtime();
                    zzaw zzawVar = new zzaw(new zzay(context));
                    zzwb = zzawVar;
                    GoogleAnalytics.zzr();
                    long jElapsedRealtime2 = defaultClock.elapsedRealtime() - jElapsedRealtime;
                    long jLongValue = zzcf.zzaal.get().longValue();
                    if (jElapsedRealtime2 > jLongValue) {
                        zzawVar.zzby().zzc("Slow initialization (ms)", Long.valueOf(jElapsedRealtime2), Long.valueOf(jLongValue));
                    }
                }
            }
        }
        return zzwb;
    }

    public final Context getContext() {
        return this.zzri;
    }

    public final Context zzcm() {
        return this.zzwc;
    }

    public final Clock zzbx() {
        return this.zzrz;
    }

    public final zzbx zzbz() {
        return this.zzwd;
    }

    public final zzcp zzby() {
        zza(this.zzwe);
        return this.zzwe;
    }

    public final zzcp zzcn() {
        return this.zzwe;
    }

    public final com.google.android.gms.analytics.zzk zzca() {
        Preconditions.checkNotNull(this.zzwf);
        return this.zzwf;
    }

    public final zzal zzcc() {
        zza(this.zzwg);
        return this.zzwg;
    }

    public final zzcc zzcd() {
        zza(this.zzwh);
        return this.zzwh;
    }

    public final GoogleAnalytics zzco() {
        Preconditions.checkNotNull(this.zzwk);
        Preconditions.checkArgument(this.zzwk.isInitialized(), "Analytics instance not initialized");
        return this.zzwk;
    }

    public final zzdh zzce() {
        zza(this.zzwi);
        return this.zzwi;
    }

    public final zzct zzcf() {
        zza(this.zzwj);
        return this.zzwj;
    }

    public final zzct zzcp() {
        if (this.zzwj == null || !this.zzwj.isInitialized()) {
            return null;
        }
        return this.zzwj;
    }

    public final zzak zzcq() {
        zza(this.zzwm);
        return this.zzwm;
    }

    public final zzbo zzcr() {
        zza(this.zzwl);
        return this.zzwl;
    }

    public final zzbh zzci() {
        zza(this.zzwn);
        return this.zzwn;
    }

    public final zzcb zzcj() {
        return this.zzwo;
    }

    private static void zza(zzau zzauVar) {
        Preconditions.checkNotNull(zzauVar, "Analytics service not created/initialized");
        Preconditions.checkArgument(zzauVar.isInitialized(), "Analytics service not initialized");
    }
}
