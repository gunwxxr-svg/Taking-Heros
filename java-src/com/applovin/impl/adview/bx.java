package com.applovin.impl.adview;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
class bx implements MediaPlayer.OnErrorListener {
    final /* synthetic */ az a;

    bx(az azVar) {
        this.a = azVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.a.w.post(new by(this, i, i2));
        return true;
    }
}
