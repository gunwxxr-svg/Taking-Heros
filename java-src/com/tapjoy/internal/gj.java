package com.tapjoy.internal;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gj implements ck {
    public final gb a;
    private final Map c = Collections.synchronizedMap(new HashMap());
    private final Map d = cx.a();
    Set b = null;

    public gj(gb gbVar) {
        this.a = gbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tapjoy.internal.ck
    public void a(cf cfVar, hl.a aVar) {
        if (cfVar instanceof hl) {
            if (aVar.b != null) {
                List list = aVar.b;
                synchronized (this) {
                    this.b = list instanceof Collection ? new HashSet(cv.a(list)) : cy.a(list.iterator());
                }
            }
            hl hlVar = (hl) cfVar;
            String str = hlVar.c;
            boolean z = hlVar.d;
            this.d.remove(str);
            if (!z) {
                this.c.put(str, aVar.a);
            }
            gi giVar = aVar.a;
            gc gcVar = this.a.p;
            if (giVar instanceof gh) {
                fy.a("No content for \"{}\"", str);
                gcVar.a(str);
                return;
            }
            fy.a("New content for \"{}\" is ready", str);
            if (z) {
                giVar.a(gcVar, new ez());
                return;
            } else {
                gcVar.b(str);
                return;
            }
        }
        throw new IllegalStateException(cfVar.getClass().getName());
    }

    @Override // com.tapjoy.internal.ck
    public final void a(cf cfVar) {
        a(cfVar, new hl.a(new gh(), null));
    }
}
