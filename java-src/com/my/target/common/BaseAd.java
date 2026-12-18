package com.my.target.common;

import android.support.annotation.NonNull;
import com.my.target.b;
import com.my.target.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseAd {

    @NonNull
    protected final b adConfig;

    public static void setDebugMode(boolean debugMode) {
        g.enabled = debugMode;
        if (debugMode) {
            g.a("Debug mode enabled");
        }
    }

    public void setTrackingEnvironmentEnabled(boolean enabled) {
        this.adConfig.setTrackingEnvironmentEnabled(enabled);
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.adConfig.isTrackingEnvironmentEnabled();
    }

    public void setTrackingLocationEnabled(boolean enabled) {
        this.adConfig.setTrackingLocationEnabled(enabled);
    }

    public boolean isTrackingLocationEnabled() {
        return this.adConfig.isTrackingLocationEnabled();
    }

    @NonNull
    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    protected BaseAd(int slotId, @NonNull String format) {
        this.adConfig = b.newConfig(slotId, format);
    }
}
