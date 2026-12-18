package com.outfit7.ads.models;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.map.annotate.JsonDeserialize;

/* JADX INFO: loaded from: classes.dex */
public class AdProviderGridPayload {
    private static final String TAG = Logger.createTag(AdProviderGridPayload.class);

    @JsonProperty("c")
    public AdRequestTimeout adRequestTimeoutOverride;

    @JsonProperty("d")
    public AdProviderGridDetails details;

    @JsonProperty(TtmlNode.TAG_P)
    @JsonDeserialize(using = PreventDeserializationStringDeserializer.class)
    public String placement;
    public String providerBackendId;
    public String providerPayloadJson;

    public static class AdRequestTimeout {

        @JsonProperty("aRT")
        public int adRequestTimeoutSeconds;

        @JsonProperty("aL")
        public int adProviderAgeLimit = -1;

        @JsonProperty("cD")
        public String adCoppaDynamic = null;
    }

    @Nullable
    public static AdProviderGridPayload getAdProviderGridPayload(String gridAdProvider) {
        String[] gridAdProviderParts = gridAdProvider.split(":\\{", 2);
        if (gridAdProviderParts.length != 2) {
            return null;
        }
        String providerBackendId = gridAdProviderParts[0];
        String providerPayloadJson = "{" + gridAdProviderParts[1];
        try {
            AdProviderGridPayload providerPayload = (AdProviderGridPayload) Util.JSONStringToObj(providerPayloadJson, AdProviderGridPayload.class);
            if (providerPayload.details == null || providerPayload.details.integrationType == null) {
                if (Logger.isDebugEnabled()) {
                    Logger.error(TAG, "Missing 'details' json subsection from provider payload", (Throwable) new Exception());
                }
                return null;
            }
            if (providerPayload.details.integrationData == null || (providerPayload.details.integrationData.sdkId == null && providerPayload.details.integrationData.templateName == null)) {
                return null;
            }
            providerPayload.providerBackendId = providerBackendId;
            providerPayload.providerPayloadJson = providerPayloadJson;
            return providerPayload;
        } catch (IOException e) {
            Logger.error(TAG, "Invalid ad provider payload for BackendId '%s", providerBackendId, e);
            return null;
        }
    }

    public static String getBEIdentifierFromJson(String gridAdProvider) {
        String[] gridAdProviderParts = gridAdProvider.split(":\\{", 2);
        return gridAdProviderParts[0];
    }
}
