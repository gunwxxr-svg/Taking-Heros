package com.outfit7.talkingfriends.animations;

import com.outfit7.engine.sound.Sound;

/* JADX INFO: loaded from: classes.dex */
public interface TalkAnimation {
    int getLastCycle();

    Sound getSpeech();

    void playAnimation();

    void quit();

    void setup();
}
