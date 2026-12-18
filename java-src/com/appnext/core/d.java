package com.appnext.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    static a kX;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/d;-><clinit>()V");
            safedk_d_clinit_44d880ac5d56585c133ca89876dcac5c();
            startTimeStats.stopMeasure("Lcom/appnext/core/d;-><clinit>()V");
        }
    }

    public static boolean safedk_Context_bindService_ee8273f64819172bf9413c425be38921(Context p0, Intent p1, ServiceConnection p2, int p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    static void safedk_d_clinit_44d880ac5d56585c133ca89876dcac5c() {
        kX = null;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class a {
        private final String kY;
        private final boolean kZ;

        a(String str, boolean z) {
            this.kY = str;
            this.kZ = z;
        }

        public String getId() {
            return this.kY;
        }

        public boolean cW() {
            return this.kZ;
        }
    }

    public static a r(Context context) throws Exception {
        if (kX != null) {
            return kX;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        b bVar = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gms");
        if (safedk_Context_bindService_ee8273f64819172bf9413c425be38921(context, intent, bVar, 1)) {
            try {
                c cVar = new c(bVar.getBinder());
                kX = new a(cVar.getId(), cVar.e(true));
                return kX;
            } finally {
                context.unbindService(bVar);
            }
        }
        throw new IOException("Google Play connection failed");
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class b implements ServiceConnection {
        boolean la;
        private final LinkedBlockingQueue<IBinder> lb;

        private b() {
            this.la = false;
            this.lb = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.lb.put(iBinder);
            } catch (InterruptedException e) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public IBinder getBinder() throws InterruptedException {
            if (this.la) {
                throw new IllegalStateException();
            }
            this.la = true;
            return this.lb.take();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class c implements IInterface {
        private IBinder lc;

        public c(IBinder iBinder) {
            this.lc = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.lc;
        }

        public String getId() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.lc.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public boolean e(boolean z) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z ? 1 : 0);
                this.lc.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
