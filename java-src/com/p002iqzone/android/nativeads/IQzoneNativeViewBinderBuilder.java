package com.p002iqzone.android.nativeads;

import android.support.annotation.NonNull;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class IQzoneNativeViewBinderBuilder extends BaseIQZoneNativeViewBinderBuilder {

    @NonNull
    protected Map<String, Integer> extras = Collections.emptyMap();
    protected final Integer layoutId;

    public IQzoneNativeViewBinderBuilder(Integer layoutId) {
        this.layoutId = layoutId;
    }

    @Override // com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinderBuilder
    @NonNull
    public final IQzoneNativeViewBinder build() {
        return new IQzoneNativeViewBinder(this);
    }
}
