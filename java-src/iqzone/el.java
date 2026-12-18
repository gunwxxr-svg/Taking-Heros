package iqzone;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VastVideoConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
public class el implements Serializable {
    private static final long serialVersionUID = 1;
    private final ArrayList<String> a = new ArrayList<>();
    private final ArrayList<eh> b = new ArrayList<>();
    private final ArrayList<ef> c = new ArrayList<>();
    private final ArrayList<String> d = new ArrayList<>();
    private final ArrayList<String> e = new ArrayList<>();
    private final ArrayList<String> f = new ArrayList<>();
    private String g;
    private String h;
    private eg i;
    private String j;
    private String k;

    public void a(List<String> impressionTrackers) {
        this.a.addAll(impressionTrackers);
    }

    public void b(List<eh> fractionalTrackers) {
        this.b.addAll(fractionalTrackers);
    }

    public void c(List<ef> absoluteTrackers) {
        this.c.addAll(absoluteTrackers);
    }

    public void d(List<String> completeTrackers) {
        this.d.addAll(completeTrackers);
    }

    public void e(List<String> closeTrackers) {
        this.e.addAll(closeTrackers);
    }

    public void f(List<String> clickTrackers) {
        this.f.addAll(clickTrackers);
    }

    public void a(String clickThroughUrl) {
        this.g = clickThroughUrl;
    }

    public void b(String networkMediaFileUrl) {
        this.h = networkMediaFileUrl;
    }

    public void a(eg vastCompanionAd) {
        this.i = vastCompanionAd;
    }

    public List<String> a() {
        return this.a;
    }

    public ArrayList<ef> b() {
        return this.c;
    }

    public ArrayList<eh> c() {
        return this.b;
    }

    public List<String> d() {
        return this.d;
    }

    public List<String> e() {
        return this.e;
    }

    public List<String> f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    public String h() {
        return this.h;
    }

    public eg i() {
        return this.i;
    }

    public void c(String networkAudioFileUrl) {
        this.j = networkAudioFileUrl;
    }

    public void d(String networkImageFileUrl) {
        this.k = networkImageFileUrl;
    }

    public String j() {
        return this.j;
    }

    public String k() {
        return this.k;
    }
}
