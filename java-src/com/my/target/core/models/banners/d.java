package com.my.target.core.models.banners;

import android.support.annotation.Nullable;
import com.my.target.af;
import com.my.target.ah;
import com.my.target.common.models.ImageData;

/* JADX INFO: compiled from: InterstitialAdBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends ah {
    private boolean allowClose = true;
    private float allowCloseDelay;

    @Nullable
    private ImageData closeIcon;

    protected d() {
        this.clickArea = af.ce;
    }

    @Nullable
    public ImageData getCloseIcon() {
        return this.closeIcon;
    }

    public void setCloseIcon(@Nullable ImageData closeIcon) {
        this.closeIcon = closeIcon;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public void setAllowCloseDelay(float allowCloseDelay) {
        this.allowCloseDelay = allowCloseDelay;
    }

    public void setAllowClose(boolean allowClose) {
        this.allowClose = allowClose;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }
}
