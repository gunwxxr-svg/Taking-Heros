package com.outfit7.talkingtom.animations.food;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;
import com.outfit7.talkingtom.gamelogic.StartState;
import com.outfit7.talkingtom.scenes.MainScene;

/* JADX INFO: loaded from: classes3.dex */
public class WatermelonAnimation extends BaseFoodAnimation {
    public WatermelonAnimation(StartState startState, MainScene mainScene) {
        super(startState, mainScene);
        this.foodId = Images.WATERMELON;
    }

    @Override // com.outfit7.talkingtom.animations.food.BaseFoodAnimation, com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        setActionPriority(70);
        loadImageDir(Images.WATERMELON);
        addAllImages();
        getAnimationElt(1).setSound(Sounds.WATERMELON);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onCycle(int cycle) {
        super.onCycle(cycle);
        if (cycle > 95) {
            setActionPriority(50);
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onFinished() {
        super.onFinished();
        TalkingFriendsApplication.getMainActivity().showInterstitial(InterstitialTransitionScene.SCENE_FOOD_WATERMELON, InterstitialTransitionScene.SCENE_MAIN);
    }
}
