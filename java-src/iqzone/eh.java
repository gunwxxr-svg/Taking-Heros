package iqzone;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: VastFractionalProgressTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class eh extends ej implements Serializable, Comparable<eh> {
    private static final long serialVersionUID = 0;
    private final float b;

    public eh(String trackingUrl, float trackingFraction) {
        super(trackingUrl);
        ee.a(trackingFraction >= 0.0f);
        this.b = trackingFraction;
    }

    public float a() {
        return this.b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(eh other) {
        float you = other.a();
        float me = a();
        return Double.compare(me, you);
    }

    public String toString() {
        return String.format(Locale.US, "%2f: %s", Float.valueOf(this.b), this.a);
    }
}
