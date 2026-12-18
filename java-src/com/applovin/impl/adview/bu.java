package com.applovin.impl.adview;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
class bu implements MediaPlayer.OnErrorListener {
    final /* synthetic */ bt a;

    bu(bt btVar) {
        this.a = btVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.a.a.w.post(new bv(this, i, i2));
        return true;
    }
}
