package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzrq;
import com.google.android.gms.internal.measurement.zzrr;
import com.google.android.gms.internal.measurement.zzrw;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzy extends BasePendingResult<ContainerHolder> {
    private final String zzazf;
    private long zzazk;
    private final Looper zzazn;
    private final TagManager zzazt;
    private final zzaf zzazw;
    private final zzej zzazx;
    private final int zzazy;
    private final zzai zzazz;
    private zzah zzbaa;
    private zzrr zzbab;
    private volatile zzv zzbac;
    private volatile boolean zzbad;
    private com.google.android.gms.internal.measurement.zzo zzbae;
    private String zzbaf;
    private zzag zzbag;
    private zzac zzbah;
    private final Context zzri;
    private final Clock zzrz;

    public zzy(Context context, TagManager tagManager, Looper looper, String str, int i, zzal zzalVar) {
        this(context, tagManager, looper, str, i, new zzex(context, str), new zzes(context, str, zzalVar), new zzrr(context), DefaultClock.getInstance(), new zzdg(1, 5, TapjoyConstants.PAID_APP_TIME, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, "refreshing", DefaultClock.getInstance()), new zzai(context, str));
        this.zzbab.zzfd(zzalVar.zznv());
    }

    @VisibleForTesting
    private zzy(Context context, TagManager tagManager, Looper looper, String str, int i, zzah zzahVar, zzag zzagVar, zzrr zzrrVar, Clock clock, zzej zzejVar, zzai zzaiVar) {
        super(looper == null ? Looper.getMainLooper() : looper);
        this.zzri = context;
        this.zzazt = tagManager;
        this.zzazn = looper == null ? Looper.getMainLooper() : looper;
        this.zzazf = str;
        this.zzazy = i;
        this.zzbaa = zzahVar;
        this.zzbag = zzagVar;
        this.zzbab = zzrrVar;
        this.zzazw = new zzaf(this, null);
        this.zzbae = new com.google.android.gms.internal.measurement.zzo();
        this.zzrz = clock;
        this.zzazx = zzejVar;
        this.zzazz = zzaiVar;
        if (zznn()) {
            zzdb(zzeh.zzpc().zzpe());
        }
    }

    public final void zznk() {
        zzrw zzrwVarZzu = this.zzbaa.zzu(this.zzazy);
        if (zzrwVarZzu != null) {
            setResult(new zzv(this.zzazt, this.zzazn, new Container(this.zzri, this.zzazt.getDataLayer(), this.zzazf, 0L, zzrwVarZzu), new zzaa(this)));
        } else {
            zzdi.e("Default was requested, but no default container was found");
            setResult(createFailedResult(new Status(10, "Default was requested, but no default container was found", null)));
        }
        this.zzbag = null;
        this.zzbaa = null;
    }

    public final void zznl() {
        zzp(false);
    }

    public final void zznm() {
        zzp(true);
    }

    private final void zzp(boolean z) {
        zzz zzzVar = null;
        this.zzbaa.zza(new zzad(this, zzzVar));
        this.zzbag.zza(new zzae(this, zzzVar));
        zzrw zzrwVarZzu = this.zzbaa.zzu(this.zzazy);
        if (zzrwVarZzu != null) {
            this.zzbac = new zzv(this.zzazt, this.zzazn, new Container(this.zzri, this.zzazt.getDataLayer(), this.zzazf, 0L, zzrwVarZzu), this.zzazw);
        }
        this.zzbah = new zzab(this, z);
        if (zznn()) {
            this.zzbag.zza(0L, "");
        } else {
            this.zzbaa.zznp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0011 A[Catch: all -> 0x0068, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0005, B:7:0x000b, B:11:0x0011, B:13:0x0047, B:14:0x0054, B:16:0x005a, B:18:0x0062, B:23:0x006b), top: B:25:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[Catch: all -> 0x0068, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0005, B:7:0x000b, B:11:0x0011, B:13:0x0047, B:14:0x0054, B:16:0x005a, B:18:0x0062, B:23:0x006b), top: B:25:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x005a A[Catch: all -> 0x0068, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0005, B:7:0x000b, B:11:0x0011, B:13:0x0047, B:14:0x0054, B:16:0x005a, B:18:0x0062, B:23:0x006b), top: B:25:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x006b A[Catch: all -> 0x0068, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0005, B:7:0x000b, B:11:0x0011, B:13:0x0047, B:14:0x0054, B:16:0x005a, B:18:0x0062, B:23:0x006b), top: B:25:0x0003 }] */
    public final synchronized void zza(com.google.android.gms.internal.measurement.zzo zzoVar, long j, boolean z) {
        Container container;
        if (z) {
            boolean z2 = this.zzbad;
            if (isReady() || this.zzbac != null) {
                this.zzbae = zzoVar;
                this.zzazk = j;
                long jZznq = this.zzazz.zznq();
                zzap(Math.max(0L, Math.min(jZznq, (this.zzazk + jZznq) - this.zzrz.currentTimeMillis())));
                container = new Container(this.zzri, this.zzazt.getDataLayer(), this.zzazf, j, zzoVar);
                if (this.zzbac == null) {
                    this.zzbac = new zzv(this.zzazt, this.zzazn, container, this.zzazw);
                } else {
                    this.zzbac.zza(container);
                }
                if (!isReady() && this.zzbah.zzb(container)) {
                    setResult(this.zzbac);
                }
            }
        } else if (isReady()) {
            this.zzbae = zzoVar;
            this.zzazk = j;
            long jZznq2 = this.zzazz.zznq();
            zzap(Math.max(0L, Math.min(jZznq2, (this.zzazk + jZznq2) - this.zzrz.currentTimeMillis())));
            container = new Container(this.zzri, this.zzazt.getDataLayer(), this.zzazf, j, zzoVar);
            if (this.zzbac == null) {
                this.zzbac = new zzv(this.zzazt, this.zzazn, container, this.zzazw);
            } else {
                this.zzbac.zza(container);
            }
            if (!isReady()) {
                setResult(this.zzbac);
            }
        } else {
            this.zzbae = zzoVar;
            this.zzazk = j;
            long jZznq3 = this.zzazz.zznq();
            zzap(Math.max(0L, Math.min(jZznq3, (this.zzazk + jZznq3) - this.zzrz.currentTimeMillis())));
            container = new Container(this.zzri, this.zzazt.getDataLayer(), this.zzazf, j, zzoVar);
            if (this.zzbac == null) {
                this.zzbac = new zzv(this.zzazt, this.zzazn, container, this.zzazw);
            } else {
                this.zzbac.zza(container);
            }
            if (!isReady()) {
                setResult(this.zzbac);
            }
        }
        throw th;
    }

    @VisibleForTesting
    final synchronized void zzdb(String str) {
        this.zzbaf = str;
        if (this.zzbag != null) {
            this.zzbag.zzdc(str);
        }
    }

    final synchronized String zznh() {
        return this.zzbaf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzap(long j) {
        if (this.zzbag == null) {
            zzdi.zzab("Refresh requested, but no network load scheduler.");
        } else {
            this.zzbag.zza(j, this.zzbae.zzqh);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: a_, reason: merged with bridge method [inline-methods] */
    public final ContainerHolder createFailedResult(Status status) {
        if (this.zzbac != null) {
            return this.zzbac;
        }
        if (status == Status.RESULT_TIMEOUT) {
            zzdi.e("timer expired: setting result to failure");
        }
        return new zzv(status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zznn() {
        zzeh zzehVarZzpc = zzeh.zzpc();
        return (zzehVarZzpc.zzpd() == zzeh.zza.CONTAINER || zzehVarZzpc.zzpd() == zzeh.zza.CONTAINER_DEBUG) && this.zzazf.equals(zzehVarZzpc.getContainerId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zza(com.google.android.gms.internal.measurement.zzo zzoVar) {
        if (this.zzbaa != null) {
            zzrq zzrqVar = new zzrq();
            zzrqVar.zzbps = this.zzazk;
            zzrqVar.zzqg = new com.google.android.gms.internal.measurement.zzl();
            zzrqVar.zzbpt = zzoVar;
            this.zzbaa.zza(zzrqVar);
        }
    }
}
