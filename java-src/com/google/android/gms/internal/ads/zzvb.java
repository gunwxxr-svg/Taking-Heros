package com.google.android.gms.internal.ads;

import com.facebook.ads.AudienceNetworkActivity;

/* JADX INFO: loaded from: classes3.dex */
final class zzvb implements Runnable {
    private final /* synthetic */ String zzbpt;
    private final /* synthetic */ zzuw zzbpu;

    zzvb(zzuw zzuwVar, String str) {
        this.zzbpu = zzuwVar;
        this.zzbpt = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbpu.zzbnd.loadData(this.zzbpt, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8");
    }
}
