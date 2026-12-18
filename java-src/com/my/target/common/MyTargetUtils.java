package com.my.target.common;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import com.my.target.bn;
import com.my.target.cl;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MyTargetUtils {
    public static void sendStat(@NonNull String url, @NonNull Context context) {
        cl.n(url, context);
    }

    @WorkerThread
    public static Map<String, String> collectInfo(@NonNull Context context) {
        bn.aN().collectData(context);
        return bn.aN().getData();
    }
}
