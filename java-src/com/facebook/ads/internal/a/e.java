package com.facebook.ads.internal.a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        d a();

        Collection<String> b();

        String getClientToken();
    }

    public static Collection<String> a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.optString(i));
        }
        return hashSet;
    }

    public static boolean a(Context context, a aVar, com.facebook.ads.internal.s.c cVar) {
        Collection<String> collectionB;
        boolean z;
        d dVarA = aVar.a();
        if (dVarA == null || dVarA == d.a || (collectionB = aVar.b()) == null || collectionB.isEmpty()) {
            return false;
        }
        Iterator<String> it = collectionB.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (a(context, it.next())) {
                z = true;
                break;
            }
        }
        if (z != (dVarA == d.b)) {
            return false;
        }
        String clientToken = aVar.getClientToken();
        if (TextUtils.isEmpty(clientToken)) {
            com.facebook.ads.internal.w.h.a.b(context, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.j, new Exception("Ad is invalidated without token."));
            return true;
        }
        cVar.b(clientToken, null);
        return true;
    }

    public static boolean a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        } catch (RuntimeException e2) {
            return false;
        }
    }
}
