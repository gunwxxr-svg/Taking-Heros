package com.google.android.gms.gcm;

import android.annotation.TargetApi;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.GoogleCloudMessagingThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.concurrent.GuardedBy;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GcmTaskService extends Service {
    public static final String SERVICE_ACTION_EXECUTE_TASK = "com.google.android.gms.gcm.ACTION_TASK_READY";
    public static final String SERVICE_ACTION_INITIALIZE = "com.google.android.gms.gcm.SERVICE_ACTION_INITIALIZE";
    public static final String SERVICE_PERMISSION = "com.google.android.gms.permission.BIND_NETWORK_TASK_SERVICE";
    private ComponentName componentName;
    private final Object lock;

    @GuardedBy("lock")
    private int zzt;
    private ExecutorService zzu;
    private Messenger zzv;
    private GcmNetworkManager zzw;

    @VisibleForTesting
    @TargetApi(21)
    class zzd extends Handler {
        zzd(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Messenger messenger;
            if (!UidVerifier.uidHasPackageName(GcmTaskService.this, message.sendingUid, "com.google.android.gms")) {
                Log.e("GcmTaskService", "unable to verify presence of Google Play Services");
            }
            switch (message.what) {
                case 1:
                    Bundle data = message.getData();
                    if (!data.isEmpty() && (messenger = message.replyTo) != null) {
                        String string = data.getString("tag");
                        ArrayList parcelableArrayList = data.getParcelableArrayList("triggered_uris");
                        if (!GcmTaskService.this.zzg(string)) {
                            GcmTaskService.this.zzd(GcmTaskService.this.new zze(string, messenger, data.getBundle("extras"), parcelableArrayList));
                        }
                        break;
                    }
                    break;
                case 2:
                    if (Log.isLoggable("GcmTaskService", 3)) {
                        String strValueOf = String.valueOf(message);
                        Log.d("GcmTaskService", new StringBuilder(String.valueOf(strValueOf).length() + 45).append("ignoring unimplemented stop message for now: ").append(strValueOf).toString());
                    }
                    break;
                case 3:
                default:
                    String strValueOf2 = String.valueOf(message);
                    Log.e("GcmTaskService", new StringBuilder(String.valueOf(strValueOf2).length() + 31).append("Unrecognized message received: ").append(strValueOf2).toString());
                    break;
                case 4:
                    GcmTaskService.this.onInitializeTasks();
                    break;
            }
        }
    }

    class zze implements Runnable {
        private final Bundle extras;
        private final String tag;

        @Nullable
        private final zzg zzaa;

        @Nullable
        private final Messenger zzab;
        private final List<Uri> zzz;

        zze(@NonNull String str, IBinder iBinder, Bundle bundle, List<Uri> list) {
            zzg zzhVar;
            this.tag = str;
            if (iBinder == null) {
                zzhVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gcm.INetworkTaskCallback");
                zzhVar = iInterfaceQueryLocalInterface instanceof zzg ? (zzg) iInterfaceQueryLocalInterface : new zzh(iBinder);
            }
            this.zzaa = zzhVar;
            this.extras = bundle;
            this.zzz = list;
            this.zzab = null;
        }

        zze(@NonNull String str, Messenger messenger, Bundle bundle, List<Uri> list) {
            this.tag = str;
            this.zzab = messenger;
            this.extras = bundle;
            this.zzz = list;
            this.zzaa = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(int i) {
            synchronized (GcmTaskService.this.lock) {
                try {
                    try {
                        if (GcmTaskService.this.zzw.zzf(this.tag, GcmTaskService.this.componentName.getClassName())) {
                            GcmTaskService.this.zzw.zze(this.tag, GcmTaskService.this.componentName.getClassName());
                            if (!zzf() && !GcmTaskService.this.zzw.zzf(GcmTaskService.this.componentName.getClassName())) {
                                GcmTaskService.this.stopSelf(GcmTaskService.this.zzt);
                            }
                            return;
                        }
                        if (zzf()) {
                            Messenger messenger = this.zzab;
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 3;
                            messageObtain.arg1 = i;
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("component", GcmTaskService.this.componentName);
                            bundle.putString("tag", this.tag);
                            messageObtain.setData(bundle);
                            messenger.send(messageObtain);
                        } else {
                            this.zzaa.zzf(i);
                        }
                        GcmTaskService.this.zzw.zze(this.tag, GcmTaskService.this.componentName.getClassName());
                        if (!zzf() && !GcmTaskService.this.zzw.zzf(GcmTaskService.this.componentName.getClassName())) {
                            GcmTaskService.this.stopSelf(GcmTaskService.this.zzt);
                        }
                    } catch (RemoteException e) {
                        String strValueOf = String.valueOf(this.tag);
                        Log.e("GcmTaskService", strValueOf.length() != 0 ? "Error reporting result of operation to scheduler for ".concat(strValueOf) : new String("Error reporting result of operation to scheduler for "));
                        GcmTaskService.this.zzw.zze(this.tag, GcmTaskService.this.componentName.getClassName());
                        if (!zzf() && !GcmTaskService.this.zzw.zzf(GcmTaskService.this.componentName.getClassName())) {
                            GcmTaskService.this.stopSelf(GcmTaskService.this.zzt);
                        }
                    }
                } catch (Throwable th) {
                    GcmTaskService.this.zzw.zze(this.tag, GcmTaskService.this.componentName.getClassName());
                    if (!zzf() && !GcmTaskService.this.zzw.zzf(GcmTaskService.this.componentName.getClassName())) {
                        GcmTaskService.this.stopSelf(GcmTaskService.this.zzt);
                    }
                    throw th;
                }
            }
        }

        private final boolean zzf() {
            return this.zzab != null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            zze(GcmTaskService.this.onRunTask(new TaskParams(this.tag, this.extras, this.zzz)));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GcmTaskService() {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmTaskService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmTaskService;-><init>()V");
    }

    private GcmTaskService(StartTimeStats p1) {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmTaskService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.gcm|Lcom/google/android/gms/gcm/GcmTaskService;-><init>()V")) {
            this.lock = new Object();
        }
    }

    private final void zzd(int i) {
        synchronized (this.lock) {
            this.zzt = i;
            if (!this.zzw.zzf(this.componentName.getClassName())) {
                stopSelf(this.zzt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(zze zzeVar) {
        try {
            GoogleCloudMessagingThreadBridge.executorExecute(this.zzu, zzeVar);
        } catch (RejectedExecutionException e) {
            Log.e("GcmTaskService", "Executor is shutdown. onDestroy was called but main looper had an unprocessed start task message. The task will be retried with backoff delay.", e);
            zzeVar.zze(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzg(String str) {
        boolean z;
        synchronized (this.lock) {
            z = !this.zzw.zzd(str, this.componentName.getClassName());
            if (z) {
                String packageName = getPackageName();
                Log.w("GcmTaskService", new StringBuilder(String.valueOf(packageName).length() + 44 + String.valueOf(str).length()).append(packageName).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(str).append(": Task already running, won't start another").toString());
            }
        }
        return z;
    }

    @Override // android.app.Service
    @CallSuper
    public IBinder onBind(Intent intent) {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmTaskService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.gcm")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmTaskService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_GcmTaskService_onBind_dcec365f2f8b4f36e4603aa471b5d677 = safedk_GcmTaskService_onBind_dcec365f2f8b4f36e4603aa471b5d677(intent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmTaskService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_GcmTaskService_onBind_dcec365f2f8b4f36e4603aa471b5d677;
    }

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmTaskService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.gcm")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmTaskService;->onCreate()V");
            safedk_GcmTaskService_onCreate_682dab526a27cc1c01828664d593a5fd();
            startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmTaskService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmTaskService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.gcm")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmTaskService;->onDestroy()V");
        safedk_GcmTaskService_onDestroy_6c8f97d807023cbc86bae55ec37373aa();
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmTaskService;->onDestroy()V");
    }

    public void onInitializeTasks() {
    }

    public abstract int onRunTask(TaskParams taskParams);

    @Override // android.app.Service
    @CallSuper
    public int onStartCommand(Intent intent, int i, int i2) {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmTaskService;->onStartCommand(Landroid/content/Intent;II)I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.gcm")) {
            super.onStartCommand(intent, i, i2);
            stopSelf();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmTaskService;->onStartCommand(Landroid/content/Intent;II)I");
        int iSafedk_GcmTaskService_onStartCommand_08c2544e1e486bed8fd33c4105cc26de = safedk_GcmTaskService_onStartCommand_08c2544e1e486bed8fd33c4105cc26de(intent, i, i2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmTaskService;->onStartCommand(Landroid/content/Intent;II)I");
        return iSafedk_GcmTaskService_onStartCommand_08c2544e1e486bed8fd33c4105cc26de;
    }

    @CallSuper
    public IBinder safedk_GcmTaskService_onBind_dcec365f2f8b4f36e4603aa471b5d677(Intent p0) {
        if (p0 != null && PlatformVersion.isAtLeastLollipop() && SERVICE_ACTION_EXECUTE_TASK.equals(p0.getAction())) {
            return this.zzv.getBinder();
        }
        return null;
    }

    @CallSuper
    public void safedk_GcmTaskService_onCreate_682dab526a27cc1c01828664d593a5fd() {
        super.onCreate();
        this.zzw = GcmNetworkManager.getInstance(this);
        this.zzu = Executors.newFixedThreadPool(2, new com.google.android.gms.gcm.zze(this));
        this.zzv = new Messenger(new zzd(Looper.getMainLooper()));
        this.componentName = new ComponentName(this, getClass());
    }

    @CallSuper
    public void safedk_GcmTaskService_onDestroy_6c8f97d807023cbc86bae55ec37373aa() {
        super.onDestroy();
        List<Runnable> listShutdownNow = this.zzu.shutdownNow();
        if (listShutdownNow.isEmpty()) {
            return;
        }
        Log.e("GcmTaskService", new StringBuilder(79).append("Shutting down, but not all tasks are finished executing. Remaining: ").append(listShutdownNow.size()).toString());
    }

    @CallSuper
    public int safedk_GcmTaskService_onStartCommand_08c2544e1e486bed8fd33c4105cc26de(Intent p0, int p1, int p2) {
        if (p0 == null) {
            zzd(p2);
        } else {
            try {
                p0.setExtrasClassLoader(PendingCallback.class.getClassLoader());
                String action = p0.getAction();
                if (SERVICE_ACTION_EXECUTE_TASK.equals(action)) {
                    String stringExtra = p0.getStringExtra("tag");
                    Parcelable parcelableExtra = p0.getParcelableExtra("callback");
                    Bundle bundleExtra = p0.getBundleExtra("extras");
                    ArrayList parcelableArrayListExtra = p0.getParcelableArrayListExtra("triggered_uris");
                    if (!(parcelableExtra instanceof PendingCallback)) {
                        String packageName = getPackageName();
                        Log.e("GcmTaskService", new StringBuilder(String.valueOf(packageName).length() + 47 + String.valueOf(stringExtra).length()).append(packageName).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(stringExtra).append(": Could not process request, invalid callback.").toString());
                    } else if (!zzg(stringExtra)) {
                        zzd(new zze(stringExtra, ((PendingCallback) parcelableExtra).zzal, bundleExtra, parcelableArrayListExtra));
                    }
                } else if (SERVICE_ACTION_INITIALIZE.equals(action)) {
                    onInitializeTasks();
                } else {
                    Log.e("GcmTaskService", new StringBuilder(String.valueOf(action).length() + 37).append("Unknown action received ").append(action).append(", terminating").toString());
                }
            } finally {
                zzd(p2);
            }
        }
        return 2;
    }
}
