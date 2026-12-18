package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.ui.VungleActivity;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hl extends hk {
    public final String c;
    public boolean d = false;
    private final gb e;
    private final ed f;
    private final dx g;
    private final ek h;
    private Context i;

    public hl(gb gbVar, ed edVar, dx dxVar, ek ekVar, String str, Context context) {
        this.e = gbVar;
        this.f = edVar;
        this.g = dxVar;
        this.h = ekVar;
        this.c = str;
        this.i = context;
    }

    @Override // com.tapjoy.internal.cf
    public final String c() {
        return VungleActivity.PLACEMENT_EXTRA;
    }

    @Override // com.tapjoy.internal.hk, com.tapjoy.internal.cf
    public final Map e() {
        Map mapE = super.e();
        mapE.put(TJAdUnitConstants.String.VIDEO_INFO, new br(gr.a(this.f)));
        mapE.put("app", new br(gr.a(this.g)));
        mapE.put("user", new br(gr.a(this.h)));
        mapE.put(VungleActivity.PLACEMENT_EXTRA, this.c);
        return mapE;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class a {
        public gi a;
        public final List b;

        public a(gi giVar, List list) {
            this.a = giVar;
            this.b = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.hk, com.tapjoy.internal.ce
    public final /* synthetic */ Object a(bs bsVar) {
        bsVar.h();
        List listC = null;
        gt gtVar = null;
        gw gwVar = null;
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("interstitial".equals(strL)) {
                gwVar = (gw) bsVar.a(gw.n);
            } else if ("contextual_button".equals(strL)) {
                gtVar = (gt) bsVar.a(gt.d);
            } else if ("enabled_placements".equals(strL)) {
                listC = bsVar.c();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
        if (gwVar != null && (gwVar.a() || gwVar.b())) {
            return new a(new gg(this.e, this.c, gwVar, this.i), listC);
        }
        if (gtVar != null) {
            return new a(new fx(this.e, this.c, gtVar, this.i), listC);
        }
        return new a(new gh(), listC);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.hk, com.tapjoy.internal.cf
    public final /* synthetic */ Object f() {
        a aVar = (a) super.f();
        if (!(aVar.a instanceof gh)) {
            aVar.a.b();
            if (!aVar.a.c()) {
                new Object[1][0] = this.c;
                aVar.a = new gh();
            }
        }
        return aVar;
    }
}
