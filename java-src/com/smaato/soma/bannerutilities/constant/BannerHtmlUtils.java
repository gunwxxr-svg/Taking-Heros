package com.smaato.soma.bannerutilities.constant;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public class BannerHtmlUtils {
    private BannerHtmlUtils() {
    }

    public static String getCenterContentCSS() {
        return Build.VERSION.SDK_INT < 19 ? "display: -webkit-box;-webkit-box-align: center;-webkit-box-pack: center;" : "display: flex;align-items: center;justify-content: center;";
    }
}
