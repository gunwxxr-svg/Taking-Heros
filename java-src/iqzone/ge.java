package iqzone;

import java.util.Map;

/* JADX INFO: compiled from: DefaultLoadedAd.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ge implements gj {
    private final Map<String, String> a;

    public ge(Map<String, String> responseProperties) {
        this.a = responseProperties;
    }

    public Map<String, String> b() {
        return this.a;
    }
}
