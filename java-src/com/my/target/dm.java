package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: compiled from: StandardNativeView.java */
/* JADX INFO: loaded from: classes4.dex */
public interface dm {
    boolean H();

    @NonNull
    View O();

    void P();

    void a(@NonNull af afVar, boolean z, @NonNull View.OnClickListener onClickListener);

    void b(int i, int i2);

    void b(@NonNull ah ahVar);

    @NonNull
    bu getAgeRestrictionsView();

    @Nullable
    bx getBannerImage();

    @NonNull
    Button getCtaButton();

    @Nullable
    TextView getDescriptionTextView();

    @Nullable
    TextView getDisclaimerTextView();

    @NonNull
    TextView getDomainTextView();

    @NonNull
    bx getIconImage();

    @Nullable
    bx getMainImage();

    @NonNull
    TextView getRatingTextView();

    @NonNull
    ca getStarsRatingView();

    @NonNull
    TextView getTitleTextView();

    void start();

    void stop();
}
