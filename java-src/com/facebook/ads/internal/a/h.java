package com.facebook.ads.internal.a;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends b {
    protected final m d;

    public h(Context context, com.facebook.ads.internal.s.c cVar, String str, @Nullable m mVar) {
        super(context, cVar, str);
        this.d = mVar;
    }

    @Override // com.facebook.ads.internal.a.b
    public final void a() {
        if (this.d != null) {
            this.d.a(this.c);
        }
        e();
    }

    protected final void a(Map<String, String> map, @Nullable a aVar) {
        if (!TextUtils.isEmpty(this.c)) {
            if (this instanceof f) {
                this.b.h(this.c, map);
            } else {
                this.b.c(this.c, map);
            }
            boolean zA = a.a(aVar);
            if (this.d != null) {
                this.d.a(aVar);
                if (zA) {
                    this.d.a();
                }
            } else {
                HashMap map2 = new HashMap();
                map2.put("leave_time", Long.toString(-1L));
                map2.put("back_time", Long.toString(-1L));
                map2.put("outcome", a.b.name());
                this.b.m(this.c, map2);
            }
        }
        com.facebook.ads.internal.w.b.c.a(this.a, "Click logged");
    }

    abstract void e();
}
