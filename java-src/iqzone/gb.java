package iqzone;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SolicitSchema.java */
/* JADX INFO: loaded from: classes4.dex */
public class gb extends fv {
    private static final long serialVersionUID = 6085880557202244195L;
    private final fz a;
    private final Map<String, String> b;
    private int c;

    public gb(int engine, int renderEngine, fz request, Map<String, String> stripped) {
        super(engine);
        this.c = renderEngine;
        this.a = request;
        this.b = new HashMap(stripped);
    }

    public fz d() {
        return this.a;
    }

    @Override // iqzone.fy
    public int c() {
        return this.c;
    }

    public Map<String, String> e() {
        return new HashMap(this.b);
    }
}
