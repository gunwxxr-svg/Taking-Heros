package com.unity3d.ads.device;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(9)
public class AdvertisingId {
    private static final String ADVERTISING_ID_SERVICE_NAME = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
    private static AdvertisingId instance;
    private String advertisingIdentifier = null;
    private boolean limitedAdvertisingTracking = false;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/AdvertisingId;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/AdvertisingId;-><clinit>()V");
            safedk_AdvertisingId_clinit_803b3aad5f79774b7bcd6189290aee8f();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/device/AdvertisingId;-><clinit>()V");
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

    static void safedk_AdvertisingId_clinit_803b3aad5f79774b7bcd6189290aee8f() {
        instance = null;
    }

    private static AdvertisingId getInstance() {
        if (instance == null) {
            instance = new AdvertisingId();
        }
        return instance;
    }

    public static void init(Context context) {
        getInstance().fetchAdvertisingId(context);
    }

    public static String getAdvertisingTrackingId() {
        return getInstance().advertisingIdentifier;
    }

    public static boolean getLimitedAdTracking() {
        return getInstance().limitedAdvertisingTracking;
    }

    private void fetchAdvertisingId(Context context) {
        GoogleAdvertisingServiceConnection connection = new GoogleAdvertisingServiceConnection();
        Intent localIntent = new Intent("com.google.android.gms.ads.identifier.service.START");
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(localIntent, "com.google.android.gms");
        boolean didBind = false;
        try {
            didBind = safedk_Context_bindService_ee8273f64819172bf9413c425be38921(context, localIntent, connection, 1);
        } catch (Exception e) {
            DeviceLog.exception("Couldn't bind to identifier service intent", e);
        }
        if (didBind) {
            try {
                GoogleAdvertisingInfo advertisingInfo = GoogleAdvertisingInfo.GoogleAdvertisingInfoBinder.create(connection.getBinder());
                this.advertisingIdentifier = advertisingInfo.getId();
                this.limitedAdvertisingTracking = advertisingInfo.getEnabled(true);
            } catch (Exception e2) {
                DeviceLog.exception("Couldn't get advertising info", e2);
                if (didBind) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (didBind) {
                    context.unbindService(connection);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private interface GoogleAdvertisingInfo extends IInterface {
        boolean getEnabled(boolean z) throws RemoteException;

        String getId() throws RemoteException;

        /* JADX INFO: loaded from: classes2.dex */
        public static abstract class GoogleAdvertisingInfoBinder extends Binder implements GoogleAdvertisingInfo {
            public static GoogleAdvertisingInfo create(IBinder binder) {
                if (binder == null) {
                    return null;
                }
                IInterface localIInterface = binder.queryLocalInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                if (localIInterface != null && (localIInterface instanceof GoogleAdvertisingInfo)) {
                    return (GoogleAdvertisingInfo) localIInterface;
                }
                return new GoogleAdvertisingInfoImplementation(binder);
            }

            @Override // android.os.Binder
            public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
                switch (code) {
                    case 1:
                        data.enforceInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                        String str1 = getId();
                        reply.writeNoException();
                        reply.writeString(str1);
                        return true;
                    case 2:
                        data.enforceInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                        boolean bool1 = data.readInt() != 0;
                        boolean bool2 = getEnabled(bool1);
                        reply.writeNoException();
                        reply.writeInt(bool2 ? 1 : 0);
                        return true;
                    default:
                        return super.onTransact(code, data, reply, flags);
                }
            }

            /* JADX INFO: loaded from: classes4.dex */
            private static class GoogleAdvertisingInfoImplementation implements GoogleAdvertisingInfo {
                private final IBinder _binder;

                GoogleAdvertisingInfoImplementation(IBinder binder) {
                    this._binder = binder;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this._binder;
                }

                @Override // com.unity3d.ads.device.AdvertisingId.GoogleAdvertisingInfo
                public String getId() throws RemoteException {
                    Parcel localParcel1 = Parcel.obtain();
                    Parcel localParcel2 = Parcel.obtain();
                    try {
                        localParcel1.writeInterfaceToken(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                        this._binder.transact(1, localParcel1, localParcel2, 0);
                        localParcel2.readException();
                        String str = localParcel2.readString();
                        return str;
                    } finally {
                        localParcel2.recycle();
                        localParcel1.recycle();
                    }
                }

                @Override // com.unity3d.ads.device.AdvertisingId.GoogleAdvertisingInfo
                public boolean getEnabled(boolean paramBoolean) throws RemoteException {
                    Parcel localParcel1 = Parcel.obtain();
                    Parcel localParcel2 = Parcel.obtain();
                    try {
                        localParcel1.writeInterfaceToken(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                        localParcel1.writeInt(paramBoolean ? 1 : 0);
                        this._binder.transact(2, localParcel1, localParcel2, 0);
                        localParcel2.readException();
                        boolean bool = localParcel2.readInt() != 0;
                        return bool;
                    } finally {
                        localParcel2.recycle();
                        localParcel1.recycle();
                    }
                }
            }
        }
    }

    private class GoogleAdvertisingServiceConnection implements ServiceConnection {
        private final BlockingQueue<IBinder> _binderQueue;
        boolean _consumed;

        private GoogleAdvertisingServiceConnection() {
            this._consumed = false;
            this._binderQueue = new LinkedBlockingQueue();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            try {
                this._binderQueue.put(service);
            } catch (InterruptedException e) {
                DeviceLog.debug("Couldn't put service to binder que");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }

        public IBinder getBinder() throws InterruptedException {
            if (this._consumed) {
                throw new IllegalStateException();
            }
            this._consumed = true;
            return this._binderQueue.take();
        }
    }
}
