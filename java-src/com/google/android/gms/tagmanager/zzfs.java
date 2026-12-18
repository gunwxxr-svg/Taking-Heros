package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
final class zzfs implements Handler.Callback {
    private final /* synthetic */ zzfr zzbga;

    zzfs(zzfr zzfrVar) {
        this.zzbga = zzfrVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (1 == message.what && zzfn.zzbfn.equals(message.obj)) {
            this.zzbga.zzbfz.dispatch();
            if (!this.zzbga.zzbfz.isPowerSaveMode()) {
                this.zzbga.zzh(this.zzbga.zzbfz.zzbfr);
            }
        }
        return true;
    }
}
