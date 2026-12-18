package com.outfit7.funnetworks.consent;

import android.support.annotation.NonNull;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class GameEngineConsentDto {

    @JsonProperty("consentProvided")
    private boolean approved;

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("id")
    private String id;

    GameEngineConsentDto() {
        this.approved = false;
    }

    public GameEngineConsentDto(@NonNull String id, @NonNull String displayName, boolean approved) {
        this.approved = false;
        this.id = id;
        this.displayName = displayName;
        this.approved = approved;
    }

    public String getId() {
        return this.id;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public boolean isApproved() {
        return this.approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    @NonNull
    public String toString() {
        return "GameEngineConsentDto{id='" + this.id + "', displayName='" + this.displayName + "', approved=" + this.approved + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GameEngineConsentDto)) {
            return false;
        }
        GameEngineConsentDto that = (GameEngineConsentDto) o;
        return getId().equals(that.getId());
    }

    public int hashCode() {
        return getId().hashCode();
    }
}
