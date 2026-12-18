package com.outfit7.talkingfriends.clips;

import com.outfit7.talkingfriends.ad.BaseAdManager;

/* JADX INFO: loaded from: classes3.dex */
public class NoClips extends ClipProvider {
    private static final String ID = "NoClips";

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        return ID;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean showClip() {
        getAdManager().checkIfInterstitialWillBeShown(getProviderID());
        return true;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.clips.NoClips.1
        };
    }
}
