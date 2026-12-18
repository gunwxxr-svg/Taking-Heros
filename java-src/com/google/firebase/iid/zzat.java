package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import com.google.android.gms.iid.InstanceID;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes2.dex */
final class zzat {
    private static int zzcf = 0;
    private static PendingIntent zzcr;
    private final zzan zzan;

    @GuardedBy("responseCallbacks")
    private final SimpleArrayMap<String, TaskCompletionSource<Bundle>> zzcs = new SimpleArrayMap<>();
    private Messenger zzct = new Messenger(new zzau(this, Looper.getMainLooper()));
    private Messenger zzcu;
    private zzl zzcv;
    private final Context zzx;

    public zzat(Context context, zzan zzanVar) {
        this.zzx = context;
        this.zzan = zzanVar;
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Parcelable safedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
        return p0 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p0.getParcelableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(Intent p0, Bundle p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static void safedk_Intent_setExtrasClassLoader_c2a6abff234f3d5a25ebd925924fde6f(Intent p0, ClassLoader p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V");
        if (p0 == null) {
            return;
        }
        p0.setExtrasClassLoader(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public static Task safedk_TaskCompletionSource_getTask_d64435b04905c5d49ac0b664853ff205(TaskCompletionSource p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/tasks/TaskCompletionSource;->getTask()Lcom/google/android/gms/tasks/Task;");
        if (p0 == null) {
            return null;
        }
        return p0.getTask();
    }

    public static void safedk_TaskCompletionSource_setResult_1ea98e57562323fdd849e91dad5855fe(TaskCompletionSource p0, Object p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/tasks/TaskCompletionSource;->setResult(Ljava/lang/Object;)V");
        if (p0 == null) {
            return;
        }
        p0.setResult(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(Message message) {
        if (message != null && (message.obj instanceof Intent)) {
            Intent intent = (Intent) message.obj;
            safedk_Intent_setExtrasClassLoader_c2a6abff234f3d5a25ebd925924fde6f(intent, new zzl.zza());
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, "google.messenger")) {
                Parcelable parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a = safedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a(intent, "google.messenger");
                if (parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a instanceof zzl) {
                    this.zzcv = (zzl) parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a;
                }
                if (parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a instanceof Messenger) {
                    this.zzcu = (Messenger) parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a;
                }
            }
            Intent intent2 = (Intent) message.obj;
            String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent2);
            if (!"com.google.android.c2dm.intent.REGISTRATION".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf = String.valueOf(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0);
                    Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Unexpected response action: ".concat(strValueOf) : new String("Unexpected response action: "));
                    return;
                }
                return;
            }
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent2, "registration_id");
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 == null) {
                strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent2, "unregistered");
            }
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 == null) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent2, "error");
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 == null) {
                    String strValueOf2 = String.valueOf(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent2));
                    Log.w("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf2).length() + 49).append("Unexpected response, no error or registration id ").append(strValueOf2).toString());
                    return;
                }
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf3 = String.valueOf(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                    Log.d("FirebaseInstanceId", strValueOf3.length() != 0 ? "Received InstanceID error ".concat(strValueOf3) : new String("Received InstanceID error "));
                }
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.startsWith("|")) {
                    String[] strArrSplit = strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.split("\\|");
                    if (strArrSplit.length <= 2 || !SchemaSymbols.ATTVAL_ID.equals(strArrSplit[1])) {
                        String strValueOf4 = String.valueOf(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                        Log.w("FirebaseInstanceId", strValueOf4.length() != 0 ? "Unexpected structured response ".concat(strValueOf4) : new String("Unexpected structured response "));
                        return;
                    }
                    String str = strArrSplit[2];
                    String strSubstring = strArrSplit[3];
                    if (strSubstring.startsWith(":")) {
                        strSubstring = strSubstring.substring(1);
                    }
                    zza(str, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "error", strSubstring)));
                    return;
                }
                synchronized (this.zzcs) {
                    for (int i = 0; i < this.zzcs.size(); i++) {
                        zza(this.zzcs.keyAt(i), safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent2));
                    }
                }
                return;
            }
            Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
            if (!matcher.matches()) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf5 = String.valueOf(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    Log.d("FirebaseInstanceId", strValueOf5.length() != 0 ? "Unexpected response string: ".concat(strValueOf5) : new String("Unexpected response string: "));
                    return;
                }
                return;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent2);
            bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.putString("registration_id", strGroup2);
            zza(strGroup, bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f);
            return;
        }
        Log.w("FirebaseInstanceId", "Dropping invalid message");
    }

    private static synchronized void zza(Context context, Intent intent) {
        if (zzcr == null) {
            Intent intent2 = new Intent();
            safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent2, "com.google.example.invalidpackage");
            zzcr = PendingIntent.getBroadcast(context, 0, intent2, 0);
        }
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "app", zzcr);
    }

    private final void zza(String str, Bundle bundle) {
        synchronized (this.zzcs) {
            TaskCompletionSource<Bundle> taskCompletionSourceRemove = this.zzcs.remove(str);
            if (taskCompletionSourceRemove == null) {
                String strValueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
            } else {
                safedk_TaskCompletionSource_setResult_1ea98e57562323fdd849e91dad5855fe(taskCompletionSourceRemove, bundle);
            }
        }
    }

    final Bundle zzc(Bundle bundle) throws IOException {
        if (this.zzan.zzaf() >= 12000000) {
            try {
                return (Bundle) Tasks.await(zzab.zzc(this.zzx).zzb(1, bundle));
            } catch (InterruptedException | ExecutionException e) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf = String.valueOf(e);
                    Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 22).append("Error making request: ").append(strValueOf).toString());
                }
                if ((e.getCause() instanceof zzal) && ((zzal) e.getCause()).getErrorCode() == 4) {
                    return zzd(bundle);
                }
                return null;
            }
        }
        return zzd(bundle);
    }

    private final Bundle zzd(Bundle bundle) throws IOException {
        Bundle bundleZze = zze(bundle);
        if (bundleZze != null && bundleZze.containsKey("google.messenger")) {
            Bundle bundleZze2 = zze(bundle);
            if (bundleZze2 != null && bundleZze2.containsKey("google.messenger")) {
                return null;
            }
            return bundleZze2;
        }
        return bundleZze;
    }

    private static synchronized String zzah() {
        int i;
        i = zzcf;
        zzcf = i + 1;
        return Integer.toString(i);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0103  */
    private final Bundle zze(Bundle bundle) throws IOException {
        String strZzah = zzah();
        TaskCompletionSource<Bundle> taskCompletionSource = new TaskCompletionSource<>();
        synchronized (this.zzcs) {
            this.zzcs.put(strZzah, taskCompletionSource);
        }
        if (this.zzan.zzac() == 0) {
            throw new IOException(InstanceID.ERROR_MISSING_INSTANCEID_SERVICE);
        }
        Intent intent = new Intent();
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gms");
        if (this.zzan.zzac() == 2) {
            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.google.iid.TOKEN_REQUEST");
        } else {
            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.google.android.c2dm.intent.REGISTER");
        }
        safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(intent, bundle);
        zza(this.zzx, intent);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "kid", new StringBuilder(String.valueOf(strZzah).length() + 5).append("|ID|").append(strZzah).append("|").toString());
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent));
            Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 8).append("Sending ").append(strValueOf).toString());
        }
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "google.messenger", this.zzct);
        if (this.zzcu != null || this.zzcv != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                if (this.zzcu != null) {
                    this.zzcu.send(messageObtain);
                } else {
                    this.zzcv.send(messageObtain);
                }
            } catch (RemoteException e) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    Log.d("FirebaseInstanceId", "Messenger failed, fallback to startService");
                }
                if (this.zzan.zzac() == 2) {
                    safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzx, intent);
                } else {
                    safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(this.zzx, intent);
                }
            }
        } else if (this.zzan.zzac() == 2) {
            safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzx, intent);
        } else {
            safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(this.zzx, intent);
        }
        try {
            try {
                Bundle bundle2 = (Bundle) Tasks.await(safedk_TaskCompletionSource_getTask_d64435b04905c5d49ac0b664853ff205(taskCompletionSource), 30000L, TimeUnit.MILLISECONDS);
                synchronized (this.zzcs) {
                    this.zzcs.remove(strZzah);
                }
                return bundle2;
            } catch (InterruptedException e2) {
                Log.w("FirebaseInstanceId", "No response");
                throw new IOException(InstanceID.ERROR_TIMEOUT);
            } catch (ExecutionException e3) {
                throw new IOException(e3);
            } catch (TimeoutException e4) {
                Log.w("FirebaseInstanceId", "No response");
                throw new IOException(InstanceID.ERROR_TIMEOUT);
            }
        } catch (Throwable th) {
            synchronized (this.zzcs) {
                this.zzcs.remove(strZzah);
                throw th;
            }
        }
    }
}
