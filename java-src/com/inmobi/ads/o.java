package com.inmobi.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: BannerRefreshHandler.java */
/* JADX INFO: loaded from: classes2.dex */
final class o extends Handler {
    private InMobiBanner a;

    public o(InMobiBanner inMobiBanner) {
        this.a = inMobiBanner;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                this.a.load(true);
                break;
        }
    }
}
