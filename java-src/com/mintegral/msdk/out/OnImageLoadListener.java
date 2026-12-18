package com.mintegral.msdk.out;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public interface OnImageLoadListener {
    void loadError(String str);

    void loadSuccess(Drawable drawable, int i);
}
