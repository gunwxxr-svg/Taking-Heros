package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: InterstitialAdHtmlBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends d {

    @Nullable
    private String mraidSource;

    @NonNull
    public static f newBanner() {
        return new f();
    }

    private f() {
    }

    public final void setMraidSource(@Nullable String mraidSource) {
        this.mraidSource = mraidSource;
    }

    @Nullable
    public final String getMraidSource() {
        return this.mraidSource;
    }
}
