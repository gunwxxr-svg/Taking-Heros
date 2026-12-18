package com.outfit7.talkingtom.animations.idle;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;

/* JADX INFO: loaded from: classes3.dex */
public class HungryAnimation extends SimpleAnimation {
    public HungryAnimation() {
        setActionPriority(11);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir(Images.HUNGRY);
        addAllImages();
        getAnimationElt(0).setSound(Sounds.HUNGRY);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onExit() {
        super.onExit();
        TalkingFriendsApplication.getMainActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.animations.idle.HungryAnimation.1
            @Override // java.lang.Runnable
            public void run() {
                TalkingFriendsApplication.getMainActivity().getStateManager().fireAction(28);
            }
        });
    }
}
