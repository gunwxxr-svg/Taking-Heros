package com.p002iqzone.android.nativeads;

import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class IQzoneNativeViewBinder extends BaseIQZoneNativeViewBinder {
    public final Integer layoutId;

    protected IQzoneNativeViewBinder(@NonNull IQzoneNativeViewBinderBuilder builder) {
        super(builder);
        this.layoutId = builder.layoutId;
    }

    @Override // com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder
    public Integer getLayoutId() {
        return this.layoutId;
    }
}
