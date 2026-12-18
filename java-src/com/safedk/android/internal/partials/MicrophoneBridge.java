package com.safedk.android.internal.partials;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MicrophoneBridge {
    private static final String a = "SafeDKMicrophone";
    private static final String b = "";
    private static Set<Integer> c = new HashSet();

    public static boolean isMicrophoneEnabled(String sdkPackageName) {
        try {
            boolean zN = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).n() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Microphone", "Microphone enabled = " + zN);
            if (!zN && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "microphone"));
                return zN;
            }
            return zN;
        } catch (Throwable th) {
            Logger.e(a, "Failed to retrieve microphone toggle", th);
            new c().b(th);
            return true;
        }
    }

    public static void addAudioMediaRecorder(int hashCode) {
        c.add(Integer.valueOf(hashCode));
    }

    public static boolean isMediaRecorderUsingAudio(int hashCode) {
        return c.contains(Integer.valueOf(hashCode));
    }
}
