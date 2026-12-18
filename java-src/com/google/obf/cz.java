package com.google.obf;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class cz implements dj {
    private final ContentResolver a;
    private final di b;
    private AssetFileDescriptor c;
    private InputStream d;
    private String e;
    private long f;
    private boolean g;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public cz(Context context, di diVar) {
        this.a = context.getContentResolver();
        this.b = diVar;
    }

    @Override // com.google.obf.da
    public long a(db dbVar) throws a {
        try {
            this.e = dbVar.a.toString();
            this.c = this.a.openAssetFileDescriptor(dbVar.a, CampaignEx.JSON_KEY_AD_R);
            this.d = new FileInputStream(this.c.getFileDescriptor());
            if (this.d.skip(dbVar.d) < dbVar.d) {
                throw new EOFException();
            }
            if (dbVar.e != -1) {
                this.f = dbVar.e;
            } else {
                this.f = this.d.available();
                if (this.f == 0) {
                    this.f = -1L;
                }
            }
            this.g = true;
            if (this.b != null) {
                this.b.a();
            }
            return this.f;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.google.obf.da
    public int a(byte[] bArr, int i, int i2) throws a {
        if (this.f == 0) {
            return -1;
        }
        try {
            if (this.f != -1) {
                i2 = (int) Math.min(this.f, i2);
            }
            int i3 = this.d.read(bArr, i, i2);
            if (i3 > 0) {
                if (this.f != -1) {
                    this.f -= (long) i3;
                }
                if (this.b != null) {
                    this.b.a(i3);
                    return i3;
                }
                return i3;
            }
            return i3;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004b */
    @Override // com.google.obf.da
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() throws com.google.obf.cz.a {
        /*
            r4 = this;
            r3 = 0
            r2 = 0
            r4.e = r2
            java.io.InputStream r0 = r4.d     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
            if (r0 == 0) goto Ld
            java.io.InputStream r0 = r4.d     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
            r0.close()     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
        Ld:
            r4.d = r2
            android.content.res.AssetFileDescriptor r0 = r4.c     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L31
            if (r0 == 0) goto L18
            android.content.res.AssetFileDescriptor r0 = r4.c     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L31
            r0.close()     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L31
        L18:
            r4.c = r2
            boolean r0 = r4.g
            if (r0 == 0) goto L29
            r4.g = r3
            com.google.obf.di r0 = r4.b
            if (r0 == 0) goto L29
            com.google.obf.di r0 = r4.b
            r0.b()
        L29:
            return
        L2a:
            r0 = move-exception
            com.google.obf.cz$a r1 = new com.google.obf.cz$a     // Catch: java.lang.Throwable -> L31
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r1     // Catch: java.lang.Throwable -> L31
        L31:
            r0 = move-exception
            r4.c = r2
            boolean r1 = r4.g
            if (r1 == 0) goto L43
            r4.g = r3
            com.google.obf.di r1 = r4.b
            if (r1 == 0) goto L43
            com.google.obf.di r1 = r4.b
            r1.b()
        L43:
            throw r0
        L44:
            r0 = move-exception
            com.google.obf.cz$a r1 = new com.google.obf.cz$a     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            throw r1     // Catch: java.lang.Throwable -> L4b
        L4b:
            r0 = move-exception
            r4.d = r2
            android.content.res.AssetFileDescriptor r1 = r4.c     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L70
            if (r1 == 0) goto L57
            android.content.res.AssetFileDescriptor r1 = r4.c     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L70
            r1.close()     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L70
        L57:
            r4.c = r2
            boolean r1 = r4.g
            if (r1 == 0) goto L68
            r4.g = r3
            com.google.obf.di r1 = r4.b
            if (r1 == 0) goto L68
            com.google.obf.di r1 = r4.b
            r1.b()
        L68:
            throw r0
        L69:
            r0 = move-exception
            com.google.obf.cz$a r1 = new com.google.obf.cz$a     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
            throw r1     // Catch: java.lang.Throwable -> L70
        L70:
            r0 = move-exception
            r4.c = r2
            boolean r1 = r4.g
            if (r1 == 0) goto L82
            r4.g = r3
            com.google.obf.di r1 = r4.b
            if (r1 == 0) goto L82
            com.google.obf.di r1 = r4.b
            r1.b()
        L82:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.obf.cz.a():void");
    }
}
