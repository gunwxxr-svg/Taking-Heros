package com.integralads.avid.library.inmobi.processing;

import android.view.View;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface IAvidNodeProcessor {

    /* JADX INFO: loaded from: classes4.dex */
    public interface IAvidViewWalker {
        void walkView(View view, IAvidNodeProcessor iAvidNodeProcessor, JSONObject jSONObject);
    }

    JSONObject getState(View view);

    void iterateChildren(View view, JSONObject jSONObject, IAvidViewWalker iAvidViewWalker, boolean z);
}
