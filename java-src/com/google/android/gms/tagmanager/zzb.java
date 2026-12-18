package com.google.android.gms.tagmanager;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzb implements zzd {
    private final /* synthetic */ zza zzayv;

    zzb(zza zzaVar) {
        this.zzayv = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.zzd
    public final AdvertisingIdClient.Info zzna() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(this.zzayv.zzri);
        } catch (GooglePlayServicesNotAvailableException e) {
            this.zzayv.close();
            zzdi.zzb("GooglePlayServicesNotAvailableException getting Advertising Id Info", e);
            return null;
        } catch (GooglePlayServicesRepairableException e2) {
            zzdi.zzb("GooglePlayServicesRepairableException getting Advertising Id Info", e2);
            return null;
        } catch (IOException e3) {
            zzdi.zzb("IOException getting Ad Id Info", e3);
            return null;
        } catch (IllegalStateException e4) {
            zzdi.zzb("IllegalStateException getting Advertising Id Info", e4);
            return null;
        } catch (Exception e5) {
            zzdi.zzb("Unknown exception. Could not get the Advertising Id Info.", e5);
            return null;
        }
    }
}
