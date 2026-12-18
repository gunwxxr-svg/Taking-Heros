package com.outfit7.ads.models;

import com.outfit7.talkingfriends.InterstitialTransitionScene;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialTransition {
    private String transitionFrom;
    private String transitionTo;

    public void setTransitionFrom(String transitionFrom) {
        this.transitionFrom = transitionFrom;
    }

    public void setTransitionTo(String transitionTo) {
        this.transitionTo = transitionTo;
    }

    public boolean transitionEqualsTo(String from, String to) {
        return isEqualOrUniversal(this.transitionFrom, from) && isEqualOrUniversal(this.transitionTo, to);
    }

    private boolean isEqualOrUniversal(String gridTransitionName, String appTransitionName) {
        return gridTransitionName.equals(InterstitialTransitionScene.SCENE_WILDCARD) || gridTransitionName.equals(appTransitionName) || appTransitionName.equals(InterstitialTransitionScene.SCENE_WILDCARD);
    }
}
