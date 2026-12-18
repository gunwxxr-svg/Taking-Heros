package com.google.obf;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hv {
    private final Context a;
    private final String b;
    private final Uri c;

    public hv(Context context, String str, Uri uri) {
        this.a = context;
        this.b = str;
        this.c = uri;
    }

    public x[] a(hf hfVar, Handler handler) {
        dc dcVar = new dc(65536);
        am amVar = new am(this.c, new de(this.a, null, this.b, true), dcVar, 16777216, handler, hfVar.d(), 0, new aj[0]);
        p pVar = new p(this.a, amVar, m.a, 1, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, handler, hfVar.e(), 50);
        l lVar = new l((u) amVar, m.a, (ac) null, true, handler, (l.a) hfVar.f(), z.a(this.a), 3);
        x[] xVarArr = new x[2];
        xVarArr[hf.g.TYPE_VIDEO.a()] = pVar;
        xVarArr[hf.g.TYPE_AUDIO.a()] = lVar;
        return xVarArr;
    }
}
