package com.vungle.warren;

/* JADX INFO: loaded from: classes4.dex */
public interface DownloadStrategy {

    /* JADX INFO: loaded from: classes2.dex */
    public interface VerificationCallback {
        void onResult(boolean z);
    }

    void isApplicationAvailable(String str, VerificationCallback verificationCallback);
}
