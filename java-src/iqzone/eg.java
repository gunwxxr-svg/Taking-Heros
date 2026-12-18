package iqzone;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VastCompanionAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class eg implements Serializable {
    private static final long serialVersionUID = 0;
    private final Integer a;
    private final Integer b;
    private final String c;
    private final String d;
    private final ArrayList<String> e;

    public eg(Integer width, Integer height, String imageUrl, String clickThroughUrl, ArrayList<String> clickTrackers) {
        this.a = width;
        this.b = height;
        this.c = imageUrl;
        this.d = clickThroughUrl;
        this.e = clickTrackers;
    }

    public Integer a() {
        return this.a;
    }

    public Integer b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public List<String> e() {
        return this.e;
    }
}
