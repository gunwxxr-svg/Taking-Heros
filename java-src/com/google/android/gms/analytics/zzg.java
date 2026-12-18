package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzg {
    private final zzj zzry;
    private final Clock zzrz;
    private boolean zzsa;
    private long zzsb;
    private long zzsc;
    private long zzsd;
    private long zzse;
    private long zzsf;
    private boolean zzsg;
    private final Map<Class<? extends zzi>, zzi> zzsh;
    private final List<zzo> zzsi;

    @VisibleForTesting
    public final zzg zzs() {
        return new zzg(this);
    }

    @VisibleForTesting
    public final void zza(zzi zziVar) {
        Preconditions.checkNotNull(zziVar);
        Class<?> cls = zziVar.getClass();
        if (cls.getSuperclass() != zzi.class) {
            throw new IllegalArgumentException();
        }
        zziVar.zzb(zzb(cls));
    }

    @VisibleForTesting
    public final <T extends zzi> T zza(Class<T> cls) {
        return (T) this.zzsh.get(cls);
    }

    @VisibleForTesting
    public final <T extends zzi> T zzb(Class<T> cls) {
        T t = (T) this.zzsh.get(cls);
        if (t == null) {
            T t2 = (T) zzc(cls);
            this.zzsh.put((Class<? extends zzi>) cls, t2);
            return t2;
        }
        return t;
    }

    @VisibleForTesting
    public final Collection<zzi> zzt() {
        return this.zzsh.values();
    }

    public final List<zzo> zzu() {
        return this.zzsi;
    }

    @VisibleForTesting
    public final long zzv() {
        return this.zzsb;
    }

    @VisibleForTesting
    public final void zza(long j) {
        this.zzsc = j;
    }

    @VisibleForTesting
    public final void zzw() {
        this.zzry.zzac().zze(this);
    }

    @VisibleForTesting
    zzg(zzj zzjVar, Clock clock) {
        Preconditions.checkNotNull(zzjVar);
        Preconditions.checkNotNull(clock);
        this.zzry = zzjVar;
        this.zzrz = clock;
        this.zzse = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;
        this.zzsf = 3024000000L;
        this.zzsh = new HashMap();
        this.zzsi = new ArrayList();
    }

    private zzg(zzg zzgVar) {
        this.zzry = zzgVar.zzry;
        this.zzrz = zzgVar.zzrz;
        this.zzsb = zzgVar.zzsb;
        this.zzsc = zzgVar.zzsc;
        this.zzsd = zzgVar.zzsd;
        this.zzse = zzgVar.zzse;
        this.zzsf = zzgVar.zzsf;
        this.zzsi = new ArrayList(zzgVar.zzsi);
        this.zzsh = new HashMap(zzgVar.zzsh.size());
        for (Map.Entry<Class<? extends zzi>, zzi> entry : zzgVar.zzsh.entrySet()) {
            zzi zziVarZzc = zzc(entry.getKey());
            entry.getValue().zzb(zziVarZzc);
            this.zzsh.put(entry.getKey(), zziVarZzc);
        }
    }

    @TargetApi(19)
    private static <T extends zzi> T zzc(Class<T> cls) {
        try {
            return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            if (e instanceof InstantiationException) {
                throw new IllegalArgumentException("dataType doesn't have default constructor", e);
            }
            if (e instanceof IllegalAccessException) {
                throw new IllegalArgumentException("dataType default constructor is not accessible", e);
            }
            if (Build.VERSION.SDK_INT >= 19 && (e instanceof ReflectiveOperationException)) {
                throw new IllegalArgumentException("Linkage exception", e);
            }
            throw new RuntimeException(e);
        }
    }

    @VisibleForTesting
    public final boolean zzx() {
        return this.zzsa;
    }

    @VisibleForTesting
    final void zzy() {
        this.zzsd = this.zzrz.elapsedRealtime();
        if (this.zzsc != 0) {
            this.zzsb = this.zzsc;
        } else {
            this.zzsb = this.zzrz.currentTimeMillis();
        }
        this.zzsa = true;
    }

    final zzj zzz() {
        return this.zzry;
    }

    @VisibleForTesting
    final boolean zzaa() {
        return this.zzsg;
    }

    @VisibleForTesting
    final void zzab() {
        this.zzsg = true;
    }
}
