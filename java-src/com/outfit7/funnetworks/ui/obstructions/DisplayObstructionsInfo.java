package com.outfit7.funnetworks.ui.obstructions;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class DisplayObstructionsInfo {
    private List<DisplayObstruction> obstructions;
    private Orientation orientation;

    /* JADX INFO: loaded from: classes4.dex */
    public enum Orientation {
        PORTRAIT("portrait"),
        PORTRAIT_UPSIDE_DOWN("portraitUpsideDown"),
        LANDSCAPE_LEFT(TJAdUnitConstants.String.LANDSCAPE_LEFT),
        LANDSCAPE_RIGHT(TJAdUnitConstants.String.LANDSCAPE_RIGHT);

        private String code;

        Orientation(String code) {
            this.code = code;
        }

        public String getCode() {
            return this.code;
        }
    }

    DisplayObstructionsInfo() {
    }

    DisplayObstructionsInfo(Orientation orientation, List<DisplayObstruction> obstructions) {
        this.orientation = (Orientation) Preconditions.checkNotNull(orientation, "orientation is null");
        this.obstructions = (List) Preconditions.checkNotNull(obstructions, "obstructions is null");
    }

    @JsonProperty("o")
    public Orientation getOrientation() {
        return this.orientation;
    }

    @JsonProperty("os")
    public List<DisplayObstruction> getObstructions() {
        return this.obstructions;
    }

    @JsonIgnore
    public boolean hasObstructions() {
        return !this.obstructions.isEmpty();
    }

    public String toString() {
        return "DisplayObstructionsInfo{orientation=" + this.orientation + ", obstructions=" + this.obstructions + '}';
    }
}
