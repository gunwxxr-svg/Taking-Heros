package com.outfit7.ads.utils.s2s;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceSizeProviderImpl implements DeviceSizeProvider {
    public Context context;

    public DeviceSizeProviderImpl(Context context) {
        this.context = context;
    }

    @Override // com.outfit7.ads.utils.s2s.DeviceSizeProvider
    public float getDPI() {
        Display display = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return metrics.density;
    }

    @Override // com.outfit7.ads.utils.s2s.DeviceSizeProvider
    public int getScreenWidth() {
        Display display = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return metrics.widthPixels;
    }

    @Override // com.outfit7.ads.utils.s2s.DeviceSizeProvider
    public int getScreenWidthLP() {
        Display display = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return (int) (metrics.widthPixels / metrics.density);
    }

    @Override // com.outfit7.ads.utils.s2s.DeviceSizeProvider
    public int getScreenHeight() {
        Display display = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return metrics.heightPixels;
    }

    @Override // com.outfit7.ads.utils.s2s.DeviceSizeProvider
    public int getScreenHeightLP() {
        Display display = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return (int) (metrics.heightPixels / metrics.density);
    }
}
