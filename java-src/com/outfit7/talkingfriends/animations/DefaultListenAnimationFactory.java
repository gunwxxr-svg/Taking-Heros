package com.outfit7.talkingfriends.animations;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class DefaultListenAnimationFactory implements ListenAnimationFactory {
    private final SpeechAnimation speechAnimation;

    public DefaultListenAnimationFactory(SpeechAnimation speechAnimation) {
        Preconditions.checkNotNull(speechAnimation, "speechAnimation must not be null");
        this.speechAnimation = speechAnimation;
    }

    @Override // com.outfit7.talkingfriends.animations.ListenAnimationFactory
    public ListenAnimation newListenAnimation() {
        return new DefaultListenAnimation(this.speechAnimation);
    }
}
