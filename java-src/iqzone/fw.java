package iqzone;

import java.util.Map;

/* JADX INFO: compiled from: OAuthSolicitSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public class fw extends gb {
    private static final long serialVersionUID = -810190249358511153L;
    private final fz a;

    public fw(int engine, int renderEngine, fz request, fz oAuthRequest, Map<String, String> stripped) {
        super(engine, renderEngine, request, stripped);
        this.a = oAuthRequest;
    }

    public fz b() {
        return this.a;
    }
}
