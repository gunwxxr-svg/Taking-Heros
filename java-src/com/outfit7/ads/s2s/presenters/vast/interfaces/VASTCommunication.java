package com.outfit7.ads.s2s.presenters.vast.interfaces;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface VASTCommunication {
    void close();

    void disableMuteButton();

    void disableReplayButton();

    void enableClick();

    void enableCloseButton();

    void enableMuteButton();

    void enableReplayButton();

    Context getContext();

    void makeBlank();
}
