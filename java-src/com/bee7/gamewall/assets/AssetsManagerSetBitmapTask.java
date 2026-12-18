package com.bee7.gamewall.assets;

import android.content.Context;
import android.graphics.Bitmap;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AssetsManagerSetBitmapTask {
    private final Context context;
    private final URL iconURL;
    private Object params;
    private UnscaledBitmapLoader.ScreenDPI sourceImageDPI = UnscaledBitmapLoader.ScreenDPI.DENSITY_HDPI;

    public abstract void bitmapLoadedPost(Bitmap bitmap);

    public AssetsManagerSetBitmapTask(URL iconURL, Context context) {
        this.iconURL = iconURL;
        this.context = context;
    }

    public Context getContext() {
        return this.context;
    }

    public URL getIconURL() {
        return this.iconURL;
    }

    public Object getParams() {
        return this.params;
    }

    public void setParams(Object params) {
        this.params = params;
    }

    public UnscaledBitmapLoader.ScreenDPI getSourceImageDPI() {
        return this.sourceImageDPI;
    }

    public void setSourceImageDPI(UnscaledBitmapLoader.ScreenDPI sourceImageDPI) {
        this.sourceImageDPI = sourceImageDPI;
    }
}
