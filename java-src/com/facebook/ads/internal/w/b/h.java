package com.facebook.ads.internal.w.b;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class h {
    public static boolean a(Context context) {
        try {
            Boolean boolValueOf = Boolean.valueOf(((ActivityManager) context.getSystemService("activity")).getRunningTasks(2).get(0).topActivity.getClassName().equals("com.unity3d.player.UnityPlayerActivity") || a("com.unity3d.player.UnityPlayerActivity"));
            Log.d("IS_UNITY", Boolean.toString(boolValueOf.booleanValue()));
            return boolValueOf.booleanValue();
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }
}
