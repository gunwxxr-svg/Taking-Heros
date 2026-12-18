package com.google.android.gms.plus.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.plus.PlusOneDummyView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm extends RemoteCreator<zzd> {
    private static final zzm zzz = null;

    static {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/internal/zzm;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/internal/zzm;-><clinit>()V");
        safedk_zzm_clinit_3e00ce77396f456dedda21998c2bc55c();
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/internal/zzm;-><clinit>()V");
    }

    private zzm() {
        super("com.google.android.gms.plus.plusone.PlusOneButtonCreatorImpl");
    }

    static void safedk_zzm_clinit_3e00ce77396f456dedda21998c2bc55c() {
        zzz = new zzm();
    }

    public static View zza(Context context, int i, int i2, String str, int i3) {
        try {
            if (str == null) {
                throw new NullPointerException();
            }
            return (View) ObjectWrapper.unwrap(zzz.getRemoteCreatorInstance(context).zza(ObjectWrapper.wrap(context), i, i2, str, i3));
        } catch (Exception e) {
            return new PlusOneDummyView(context, i);
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ zzd getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.plus.internal.IPlusOneButtonCreator");
        return iInterfaceQueryLocalInterface instanceof zzd ? (zzd) iInterfaceQueryLocalInterface : new zze(iBinder);
    }
}
