package com.mintegral.msdk.base.entity;

import com.facebook.ads.AudienceNetworkActivity;
import com.mintegral.msdk.MIntegralConstans;
import java.net.URLEncoder;

/* JADX INFO: compiled from: DevDataEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static String a(int i, String str) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_APPLIST)) {
                return null;
            }
            stringBuffer.append("app_num=" + i);
            if (str == null) {
                str = "";
            }
            stringBuffer.append("&install_id=" + str);
            String strB = com.mintegral.msdk.base.utils.a.b(stringBuffer.toString());
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("key=2000032");
            stringBuffer2.append("&content=" + URLEncoder.encode(strB, AudienceNetworkActivity.WEBVIEW_ENCODING));
            String string = stringBuffer2.toString();
            com.mintegral.msdk.base.utils.h.d("DevDataEntity", "devDataStr:" + string);
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
