package com.applovin.impl.adview;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
class bw implements MediaPlayer.OnCompletionListener {
    final /* synthetic */ az a;

    bw(az azVar) {
        this.a = azVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.a.h();
    }
}
