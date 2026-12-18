package com.mintegral.msdk.video.js;

/* JADX INFO: compiled from: IJSVideoModule.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h {
    void closeVideoOperate(int i, int i2);

    String getCurrentProgress();

    boolean isH5Canvas();

    void progressOperate(int i, int i2);

    void setCover(boolean z);

    void setScaleFitXY(int i);

    void setVisible(int i);

    void showVideoLocation(int i, int i2, int i3, int i4);

    void soundOperate(int i, int i2);

    void soundOperate(int i, int i2, String str);

    void videoOperate(int i);
}
