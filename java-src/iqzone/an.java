package iqzone;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: AdvertisingIdClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final class an {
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

    public static am a(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        try {
            PackageManager pm = context.getPackageManager();
            pm.getPackageInfo("com.android.vending", 0);
            a connection = new a();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gms");
            try {
                if (safedk_Context_bindService_ee8273f64819172bf9413c425be38921(context, intent, connection, 1)) {
                    try {
                        b adInterface = new b(connection.a());
                        am adInfo = new am(adInterface.a(), adInterface.a(true));
                        context.unbindService(connection);
                        return adInfo;
                    } catch (Exception exception) {
                        throw exception;
                    }
                }
                throw new IOException("Google Play connection failed");
            } catch (Throwable th) {
                context.unbindService(connection);
                throw th;
            }
        } catch (Exception e) {
            throw e;
        }
    }

    /* JADX INFO: compiled from: AdvertisingIdClient.java */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a implements ServiceConnection {
        boolean a;
        private final LinkedBlockingQueue<IBinder> b;

        private a() {
            this.a = false;
            this.b = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            try {
                this.b.put(service);
            } catch (InterruptedException e) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }

        public IBinder a() throws InterruptedException {
            if (this.a) {
                throw new IllegalStateException();
            }
            this.a = true;
            return this.b.take();
        }
    }

    /* JADX INFO: compiled from: AdvertisingIdClient.java */
    /* JADX INFO: loaded from: classes2.dex */
    static final class b implements IInterface {
        private IBinder a;

        public b(IBinder pBinder) {
            this.a = pBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.a;
        }

        public String a() throws RemoteException {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, data, reply, 0);
                reply.readException();
                String id = reply.readString();
                return id;
            } finally {
                reply.recycle();
                data.recycle();
            }
        }

        public boolean a(boolean paramBoolean) throws RemoteException {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                data.writeInt(paramBoolean ? 1 : 0);
                this.a.transact(2, data, reply, 0);
                reply.readException();
                boolean limitAdTracking = reply.readInt() != 0;
                return limitAdTracking;
            } finally {
                reply.recycle();
                data.recycle();
            }
        }
    }
}
