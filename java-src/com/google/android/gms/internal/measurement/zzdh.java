package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdh extends zzau {
    private String zzaaq;
    private String zzaar;
    protected int zzaat;
    private int zzacq;
    protected boolean zzacr;
    private boolean zzacs;
    private boolean zzact;

    public zzdh(zzaw zzawVar) {
        super(zzawVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        ApplicationInfo applicationInfo;
        int i;
        zzcj zzcjVarZzq;
        int i2;
        Context context = getContext();
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
            zzd("PackageManager doesn't know about the app package", e);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            zzt("Couldn't get ApplicationInfo to load global config");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null && (i = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) > 0 && (zzcjVarZzq = new zzch(zzbw()).zzq(i)) != null) {
            zzq("Loading global XML config values");
            if (zzcjVarZzq.zzaaq != null) {
                String str = zzcjVarZzq.zzaaq;
                this.zzaaq = str;
                zzb("XML config - app name", str);
            }
            if (zzcjVarZzq.zzaar != null) {
                String str2 = zzcjVarZzq.zzaar;
                this.zzaar = str2;
                zzb("XML config - app version", str2);
            }
            if (zzcjVarZzq.zzaas != null) {
                String lowerCase = zzcjVarZzq.zzaas.toLowerCase(Locale.US);
                if ("verbose".equals(lowerCase)) {
                    i2 = 0;
                } else if (TJAdUnitConstants.String.VIDEO_INFO.equals(lowerCase)) {
                    i2 = 1;
                } else if ("warning".equals(lowerCase)) {
                    i2 = 2;
                } else {
                    i2 = "error".equals(lowerCase) ? 3 : -1;
                }
                if (i2 >= 0) {
                    this.zzacq = i2;
                    zza("XML config - log level", Integer.valueOf(i2));
                }
            }
            if (zzcjVarZzq.zzaat >= 0) {
                int i3 = zzcjVarZzq.zzaat;
                this.zzaat = i3;
                this.zzacr = true;
                zzb("XML config - dispatch period (sec)", Integer.valueOf(i3));
            }
            if (zzcjVarZzq.zzaau != -1) {
                boolean z = zzcjVarZzq.zzaau == 1;
                this.zzact = z;
                this.zzacs = true;
                zzb("XML config - dry run", Boolean.valueOf(z));
            }
        }
    }

    public final String zzak() {
        zzcl();
        return this.zzaar;
    }

    public final String zzaj() {
        zzcl();
        return this.zzaaq;
    }

    public final boolean zzfr() {
        zzcl();
        return false;
    }

    public final boolean zzfs() {
        zzcl();
        return this.zzacs;
    }

    public final boolean zzft() {
        zzcl();
        return this.zzact;
    }
}
