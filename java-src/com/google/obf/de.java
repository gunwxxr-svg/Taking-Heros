package com.google.obf;

import android.content.Context;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class de implements dj {
    private final dj a;
    private final dj b;
    private final dj c;
    private final dj d;
    private dj e;

    public de(Context context, di diVar, String str, boolean z) {
        this(context, diVar, new dd(str, null, diVar, 8000, 8000, z));
    }

    public de(Context context, di diVar, dj djVar) {
        this.a = (dj) dl.a(djVar);
        this.b = new df(diVar);
        this.c = new cy(context, diVar);
        this.d = new cz(context, diVar);
    }

    @Override // com.google.obf.da
    public long a(db dbVar) throws IOException {
        dl.b(this.e == null);
        String scheme = dbVar.a.getScheme();
        if (ea.a(dbVar.a)) {
            if (dbVar.a.getPath().startsWith("/android_asset/")) {
                this.e = this.c;
            } else {
                this.e = this.b;
            }
        } else if ("asset".equals(scheme)) {
            this.e = this.c;
        } else if (AppLovinEventTypes.USER_VIEWED_CONTENT.equals(scheme)) {
            this.e = this.d;
        } else {
            this.e = this.a;
        }
        return this.e.a(dbVar);
    }

    @Override // com.google.obf.da
    public int a(byte[] bArr, int i, int i2) throws IOException {
        return this.e.a(bArr, i, i2);
    }

    @Override // com.google.obf.da
    public void a() throws IOException {
        if (this.e != null) {
            try {
                this.e.a();
            } finally {
                this.e = null;
            }
        }
    }
}
