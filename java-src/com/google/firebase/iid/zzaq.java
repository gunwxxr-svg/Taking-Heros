package com.google.firebase.iid;

import android.support.v4.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
final class zzaq {
    private final Executor zzbj;

    @GuardedBy("this")
    private final Map<Pair<String, String>, Task<String>> zzco = new ArrayMap();

    zzaq(Executor executor) {
        this.zzbj = executor;
    }

    public static Task safedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b(Task p0, Executor p1, Continuation p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/tasks/Task;->continueWithTask(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;");
        if (p0 == null) {
            return null;
        }
        return p0.continueWithTask(p1, p2);
    }

    final synchronized Task<String> zza(String str, String str2, zzas zzasVar) {
        Task<String> taskSafedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b;
        final Pair<String, String> pair = new Pair<>(str, str2);
        taskSafedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b = this.zzco.get(pair);
        if (taskSafedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 29).append("Joining ongoing request for: ").append(strValueOf).toString());
            }
        } else {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf2 = String.valueOf(pair);
                Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf2).length() + 24).append("Making new request for: ").append(strValueOf2).toString());
            }
            taskSafedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b = safedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b(zzasVar.zzs(), this.zzbj, new Continuation(this, pair) { // from class: com.google.firebase.iid.zzar
                private final zzaq zzcp;
                private final Pair zzcq;

                {
                    this.zzcp = this;
                    this.zzcq = pair;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return this.zzcp.zza(this.zzcq, task);
                }
            });
            this.zzco.put(pair, taskSafedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b);
        }
        return taskSafedk_Task_continueWithTask_20fb7820515e79219ac37859ba5a8c0b;
    }

    final /* synthetic */ Task zza(Pair pair, Task task) throws Exception {
        synchronized (this) {
            this.zzco.remove(pair);
        }
        return task;
    }
}
