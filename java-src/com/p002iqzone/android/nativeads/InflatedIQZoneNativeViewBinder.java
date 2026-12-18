package com.p002iqzone.android.nativeads;

import android.support.annotation.NonNull;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class InflatedIQZoneNativeViewBinder extends BaseIQZoneNativeViewBinder {
    final View layout;

    protected InflatedIQZoneNativeViewBinder(@NonNull InflatedIQZoneNativeViewBinderBuilder builder) {
        super(builder);
        this.layout = builder.layout;
    }

    public View getLayout() {
        return this.layout;
    }
}
