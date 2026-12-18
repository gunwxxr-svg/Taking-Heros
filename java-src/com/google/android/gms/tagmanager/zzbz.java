package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzsw;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
final class zzbz extends Thread implements zzby {
    private static zzbz zzbce;
    private volatile boolean closed;
    private final LinkedBlockingQueue<Runnable> zzbcc;
    private volatile boolean zzbcd;
    private volatile zzcb zzbcf;
    private final Context zzri;

    static zzbz zzu(Context context) {
        if (zzbce == null) {
            zzbce = new zzbz(context);
        }
        return zzbce;
    }

    private zzbz(Context context) {
        super("GAThread");
        this.zzbcc = new LinkedBlockingQueue<>();
        this.zzbcd = false;
        this.closed = false;
        if (context != null) {
            this.zzri = context.getApplicationContext();
        } else {
            this.zzri = context;
        }
        start();
    }

    @Override // com.google.android.gms.tagmanager.zzby
    public final void zzdp(String str) {
        zzh(new zzca(this, this, System.currentTimeMillis(), str));
    }

    @Override // com.google.android.gms.tagmanager.zzby
    public final void zzh(Runnable runnable) {
        this.zzbcc.add(runnable);
    }

    /* JADX INFO: Infinite loop detected, blocks: 21, insns: 0 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String str;
        while (true) {
            boolean z = this.closed;
            try {
                try {
                    Runnable runnableTake = this.zzbcc.take();
                    if (!this.zzbcd) {
                        runnableTake.run();
                    }
                } catch (InterruptedException e) {
                    zzdi.zzdi(e.toString());
                }
            } catch (Exception e2) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                PrintStream printStream = new PrintStream(byteArrayOutputStream);
                zzsw.zza(e2, printStream);
                printStream.flush();
                String strValueOf = String.valueOf(new String(byteArrayOutputStream.toByteArray()));
                if (strValueOf.length() != 0) {
                    str = "Error on Google TagManager Thread: ".concat(strValueOf);
                } else {
                    str = new String("Error on Google TagManager Thread: ");
                }
                zzdi.e(str);
                zzdi.e("Google TagManager is shutting down.");
                this.zzbcd = true;
            }
        }
    }
}
