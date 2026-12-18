package iqzone;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SolicitResponse.java */
/* JADX INFO: loaded from: classes4.dex */
public class ga implements Serializable {
    private static final long serialVersionUID = -6827438601132953956L;
    private final Map<String, fx> a;

    public ga(Map<String, fx> properties) {
        this.a = new HashMap(properties);
    }
}
