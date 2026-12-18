package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: VastTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class ej implements Serializable {
    private static final long serialVersionUID = 0;
    public final String a;
    private boolean b;

    public ej(String trackingUrl) {
        ee.a(trackingUrl);
        this.a = trackingUrl;
    }

    public String b() {
        return this.a;
    }

    public void c() {
        this.b = true;
    }

    public boolean d() {
        return this.b;
    }
}
