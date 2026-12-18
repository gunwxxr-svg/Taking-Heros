package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class zza extends zzvm<zza, C0076zza> implements zzwv {
        private static final zza zznv = new zza();
        private static volatile zzxd<zza> zznw;
        private int zznr;
        private int zzns = 1;
        private int zznt;
        private int zznu;

        /* JADX INFO: loaded from: classes2.dex */
        public enum zzb implements zzvp {
            NO_CACHE(1),
            PRIVATE(2),
            PUBLIC(3);

            private static final zzvq<zzb> zzoa = new zze();
            private final int value;

            @Override // com.google.android.gms.internal.measurement.zzvp
            public final int zzc() {
                return this.value;
            }

            public static zzb zza(int i) {
                switch (i) {
                    case 1:
                        return NO_CACHE;
                    case 2:
                        return PRIVATE;
                    case 3:
                        return PUBLIC;
                    default:
                        return null;
                }
            }

            public static zzvr zzd() {
                return zzf.zzoc;
            }

            zzb(int i) {
                this.value = i;
            }
        }

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.zzc$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class C0076zza extends zzvm.zza<zza, C0076zza> implements zzwv {
            private C0076zza() {
                super(zza.zznv);
            }

            /* synthetic */ C0076zza(zzd zzdVar) {
                this();
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzvm
        protected final Object zza(int i, Object obj, Object obj2) {
            zzxd zzbVar;
            zzd zzdVar = null;
            switch (zzd.zznq[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0076zza(zzdVar);
                case 3:
                    return zza(zznv, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"zznr", "zzns", zzb.zzd(), "zznt", "zznu"});
                case 4:
                    return zznv;
                case 5:
                    zzxd<zza> zzxdVar = zznw;
                    if (zzxdVar == null) {
                        synchronized (zza.class) {
                            zzbVar = zznw;
                            if (zzbVar == null) {
                                zzbVar = new zzvm.zzb(zznv);
                                zznw = zzbVar;
                            }
                            break;
                        }
                        return zzbVar;
                    }
                    return zzxdVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzxd<zza> zza() {
            return (zzxd) zznv.zza(zzvm.zze.zzbyz, (Object) null, (Object) null);
        }

        static {
            zzvm.zza((Class<zza>) zza.class, zznv);
        }
    }
}
