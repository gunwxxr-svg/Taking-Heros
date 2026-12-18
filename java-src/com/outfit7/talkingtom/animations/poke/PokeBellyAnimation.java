package com.outfit7.talkingtom.animations.poke;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.Sounds;

/* JADX INFO: loaded from: classes4.dex */
public class PokeBellyAnimation extends SimpleAnimation {
    private Main main;

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir("stomach");
        addImagesFrom(3);
        this.main = (Main) TalkingFriendsApplication.getMainActivity();
        getAnimationElt(0).setSound(Sounds.POKE_STOMACH);
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventAnimationStart, "p2", "stomach");
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onCycle(int cycle) {
        super.onCycle(cycle);
        if (cycle > 0 && cycle < 13) {
            this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.animations.poke.PokeBellyAnimation.1
                @Override // java.lang.Runnable
                public void run() {
                    PokeBellyAnimation.this.main.getSceneManager().getMainScene().switchHeadTouchZones(true);
                }
            });
        } else {
            this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.animations.poke.PokeBellyAnimation.2
                @Override // java.lang.Runnable
                public void run() {
                    PokeBellyAnimation.this.main.getSceneManager().getMainScene().switchHeadTouchZones(false);
                }
            });
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onExit() {
        super.onExit();
        this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.animations.poke.PokeBellyAnimation.3
            @Override // java.lang.Runnable
            public void run() {
                PokeBellyAnimation.this.main.getSceneManager().getMainScene().switchHeadTouchZones(false);
            }
        });
    }
}
