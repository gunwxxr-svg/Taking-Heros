package com.google.obf;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class cy implements dj {
    private final AssetManager a;
    private final di b;
    private String c;
    private InputStream d;
    private long e;
    private boolean f;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public cy(Context context, di diVar) {
        this.a = context.getAssets();
        this.b = diVar;
    }

    @Override // com.google.obf.da
    public long a(db dbVar) throws a {
        try {
            this.c = dbVar.a.toString();
            String path = dbVar.a.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            this.c = dbVar.a.toString();
            this.d = this.a.open(path, 1);
            if (this.d.skip(dbVar.d) < dbVar.d) {
                throw new EOFException();
            }
            if (dbVar.e != -1) {
                this.e = dbVar.e;
            } else {
                this.e = this.d.available();
                if (this.e == 2147483647L) {
                    this.e = -1L;
                }
            }
            this.f = true;
            if (this.b != null) {
                this.b.a();
            }
            return this.e;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.google.obf.da
    public int a(byte[] bArr, int i, int i2) throws a {
        if (this.e == 0) {
            return -1;
        }
        try {
            if (this.e != -1) {
                i2 = (int) Math.min(this.e, i2);
            }
            int i3 = this.d.read(bArr, i, i2);
            if (i3 > 0) {
                if (this.e != -1) {
                    this.e -= (long) i3;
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

    @Override // com.google.obf.da
    public void a() throws a {
        this.c = null;
        try {
            if (this.d != null) {
                try {
                    this.d.close();
                    this.d = null;
                    if (this.f) {
                        this.f = false;
                        if (this.b != null) {
                            this.b.b();
                        }
                    }
                } catch (IOException e) {
                    throw new a(e);
                }
            }
        } catch (Throwable th) {
            this.d = null;
            if (this.f) {
                this.f = false;
                if (this.b != null) {
                    this.b.b();
                }
            }
            throw th;
        }
    }
}
