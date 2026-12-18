package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: StandardAdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dh extends ak {

    @Nullable
    private String J;
    private JSONObject K;

    @NonNull
    private final ArrayList<com.my.target.core.models.banners.c> D = new ArrayList<>();
    private int F = 60;
    private boolean G = true;
    private boolean H = true;
    private int I = 1;

    @NonNull
    private final dg E = new dg();

    @NonNull
    public static dh v() {
        return new dh();
    }

    private dh() {
    }

    @NonNull
    public final dg w() {
        return this.E;
    }

    public final void i(int i) {
        this.F = i;
    }

    public final void g(boolean z) {
        this.G = z;
    }

    public final void h(boolean z) {
        this.H = z;
    }

    public final void setAnimationType(int animationType) {
        this.I = animationType;
    }

    public final int x() {
        return this.F;
    }

    public final boolean y() {
        return this.G;
    }

    public final boolean z() {
        return this.H;
    }

    public final int A() {
        return this.I;
    }

    public final void setHtml(@Nullable String html) {
        this.J = html;
    }

    @Nullable
    public final String getHtml() {
        return this.J;
    }

    public final void setRawData(JSONObject rawData) {
        this.K = rawData;
    }

    public final JSONObject getRawData() {
        return this.K;
    }

    public final void a(@NonNull com.my.target.core.models.banners.c cVar) {
        this.D.add(cVar);
    }

    public final void b(@NonNull com.my.target.core.models.banners.c cVar) {
        this.D.remove(cVar);
    }

    @NonNull
    public final List<com.my.target.core.models.banners.c> R() {
        return new ArrayList(this.D);
    }

    @Override // com.my.target.ak
    public final int getBannersCount() {
        return this.D.size();
    }
}
