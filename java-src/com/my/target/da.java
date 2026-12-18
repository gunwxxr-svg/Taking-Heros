package com.my.target;

import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;

/* JADX INFO: compiled from: PromoCardSlider.java */
/* JADX INFO: loaded from: classes4.dex */
public interface da {

    /* JADX INFO: compiled from: PromoCardSlider.java */
    public interface a {
        void a(@NonNull View view, int i);

        void a(@NonNull View view, @NonNull int[] iArr);
    }

    void dispose();

    @Nullable
    Parcelable getState();

    @NonNull
    int[] getVisibleCardNumbers();

    void restoreState(@NonNull Parcelable parcelable);

    void setPromoCardSliderListener(@Nullable a aVar);
}
