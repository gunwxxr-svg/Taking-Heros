package com.moat.analytics.mobile.cha;

import android.media.MediaPlayer;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class s extends i implements NativeVideoTracker {

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private WeakReference<MediaPlayer> f177;

    s(String str) {
        super(str);
        a.m33(3, "NativeVideoTracker", this, "In initialization method.");
        if (str == null || str.isEmpty()) {
            String str2 = "PartnerCode is " + (str == null ? "null" : "empty");
            String str3 = "NativeDisplayTracker creation problem, " + str2;
            a.m33(3, "NativeVideoTracker", this, str3);
            a.m30("[ERROR] ", str3);
            this.f53 = new o(str2);
        }
        a.m30("[SUCCESS] ", "NativeVideoTracker created");
    }

    @Override // com.moat.analytics.mobile.cha.i
    /* JADX INFO: renamed from: ͺ */
    final boolean mo93() {
        return (this.f177 == null || this.f177.get() == null) ? false : true;
    }

    @Override // com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ */
    final String mo63() {
        return "NativeVideoTracker";
    }

    @Override // com.moat.analytics.mobile.cha.NativeVideoTracker
    public final boolean trackVideoAd(Map<String, String> map, MediaPlayer mediaPlayer, View view) {
        try {
            m64();
            m65();
            if (mediaPlayer == null) {
                throw new o("Null player instance");
            }
            try {
                mediaPlayer.getCurrentPosition();
                this.f177 = new WeakReference<>(mediaPlayer);
                return super.mo48(map, view);
            } catch (Exception e) {
                throw new o("Playback has already completed");
            }
        } catch (Exception e2) {
            o.m153(e2);
            String strM152 = o.m152("trackVideoAd", e2);
            if (this.f47 != null) {
                this.f47.onTrackingFailedToStart(strM152);
            }
            a.m33(3, "NativeVideoTracker", this, strM152);
            a.m30("[ERROR] ", "NativeVideoTracker " + strM152);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.cha.i
    /* JADX INFO: renamed from: ॱˋ */
    final Integer mo94() {
        return Integer.valueOf(this.f177.get().getCurrentPosition());
    }

    @Override // com.moat.analytics.mobile.cha.i
    /* JADX INFO: renamed from: ॱˎ */
    final boolean mo95() {
        return this.f177.get().isPlaying();
    }

    @Override // com.moat.analytics.mobile.cha.i
    /* JADX INFO: renamed from: ॱᐝ */
    final Integer mo96() {
        return Integer.valueOf(this.f177.get().getDuration());
    }

    @Override // com.moat.analytics.mobile.cha.b
    /* JADX INFO: renamed from: ᐝ */
    final Map<String, Object> mo50() throws o {
        MediaPlayer mediaPlayer = this.f177.get();
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(mediaPlayer.getVideoWidth()));
        map.put("height", Integer.valueOf(mediaPlayer.getVideoHeight()));
        map.put("duration", Integer.valueOf(mediaPlayer.getDuration()));
        return map;
    }

    @Override // com.moat.analytics.mobile.cha.b, com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ */
    final void mo43(List<String> list) throws o {
        if (!((this.f177 == null || this.f177.get() == null) ? false : true)) {
            list.add("Player is null");
        }
        super.mo43(list);
    }
}
