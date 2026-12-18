package iqzone;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TerminationType.java */
/* JADX INFO: loaded from: classes3.dex */
public class fq implements Serializable {
    private static final long serialVersionUID = -4358485432175755322L;
    private final int a;
    private final int b;
    private final String c;
    private final int d;
    private final int e;
    private final List<Integer> f;
    private final int g;
    private final int h;
    private final int i;
    private int j;
    private int k;
    private final boolean l;

    public fq(int sourceTypeID, int partnerAdSourceId, String partnerAdSourceAccountId, int priority, int refreshInterval, List<Integer> adTypePriority, int triggerID, int firstPercentage, int subsequentPercentage, boolean kitkatRMEnable, int groupID, int groupWeight) {
        this.j = 100;
        this.k = 100;
        this.h = groupID;
        this.i = groupWeight;
        this.l = kitkatRMEnable;
        this.j = firstPercentage;
        this.k = subsequentPercentage;
        this.f = new ArrayList(adTypePriority);
        this.e = refreshInterval;
        this.a = sourceTypeID;
        this.c = partnerAdSourceAccountId;
        this.b = partnerAdSourceId;
        this.d = priority;
        this.g = triggerID;
    }

    public int a() {
        return this.g;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public List<Integer> d() {
        return new ArrayList(this.f);
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public int hashCode() {
        return String.valueOf(c()).hashCode();
    }

    public int h() {
        return this.j;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.h;
    }

    public int k() {
        return this.i;
    }

    public boolean l() {
        return this.l;
    }

    public boolean equals(Object obj) {
        if (obj instanceof fq) {
            fq other = (fq) obj;
            if (other.c() == c()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
