package com.facebook.ads.internal.adapters;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    protected final c a;
    protected final com.facebook.ads.internal.x.a b;
    private final Context c;
    private boolean d;

    public b(Context context, c cVar, com.facebook.ads.internal.x.a aVar) {
        this.c = context;
        this.a = cVar;
        this.b = aVar;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        if (this.a != null) {
            this.a.a();
        }
        HashMap map = new HashMap();
        if (this.b != null) {
            this.b.a(map);
        }
        a(map);
        this.d = true;
        com.facebook.ads.internal.w.b.c.a(this.c, "Impression logged");
        if (this.a != null) {
            this.a.b();
        }
    }

    protected abstract void a(Map<String, String> map);
}
