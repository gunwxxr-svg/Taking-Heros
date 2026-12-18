package com.mintegral.msdk.base.entity;

import com.facebook.ads.AudienceNetworkActivity;
import com.mintegral.msdk.base.utils.t;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PBInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public String a;
    public String b;
    public String c = "0";

    public static String a(String str, List<String> list, List<String> list2, List<String> list3, List<String> list4, boolean z) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("key=2000042");
            StringBuilder sb2 = new StringBuilder();
            String strB = com.mintegral.msdk.base.utils.l.b(list);
            String strB2 = com.mintegral.msdk.base.utils.l.b(list2);
            String strB3 = com.mintegral.msdk.base.utils.l.b(list3);
            String strB4 = com.mintegral.msdk.base.utils.l.b(list4);
            sb2.append("pid=" + str);
            sb2.append("&full=" + strB);
            sb2.append("&add=" + strB2);
            sb2.append("&dele=" + strB3);
            sb2.append("&detail=" + strB4);
            String str2 = "1";
            if (!z) {
                str2 = "0";
            }
            sb2.append("&first_time=" + str2);
            String strB5 = com.mintegral.msdk.base.utils.a.b(sb2.toString());
            com.mintegral.msdk.base.utils.h.b("PBInfo", "content:" + sb2.toString());
            sb.append("&content=" + URLEncoder.encode(strB5, AudienceNetworkActivity.WEBVIEW_ENCODING));
            String string = sb.toString();
            com.mintegral.msdk.base.utils.h.d("PBInfo", "pbSb report:" + string);
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x000d A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:4:0x0007, B:6:0x000d, B:7:0x0011, B:9:0x0017, B:11:0x0025), top: B:16:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:4:0x0007, B:6:0x000d, B:7:0x0011, B:9:0x0017, B:11:0x0025), top: B:16:0x0007 }] */
    public static List<String> a(List<j> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (j jVar : list) {
                if (t.b(jVar.a)) {
                    arrayList.add(jVar.a);
                }
            }
        } else {
            try {
                if (list.size() > 0) {
                    while (r2.hasNext()) {
                        if (t.b(jVar.a)) {
                            arrayList.add(jVar.a);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }
}
