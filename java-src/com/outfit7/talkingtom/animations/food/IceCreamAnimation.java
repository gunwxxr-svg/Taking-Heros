package com.outfit7.talkingtom.animations.food;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;
import com.outfit7.talkingtom.gamelogic.StartState;
import com.outfit7.talkingtom.scenes.MainScene;

/* JADX INFO: loaded from: classes.dex */
public class IceCreamAnimation extends BaseFoodAnimation {
    public IceCreamAnimation(StartState startState, MainScene mainScene) {
        super(startState, mainScene);
        this.foodId = Images.ICE_CREAM;
    }

    @Override // com.outfit7.talkingtom.animations.food.BaseFoodAnimation, com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        setActionPriority(70);
        loadImageDir(Images.ICE_CREAM);
        addAllImages();
        getAnimationElt(0).setSound(Sounds.ICE_CREAM);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onCycle(int cycle) {
        super.onCycle(cycle);
        if (cycle > 100) {
            setActionPriority(50);
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onFinished() {
        super.onFinished();
        TalkingFriendsApplication.getMainActivity().showInterstitial(InterstitialTransitionScene.SCENE_FOOD_ICE_CREAM, InterstitialTransitionScene.SCENE_MAIN);
    }
}
