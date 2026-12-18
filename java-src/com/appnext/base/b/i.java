package com.appnext.base.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"CommitPrefEdits"})
public class i {
    private static final String TAG = "LibrarySettings";
    public static final String jY = "_lastupdate";
    public static final String jZ = "_lastcollectedtime";
    public static final String ka = "_cycles";
    public static final String kb = "_hash";
    public static final String kc = "google_ads_id";
    public static final String kd = "_sent_once";
    public static final String ke = "generated";
    public static final String kf = "db_init";
    public static final String kg = "apps_category_saved";
    public static final String kh = "moments_sdk_version";
    public static final String ki = "lat";
    public static final String kj = "usloc_status";
    public static final String kk = "lib_shared_preferences";

    @SuppressLint({"StaticFieldLeak"})
    private static final i kl = null;
    private SharedPreferences jX;
    private Context mContext = d.getContext();

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/i;-><clinit>()V");
            safedk_i_clinit_e9e8424e0d1757f6d9f29a9ba529a2ac();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_e9e8424e0d1757f6d9f29a9ba529a2ac() {
        kl = new i();
    }

    private i() {
        if (this.mContext != null) {
            this.jX = this.mContext.getSharedPreferences(kk, 0);
        }
    }

    public static i cE() {
        return kl;
    }

    public void clear() {
        this.jX.edit().clear().apply();
    }

    public void init(Context context) {
        if (context != null) {
            this.mContext = context;
            this.jX = this.mContext.getSharedPreferences(kk, 0);
        }
    }

    public String getString(String str, String str2) {
        if (this.jX != null) {
            return this.jX.getString(str, str2);
        }
        return str2;
    }

    public long getLong(String str, long j) {
        if (this.jX != null) {
            return this.jX.getLong(str, j);
        }
        return j;
    }

    public int getInt(String str, int i) {
        if (this.jX != null) {
            return this.jX.getInt(str, i);
        }
        return i;
    }

    public boolean getBoolean(String str, boolean z) {
        if (this.jX != null) {
            return this.jX.getBoolean(str, z);
        }
        return z;
    }

    public void putLong(String str, long j) {
        if (this.jX != null) {
            this.jX.edit().putLong(str, j).apply();
        }
    }

    public void putInt(String str, int i) {
        if (this.jX != null) {
            this.jX.edit().putInt(str, i).apply();
        }
    }

    public void putBoolean(String str, boolean z) {
        if (this.jX != null) {
            this.jX.edit().putBoolean(str, z).apply();
        }
    }

    public void putString(String str, String str2) {
        if (this.jX != null) {
            this.jX.edit().putString(str, str2).apply();
        }
    }

    public Set<String> getStringSet(String str, Set<String> set) {
        if (this.jX != null) {
            return this.jX.getStringSet(str, set);
        }
        return set;
    }

    public void putStringSet(String str, Set<String> set) {
        if (this.jX != null) {
            this.jX.edit().remove(str);
            this.jX.edit().putStringSet(str, set).apply();
        }
    }
}
