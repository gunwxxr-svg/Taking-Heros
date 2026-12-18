package com.google.android.gms.internal.measurement;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsw {
    private static final zzsx zzbrt;
    private static final int zzbru;

    /* JADX INFO: loaded from: classes4.dex */
    static final class zza extends zzsx {
        zza() {
        }

        @Override // com.google.android.gms.internal.measurement.zzsx
        public final void zza(Throwable th, PrintStream printStream) {
            th.printStackTrace(printStream);
        }
    }

    public static void zza(Throwable th, PrintStream printStream) {
        zzbrt.zza(th, printStream);
    }

    private static Integer zztk() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }

    static {
        zzsx zzaVar;
        Integer numZztk = null;
        try {
            numZztk = zztk();
            if (numZztk != null && numZztk.intValue() >= 19) {
                zzaVar = new zztb();
            } else {
                if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                    zzaVar = new zzta();
                } else {
                    zzaVar = new zza();
                }
            }
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = zza.class.getName();
            printStream.println(new StringBuilder(String.valueOf(name).length() + 132).append("An error has occured when initializing the try-with-resources desuguring strategy. The default strategy ").append(name).append("will be used. The error is: ").toString());
            th.printStackTrace(System.err);
            zzaVar = new zza();
        }
        zzbrt = zzaVar;
        zzbru = numZztk == null ? 1 : numZztk.intValue();
    }
}
