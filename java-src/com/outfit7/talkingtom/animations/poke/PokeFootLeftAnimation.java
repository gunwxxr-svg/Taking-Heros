package com.outfit7.talkingtom.animations.poke;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;

/* JADX INFO: loaded from: classes4.dex */
public class PokeFootLeftAnimation extends SimpleAnimation {
    private boolean pokeAgain;

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir(Images.POKE_FOOT_RIGHT);
        addImagesFrom(3);
        getAnimationElt(0).setSound(Sounds.POKE_FOOT_RIGHT);
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventAnimationStart, "p2", Images.POKE_FOOT_RIGHT);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onCycle(int cycle) {
        super.onCycle(cycle);
        if (this.pokeAgain) {
            if (cycle > 18) {
                jumpToFrame(0);
            }
            this.pokeAgain = false;
        }
    }

    public void pokeAgain() {
        this.pokeAgain = true;
    }
}
