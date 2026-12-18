package com.p002iqzone.android;

/* JADX INFO: loaded from: classes4.dex */
public interface AdEventsListener {
    void adDismissed();

    void adFailedToLoad();

    void adImpression();

    void adLoaded();

    void videoCompleted(boolean z);

    void videoStarted();
}
