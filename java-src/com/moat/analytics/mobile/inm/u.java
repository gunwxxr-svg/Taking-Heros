package com.moat.analytics.mobile.inm;

import android.media.MediaPlayer;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class u extends h<MediaPlayer> implements NativeVideoTracker {
    u(String str) {
        super(str);
        p.a(3, "NativeVideoTracker", this, "In initialization method.");
        p.a("[SUCCESS] ", a() + " created");
    }

    @Override // com.moat.analytics.mobile.inm.b
    String a() {
        return "NativeVideoTracker";
    }

    @Override // com.moat.analytics.mobile.inm.c
    protected Map<String, Object> g() {
        MediaPlayer mediaPlayer = (MediaPlayer) this.j.get();
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(mediaPlayer.getVideoWidth()));
        map.put("height", Integer.valueOf(mediaPlayer.getVideoHeight()));
        map.put("duration", Integer.valueOf(mediaPlayer.getDuration()));
        return map;
    }

    @Override // com.moat.analytics.mobile.inm.h
    protected Integer j() {
        return Integer.valueOf(((MediaPlayer) this.j.get()).getCurrentPosition());
    }

    @Override // com.moat.analytics.mobile.inm.h
    protected boolean k() {
        return ((MediaPlayer) this.j.get()).isPlaying();
    }

    @Override // com.moat.analytics.mobile.inm.h
    protected Integer l() {
        return Integer.valueOf(((MediaPlayer) this.j.get()).getDuration());
    }

    @Override // com.moat.analytics.mobile.inm.h, com.moat.analytics.mobile.inm.c
    /* JADX INFO: renamed from: trackVideoAd, reason: merged with bridge method [inline-methods] */
    public boolean a(Map<String, String> map, MediaPlayer mediaPlayer, View view) {
        if (mediaPlayer == null) {
            p.a(3, "NativeVideoTracker", this, "Null player instance. Not tracking.");
            p.a("[ERROR] ", a() + " tracking didn't start, Null player instance");
            return false;
        }
        try {
            mediaPlayer.getCurrentPosition();
            return super.a(map, mediaPlayer, view);
        } catch (Exception e) {
            p.a(3, "NativeVideoTracker", this, "Playback has already completed. Not tracking.");
            p.a("[ERROR] ", a() + " tracking didn't started for " + e() + ", playback has already completed");
            return false;
        }
    }
}
