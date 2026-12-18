package com.outfit7.talkingfriends.billing;

import android.app.Activity;
import android.content.Context;
import com.outfit7.repackaged.com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class BillingConfigurator {
    private static String loadJSONFromAsset(Context context) {
        try {
            InputStream is = context.getAssets().open("billing.cfg");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            return new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static <T> T setUpBillingPreferences(Activity activity, Class<T> cls) {
        return (T) new Gson().fromJson(loadJSONFromAsset(activity), (Class) cls);
    }
}
