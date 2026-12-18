package com.appnext.core.callbacks;

import com.appnext.core.ECPM;

/* JADX INFO: loaded from: classes3.dex */
public interface OnECPMLoaded {
    void ecpm(ECPM ecpm);

    void error(String str);
}
