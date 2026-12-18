package com.moat.analytics.mobile.sup;

import android.media.MediaPlayer;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class t extends j implements NativeVideoTracker {

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private WeakReference<MediaPlayer> f652;

    t(String str) {
        super(str);
        a.AnonymousClass5.m408(3, "NativeVideoTracker", this, "In initialization method.");
        if (str == null || str.isEmpty()) {
            String string = new StringBuilder("PartnerCode is ").append(str == null ? "null" : "empty").toString();
            String strConcat = "NativeDisplayTracker creation problem, ".concat(String.valueOf(string));
            a.AnonymousClass5.m408(3, "NativeVideoTracker", this, strConcat);
            a.AnonymousClass5.m407("[ERROR] ", strConcat);
            this.f497 = new l(string);
        }
        a.AnonymousClass5.m407("[SUCCESS] ", "NativeVideoTracker created");
    }

    @Override // com.moat.analytics.mobile.sup.j
    /* JADX INFO: renamed from: ˊॱ */
    final boolean mo484() {
        return (this.f652 == null || this.f652.get() == null) ? false : true;
    }

    @Override // com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˏ */
    final String mo430() {
        return "NativeVideoTracker";
    }

    @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
    public final boolean trackVideoAd(Map<String, String> map, MediaPlayer mediaPlayer, View view) {
        try {
            m427();
            m426();
            if (mediaPlayer == null) {
                throw new l("Null player instance");
            }
            try {
                mediaPlayer.getCurrentPosition();
                this.f652 = new WeakReference<>(mediaPlayer);
                return super.mo403(map, view);
            } catch (Exception e) {
                throw new l("Playback has already completed");
            }
        } catch (Exception e2) {
            l.m495(e2);
            String strM493 = l.m493("trackVideoAd", e2);
            if (this.f498 != null) {
                this.f498.onTrackingFailedToStart(strM493);
            }
            a.AnonymousClass5.m408(3, "NativeVideoTracker", this, strM493);
            a.AnonymousClass5.m407("[ERROR] ", "NativeVideoTracker ".concat(String.valueOf(strM493)));
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.sup.j
    /* JADX INFO: renamed from: ˋॱ */
    final Integer mo485() {
        return Integer.valueOf(this.f652.get().getCurrentPosition());
    }

    @Override // com.moat.analytics.mobile.sup.j
    /* JADX INFO: renamed from: ॱˎ */
    final boolean mo486() {
        return this.f652.get().isPlaying();
    }

    @Override // com.moat.analytics.mobile.sup.j
    /* JADX INFO: renamed from: ॱᐝ */
    final Integer mo487() {
        return Integer.valueOf(this.f652.get().getDuration());
    }

    @Override // com.moat.analytics.mobile.sup.a
    /* JADX INFO: renamed from: ᐝ */
    final Map<String, Object> mo405() throws l {
        MediaPlayer mediaPlayer = this.f652.get();
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(mediaPlayer.getVideoWidth()));
        map.put("height", Integer.valueOf(mediaPlayer.getVideoHeight()));
        map.put("duration", Integer.valueOf(mediaPlayer.getDuration()));
        return map;
    }

    @Override // com.moat.analytics.mobile.sup.a, com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˊ */
    final void mo398(List<String> list) throws l {
        if (!((this.f652 == null || this.f652.get() == null) ? false : true)) {
            list.add("Player is null");
        }
        super.mo398(list);
    }
}
