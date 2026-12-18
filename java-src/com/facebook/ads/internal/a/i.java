package com.facebook.ads.internal.a;

import android.content.Context;
import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i extends h {
    private final Uri e;
    private Map<String, String> f;

    i(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri, Map<String, String> map) {
        super(context, cVar, str, null);
        this.e = uri;
        this.f = map;
    }

    public void a(Map<String, String> map) {
        this.f.putAll(map);
    }

    public Uri c() {
        return Uri.parse(this.e.getQueryParameter("link"));
    }

    @Override // com.facebook.ads.internal.a.h
    void e() {
        a(this.f, null);
    }
}
