package com.google.android.gms.gcm;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.iid.InstanceID;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GcmPubSub {
    private static GcmPubSub zzn;
    private static final Pattern zzp = null;
    private InstanceID zzo;

    static {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmPubSub;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmPubSub;-><clinit>()V");
        safedk_GcmPubSub_clinit_41957f996c0616baa7f190006b93fb45();
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmPubSub;-><clinit>()V");
    }

    private GcmPubSub(Context context) {
        this.zzo = InstanceID.getInstance(context);
    }

    @Deprecated
    public static synchronized GcmPubSub getInstance(Context context) {
        if (zzn == null) {
            GoogleCloudMessaging.zze(context);
            zzn = new GcmPubSub(context);
        }
        return zzn;
    }

    static void safedk_GcmPubSub_clinit_41957f996c0616baa7f190006b93fb45() {
        zzp = Pattern.compile("/topics/[a-zA-Z0-9-_.~%]{1,900}");
    }

    @RequiresPermission("com.google.android.c2dm.permission.RECEIVE")
    @Deprecated
    public void subscribe(String str, String str2, Bundle bundle) throws IOException {
        if (str == null || str.isEmpty()) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid appInstanceToken: ".concat(strValueOf) : new String("Invalid appInstanceToken: "));
        }
        if (str2 == null || !zzp.matcher(str2).matches()) {
            String strValueOf2 = String.valueOf(str2);
            throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Invalid topic name: ".concat(strValueOf2) : new String("Invalid topic name: "));
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("gcm.topic", str2);
        this.zzo.getToken(str, str2, bundle);
    }

    @RequiresPermission("com.google.android.c2dm.permission.RECEIVE")
    @Deprecated
    public void unsubscribe(String str, String str2) throws IOException {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", str2);
        this.zzo.zzd(str, str2, bundle);
    }
}
