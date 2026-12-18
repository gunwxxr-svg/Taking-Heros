package com.outfit7.promo.news;

/* JADX INFO: loaded from: classes.dex */
public interface OnNewsPluginController {
    void onAutoNewsPending(boolean z);

    void onAutoNewsReady(boolean z);

    boolean onAutoNewsResetOnStart();

    void onManualNewsBtnUpdate(String str, String str2);

    void onManualNewsReady(String str);

    void onNewsCanceled();

    void onNewsClosed(NewsManager newsManager);
}
