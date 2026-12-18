package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
final class zztu extends zzki {
    private final zzkh zzboi;

    zztu(zzkh zzkhVar) {
        this.zzboi = zzkhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdClicked() throws RemoteException {
        this.zzboi.onAdClicked();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdClosed() throws RemoteException {
        if (zzud.zzlv()) {
            int iIntValue = ((Integer) zzkb.zzik().zzd(zznk.zzazg)).intValue();
            int iIntValue2 = ((Integer) zzkb.zzik().zzd(zznk.zzazh)).intValue();
            if (iIntValue <= 0 || iIntValue2 < 0) {
                com.google.android.gms.ads.internal.zzbv.zzex().zzld();
            } else {
                zzakk.zzcrm.postDelayed(zztv.zzboj, new Random().nextInt(iIntValue2 + 1) + iIntValue);
            }
        }
        this.zzboi.onAdClosed();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdFailedToLoad(int i) throws RemoteException {
        this.zzboi.onAdFailedToLoad(i);
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdImpression() throws RemoteException {
        this.zzboi.onAdImpression();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdLeftApplication() throws RemoteException {
        this.zzboi.onAdLeftApplication();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdLoaded() throws RemoteException {
        this.zzboi.onAdLoaded();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void onAdOpened() throws RemoteException {
        this.zzboi.onAdOpened();
    }
}
