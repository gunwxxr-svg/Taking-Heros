package com.my.target;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import com.mopub.common.Constants;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MyTargetCookieStore.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(9)
class bb implements CookieStore {

    @NonNull
    private static final String ej = "mytarget_httpcookie_prefs";

    @NonNull
    private static final String ek = "|";

    @NonNull
    private static final String el = "\\|";

    @NonNull
    private final SharedPreferences em;

    @NonNull
    private final Map<URI, Set<HttpCookie>> en = new HashMap();

    @NonNull
    private static URI a(@NonNull URI uri, @NonNull HttpCookie httpCookie) {
        if (httpCookie.getDomain() != null) {
            String domain = httpCookie.getDomain();
            try {
                uri = new URI(uri.getScheme() == null ? Constants.HTTP : uri.getScheme(), domain.charAt(0) == '.' ? domain.substring(1) : domain, httpCookie.getPath() == null ? "/" : httpCookie.getPath(), null);
                return uri;
            } catch (URISyntaxException e) {
                g.a(e.getMessage());
                return uri;
            }
        }
        return uri;
    }

    bb(@NonNull Context context) {
        this.em = context.getSharedPreferences(ej, 0);
        aq();
    }

    @Override // java.net.CookieStore
    public synchronized void add(URI uri, HttpCookie cookie) {
        URI uri2 = a(uri, cookie);
        Set<HttpCookie> hashSet = this.en.get(uri2);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.en.put(uri2, hashSet);
        }
        hashSet.remove(cookie);
        hashSet.add(cookie);
        b(uri2, cookie);
    }

    @Override // java.net.CookieStore
    @NonNull
    public synchronized List<HttpCookie> get(URI uri) {
        return a(uri);
    }

    @Override // java.net.CookieStore
    @NonNull
    public synchronized List<HttpCookie> getCookies() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<URI> it = this.en.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(a(it.next()));
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    @NonNull
    public synchronized List<URI> getURIs() {
        return new ArrayList(this.en.keySet());
    }

    @Override // java.net.CookieStore
    public synchronized boolean remove(URI uri, HttpCookie cookie) {
        boolean z;
        Set<HttpCookie> set = this.en.get(uri);
        z = set != null && set.remove(cookie);
        if (z) {
            c(uri, cookie);
        }
        return z;
    }

    @Override // java.net.CookieStore
    public synchronized boolean removeAll() {
        this.en.clear();
        ar();
        return true;
    }

    private void aq() {
        for (Map.Entry<String, ?> entry : this.em.getAll().entrySet()) {
            try {
                URI uri = new URI(entry.getKey().split(el, 2)[0]);
                HttpCookie httpCookieD = new bc().D((String) entry.getValue());
                Set<HttpCookie> hashSet = this.en.get(uri);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.en.put(uri, hashSet);
                }
                hashSet.add(httpCookieD);
            } catch (URISyntaxException e) {
                g.a(e.getMessage());
            }
        }
    }

    private void b(@NonNull URI uri, @NonNull HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.em.edit();
        editorEdit.putString(uri.toString() + ek + httpCookie.getName(), new bc().a(httpCookie));
        editorEdit.apply();
    }

    @NonNull
    private List<HttpCookie> a(@NonNull URI uri) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<URI, Set<HttpCookie>> entry : this.en.entrySet()) {
            URI key = entry.getKey();
            if (d(key.getHost(), uri.getHost()) && e(key.getPath(), uri.getPath())) {
                hashSet.addAll(entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) it.next();
            if (httpCookie.hasExpired()) {
                arrayList.add(httpCookie);
                it.remove();
            }
        }
        if (!arrayList.isEmpty()) {
            a(uri, arrayList);
        }
        return new ArrayList(hashSet);
    }

    private boolean d(@NonNull String str, @NonNull String str2) {
        return str2.equals(str) || str2.endsWith(new StringBuilder().append(".").append(str).toString());
    }

    private boolean e(@NonNull String str, @NonNull String str2) {
        return str2.equals(str) || (str2.startsWith(str) && str.charAt(str.length() + (-1)) == '/') || (str2.startsWith(str) && str2.substring(str.length()).charAt(0) == '/');
    }

    private void a(@NonNull URI uri, @NonNull List<HttpCookie> list) {
        SharedPreferences.Editor editorEdit = this.em.edit();
        Iterator<HttpCookie> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(uri.toString() + ek + it.next().getName());
        }
        editorEdit.apply();
    }

    private void c(@NonNull URI uri, @NonNull HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.em.edit();
        editorEdit.remove(uri.toString() + ek + httpCookie.getName());
        editorEdit.apply();
    }

    private void ar() {
        this.em.edit().clear().apply();
    }
}
