package com.outfit7.funnetworks.grid;

import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class GridConsentDto {

    @JsonProperty("cPN")
    private String displayName;

    @JsonProperty("aN")
    private String id;

    GridConsentDto() {
    }

    public String getId() {
        return this.id;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
