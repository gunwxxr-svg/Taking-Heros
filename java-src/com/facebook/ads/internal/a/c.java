package com.facebook.ads.internal.a;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static final String a = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/c;-><clinit>()V");
            safedk_c_clinit_37408df64a9f449c5d35628102372d9b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/c;-><clinit>()V");
        }
    }

    @Nullable
    public static b a(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri, Map<String, String> map) {
        return a(context, cVar, str, uri, map, false, false);
    }

    @Nullable
    public static b a(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri, Map<String, String> map, boolean z, boolean z2) {
        if (uri == null || uri.getAuthority() == null) {
            return null;
        }
        String authority = uri.getAuthority();
        String queryParameter = uri.getQueryParameter("video_url");
        if (!TextUtils.isEmpty(uri.getQueryParameter("data"))) {
            try {
                JSONObject jSONObject = new JSONObject(uri.getQueryParameter("data"));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } catch (JSONException e) {
                Log.w(a, "Unable to parse json data in AdActionFactory.", e);
            }
        }
        m mVarA = m.a(cVar, com.facebook.ads.internal.w.a.b.a());
        switch (authority) {
            case "store":
                if (queryParameter != null) {
                    return null;
                }
                return new f(context, cVar, str, uri, map, mVarA, z);
            case "open_link":
                return z2 ? new i(context, cVar, str, uri, map) : new j(context, cVar, str, uri, map, mVarA);
            case "passthrough":
                return new k(context, cVar, str, uri, map);
            default:
                return new l(context, cVar, str, uri);
        }
    }

    public static boolean a(String str) {
        return "store".equalsIgnoreCase(str) || "open_link".equalsIgnoreCase(str);
    }

    static void safedk_c_clinit_37408df64a9f449c5d35628102372d9b() {
        a = c.class.getSimpleName();
    }
}
