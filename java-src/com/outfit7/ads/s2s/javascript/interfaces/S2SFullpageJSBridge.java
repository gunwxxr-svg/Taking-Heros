package com.outfit7.ads.s2s.javascript.interfaces;

import com.outfit7.ads.s2s.presenters.interfaces.VASTPresenter;

/* JADX INFO: loaded from: classes2.dex */
public interface S2SFullpageJSBridge extends S2SBaseJSBridge {
    void exec(String str);

    String[] getEndcardClickTrackers();

    String[] getEndcardImpressionTrackers();

    void isVast(boolean z);

    void setCurrentVASTPresenter(VASTPresenter vASTPresenter);
}
