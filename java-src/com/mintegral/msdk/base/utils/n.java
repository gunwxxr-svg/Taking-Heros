package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstallAppManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {
    private static n b;
    private Context a;
    private SharedPreferences c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/n;-><clinit>()V");
            safedk_n_clinit_36abff71779e73d4febdde0af37e9695();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_36abff71779e73d4febdde0af37e9695() {
        b = null;
    }

    public static n a(Context context) {
        if (b == null) {
            synchronized (n.class) {
                if (b == null) {
                    b = new n(context);
                }
            }
        }
        return b;
    }

    private n(Context context) {
        this.a = context;
    }

    public final CopyOnWriteArraySet<com.mintegral.msdk.base.entity.e> a(String str) {
        CopyOnWriteArraySet<com.mintegral.msdk.base.entity.e> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        if (this.a != null) {
            try {
                this.c = this.a.getSharedPreferences(TapjoyConstants.TJC_INSTALLED, 0);
                if (this.c != null) {
                    String string = this.c.getString(str + "_installed", "");
                    if (!TextUtils.isEmpty(string)) {
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            com.mintegral.msdk.base.entity.e eVar = new com.mintegral.msdk.base.entity.e();
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            eVar.a(jSONObject.optString("campaignId"));
                            eVar.b(jSONObject.optString("packageName"));
                            copyOnWriteArraySet.add(eVar);
                        }
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return copyOnWriteArraySet;
    }

    public final void a(Set<com.mintegral.msdk.base.entity.e> set) {
        SharedPreferences.Editor editorEdit;
        if (set != null && set.size() >= 0) {
            try {
                String strA = com.mintegral.msdk.base.entity.e.a(set);
                if (this.a != null) {
                    this.c = this.a.getSharedPreferences(TapjoyConstants.TJC_INSTALLED, 0);
                    if (this.c != null && (editorEdit = this.c.edit()) != null) {
                        editorEdit.putString(com.mintegral.msdk.base.controller.a.d().k() + "_installed", strA);
                        editorEdit.apply();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
