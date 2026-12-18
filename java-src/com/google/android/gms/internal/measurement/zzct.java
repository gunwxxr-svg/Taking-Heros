package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.appnext.base.b.c;

/* JADX INFO: loaded from: classes2.dex */
public final class zzct extends zzau {
    private SharedPreferences zzabr;
    private long zzabs;
    private long zzabt;
    private final zzcv zzabu;

    protected zzct(zzaw zzawVar) {
        super(zzawVar);
        this.zzabt = -1L;
        this.zzabu = new zzcv(this, c.jt, zzcf.zzaak.get().longValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        this.zzabr = getContext().getSharedPreferences("com.google.android.gms.analytics.prefs", 0);
    }

    public final long zzff() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (this.zzabs == 0) {
            long j = this.zzabr.getLong("first_run", 0L);
            if (j != 0) {
                this.zzabs = j;
            } else {
                long jCurrentTimeMillis = zzbx().currentTimeMillis();
                SharedPreferences.Editor editorEdit = this.zzabr.edit();
                editorEdit.putLong("first_run", jCurrentTimeMillis);
                if (!editorEdit.commit()) {
                    zzt("Failed to commit first run time");
                }
                this.zzabs = jCurrentTimeMillis;
            }
        }
        return this.zzabs;
    }

    public final zzdc zzfg() {
        return new zzdc(zzbx(), zzff());
    }

    public final long zzfh() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (this.zzabt == -1) {
            this.zzabt = this.zzabr.getLong("last_dispatch", 0L);
        }
        return this.zzabt;
    }

    public final void zzfi() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        long jCurrentTimeMillis = zzbx().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zzabr.edit();
        editorEdit.putLong("last_dispatch", jCurrentTimeMillis);
        editorEdit.apply();
        this.zzabt = jCurrentTimeMillis;
    }

    public final String zzfj() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        String string = this.zzabr.getString("installation_campaign", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    public final void zzac(String str) {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        SharedPreferences.Editor editorEdit = this.zzabr.edit();
        if (TextUtils.isEmpty(str)) {
            editorEdit.remove("installation_campaign");
        } else {
            editorEdit.putString("installation_campaign", str);
        }
        if (!editorEdit.commit()) {
            zzt("Failed to commit campaign data");
        }
    }

    public final zzcv zzfk() {
        return this.zzabu;
    }
}
