package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final String a = "VastAdParser";
    private static final Pattern b = Pattern.compile("<Ad[\\s\\S]*?<\\/Ad>");
    private static final Pattern c = Pattern.compile("<Creative[\\s\\S]*?<\\/Creative>");
    private static final Pattern d = Pattern.compile("<ClickThrough>[\\s\\S]*?<\\/ClickThrough>");
    private static final Pattern e = Pattern.compile("<MediaFile[\\s\\S]*?<\\/MediaFile>");
    private static final String f = "<MediaFiles><MediaFile.*?>";
    private static final String g = "</MediaFile>";
    private static final String h = "[CDATA[";
    private static final String i = "]]";

    public static class a {
        String a;
        String b;

        a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    public static List<a> a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<String> listA = a(b, str);
            if (listA.size() == 0) {
                return null;
            }
            for (String str2 : listA) {
                Logger.d(a, "adXml= " + str2);
                for (String str3 : a(c, str2)) {
                    Logger.d(a, "creative = " + str3);
                    List<String> listA2 = a(d, str3);
                    List<String> listA3 = a(e, str3);
                    String strB = listA2.size() > 0 ? b(listA2.get(0)) : null;
                    String strB2 = listA3.size() > 0 ? b(listA3.get(0)) : null;
                    Logger.d(a, "VAST ad found clickURL = " + strB + " videoUrl = " + strB2);
                    arrayList.add(new a(strB, strB2));
                }
            }
        } catch (Throwable th) {
            new c().b(th);
            Logger.e(a, th.getMessage());
        }
        return arrayList;
    }

    private static List<String> a(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Logger.d(a, "getInnerXmlListForTag start");
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group();
            Logger.d(a, "getInnerXmlListForTag match: " + strGroup);
            arrayList.add(strGroup);
        }
        return arrayList;
    }

    private static String b(String str) {
        if (str != null) {
            int iIndexOf = str.indexOf(h);
            if (iIndexOf != -1) {
                return str.substring(iIndexOf + h.length(), str.indexOf(i, iIndexOf));
            }
            return str.replaceAll(f, "").replaceAll(g, "");
        }
        return str;
    }
}
