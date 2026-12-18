package com.google.obf;

import com.mintegral.msdk.base.entity.CampaignEx;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class df implements dj {
    private final di a;
    private RandomAccessFile b;
    private String c;
    private long d;
    private boolean e;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public df() {
        this(null);
    }

    public df(di diVar) {
        this.a = diVar;
    }

    @Override // com.google.obf.da
    public long a(db dbVar) throws a {
        try {
            this.c = dbVar.a.toString();
            this.b = new RandomAccessFile(dbVar.a.getPath(), CampaignEx.JSON_KEY_AD_R);
            this.b.seek(dbVar.d);
            this.d = dbVar.e == -1 ? this.b.length() - dbVar.d : dbVar.e;
            if (this.d < 0) {
                throw new EOFException();
            }
            this.e = true;
            if (this.a != null) {
                this.a.a();
            }
            return this.d;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.google.obf.da
    public int a(byte[] bArr, int i, int i2) throws a {
        if (this.d == 0) {
            return -1;
        }
        try {
            int i3 = this.b.read(bArr, i, (int) Math.min(this.d, i2));
            if (i3 > 0) {
                this.d -= (long) i3;
                if (this.a != null) {
                    this.a.a(i3);
                    return i3;
                }
                return i3;
            }
            return i3;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.google.obf.da
    public void a() throws a {
        this.c = null;
        try {
            if (this.b != null) {
                try {
                    this.b.close();
                    this.b = null;
                    if (this.e) {
                        this.e = false;
                        if (this.a != null) {
                            this.a.b();
                        }
                    }
                } catch (IOException e) {
                    throw new a(e);
                }
            }
        } catch (Throwable th) {
            this.b = null;
            if (this.e) {
                this.e = false;
                if (this.a != null) {
                    this.a.b();
                }
            }
            throw th;
        }
    }
}
