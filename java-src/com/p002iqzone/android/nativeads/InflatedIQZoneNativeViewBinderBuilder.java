package com.p002iqzone.android.nativeads;

import android.support.annotation.NonNull;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class InflatedIQZoneNativeViewBinderBuilder extends BaseIQZoneNativeViewBinderBuilder {
    protected final View layout;

    public InflatedIQZoneNativeViewBinderBuilder(View layout) {
        this.layout = layout;
    }

    @Override // com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinderBuilder
    @NonNull
    public BaseIQZoneNativeViewBinder build() {
        return new InflatedIQZoneNativeViewBinder(this);
    }
}
