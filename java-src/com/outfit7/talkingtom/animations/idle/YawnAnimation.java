package com.outfit7.talkingtom.animations.idle;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;

/* JADX INFO: loaded from: classes2.dex */
public class YawnAnimation extends SimpleAnimation {
    public YawnAnimation() {
        setActionPriority(11);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir(Images.YAWN);
        addAllImages();
        getAnimationElt(1).setSound(Sounds.YAWN);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onExit() {
        super.onExit();
        TalkingFriendsApplication.getMainActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.animations.idle.YawnAnimation.1
            @Override // java.lang.Runnable
            public void run() {
                TalkingFriendsApplication.getMainActivity().getStateManager().fireAction(27);
            }
        });
    }
}
