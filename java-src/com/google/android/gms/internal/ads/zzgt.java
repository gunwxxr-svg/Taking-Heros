package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzgt {

    @VisibleForTesting
    private ByteArrayOutputStream zzajc = new ByteArrayOutputStream(4096);

    @VisibleForTesting
    private Base64OutputStream zzajd = new Base64OutputStream(this.zzajc, 10);

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        try {
            this.zzajd.close();
        } catch (IOException e) {
            zzakb.zzb("HashManager: Unable to convert to Base64.", e);
        }
        try {
            this.zzajc.close();
            string = this.zzajc.toString();
        } catch (IOException e2) {
            zzakb.zzb("HashManager: Unable to convert to Base64.", e2);
            string = "";
        } finally {
            this.zzajc = null;
            this.zzajd = null;
        }
        return string;
    }

    public final void write(byte[] bArr) throws IOException {
        this.zzajd.write(bArr);
    }
}
