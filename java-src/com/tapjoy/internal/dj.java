package com.tapjoy.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dj extends dn {
    public abstract dq a(int i);

    @Override // com.tapjoy.internal.dn
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return dp.a(((dq) obj).a());
    }

    @Override // com.tapjoy.internal.dn
    public final /* synthetic */ void a(dp dpVar, Object obj) {
        dpVar.c(((dq) obj).a());
    }

    protected dj(Class cls) {
        super(dk.a, cls);
    }

    @Override // com.tapjoy.internal.dn
    public final /* synthetic */ Object a(Cdo cdo) {
        int iD = cdo.d();
        dq dqVarA = a(iD);
        if (dqVarA != null) {
            return dqVarA;
        }
        throw new dn.a(iD, this.a);
    }
}
