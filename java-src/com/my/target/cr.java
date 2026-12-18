package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import com.my.target.common.MyTargetPrivacy;
import java.util.Map;

/* JADX INFO: compiled from: NativeAdServiceBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cr extends f.a {
    @NonNull
    public static cr f() {
        return new cr();
    }

    private cr() {
    }

    @Override // com.my.target.f.a
    @NonNull
    protected final Map<String, String> b(@NonNull b adConfig, @NonNull Context context) {
        Map<String, String> mapB = super.b(adConfig, context);
        if (MyTargetPrivacy.isConsentSpecified() && !MyTargetPrivacy.isUserConsent()) {
            return mapB;
        }
        Map<String, String> mapSnapshot = cs.u().snapshot();
        if (mapSnapshot != null && mapSnapshot.size() > 0) {
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            for (String str : mapSnapshot.keySet()) {
                if (z) {
                    sb.append(",");
                } else {
                    z = true;
                }
                sb.append(str);
            }
            String string = sb.toString();
            mapB.put(i.ac, string);
            g.a("Exclude list: ".concat(String.valueOf(string)));
        }
        return mapB;
    }
}
