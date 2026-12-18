package com.outfit7.gamewall.publisher.apps;

import android.graphics.drawable.Drawable;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public interface InstalledApp {
    Drawable getIcon();

    URL getIconURL();

    String getName();

    boolean start();
}
