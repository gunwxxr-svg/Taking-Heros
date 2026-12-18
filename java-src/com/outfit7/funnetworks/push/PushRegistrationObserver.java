package com.outfit7.funnetworks.push;

/* JADX INFO: loaded from: classes3.dex */
public interface PushRegistrationObserver {
    void onError(String str);

    void onRegistered(String str);

    void onUnregistered();
}
