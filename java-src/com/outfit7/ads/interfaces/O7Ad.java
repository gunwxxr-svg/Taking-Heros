package com.outfit7.ads.interfaces;

import android.app.Activity;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface O7Ad {
    void onPause(Activity activity);

    void onResume(Activity activity);

    void setCallback(O7AdCallbacks o7AdCallbacks);

    void setManuallySelectedProviders(List<String> list);
}
