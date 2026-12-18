package com.moat.analytics.mobile.iro;

import android.media.MediaPlayer;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class q extends g implements NativeVideoTracker {

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private WeakReference<MediaPlayer> f385;

    q(String str) {
        super(str);
        b.m225(3, "NativeVideoTracker", this, "In initialization method.");
        if (str == null || str.isEmpty()) {
            String str2 = "PartnerCode is " + (str == null ? "null" : "empty");
            String str3 = "NativeDisplayTracker creation problem, " + str2;
            b.m225(3, "NativeVideoTracker", this, str3);
            b.m223("[ERROR] ", str3);
            this.f262 = new o(str2);
        }
        b.m223("[SUCCESS] ", "NativeVideoTracker created");
    }

    @Override // com.moat.analytics.mobile.iro.g
    /* JADX INFO: renamed from: ॱˊ */
    final boolean mo284() {
        return (this.f385 == null || this.f385.get() == null) ? false : true;
    }

    @Override // com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˊ */
    final String mo233() {
        return "NativeVideoTracker";
    }

    @Override // com.moat.analytics.mobile.iro.NativeVideoTracker
    public final boolean trackVideoAd(Map<String, String> map, MediaPlayer mediaPlayer, View view) {
        try {
            m234();
            m237();
            if (mediaPlayer == null) {
                throw new o("Null player instance");
            }
            try {
                mediaPlayer.getCurrentPosition();
                this.f385 = new WeakReference<>(mediaPlayer);
                return super.mo246(map, view);
            } catch (Exception e) {
                throw new o("Playback has already completed");
            }
        } catch (Exception e2) {
            o.m337(e2);
            String strM336 = o.m336("trackVideoAd", e2);
            if (this.f260 != null) {
                this.f260.onTrackingFailedToStart(strM336);
            }
            b.m225(3, "NativeVideoTracker", this, strM336);
            b.m223("[ERROR] ", "NativeVideoTracker " + strM336);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.iro.g
    /* JADX INFO: renamed from: ˋॱ */
    final Integer mo283() {
        return Integer.valueOf(this.f385.get().getCurrentPosition());
    }

    @Override // com.moat.analytics.mobile.iro.g
    /* JADX INFO: renamed from: ॱˎ */
    final boolean mo285() {
        return this.f385.get().isPlaying();
    }

    @Override // com.moat.analytics.mobile.iro.g
    /* JADX INFO: renamed from: ʻॱ */
    final Integer mo281() {
        return Integer.valueOf(this.f385.get().getDuration());
    }

    @Override // com.moat.analytics.mobile.iro.d
    /* JADX INFO: renamed from: ˊॱ */
    final Map<String, Object> mo244() throws o {
        MediaPlayer mediaPlayer = this.f385.get();
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(mediaPlayer.getVideoWidth()));
        map.put("height", Integer.valueOf(mediaPlayer.getVideoHeight()));
        map.put("duration", Integer.valueOf(mediaPlayer.getDuration()));
        return map;
    }

    @Override // com.moat.analytics.mobile.iro.d, com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˏ */
    final void mo238(List<String> list) throws o {
        if (!((this.f385 == null || this.f385.get() == null) ? false : true)) {
            list.add("Player is null");
        }
        super.mo238(list);
    }
}
