package com.outfit7.funnetworks.consent;

import android.content.Context;
import android.support.annotation.NonNull;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.annotate.JsonSetter;

/* JADX INFO: loaded from: classes.dex */
class Consent {
    private static final String TAG = Consent.class.getSimpleName();

    @JsonProperty("consentProvided")
    private boolean approved;

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("id")
    private String id;

    @JsonProperty("alreadyShown")
    private boolean shown;

    @JsonProperty("consentTimestamp")
    private long timestamp;

    Consent() {
        this.approved = false;
        this.shown = false;
        this.timestamp = -1L;
    }

    Consent(String id, String displayName) {
        this.approved = false;
        this.shown = false;
        this.timestamp = -1L;
        this.id = id;
        this.displayName = displayName;
    }

    Consent(@NonNull String id, @NonNull String displayName, boolean approved, boolean shown, long timestamp) {
        this.approved = false;
        this.shown = false;
        this.timestamp = -1L;
        this.id = id;
        this.displayName = displayName;
        this.approved = approved;
        this.shown = shown;
        this.timestamp = timestamp;
    }

    @JsonSetter("aN")
    private void setIdWithAdNetwork(@NonNull String adNetwork) {
        this.id = adNetwork;
    }

    @JsonSetter("cPN")
    private void setDisplayNameWithConsentPopupName(@NonNull String consentPopupName) {
        this.displayName = consentPopupName;
    }

    public String getId() {
        return this.id;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public boolean isApproved() {
        return this.approved;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isShown() {
        return this.shown;
    }

    public void setShown(boolean shown) {
        this.shown = shown;
    }

    @NonNull
    public String toString() {
        return "Consent{id='" + this.id + "', displayName='" + this.displayName + "', approved=" + this.approved + ", shown=" + this.shown + ", timestamp=" + this.timestamp + '}';
    }

    public boolean isExpired(long validPeriod, Context context) {
        if (!isShown()) {
            return false;
        }
        long currentTime = Util.getVerifiedCurrentTimestamp(context);
        boolean result = getTimestamp() + validPeriod < currentTime;
        if (result) {
            Logger.debug(TAG, "'%s' expired. CurrentTime: '%d' consentTime: '%d' validPeriod: '%d'", getId(), Long.valueOf(currentTime), Long.valueOf(getTimestamp()), Long.valueOf(validPeriod));
            return result;
        }
        return result;
    }

    public boolean isTimestampValid(long consentBaseTime) {
        boolean valid = true;
        if (isShown()) {
            valid = getTimestamp() >= consentBaseTime;
            Logger.debug(TAG, "'%s' consent time is %s", getId(), valid ? "'valid'" : "'invalid'");
        }
        return valid;
    }

    public boolean isValid(long validPeriod, long consentBaseTime, Context context) {
        return isTimestampValid(consentBaseTime) && !isExpired(validPeriod, context);
    }

    public boolean isValidApproved(long validPeriod, long consentBaseTime, Context context) {
        return isApproved() && isValid(validPeriod, consentBaseTime, context);
    }
}
