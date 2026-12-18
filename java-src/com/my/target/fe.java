package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAppwallAdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fe extends d<fg> {
    @Override // com.my.target.d
    @Nullable
    public final /* synthetic */ ak a(@NonNull String str, @NonNull ae aeVar, @Nullable ak akVar, @NonNull b bVar, @NonNull Context context) {
        boolean z;
        fg fgVar;
        JSONArray jSONArrayOptJSONArray;
        fg fgVarA = (fg) akVar;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA != null) {
            JSONArray jSONArrayNames = jSONObjectA.names();
            com.my.target.core.parsers.i iVarA = com.my.target.core.parsers.i.a(aeVar, bVar, context);
            int i = 0;
            while (true) {
                if (i >= jSONArrayNames.length()) {
                    z = false;
                    fgVar = fgVarA;
                    break;
                }
                String strOptString = jSONArrayNames.optString(i);
                if (b.a.l.equals(strOptString) || b.a.p.equals(strOptString) || b.a.q.equals(strOptString) || b.a.o.equals(strOptString)) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(strOptString);
                    if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners")) == null || jSONArrayOptJSONArray.length() <= 0) {
                        fgVarA = null;
                    } else {
                        fgVarA = fg.a(strOptString);
                        iVarA.a(jSONObjectOptJSONObject, fgVarA);
                        com.my.target.core.parsers.h hVarA = com.my.target.core.parsers.h.a(fgVarA, aeVar, bVar, context);
                        int i2 = 0;
                        while (true) {
                            int i3 = i2;
                            if (i3 >= jSONArrayOptJSONArray.length()) {
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                            if (jSONObjectOptJSONObject2 != null) {
                                com.my.target.core.models.banners.i iVarNewBanner = com.my.target.core.models.banners.i.newBanner();
                                hVarA.a(jSONObjectOptJSONObject2, iVarNewBanner);
                                String bundleId = iVarNewBanner.getBundleId();
                                if (!TextUtils.isEmpty(bundleId)) {
                                    PackageManager packageManager = context.getPackageManager();
                                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(bundleId);
                                    iVarNewBanner.setAppInstalled((launchIntentForPackage == null || packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty()) ? false : true);
                                }
                                fgVarA.a(iVarNewBanner);
                            }
                            i2 = i3 + 1;
                        }
                    }
                    if (fgVarA != null && !fgVarA.R().isEmpty()) {
                        z = true;
                        fgVar = fgVarA;
                        break;
                    }
                }
                i++;
            }
            if (z) {
                fgVar.d(aeVar.C());
                fgVar.setRawData(jSONObjectA);
                return fgVar;
            }
        }
        return null;
    }

    @NonNull
    public static d<fg> newParser() {
        return new fe();
    }

    private fe() {
    }
}
