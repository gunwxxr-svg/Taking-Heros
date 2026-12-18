package com.google.android.gms.drive.events;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.drive.zzet;
import com.google.android.gms.internal.drive.zzfj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.GoogleDriveThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes4.dex */
public class DriveEventService extends Service implements ChangeListener, CompletionListener, zzd, zzi {
    public static final String ACTION_HANDLE_EVENT = "com.google.android.gms.drive.events.HANDLE_EVENT";
    private static final GmsLogger zzbx = null;
    private final String name;

    @GuardedBy("this")
    private CountDownLatch zzch;

    @VisibleForTesting
    @GuardedBy("this")
    zza zzci;

    @GuardedBy("this")
    boolean zzcj;

    @VisibleForTesting
    private int zzck;

    /* JADX INFO: loaded from: classes3.dex */
    static final class zza extends Handler {
        private final WeakReference<DriveEventService> zzcn;

        private zza(DriveEventService driveEventService) {
            this.zzcn = new WeakReference<>(driveEventService);
        }

        /* synthetic */ zza(DriveEventService driveEventService, zzh zzhVar) {
            this(driveEventService);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Message zzb(zzfj zzfjVar) {
            return obtainMessage(1, zzfjVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Message zzx() {
            return obtainMessage(2);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    DriveEventService driveEventService = this.zzcn.get();
                    if (driveEventService == null) {
                        getLooper().quit();
                    } else {
                        driveEventService.zza((zzfj) message.obj);
                    }
                    break;
                case 2:
                    getLooper().quit();
                    break;
                default:
                    DriveEventService.zzbx.wfmt("DriveEventService", "Unexpected message type: %s", Integer.valueOf(message.what));
                    break;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    final class zzb extends zzet {
        private zzb() {
        }

        /* synthetic */ zzb(DriveEventService driveEventService, zzh zzhVar) {
            this();
        }

        @Override // com.google.android.gms.internal.drive.zzes
        public final void zzc(zzfj zzfjVar) throws RemoteException {
            synchronized (DriveEventService.this) {
                DriveEventService.this.zzv();
                if (DriveEventService.this.zzci != null) {
                    DriveEventService.this.zzci.sendMessage(DriveEventService.this.zzci.zzb(zzfjVar));
                } else {
                    DriveEventService.zzbx.e("DriveEventService", "Receiving event before initialize is completed.");
                }
            }
        }
    }

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/events/DriveEventService;-><clinit>()V");
        safedk_DriveEventService_clinit_9aec46cb7d8c29ca41888c0749029338();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/DriveEventService;-><clinit>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected DriveEventService() {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/DriveEventService;-><init>()V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private DriveEventService(StartTimeStats p1) {
        this("DriveEventService");
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.drive|Lcom/google/android/gms/drive/events/DriveEventService;-><init>()V")) {
            this("DriveEventService");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected DriveEventService(String str) {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/DriveEventService;-><init>(Ljava/lang/String;)V");
    }

    private DriveEventService(String p1, StartTimeStats p2) {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.drive|Lcom/google/android/gms/drive/events/DriveEventService;-><init>(Ljava/lang/String;)V")) {
            this.zzcj = false;
            this.zzck = -1;
            this.name = p1;
        }
    }

    static void safedk_DriveEventService_clinit_9aec46cb7d8c29ca41888c0749029338() {
        zzbx = new GmsLogger("DriveEventService", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzfj zzfjVar) {
        DriveEvent driveEventZzak = zzfjVar.zzak();
        try {
            switch (driveEventZzak.getType()) {
                case 1:
                    onChange((ChangeEvent) driveEventZzak);
                    break;
                case 2:
                    onCompletion((CompletionEvent) driveEventZzak);
                    break;
                case 3:
                case 5:
                case 6:
                default:
                    zzbx.wfmt("DriveEventService", "Unhandled event: %s", driveEventZzak);
                    break;
                case 4:
                    zza((com.google.android.gms.drive.events.zzb) driveEventZzak);
                    break;
                case 7:
                    zzbx.wfmt("DriveEventService", "Unhandled transfer state event in %s: %s", this.name, (zzv) driveEventZzak);
                    break;
            }
        } catch (Exception e) {
            zzbx.e("DriveEventService", String.format("Error handling event in %s", this.name), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv() throws SecurityException {
        int callingUid = getCallingUid();
        if (callingUid == this.zzck) {
            return;
        }
        if (!UidVerifier.isGooglePlayServicesUid(this, callingUid)) {
            throw new SecurityException("Caller is not GooglePlayServices");
        }
        this.zzck = callingUid;
    }

    @VisibleForTesting
    protected int getCallingUid() {
        return Binder.getCallingUid();
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.drive")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/events/DriveEventService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_DriveEventService_onBind_92d0da008615de47474fde3e5ea39f26 = safedk_DriveEventService_onBind_92d0da008615de47474fde3e5ea39f26(intent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/DriveEventService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_DriveEventService_onBind_92d0da008615de47474fde3e5ea39f26;
    }

    @Override // com.google.android.gms.drive.events.ChangeListener
    public void onChange(ChangeEvent changeEvent) {
        zzbx.wfmt("DriveEventService", "Unhandled change event in %s: %s", this.name, changeEvent);
    }

    @Override // com.google.android.gms.drive.events.CompletionListener
    public void onCompletion(CompletionEvent completionEvent) {
        zzbx.wfmt("DriveEventService", "Unhandled completion event in %s: %s", this.name, completionEvent);
    }

    @Override // android.app.Service
    public synchronized void onDestroy() {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.drive")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/events/DriveEventService;->onDestroy()V");
        safedk_DriveEventService_onDestroy_afa86f0098ccc606554488084ca72fa6();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/DriveEventService;->onDestroy()V");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/DriveEventService;->onUnbind(Landroid/content/Intent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.drive")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/events/DriveEventService;->onUnbind(Landroid/content/Intent;)Z");
        boolean zSafedk_DriveEventService_onUnbind_e05699cd797b75ea201e59235bee30a1 = safedk_DriveEventService_onUnbind_e05699cd797b75ea201e59235bee30a1(intent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/DriveEventService;->onUnbind(Landroid/content/Intent;)Z");
        return zSafedk_DriveEventService_onUnbind_e05699cd797b75ea201e59235bee30a1;
    }

    public IBinder safedk_DriveEventService_onBind_92d0da008615de47474fde3e5ea39f26(Intent p0) {
        IBinder iBinderAsBinder = null;
        synchronized (this) {
            if (ACTION_HANDLE_EVENT.equals(p0.getAction())) {
                if (this.zzci == null && !this.zzcj) {
                    this.zzcj = true;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    this.zzch = new CountDownLatch(1);
                    GoogleDriveThreadBridge.threadStart(new zzh(this, countDownLatch));
                    try {
                        if (!countDownLatch.await(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS)) {
                            zzbx.e("DriveEventService", "Failed to synchronously initialize event handler.");
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException("Unable to start event handler", e);
                    }
                }
                iBinderAsBinder = new zzb(this, null).asBinder();
            }
        }
        return iBinderAsBinder;
    }

    public void safedk_DriveEventService_onDestroy_afa86f0098ccc606554488084ca72fa6() {
        synchronized (this) {
            if (this.zzci != null) {
                this.zzci.sendMessage(this.zzci.zzx());
                this.zzci = null;
                try {
                    if (!this.zzch.await(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS)) {
                        zzbx.w("DriveEventService", "Failed to synchronously quit event handler. Will quit itself");
                    }
                } catch (InterruptedException e) {
                }
                this.zzch = null;
            }
            super.onDestroy();
        }
    }

    public boolean safedk_DriveEventService_onUnbind_e05699cd797b75ea201e59235bee30a1(Intent p0) {
        return true;
    }

    @Override // com.google.android.gms.drive.events.zzd
    public final void zza(com.google.android.gms.drive.events.zzb zzbVar) {
        zzbx.wfmt("DriveEventService", "Unhandled changes available event in %s: %s", this.name, zzbVar);
    }
}
