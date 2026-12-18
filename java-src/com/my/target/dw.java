package com.my.target;

import android.support.annotation.NonNull;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InterstitialSliderAdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dw extends ak {
    private ImageData closeIcon;

    @NonNull
    private final ArrayList<com.my.target.core.models.banners.g> w = new ArrayList<>();
    private int x = -1;
    private int y = -14696781;
    private int backgroundColor = -16368537;

    @NonNull
    public static dw l() {
        return new dw();
    }

    public final int m() {
        return this.y;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ImageData getCloseIcon() {
        return this.closeIcon;
    }

    public final int n() {
        return this.x;
    }

    public final void a(int i) {
        this.y = i;
    }

    public final void setBackgroundColor(int backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public final void setCloseIcon(ImageData closeIcon) {
        this.closeIcon = closeIcon;
    }

    public final void b(int i) {
        this.x = i;
    }

    private dw() {
    }

    public final void c(@NonNull com.my.target.core.models.banners.g gVar) {
        this.w.add(gVar);
    }

    public final void d(@NonNull com.my.target.core.models.banners.g gVar) {
        this.w.remove(gVar);
    }

    @NonNull
    public final List<com.my.target.core.models.banners.g> R() {
        return new ArrayList(this.w);
    }

    @Override // com.my.target.ak
    public final int getBannersCount() {
        return this.w.size();
    }
}
