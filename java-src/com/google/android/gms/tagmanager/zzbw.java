package com.google.android.gms.tagmanager;

import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzbw {
    private final long zzaax;
    private final long zzbbz;
    private final long zzbca;
    private String zzbcb;

    final long zzom() {
        return this.zzbbz;
    }

    final long zzon() {
        return this.zzbca;
    }

    zzbw(long j, long j2, long j3) {
        this.zzbbz = j;
        this.zzaax = j2;
        this.zzbca = j3;
    }

    final String zzoo() {
        return this.zzbcb;
    }

    final void zzdo(String str) {
        if (str != null && !TextUtils.isEmpty(str.trim())) {
            this.zzbcb = str;
        }
    }
}
