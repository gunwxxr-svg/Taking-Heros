package com.google.android.gms.tagmanager;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
final class zzet implements zzew {
    zzet(zzes zzesVar) {
    }

    @Override // com.google.android.gms.tagmanager.zzew
    public final ScheduledExecutorService zzpg() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
