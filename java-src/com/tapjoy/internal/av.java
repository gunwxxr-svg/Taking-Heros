package com.tapjoy.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class av implements as {
    protected abstract at a(Object obj, boolean z);

    @Override // com.tapjoy.internal.as
    public final Object a(Object obj) {
        at atVarA = a(obj, false);
        if (atVarA != null) {
            return atVarA.a();
        }
        return null;
    }

    @Override // com.tapjoy.internal.as
    public void a(Object obj, Object obj2) {
        a(obj, true).a(obj2);
    }
}
