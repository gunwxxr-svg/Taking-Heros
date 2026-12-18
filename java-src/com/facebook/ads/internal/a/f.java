package com.facebook.ads.internal.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.sdk.AppLovinEventParameters;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkCameraBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.ClassUtils;

/* JADX INFO: loaded from: classes3.dex */
public class f extends h {
    private static final String e = null;
    private final Uri f;
    private final Map<String, String> g;
    private final boolean h;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/f;-><clinit>()V");
            safedk_f_clinit_fa3b5e9d38cd496dbb9f03e6912e50f4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/f;-><clinit>()V");
        }
    }

    public f(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri, Map<String, String> map, m mVar, boolean z) {
        super(context, cVar, str, mVar);
        this.f = uri;
        this.g = map;
        this.h = z;
    }

    private Intent a(g gVar) {
        if (!TextUtils.isEmpty(gVar.a()) && e.a(this.a, gVar.a())) {
            String strC = gVar.c();
            if (!TextUtils.isEmpty(strC) && (strC.startsWith("tel:") || strC.startsWith("telprompt:"))) {
                return new Intent("android.intent.action.CALL", Uri.parse(strC));
            }
            PackageManager packageManager = this.a.getPackageManager();
            if (TextUtils.isEmpty(gVar.b()) && TextUtils.isEmpty(strC)) {
                return packageManager.getLaunchIntentForPackage(gVar.a());
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            if (!TextUtils.isEmpty(gVar.a()) && !TextUtils.isEmpty(gVar.b())) {
                safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intent, new ComponentName(gVar.a(), gVar.b()));
            }
            if (!TextUtils.isEmpty(gVar.c())) {
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(gVar.c()));
            }
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (safedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509(intent) == null) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    if (resolveInfo.activityInfo.packageName.equals(gVar.a())) {
                        safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intent, new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
                        break;
                    }
                }
            }
            if (listQueryIntentActivities.isEmpty() || safedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509(intent) == null) {
                return null;
            }
            return intent;
        }
        return null;
    }

    private List<g> f() {
        String queryParameter = this.f.getQueryParameter("appsite_data");
        if (TextUtils.isEmpty(queryParameter) || ClassUtils.ARRAY_SUFFIX.equals(queryParameter)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(queryParameter).optJSONArray("android");
            if (jSONArrayOptJSONArray == null) {
                return arrayList;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                g gVarA = g.a(jSONArrayOptJSONArray.optJSONObject(i));
                if (gVarA != null) {
                    arrayList.add(gVarA);
                }
            }
            return arrayList;
        } catch (JSONException e2) {
            Log.w(e, "Error parsing appsite_data", e2);
            return arrayList;
        }
    }

    private boolean g() {
        List<Intent> listD = d();
        if (listD == null) {
            return false;
        }
        Iterator<Intent> it = listD.iterator();
        while (it.hasNext()) {
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.a, it.next());
                return true;
            } catch (Exception e2) {
                Log.d(e, "Failed to open app intent, falling back", e2);
            }
        }
        return false;
    }

    private boolean h() {
        com.facebook.ads.internal.w.e.g gVar = new com.facebook.ads.internal.w.e.g();
        try {
            com.facebook.ads.internal.w.e.g.a(gVar, this.a, c(), this.c);
            return true;
        } catch (Exception e2) {
            Log.d(e, "Failed to open market url: " + this.f.toString(), e2);
            String queryParameter = this.f.getQueryParameter("store_url_web_fallback");
            if (queryParameter != null && queryParameter.length() > 0) {
                com.facebook.ads.internal.w.e.g.a(gVar, this.a, Uri.parse(queryParameter), this.c);
            }
            return false;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.ads");
        FacebookAudienceNetworkCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static ComponentName safedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;");
        return p0 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.getComponent();
    }

    public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    static void safedk_f_clinit_fa3b5e9d38cd496dbb9f03e6912e50f4() {
        e = f.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.a.b
    @Nullable
    public a b() {
        a aVar = null;
        String str = "opened_deeplink";
        if (!g()) {
            try {
                str = h() ? "opened_store_url" : "opened_store_fallback_url";
            } catch (Exception e2) {
                Log.d(e, "Failed to open all options including fallback url, can't open anything");
                aVar = a.a;
            }
        }
        this.g.put(str, String.valueOf(true));
        return aVar;
    }

    protected Uri c() {
        String queryParameter = this.f.getQueryParameter("store_url");
        if (!TextUtils.isEmpty(queryParameter)) {
            return Uri.parse(queryParameter);
        }
        return Uri.parse(String.format(Locale.US, "market://details?id=%s", this.f.getQueryParameter(AppLovinEventParameters.IN_APP_PURCHASE_TRANSACTION_IDENTIFIER)));
    }

    protected List<Intent> d() {
        List<g> listF = f();
        ArrayList arrayList = new ArrayList();
        if (listF != null) {
            Iterator<g> it = listF.iterator();
            while (it.hasNext()) {
                Intent intentA = a(it.next());
                if (intentA != null) {
                    arrayList.add(intentA);
                }
            }
        }
        return arrayList;
    }

    @Override // com.facebook.ads.internal.a.h
    void e() {
        a aVarB = null;
        if (this.h) {
            this.g.put("opened_store_url", String.valueOf(true));
        } else {
            aVarB = b();
        }
        a(this.g, aVarB);
    }
}
