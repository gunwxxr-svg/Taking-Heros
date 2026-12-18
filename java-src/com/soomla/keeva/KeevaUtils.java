package com.soomla.keeva;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class KeevaUtils {
    private static final String DB_KEY_SOOMLA_GENERATED_ID = "soomla.generatedid";

    public static void LogDebug(String tag, String message) {
        if (KeevaConfig.logDebug) {
            Log.d(tag, message);
        }
    }

    public static void LogWarning(String tag, String message) {
        Log.w(tag, message);
    }

    public static void LogError(String tag, String message) {
        Log.e(tag, message);
    }

    public static String deviceId(Context context) {
        String androidId = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "android_id");
        if (androidId == null) {
            LogError("KEEVA ObscuredSharedPreferences", "Couldn't fetch ANDROID_ID. Using generated id.");
            return generateKeevaId(context);
        }
        return androidId;
    }

    private static String generateKeevaId(Context context) {
        SharedPreferences sharedPrefs = context.getSharedPreferences("store.kv.db", 0);
        String generatedId = sharedPrefs.getString(DB_KEY_SOOMLA_GENERATED_ID, null);
        if (TextUtils.isEmpty(generatedId)) {
            String generatedId2 = UUID.randomUUID().toString();
            sharedPrefs.edit().putString(DB_KEY_SOOMLA_GENERATED_ID, generatedId2).commit();
            return generatedId2;
        }
        return generatedId;
    }
}
