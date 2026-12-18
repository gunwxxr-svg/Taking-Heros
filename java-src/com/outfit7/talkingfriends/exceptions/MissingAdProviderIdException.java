package com.outfit7.talkingfriends.exceptions;

import com.outfit7.talkingfriends.ad.AdProvider;
import com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial;
import com.outfit7.talkingfriends.clips.ClipProvider;

/* JADX INFO: loaded from: classes2.dex */
public class MissingAdProviderIdException extends IllegalArgumentException {
    public MissingAdProviderIdException(String detailMessage) {
        super(detailMessage);
    }

    public MissingAdProviderIdException(AdProvider banner) {
        this("Missing id for: " + banner.getGridName());
    }

    public MissingAdProviderIdException(ClipProvider clips) {
        this("Missing id for: " + clips.getProviderID());
    }

    public MissingAdProviderIdException(BaseInterstitial.Ads interstitials) {
        this("Missing id for: " + interstitials.getGridName());
    }
}
