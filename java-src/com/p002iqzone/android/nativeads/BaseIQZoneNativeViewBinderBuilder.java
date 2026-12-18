package com.p002iqzone.android.nativeads;

import android.support.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseIQZoneNativeViewBinderBuilder {
    protected Integer callToActionId;

    @NonNull
    protected Map<String, Integer> extras = Collections.emptyMap();
    protected Integer iconImageId;
    protected Integer layoutId;
    protected Integer mainImageId;
    protected Integer privacyCallToActionId;
    protected Integer privacyInformationIconImageId;
    protected Integer textId;
    protected Integer titleId;

    @NonNull
    public abstract BaseIQZoneNativeViewBinder build();

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder layoutId(Integer layoutId) {
        this.layoutId = layoutId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder titleId(Integer titleId) {
        this.titleId = titleId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder textId(Integer textId) {
        this.textId = textId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder callToActionId(Integer callToActionId) {
        this.callToActionId = callToActionId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder mainImageId(Integer mediaLayoutId) {
        this.mainImageId = mediaLayoutId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder iconImageId(Integer iconImageId) {
        this.iconImageId = iconImageId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder privacyInformationIconImageId(Integer privacyInformationIconImageId) {
        this.privacyInformationIconImageId = privacyInformationIconImageId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder privacyCallToActionId(Integer privacyCallToActionId) {
        this.privacyCallToActionId = privacyCallToActionId;
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder addExtras(Map<String, Integer> resourceIds) {
        this.extras = new HashMap(resourceIds);
        return this;
    }

    @NonNull
    public final BaseIQZoneNativeViewBinderBuilder addExtra(String key, Integer resourceId) {
        this.extras.put(key, resourceId);
        return this;
    }
}
