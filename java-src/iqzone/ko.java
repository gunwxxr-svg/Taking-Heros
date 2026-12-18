package iqzone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;

/* JADX INFO: compiled from: ResourceRequestHandler.java */
/* JADX INFO: loaded from: classes4.dex */
class ko extends kn {
    private final Context a;

    ko(Context context) {
        this.a = context;
    }

    @Override // iqzone.kn
    public boolean a(kl data) {
        if (data.e != 0) {
            return true;
        }
        return "android.resource".equals(data.d.getScheme());
    }

    @Override // iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        Resources res = kt.a(this.a, request);
        int id = kt.a(res, request);
        return new kn.a(a(res, id, request), ki.d.b);
    }

    private static Bitmap a(Resources resources, int id, kl data) {
        BitmapFactory.Options options = c(data);
        if (a(options)) {
            BitmapFactory.decodeResource(resources, id, options);
            a(data.h, data.i, options, data);
        }
        return BitmapFactory.decodeResource(resources, id, options);
    }
}
