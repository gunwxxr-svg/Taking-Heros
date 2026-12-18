package iqzone;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: VastAbsoluteProgressTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class ef extends ej implements Serializable, Comparable<ef> {
    private static final long serialVersionUID = 0;
    private final int b;

    public ef(String trackingUrl, int trackingMilliseconds) {
        super(trackingUrl);
        ee.a(trackingMilliseconds >= 0);
        this.b = trackingMilliseconds;
    }

    public int a() {
        return this.b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ef other) {
        int you = other.a();
        int me = a();
        return me - you;
    }

    public String toString() {
        return String.format(Locale.US, "%dms: %s", Integer.valueOf(this.b), this.a);
    }
}
