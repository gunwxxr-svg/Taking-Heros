package com.google.android.gms.internal.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzbc implements ServiceConnection {
    final /* synthetic */ zzba zzxa;
    private volatile zzcl zzxb;
    private volatile boolean zzxc;

    protected zzbc(zzba zzbaVar) {
        this.zzxa = zzbaVar;
    }

    public static boolean safedk_ConnectionTracker_bindService_d836a245be784778a4eae0122badba12(ConnectionTracker p0, Context p1, Intent p2, ServiceConnection p3, int p4) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/stats/ConnectionTracker;->bindService(Landroid/content/Context;Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p2 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3, p4);
    }

    public final zzcl zzda() {
        zzcl zzclVar = null;
        com.google.android.gms.analytics.zzk.zzaf();
        Intent intent = new Intent("com.google.android.gms.analytics.service.START");
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.analytics.service.AnalyticsService"));
        Context context = this.zzxa.getContext();
        intent.putExtra(Constants.KEY_APP_PACKAGE_NAME, context.getPackageName());
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        synchronized (this) {
            this.zzxb = null;
            this.zzxc = true;
            boolean zSafedk_ConnectionTracker_bindService_d836a245be784778a4eae0122badba12 = safedk_ConnectionTracker_bindService_d836a245be784778a4eae0122badba12(connectionTracker, context, intent, this.zzxa.zzww, 129);
            this.zzxa.zza("Bind to service requested", Boolean.valueOf(zSafedk_ConnectionTracker_bindService_d836a245be784778a4eae0122badba12));
            if (zSafedk_ConnectionTracker_bindService_d836a245be784778a4eae0122badba12) {
                try {
                    wait(zzcf.zzaag.get().longValue());
                } catch (InterruptedException e) {
                    this.zzxa.zzt("Wait for service connect was interrupted");
                }
                this.zzxc = false;
                zzclVar = this.zzxb;
                this.zzxb = null;
                if (zzclVar == null) {
                    this.zzxa.zzu("Successfully bound to service but never got onServiceConnected callback");
                }
            } else {
                this.zzxc = false;
            }
        }
        return zzclVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzcl zzcmVar;
        Preconditions.checkMainThread("AnalyticsServiceConnection.onServiceConnected");
        synchronized (this) {
            try {
                if (iBinder == null) {
                    this.zzxa.zzu("Service connected with null binder");
                    notifyAll();
                    return;
                }
                try {
                    String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                    if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                        if (iBinder == null) {
                            zzcmVar = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.analytics.internal.IAnalyticsService");
                            if (iInterfaceQueryLocalInterface instanceof zzcl) {
                                zzcmVar = (zzcl) iInterfaceQueryLocalInterface;
                            } else {
                                zzcmVar = new zzcm(iBinder);
                            }
                        }
                        try {
                            this.zzxa.zzq("Bound to IAnalyticsService interface");
                        } catch (RemoteException e) {
                            this.zzxa.zzu("Service connect failed to get IAnalyticsService");
                        }
                    } else {
                        this.zzxa.zze("Got binder with a wrong descriptor", interfaceDescriptor);
                        zzcmVar = null;
                    }
                } catch (RemoteException e2) {
                    zzcmVar = null;
                }
                if (zzcmVar != null) {
                    if (!this.zzxc) {
                        this.zzxa.zzt("onServiceConnected received after the timeout limit");
                        this.zzxa.zzca().zza(new zzbd(this, zzcmVar));
                    } else {
                        this.zzxb = zzcmVar;
                    }
                } else {
                    try {
                        ConnectionTracker.getInstance().unbindService(this.zzxa.getContext(), this.zzxa.zzww);
                    } catch (IllegalArgumentException e3) {
                    }
                }
                notifyAll();
            } catch (Throwable th) {
                notifyAll();
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Preconditions.checkMainThread("AnalyticsServiceConnection.onServiceDisconnected");
        this.zzxa.zzca().zza(new zzbe(this, componentName));
    }
}
