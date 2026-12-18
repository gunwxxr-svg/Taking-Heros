package com.outfit7.ads.models;

import com.outfit7.funnetworks.grid.GridManager;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class AdProviderGridDetails {

    @JsonProperty(GridManager.SWAMPATTACK_IAPENABLED)
    public IntegrationData integrationData;

    @JsonProperty("iT")
    public IntegrationType integrationType;

    public static class IntegrationData {

        @JsonProperty("sI")
        public String sdkId;

        @JsonProperty("tN")
        public String templateName;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public enum IntegrationType {
        s2s,
        sdk
    }
}
