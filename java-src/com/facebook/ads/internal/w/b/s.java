package com.facebook.ads.internal.w.b;

import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class s {
    public static final String a(Throwable th) {
        if (th == null) {
            return null;
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriterPrintWriterCtor = FacebookAudienceNetworkFilesBridge.printWriterCtor(stringWriter);
        th.printStackTrace(printWriterPrintWriterCtor);
        printWriterPrintWriterCtor.close();
        return stringWriter.toString();
    }

    public static String a(List<String> list, String str) {
        StringBuilder sb = new StringBuilder("");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(str);
        }
        return sb.toString();
    }

    public static final String a(StackTraceElement[] stackTraceElementArr) {
        JSONArray jSONArray = new JSONArray();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }
}
