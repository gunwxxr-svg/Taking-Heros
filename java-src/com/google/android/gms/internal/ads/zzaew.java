package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.IOUtils;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzaew implements Runnable {
    private final /* synthetic */ OutputStream zzcfw;
    private final /* synthetic */ byte[] zzcfx;

    zzaew(zzaev zzaevVar, OutputStream outputStream, byte[] bArr) {
        this.zzcfw = outputStream;
        this.zzcfx = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        DataOutputStream dataOutputStream;
        try {
            try {
                dataOutputStream = new DataOutputStream(this.zzcfw);
                try {
                    dataOutputStream.writeInt(this.zzcfx.length);
                    dataOutputStream.write(this.zzcfx);
                    IOUtils.closeQuietly(dataOutputStream);
                } catch (IOException e) {
                    e = e;
                    zzakb.zzb("Error transporting the ad response", e);
                    com.google.android.gms.ads.internal.zzbv.zzeo().zza(e, "LargeParcelTeleporter.pipeData.1");
                    if (dataOutputStream == null) {
                        IOUtils.closeQuietly(this.zzcfw);
                    } else {
                        IOUtils.closeQuietly(dataOutputStream);
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (dataOutputStream == null) {
                    IOUtils.closeQuietly(this.zzcfw);
                } else {
                    IOUtils.closeQuietly(dataOutputStream);
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            dataOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream = null;
            if (dataOutputStream == null) {
                IOUtils.closeQuietly(this.zzcfw);
            } else {
                IOUtils.closeQuietly(dataOutputStream);
            }
            throw th;
        }
    }
}
