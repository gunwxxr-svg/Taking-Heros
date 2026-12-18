package com.mintegral.msdk.out;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LoadListener implements Serializable {
    public abstract void onLoadFaild(String str);

    public abstract void onLoadSucceed();
}
