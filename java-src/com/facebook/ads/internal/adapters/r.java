package com.facebook.ads.internal.adapters;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.internal.w.b.w;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class r extends b {
    private final com.facebook.ads.internal.s.c c;
    private final w d;
    private com.facebook.ads.internal.adapters.b.q e;

    public r(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.x.a aVar, w wVar, c cVar2) {
        super(context, cVar2, aVar);
        this.c = cVar;
        this.d = wVar;
    }

    public void a(com.facebook.ads.internal.adapters.b.q qVar) {
        this.e = qVar;
    }

    @Override // com.facebook.ads.internal.adapters.b
    protected void a(Map<String, String> map) {
        if (this.e == null || TextUtils.isEmpty(this.e.a())) {
            return;
        }
        map.put("touch", com.facebook.ads.internal.w.b.k.a(this.d.e()));
        this.c.a(this.e.a(), map);
    }
}
