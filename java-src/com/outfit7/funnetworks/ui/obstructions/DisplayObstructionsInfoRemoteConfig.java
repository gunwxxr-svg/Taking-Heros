package com.outfit7.funnetworks.ui.obstructions;

import java.util.List;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class DisplayObstructionsInfoRemoteConfig extends DisplayObstructionsInfo {
    private boolean overrideApi;

    private DisplayObstructionsInfoRemoteConfig() {
    }

    public DisplayObstructionsInfoRemoteConfig(DisplayObstructionsInfo.Orientation orientation, List<DisplayObstruction> obstructions, boolean overrideApi) {
        super(orientation, obstructions);
        this.overrideApi = overrideApi;
    }

    @JsonProperty("oA")
    public boolean isOverrideApi() {
        return this.overrideApi;
    }
}
