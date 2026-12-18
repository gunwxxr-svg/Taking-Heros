package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: DefaultSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fv implements fy, Serializable {
    private static final long serialVersionUID = 4231138971788339216L;
    private final int a;

    fv(int engine) {
        this.a = engine;
    }

    @Override // iqzone.fy
    public int a() {
        return this.a;
    }
}
