package com.safedk.android.internal.partials;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CameraBridge {
    private static final String c = "SafeDKCamera";
    private static final String d = "";

    public static boolean isCameraEnabled(String sdkPackageName) {
        try {
            boolean zM = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).m() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Camera", "Camera enabled = " + zM);
            if (!zM && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "camera"));
                return zM;
            }
            return zM;
        } catch (Throwable th) {
            Logger.e(c, "Failed to retrieve camera toggle", th);
            new c().b(th);
            return true;
        }
    }

    public static Intent[] removeCameraIntents(Intent[] intents) {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < intents.length; i++) {
                if (!isIntentCameraAction(intents[i])) {
                    arrayList.add(intents[i]);
                }
            }
            return (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        } catch (Throwable th) {
            Logger.e(c, "caught exception", th);
            new c().b(th);
            return new Intent[0];
        }
    }

    public static boolean isIntentCameraAction(Intent intent) {
        if (intent == null) {
            return false;
        }
        try {
            if (intent.getAction() == null) {
                return false;
            }
            String action = intent.getAction();
            Logger.d("CameraBridge", "Intent action = " + action);
            return action.equals("android.media.action.IMAGE_CAPTURE") || action.equals("android.media.action.IMAGE_CAPTURE_SECURE") || action.equals("android.media.action.VIDEO_CAMERA") || action.equals("android.media.action.VIDEO_CAPTURE");
        } catch (Throwable th) {
            Logger.e(c, "caught exception", th);
            new c().b(th);
            return false;
        }
    }
}
