package com.outfit7.talkingfriends.net;

/* JADX INFO: loaded from: classes4.dex */
public interface AddOnDownloaderInterface {
    void onCanceled();

    void onError(Exception exc);

    void onFinished();

    void onProgressChange(int i, boolean z);

    void onStarted();
}
