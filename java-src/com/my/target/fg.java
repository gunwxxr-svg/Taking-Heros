package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAppwallAdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fg extends ak {
    private boolean bV;

    @NonNull
    private final ArrayList<com.my.target.core.models.banners.i> banners = new ArrayList<>();

    @NonNull
    private final ArrayList<Pair<String, String>> e = new ArrayList<>();

    @Nullable
    private JSONObject f;

    @Nullable
    private String g;

    @Nullable
    private String h;

    @Nullable
    private String i;

    @Nullable
    private String j;

    @Nullable
    private String k;

    @NonNull
    private final String name;

    @Nullable
    private String title;

    @NonNull
    public static fg a(@NonNull String str) {
        return new fg(str);
    }

    private fg(@NonNull String str) {
        this.name = str;
    }

    public final void setRawData(@Nullable JSONObject rawData) {
        this.f = rawData;
    }

    @Nullable
    public final JSONObject getRawData() {
        return this.f;
    }

    public final boolean C() {
        return this.bV;
    }

    public final void d(boolean cached) {
        this.bV = cached;
    }

    @NonNull
    public final String getName() {
        return this.name;
    }

    public final void a(@NonNull com.my.target.core.models.banners.i iVar) {
        this.banners.add(iVar);
    }

    @NonNull
    public final List<com.my.target.core.models.banners.i> R() {
        return new ArrayList(this.banners);
    }

    @Override // com.my.target.ak
    public final int getBannersCount() {
        return this.banners.size();
    }

    public final void setTitle(@Nullable String title) {
        this.title = title;
    }

    public final void b(@Nullable String str) {
        this.g = str;
    }

    public final void c(@Nullable String str) {
        this.h = str;
    }

    public final void d(@Nullable String str) {
        this.i = str;
    }

    public final void e(@Nullable String str) {
        this.j = str;
    }

    public final void f(@Nullable String str) {
        this.k = str;
    }

    @NonNull
    public final ArrayList<Pair<String, String>> f() {
        return this.e;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String g() {
        return this.g;
    }

    @Nullable
    public final String h() {
        return this.h;
    }

    @Nullable
    public final String i() {
        return this.i;
    }

    @Nullable
    public final String j() {
        return this.j;
    }

    @Nullable
    public final String k() {
        return this.k;
    }

    @Nullable
    public final String g(@NonNull String str) {
        for (Pair<String, String> pair : this.e) {
            if (str.equals(pair.first)) {
                return (String) pair.second;
            }
        }
        return null;
    }
}
