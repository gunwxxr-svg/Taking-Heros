package com.outfit7.ads.models;

import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.util.NonObfuscatable;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class GridLegacyCheckPayload implements NonObfuscatable {

    @JsonProperty(AppleConstantsExtended.kEventSmsOpenedAd)
    public Ad ad = new Ad();

    public static class Ad {

        @JsonProperty("lAPGF")
        public boolean legacyAdProvidersGridForced;
    }
}
