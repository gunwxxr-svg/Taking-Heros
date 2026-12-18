package com.google.android.gms.iid;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.security.KeyPair;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf {
    private PendingIntent zzad;
    private Messenger zzah;
    private Map<String, Object> zzcu = new ArrayMap();
    private Messenger zzcv;
    private MessengerCompat zzcw;
    private Context zzk;
    private static final zzaj<Boolean> zzco = zzai.zzw().zzd("gcm_iid_use_messenger_ipc", true);
    private static String zzcp = null;
    private static boolean zzcq = false;
    private static int zzcr = 0;
    private static int zzcs = 0;
    private static int zzck = 0;
    private static BroadcastReceiver zzct = null;

    public zzaf(Context context) {
        this.zzk = context;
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

    private static void zzd(Object obj, Object obj2) {
        if (obj instanceof ConditionVariable) {
            ((ConditionVariable) obj).open();
        }
        if (obj instanceof Messenger) {
            Messenger messenger = (Messenger) obj;
            Message messageObtain = Message.obtain();
            messageObtain.obj = obj2;
            try {
                messenger.send(messageObtain);
            } catch (RemoteException e) {
                String strValueOf = String.valueOf(e);
                Log.w("InstanceID", new StringBuilder(String.valueOf(strValueOf).length() + 24).append("Failed to send response ").append(strValueOf).toString());
            }
        }
    }

    private final void zzd(String str, Object obj) {
        synchronized (getClass()) {
            Object obj2 = this.zzcu.get(str);
            this.zzcu.put(str, obj);
            zzd(obj2, obj);
        }
    }

    private static boolean zzd(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            zzcp = applicationInfo.packageName;
            zzcs = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    private static boolean zzd(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return zzd(packageManager, str);
        }
        Log.w("InstanceID", new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length()).append("Possible malicious package ").append(str).append(" declares ").append(str2).append(" without permission").toString());
        return false;
    }

    private final synchronized void zzg(Intent intent) {
        if (this.zzad == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzad = PendingIntent.getBroadcast(this.zzk, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzad);
    }

    static String zzi(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string == null) {
            string = bundle.getString("unregistered");
        }
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("error");
        if (string2 != null) {
            throw new IOException(string2);
        }
        String strValueOf = String.valueOf(bundle);
        Log.w("InstanceID", new StringBuilder(String.valueOf(strValueOf).length() + 29).append("Unexpected response from GCM ").append(strValueOf).toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    private final Bundle zzj(Bundle bundle) throws IOException {
        Bundle bundleZzk = zzk(bundle);
        if (bundleZzk == null || !bundleZzk.containsKey("google.messenger")) {
            return bundleZzk;
        }
        Bundle bundleZzk2 = zzk(bundle);
        if (bundleZzk2 == null || !bundleZzk2.containsKey("google.messenger")) {
            return bundleZzk2;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0134  */
    /* JADX WARN: Code duplicated, block: B:45:0x0139 A[Catch: all -> 0x0171, TryCatch #0 {, blocks: (B:43:0x0135, B:45:0x0139, B:47:0x0149, B:48:0x0150, B:49:0x016a), top: B:76:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0149 A[Catch: all -> 0x0171, TryCatch #0 {, blocks: (B:43:0x0135, B:45:0x0139, B:47:0x0149, B:48:0x0150, B:49:0x016a), top: B:76:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0174  */
    /* JADX WARN: Code duplicated, block: B:56:0x0186  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:76:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final Bundle zzk(Bundle bundle) throws IOException {
        Bundle bundle2;
        ConditionVariable conditionVariable = new ConditionVariable();
        String strZzv = zzv();
        synchronized (getClass()) {
            this.zzcu.put(strZzv, conditionVariable);
        }
        if (this.zzah == null) {
            zzl(this.zzk);
            this.zzah = new Messenger(new zzag(this, Looper.getMainLooper()));
        }
        if (zzcp == null) {
            throw new IOException(InstanceID.ERROR_MISSING_INSTANCEID_SERVICE);
        }
        Intent intent = new Intent(zzcq ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
        intent.setPackage(zzcp);
        intent.putExtras(bundle);
        zzg(intent);
        intent.putExtra("kid", new StringBuilder(String.valueOf(strZzv).length() + 5).append("|ID|").append(strZzv).append("|").toString());
        intent.putExtra("X-kid", new StringBuilder(String.valueOf(strZzv).length() + 5).append("|ID|").append(strZzv).append("|").toString());
        boolean zEquals = "com.google.android.gsf".equals(zzcp);
        String stringExtra = intent.getStringExtra("useGsf");
        if (stringExtra != null) {
            zEquals = "1".equals(stringExtra);
        }
        if (Log.isLoggable("InstanceID", 3)) {
            String strValueOf = String.valueOf(intent.getExtras());
            Log.d("InstanceID", new StringBuilder(String.valueOf(strValueOf).length() + 8).append("Sending ").append(strValueOf).toString());
        }
        if (this.zzcv != null) {
            intent.putExtra("google.messenger", this.zzah);
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                this.zzcv.send(messageObtain);
            } catch (RemoteException e) {
                if (Log.isLoggable("InstanceID", 3)) {
                    Log.d("InstanceID", "Messenger failed, fallback to startService");
                }
                if (zEquals) {
                    synchronized (this) {
                        if (zzct == null) {
                            zzct = new zzah(this);
                            if (Log.isLoggable("InstanceID", 3)) {
                                Log.d("InstanceID", "Registered GSF callback receiver");
                            }
                            IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                            intentFilter.addCategory(this.zzk.getPackageName());
                            this.zzk.registerReceiver(zzct, intentFilter, "com.google.android.c2dm.permission.SEND", null);
                        }
                        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intent);
                    }
                } else {
                    intent.putExtra("google.messenger", this.zzah);
                    intent.putExtra("messenger2", "1");
                    if (this.zzcw != null) {
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.obj = intent;
                        try {
                            this.zzcw.send(messageObtain2);
                        } catch (RemoteException e2) {
                            if (Log.isLoggable("InstanceID", 3)) {
                                Log.d("InstanceID", "Messenger failed, fallback to startService");
                            }
                            if (zzcq) {
                                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intent);
                            } else {
                                safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(this.zzk, intent);
                            }
                        }
                    } else if (zzcq) {
                        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intent);
                    } else {
                        safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(this.zzk, intent);
                    }
                }
            }
        } else if (zEquals) {
            synchronized (this) {
                if (zzct == null) {
                    zzct = new zzah(this);
                    if (Log.isLoggable("InstanceID", 3)) {
                        Log.d("InstanceID", "Registered GSF callback receiver");
                    }
                    IntentFilter intentFilter2 = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                    intentFilter2.addCategory(this.zzk.getPackageName());
                    this.zzk.registerReceiver(zzct, intentFilter2, "com.google.android.c2dm.permission.SEND", null);
                }
            }
            safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intent);
        } else {
            intent.putExtra("google.messenger", this.zzah);
            intent.putExtra("messenger2", "1");
            if (this.zzcw != null) {
                Message messageObtain3 = Message.obtain();
                messageObtain3.obj = intent;
                this.zzcw.send(messageObtain3);
            } else if (zzcq) {
                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intent);
            } else {
                safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(this.zzk, intent);
            }
        }
        conditionVariable.block(30000L);
        synchronized (getClass()) {
            Object objRemove = this.zzcu.remove(strZzv);
            if (!(objRemove instanceof Bundle)) {
                if (objRemove instanceof String) {
                    throw new IOException((String) objRemove);
                }
                String strValueOf2 = String.valueOf(objRemove);
                Log.w("InstanceID", new StringBuilder(String.valueOf(strValueOf2).length() + 12).append("No response ").append(strValueOf2).toString());
                throw new IOException(InstanceID.ERROR_TIMEOUT);
            }
            bundle2 = (Bundle) objRemove;
        }
        return bundle2;
    }

    public static boolean zzk(Context context) {
        if (zzcp != null) {
            zzl(context);
        }
        return zzcq;
    }

    public static String zzl(Context context) {
        boolean z;
        boolean z2;
        if (zzcp != null) {
            return zzcp;
        }
        zzcr = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        if (!PlatformVersion.isAtLeastO()) {
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                if (zzd(packageManager, it.next().serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                    zzcq = false;
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                return zzcp;
            }
        }
        Iterator<ResolveInfo> it2 = packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0).iterator();
        while (true) {
            if (!it2.hasNext()) {
                z = false;
                break;
            }
            if (zzd(packageManager, it2.next().activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                zzcq = true;
                z = true;
                break;
            }
        }
        if (z) {
            return zzcp;
        }
        Log.w("InstanceID", "Failed to resolve IID implementation package, falling back");
        if (zzd(packageManager, "com.google.android.gms")) {
            zzcq = PlatformVersion.isAtLeastO();
            return zzcp;
        }
        if (PlatformVersion.isAtLeastLollipop() || !zzd(packageManager, "com.google.android.gsf")) {
            Log.w("InstanceID", "Google Play services is missing, unable to get tokens");
            return null;
        }
        zzcq = false;
        return zzcp;
    }

    private static int zzm(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(zzl(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            return -1;
        }
    }

    private static synchronized String zzv() {
        int i;
        i = zzck;
        zzck = i + 1;
        return Integer.toString(i);
    }

    final Bundle zzd(Bundle bundle, KeyPair keyPair) throws IOException {
        int iZzm = zzm(this.zzk);
        bundle.putString("gmsv", Integer.toString(iZzm));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", Integer.toString(InstanceID.zzg(this.zzk)));
        bundle.putString("app_ver_name", InstanceID.zzh(this.zzk));
        bundle.putString("cliv", "iid-12451000");
        bundle.putString("appid", InstanceID.zzd(keyPair));
        if (iZzm < 12000000 || !zzco.get().booleanValue()) {
            return zzj(bundle);
        }
        try {
            return (Bundle) Tasks.await(new zzr(this.zzk).zzd(1, bundle));
        } catch (InterruptedException | ExecutionException e) {
            if (Log.isLoggable("InstanceID", 3)) {
                String strValueOf = String.valueOf(e);
                Log.d("InstanceID", new StringBuilder(String.valueOf(strValueOf).length() + 22).append("Error making request: ").append(strValueOf).toString());
            }
            if ((e.getCause() instanceof zzaa) && ((zzaa) e.getCause()).getErrorCode() == 4) {
                return zzj(bundle);
            }
            return null;
        }
    }

    public final void zze(Message message) {
        if (message == null) {
            return;
        }
        if (!(message.obj instanceof Intent)) {
            Log.w("InstanceID", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(MessengerCompat.class.getClassLoader());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof MessengerCompat) {
                this.zzcw = (MessengerCompat) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.zzcv = (Messenger) parcelableExtra;
            }
        }
        zzh((Intent) message.obj);
    }

    public final void zzh(Intent intent) {
        String str;
        if (intent == null) {
            if (Log.isLoggable("InstanceID", 3)) {
                Log.d("InstanceID", "Unexpected response: null");
                return;
            }
            return;
        }
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action) && !"com.google.android.gms.iid.InstanceID".equals(action)) {
            if (Log.isLoggable("InstanceID", 3)) {
                String strValueOf = String.valueOf(intent.getAction());
                Log.d("InstanceID", strValueOf.length() != 0 ? "Unexpected response ".concat(strValueOf) : new String("Unexpected response "));
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("unregistered");
        }
        if (stringExtra != null) {
            Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
            if (!matcher.matches()) {
                if (Log.isLoggable("InstanceID", 3)) {
                    String strValueOf2 = String.valueOf(stringExtra);
                    Log.d("InstanceID", strValueOf2.length() != 0 ? "Unexpected response string: ".concat(strValueOf2) : new String("Unexpected response string: "));
                    return;
                }
                return;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            Bundle extras = intent.getExtras();
            extras.putString("registration_id", strGroup2);
            zzd(strGroup, (Object) extras);
            return;
        }
        String stringExtra2 = intent.getStringExtra("error");
        if (stringExtra2 == null) {
            String strValueOf3 = String.valueOf(intent.getExtras());
            Log.w("InstanceID", new StringBuilder(String.valueOf(strValueOf3).length() + 49).append("Unexpected response, no error or registration id ").append(strValueOf3).toString());
            return;
        }
        if (Log.isLoggable("InstanceID", 3)) {
            String strValueOf4 = String.valueOf(stringExtra2);
            Log.d("InstanceID", strValueOf4.length() != 0 ? "Received InstanceID error ".concat(strValueOf4) : new String("Received InstanceID error "));
        }
        if (stringExtra2.startsWith("|")) {
            String[] strArrSplit = stringExtra2.split("\\|");
            if (!SchemaSymbols.ATTVAL_ID.equals(strArrSplit[1])) {
                String strValueOf5 = String.valueOf(stringExtra2);
                Log.w("InstanceID", strValueOf5.length() != 0 ? "Unexpected structured response ".concat(strValueOf5) : new String("Unexpected structured response "));
            }
            if (strArrSplit.length > 2) {
                str = strArrSplit[2];
                String str2 = strArrSplit[3];
                stringExtra2 = str2.startsWith(":") ? str2.substring(1) : str2;
            } else {
                stringExtra2 = "UNKNOWN";
                str = null;
            }
            intent.putExtra("error", stringExtra2);
        } else {
            str = null;
        }
        if (str != null) {
            zzd(str, (Object) stringExtra2);
            return;
        }
        synchronized (getClass()) {
            for (String str3 : this.zzcu.keySet()) {
                Object obj = this.zzcu.get(str3);
                this.zzcu.put(str3, stringExtra2);
                zzd(obj, stringExtra2);
            }
        }
    }
}
