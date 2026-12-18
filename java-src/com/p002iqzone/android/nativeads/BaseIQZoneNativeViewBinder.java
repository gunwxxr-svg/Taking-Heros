package com.p002iqzone.android.nativeads;

import android.support.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseIQZoneNativeViewBinder {
    public final Integer callToActionId;

    @NonNull
    final Map<String, Integer> extras;
    public final Integer iconImageId;
    final Integer layoutId;
    public final Integer mainImageId;
    private Integer privacyCallToActionId;
    public final Integer privacyInformationIconImageId;
    public final Integer textId;
    public final Integer titleId;

    protected BaseIQZoneNativeViewBinder(@NonNull BaseIQZoneNativeViewBinderBuilder builder) {
        this.layoutId = builder.layoutId;
        this.titleId = builder.titleId;
        this.textId = builder.textId;
        this.callToActionId = builder.callToActionId;
        this.mainImageId = builder.mainImageId;
        this.iconImageId = builder.iconImageId;
        this.privacyInformationIconImageId = builder.privacyInformationIconImageId;
        this.privacyCallToActionId = builder.privacyCallToActionId;
        this.extras = builder.extras;
    }

    public Integer getLayoutId() {
        return this.layoutId;
    }

    public Integer getTitleId() {
        return this.titleId;
    }

    public Integer getTextId() {
        return this.textId;
    }

    public Integer getCallToActionId() {
        return this.callToActionId;
    }

    public Integer getMainImageId() {
        return this.mainImageId;
    }

    public Integer getIconImageId() {
        return this.iconImageId;
    }

    public Integer getPrivacyInformationIconImageId() {
        return this.privacyInformationIconImageId;
    }

    public Integer getPrivacyCallToActionId() {
        return this.privacyCallToActionId;
    }

    @NonNull
    public Map<String, Integer> getExtras() {
        return this.extras;
    }
}
