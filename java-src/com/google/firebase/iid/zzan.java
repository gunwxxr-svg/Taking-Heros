package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzan {

    @GuardedBy("this")
    private String zzci;

    @GuardedBy("this")
    private String zzcj;

    @GuardedBy("this")
    private int zzck;

    @GuardedBy("this")
    private int zzcl = 0;
    private final Context zzx;

    public zzan(Context context) {
        this.zzx = context;
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b A[Catch: all -> 0x0023, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0006, B:9:0x000a, B:11:0x001b, B:16:0x0026, B:18:0x002c, B:20:0x003f, B:22:0x0045, B:23:0x004b, B:25:0x005e, B:27:0x0064, B:28:0x006a, B:30:0x0077, B:31:0x007a, B:32:0x007d), top: B:34:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x0023, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0006, B:9:0x000a, B:11:0x001b, B:16:0x0026, B:18:0x002c, B:20:0x003f, B:22:0x0045, B:23:0x004b, B:25:0x005e, B:27:0x0064, B:28:0x006a, B:30:0x0077, B:31:0x007a, B:32:0x007d), top: B:34:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: all -> 0x0023, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0006, B:9:0x000a, B:11:0x001b, B:16:0x0026, B:18:0x002c, B:20:0x003f, B:22:0x0045, B:23:0x004b, B:25:0x005e, B:27:0x0064, B:28:0x006a, B:30:0x0077, B:31:0x007a, B:32:0x007d), top: B:34:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0006, B:9:0x000a, B:11:0x001b, B:16:0x0026, B:18:0x002c, B:20:0x003f, B:22:0x0045, B:23:0x004b, B:25:0x005e, B:27:0x0064, B:28:0x006a, B:30:0x0077, B:31:0x007a, B:32:0x007d), top: B:34:0x0002 }] */
    public final synchronized int zzac() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        int i = 0;
        synchronized (this) {
            if (this.zzcl != 0) {
                i = this.zzcl;
            } else {
                PackageManager packageManager = this.zzx.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
                } else if (!PlatformVersion.isAtLeastO()) {
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gms");
                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                    if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                        this.zzcl = 1;
                        i = this.zzcl;
                    } else {
                        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
                        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent2, "com.google.android.gms");
                        listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
                        if (listQueryBroadcastReceivers == null && listQueryBroadcastReceivers.size() > 0) {
                            this.zzcl = 2;
                            i = this.zzcl;
                        } else {
                            Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
                            if (PlatformVersion.isAtLeastO()) {
                                this.zzcl = 2;
                            } else {
                                this.zzcl = 1;
                            }
                            i = this.zzcl;
                        }
                    }
                } else {
                    Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
                    safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent3, "com.google.android.gms");
                    listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
                    if (listQueryBroadcastReceivers == null) {
                        Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
                        if (PlatformVersion.isAtLeastO()) {
                            this.zzcl = 2;
                        } else {
                            this.zzcl = 1;
                        }
                        i = this.zzcl;
                    } else {
                        Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
                        if (PlatformVersion.isAtLeastO()) {
                            this.zzcl = 2;
                        } else {
                            this.zzcl = 1;
                        }
                        i = this.zzcl;
                    }
                }
            }
        }
        return i;
    }

    public static String zza(FirebaseApp firebaseApp) {
        String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId == null) {
            String applicationId = firebaseApp.getOptions().getApplicationId();
            if (applicationId.startsWith("1:")) {
                String[] strArrSplit = applicationId.split(":");
                if (strArrSplit.length < 2) {
                    return null;
                }
                String str = strArrSplit[1];
                if (str.isEmpty()) {
                    return null;
                }
                return str;
            }
            return applicationId;
        }
        return gcmSenderId;
    }

    public static String zza(KeyPair keyPair) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1).digest(keyPair.getPublic().getEncoded());
            bArrDigest[0] = (byte) ((bArrDigest[0] & 15) + 112);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException e) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    public final synchronized String zzad() {
        if (this.zzci == null) {
            zzag();
        }
        return this.zzci;
    }

    public final synchronized String zzae() {
        if (this.zzcj == null) {
            zzag();
        }
        return this.zzcj;
    }

    public final synchronized int zzaf() {
        PackageInfo packageInfoZze;
        if (this.zzck == 0 && (packageInfoZze = zze("com.google.android.gms")) != null) {
            this.zzck = packageInfoZze.versionCode;
        }
        return this.zzck;
    }

    private final synchronized void zzag() {
        PackageInfo packageInfoZze = zze(this.zzx.getPackageName());
        if (packageInfoZze != null) {
            this.zzci = Integer.toString(packageInfoZze.versionCode);
            this.zzcj = packageInfoZze.versionName;
        }
    }

    private final PackageInfo zze(String str) {
        try {
            return this.zzx.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            Log.w("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Failed to find package ").append(strValueOf).toString());
            return null;
        }
    }
}
