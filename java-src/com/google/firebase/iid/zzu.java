package com.google.firebase.iid;

import android.os.Bundle;
import android.support.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzu implements Continuation<Bundle, String> {
    private final /* synthetic */ zzr zzbn;

    zzu(zzr zzrVar) {
        this.zzbn = zzrVar;
    }

    public static Object safedk_Task_getResult_1441bd520a12bffbbcc6d4ae4b9e11bc(Task p0, Class p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/tasks/Task;->getResult(Ljava/lang/Class;)Ljava/lang/Object;");
        return p0 == null ? DexBridge.generateEmptyObject("Ljava/lang/Object;") : p0.getResult(p1);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ String then(@NonNull Task<Bundle> task) throws Exception {
        Bundle bundle = (Bundle) safedk_Task_getResult_1441bd520a12bffbbcc6d4ae4b9e11bc(task, IOException.class);
        zzr zzrVar = this.zzbn;
        return zzr.zza(bundle);
    }
}
