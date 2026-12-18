package com.outfit7.funnetworks.ui.obstructions;

import android.graphics.Rect;
import android.support.annotation.NonNull;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import org.codehaus.jackson.annotate.JsonCreator;
import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class DisplayObstruction {
    private Rect rect;
    private boolean transparent;

    @JsonCreator
    private DisplayObstruction(@JsonProperty(CampaignEx.JSON_KEY_AD_R) String rectStr, @JsonProperty("t") boolean transparent) {
        this(Rect.unflattenFromString(rectStr), transparent);
    }

    public DisplayObstruction(Rect rect, boolean transparent) {
        this.rect = (Rect) Preconditions.checkNotNull(rect, "rect is null");
        this.transparent = transparent;
    }

    @JsonIgnore
    public Rect getRect() {
        return this.rect;
    }

    @JsonProperty(CampaignEx.JSON_KEY_AD_R)
    public String getRectString() {
        return this.rect.flattenToString();
    }

    @JsonProperty("t")
    public boolean isTransparent() {
        return this.transparent;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DisplayObstruction that = (DisplayObstruction) o;
        if (this.transparent == that.transparent) {
            return this.rect.equals(that.rect);
        }
        return false;
    }

    public int hashCode() {
        int result = this.rect.hashCode();
        return (result * 31) + (this.transparent ? 1 : 0);
    }

    @NonNull
    public String toString() {
        return "DisplayObstruction{rect=" + this.rect + ", transparent=" + this.transparent + '}';
    }
}
