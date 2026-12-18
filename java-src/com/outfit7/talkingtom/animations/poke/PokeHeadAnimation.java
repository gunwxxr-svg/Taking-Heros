package com.outfit7.talkingtom.animations.poke;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public class PokeHeadAnimation extends SimpleAnimation {
    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir(Images.POKE_HEAD);
        addImagesFrom(1);
        switch (Util.getRandomIndex(5)) {
            case 0:
                setSound(Sounds.POKE_SLAP_1);
                break;
            case 1:
                setSound(Sounds.POKE_SLAP_2);
                break;
            case 2:
                setSound(Sounds.POKE_SLAP_3);
                break;
            case 3:
                setSound(Sounds.POKE_SLAP_4);
                break;
            case 4:
                setSound(Sounds.POKE_SLAP_5);
                break;
        }
        getAnimationElt(7).setSound(Sounds.POKE_HEAD);
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventAnimationStart, "p2", Images.POKE_HEAD);
    }
}
