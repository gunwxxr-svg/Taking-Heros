package com.google.firebase.iid;

import android.support.annotation.GuardedBy;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzba {

    @GuardedBy("itself")
    private final zzaw zzaj;

    @GuardedBy("this")
    private int zzdl = 0;

    @GuardedBy("this")
    private final Map<Integer, TaskCompletionSource<Void>> zzdm = new ArrayMap();

    zzba(zzaw zzawVar) {
        this.zzaj = zzawVar;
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

    final synchronized Task<Void> zza(String str) {
        String strZzak;
        TaskCompletionSource<Void> taskCompletionSource;
        synchronized (this.zzaj) {
            strZzak = this.zzaj.zzak();
            this.zzaj.zzf(new StringBuilder(String.valueOf(strZzak).length() + 1 + String.valueOf(str).length()).append(strZzak).append(",").append(str).toString());
        }
        taskCompletionSource = new TaskCompletionSource<>();
        this.zzdm.put(Integer.valueOf((TextUtils.isEmpty(strZzak) ? 0 : strZzak.split(",").length - 1) + this.zzdl), taskCompletionSource);
        return safedk_TaskCompletionSource_getTask_d64435b04905c5d49ac0b664853ff205(taskCompletionSource);
    }

    final synchronized boolean zzaq() {
        return zzar() != null;
    }

    @WorkerThread
    final boolean zzc(FirebaseInstanceId firebaseInstanceId) {
        TaskCompletionSource<Void> taskCompletionSourceRemove;
        while (true) {
            synchronized (this) {
                String strZzar = zzar();
                if (strZzar == null) {
                    if (FirebaseInstanceId.zzl()) {
                        Log.d("FirebaseInstanceId", "topic sync succeeded");
                    }
                    return true;
                }
                if (!zza(firebaseInstanceId, strZzar)) {
                    return false;
                }
                synchronized (this) {
                    taskCompletionSourceRemove = this.zzdm.remove(Integer.valueOf(this.zzdl));
                    zzk(strZzar);
                    this.zzdl++;
                }
                if (taskCompletionSourceRemove != null) {
                    safedk_TaskCompletionSource_setResult_1ea98e57562323fdd849e91dad5855fe(taskCompletionSourceRemove, null);
                }
            }
        }
    }

    @GuardedBy("this")
    @Nullable
    private final String zzar() {
        String strZzak;
        synchronized (this.zzaj) {
            strZzak = this.zzaj.zzak();
        }
        if (!TextUtils.isEmpty(strZzak)) {
            String[] strArrSplit = strZzak.split(",");
            if (strArrSplit.length > 1 && !TextUtils.isEmpty(strArrSplit[1])) {
                return strArrSplit[1];
            }
        }
        return null;
    }

    private final synchronized boolean zzk(String str) {
        boolean z;
        synchronized (this.zzaj) {
            String strZzak = this.zzaj.zzak();
            String strValueOf = String.valueOf(",");
            String strValueOf2 = String.valueOf(str);
            if (strZzak.startsWith(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf))) {
                String strValueOf3 = String.valueOf(",");
                String strValueOf4 = String.valueOf(str);
                this.zzaj.zzf(strZzak.substring((strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)).length()));
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @WorkerThread
    private static boolean zza(FirebaseInstanceId firebaseInstanceId, String str) {
        String[] strArrSplit = str.split("!");
        if (strArrSplit.length != 2) {
            return true;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        byte b = -1;
        try {
            switch (str2.hashCode()) {
                case 83:
                    if (str2.equals("S")) {
                        b = 0;
                    }
                    break;
                case 85:
                    if (str2.equals("U")) {
                        b = 1;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    firebaseInstanceId.zzb(str3);
                    if (!FirebaseInstanceId.zzl()) {
                        return true;
                    }
                    Log.d("FirebaseInstanceId", "subscribe operation succeeded");
                    return true;
                case 1:
                    firebaseInstanceId.zzc(str3);
                    if (!FirebaseInstanceId.zzl()) {
                        return true;
                    }
                    Log.d("FirebaseInstanceId", "unsubscribe operation succeeded");
                    return true;
                default:
                    return true;
            }
        } catch (IOException e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.e("FirebaseInstanceId", strValueOf.length() != 0 ? "Topic sync failed: ".concat(strValueOf) : new String("Topic sync failed: "));
            return false;
        }
    }
}
