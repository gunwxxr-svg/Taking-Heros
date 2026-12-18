package com.outfit7.talkingtom.animations.stroke;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Sounds;

/* JADX INFO: loaded from: classes4.dex */
public class StrokeAnimation extends SimpleAnimation {
    public static final int STROKE_ANIMATION_LOOP_END = 59;
    public static final int STROKE_ANIMATION_LOOP_START = 11;
    private boolean endAnimation;
    private long lastSwipeTimestamp;

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir(Images.STROKE_LONG);
        addImagesFrom(1);
        this.lastSwipeTimestamp = System.currentTimeMillis();
        getAnimationElt(5).setSound(Sounds.STROKE_HAPPY_LONG);
        getAnimationElt(11).setSound(Sounds.STROKE_HAPPY_LONG);
        getAnimationElt(59).setSound(Sounds.STROKE_HAPPY_LONG);
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventAnimationStart, "p2", Images.STROKE_LONG);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onCycle(int cycle) {
        super.onCycle(cycle);
        if (cycle == getAnimationElts().size() - 1 && this.currSound != null) {
            this.currSound.stopPlaying();
        }
        long now = System.currentTimeMillis();
        if (now - this.lastSwipeTimestamp <= 750) {
            if (cycle >= 59) {
                jumpToFrame(11);
                return;
            }
            return;
        }
        if (!this.endAnimation) {
            if (cycle >= 12 && cycle <= 21) {
                jumpToFrame(63);
                this.endAnimation = true;
            } else if (cycle >= 22 && cycle < 51) {
                jumpToFrame(65);
                this.endAnimation = true;
            } else if (cycle >= 11) {
                jumpToFrame(59);
                this.endAnimation = true;
            } else {
                this.endAnimation = false;
            }
        }
    }

    public void swipeAnimation() {
        this.lastSwipeTimestamp = System.currentTimeMillis();
    }
}
