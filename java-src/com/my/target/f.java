package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import com.ironsource.sdk.constants.Constants;
import com.my.target.common.MyTargetPrivacy;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: AdServiceBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    @NonNull
    public abstract ae a(@NonNull b bVar, @NonNull Context context);

    @NonNull
    public static f e() {
        return new a();
    }

    /* JADX INFO: compiled from: AdServiceBuilder.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a extends f {

        @NonNull
        private static String A;

        static {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/f$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.my.target")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.my.target", "Lcom/my/target/f$a;-><clinit>()V");
                A = "https://ad.mail.ru/mobile/";
                startTimeStats.stopMeasure("Lcom/my/target/f$a;-><clinit>()V");
            }
        }

        protected a() {
        }

        @Override // com.my.target.f
        @NonNull
        public ae a(@NonNull b bVar, @NonNull Context context) {
            return ae.m(c(bVar, context));
        }

        @NonNull
        protected Map<String, String> b(@NonNull b bVar, @NonNull Context context) {
            HashMap map = new HashMap();
            map.put(i.Z, bVar.getFormat());
            map.put(i.ab, "5.1.0");
            if (MyTargetPrivacy.isConsentSpecified()) {
                map.put(i.ag, MyTargetPrivacy.isUserConsent() ? "1" : "0");
            }
            if (MyTargetPrivacy.isUserAgeRestricted()) {
                map.put(i.ah, "1");
            }
            if (bVar.isAutoLoadVideo()) {
                map.put(i.ae, "1");
            }
            int bannersCount = bVar.getBannersCount();
            if (bannersCount > 0) {
                map.put("count", Integer.toString(bannersCount));
            }
            if (MyTargetPrivacy.isConsentSpecified() && !MyTargetPrivacy.isUserConsent()) {
                return map;
            }
            bVar.getCustomParams().putDataTo(map);
            try {
                bn.aN().aP().g(bVar.isTrackingEnvironmentEnabled());
                bn.aN().aP().h(bVar.isTrackingLocationEnabled());
                bn.aN().collectData(context);
            } catch (Throwable th) {
                g.a("Error collecting data: " + th);
            }
            bn.aN().putDataTo(map);
            return map;
        }

        @NonNull
        private String c(@NonNull b bVar, @NonNull Context context) {
            Map<String, String> mapB = b(bVar, context);
            StringBuilder sb = new StringBuilder(A + bVar.getSlotId() + "/");
            boolean z = true;
            Iterator<Map.Entry<String, String>> it = mapB.entrySet().iterator();
            while (true) {
                boolean z2 = z;
                if (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String value = next.getValue();
                    if (value != null) {
                        String key = next.getKey();
                        try {
                            value = URLEncoder.encode(value, "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            g.a(e.getMessage());
                        }
                        if (z2) {
                            sb.append("?").append(key).append(Constants.RequestParameters.EQUAL).append(value);
                            z2 = false;
                        } else {
                            sb.append(Constants.RequestParameters.AMPERSAND).append(key).append(Constants.RequestParameters.EQUAL).append(value);
                        }
                    }
                    z = z2;
                } else {
                    return sb.toString();
                }
            }
        }
    }
}
