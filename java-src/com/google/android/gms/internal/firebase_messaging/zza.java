package com.google.android.gms.internal.firebase_messaging;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class zza extends Handler {
    private static volatile zzb zza = null;

    public zza() {
    }

    public zza(Looper looper) {
        super(looper);
    }

    public zza(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }
}
