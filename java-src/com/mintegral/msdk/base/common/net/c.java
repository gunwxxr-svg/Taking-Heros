package com.mintegral.msdk.base.common.net;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: CommonBaseHttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    private String a;
    protected Context b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private int g;
    private int h;

    protected abstract void a(d<?> dVar);

    protected abstract void a(f fVar);

    public c(Context context) {
        this(context, 0);
    }

    public c(Context context, int i) {
        this.c = 15000;
        this.d = 0;
        this.e = 1000;
        this.f = true;
        this.g = 0;
        this.h = -1;
        this.b = context;
        this.d = i;
    }

    public final com.mintegral.msdk.base.common.e.a a(String str, l lVar, d<?> dVar) {
        if (TextUtils.isEmpty(str)) {
            com.mintegral.msdk.base.utils.h.d("BaseHttpRequest", "http get request url cannot be empty");
            return new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.base.common.net.c.1
                @Override // com.mintegral.msdk.base.common.e.a
                public final void a() {
                }

                @Override // com.mintegral.msdk.base.common.e.a
                public final void b() {
                }
            };
        }
        if (dVar == null) {
            throw new UnsupportedOperationException("IResponseHandle cannot be null");
        }
        this.a = str;
        Map<String, String> map = new HashMap<>();
        if (lVar == null) {
            lVar = new l();
        }
        a(lVar);
        try {
            com.mintegral.msdk.base.common.net.a.d.c(lVar);
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", e.getMessage());
        }
        String strReplace = str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "%20");
        if (lVar != null) {
            String strTrim = lVar.b().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                if (!strReplace.endsWith("?") && !strReplace.endsWith(Constants.RequestParameters.AMPERSAND)) {
                    strReplace = strReplace + (strReplace.contains("?") ? Constants.RequestParameters.AMPERSAND : "?");
                }
                strReplace = strReplace + strTrim;
            }
        }
        HttpGet httpGet = new HttpGet(strReplace);
        if (lVar != null) {
            try {
                httpGet.setHeader("Charset", lVar.a());
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.d("BaseHttpRequest", "setHeader failed");
            }
        }
        String str2 = "bytes=" + this.g + "-";
        if (this.h > 0) {
            str2 = str2 + this.h;
        }
        if (this.g != 0 || this.h != -1) {
            httpGet.setHeader("Range", str2);
        }
        com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request url: " + str);
        if (map.size() > 0) {
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request headers: " + map.toString());
        }
        if (lVar != null) {
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request params: " + lVar.toString());
        }
        com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request method: GET");
        f fVarA = a(httpGet, map, dVar);
        a(dVar);
        a(fVarA);
        return fVarA;
    }

    public final com.mintegral.msdk.base.common.e.a b(String str, l lVar, d<?> dVar) {
        return c(str, lVar, dVar);
    }

    private com.mintegral.msdk.base.common.e.a c(String str, l lVar, d<?> dVar) {
        if (TextUtils.isEmpty(str)) {
            com.mintegral.msdk.base.utils.h.c("BaseHttpRequest", "http post request url cannot be empty");
            return new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.base.common.net.c.2
                @Override // com.mintegral.msdk.base.common.e.a
                public final void a() {
                }

                @Override // com.mintegral.msdk.base.common.e.a
                public final void b() {
                }
            };
        }
        if (dVar == null) {
            throw new UnsupportedOperationException("IResponseHandle cannot be null");
        }
        this.a = str;
        Map<String, String> map = new HashMap<>();
        if (lVar == null) {
            lVar = new l();
        }
        a(lVar);
        try {
            com.mintegral.msdk.base.common.net.a.d.c(lVar);
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", e.getMessage());
        }
        try {
            HttpPost httpPost = new HttpPost(str);
            if (lVar != null) {
                HttpEntity httpEntityA = lVar.a(dVar);
                httpPost.setHeader(httpEntityA.getContentType());
                httpPost.setHeader("Charset", lVar.a());
                httpPost.setEntity(httpEntityA);
            }
            String str2 = "bytes=" + this.g + "-";
            if (this.h > 0) {
                str2 = str2 + this.h;
            }
            httpPost.setHeader("Range", str2);
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request url: " + str);
            if (map.size() > 0) {
                com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request headers: " + map.toString());
            }
            if (lVar != null) {
                com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request params: " + lVar.toString());
            }
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "request method: POST");
            f fVarA = a(httpPost, map, dVar);
            a(dVar);
            a(fVarA);
            return fVarA;
        } catch (IOException e2) {
            com.mintegral.msdk.base.utils.h.c("BaseHttpRequest", "write params an error occurred", e2);
            return new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.base.common.net.c.3
                @Override // com.mintegral.msdk.base.common.e.a
                public final void a() {
                }

                @Override // com.mintegral.msdk.base.common.e.a
                public final void b() {
                }
            };
        }
    }

    public final void c() {
        this.c = 30000;
    }

    protected void a(l lVar) {
        if (lVar != null) {
            String strA = Aa.a();
            if (strA == null) {
                strA = "";
            }
            lVar.a("channel", strA);
            com.mintegral.msdk.base.utils.h.a("BaseHttpRequest", "excute addExtraParams , url:" + this.a);
            if (!TextUtils.isEmpty(this.a) && this.a.contains("setting")) {
                String strB = Aa.b();
                if (!TextUtils.isEmpty(strB)) {
                    lVar.a("keyword", strB);
                    return;
                }
                return;
            }
            return;
        }
        com.mintegral.msdk.base.utils.h.d("BaseHttpRequest", "addExtraParams error, params is null,frame work error");
    }

    private f a(HttpRequestBase httpRequestBase, Map<String, String> map, g gVar) {
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.equals(entry.getKey(), "Content-Type") && !TextUtils.equals(entry.getKey(), "Charset")) {
                    httpRequestBase.setHeader(entry.getKey(), entry.getValue());
                }
            }
        }
        return new f(this.b, httpRequestBase, gVar, this.c, this.d, this.e, this.f);
    }
}
