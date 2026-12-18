package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinSdk;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class r {
    private Uri a;
    private Uri b;
    private s c;
    private String d;
    private int e;
    private int f;
    private int g;

    private r() {
    }

    public static r a(gj gjVar, AppLovinSdk appLovinSdk) {
        if (gjVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strC = gjVar.c();
            if (!URLUtil.isValidUrl(strC)) {
                appLovinSdk.getLogger().e("VastVideoFile", "Unable to create video file. Could not find URL.");
                return null;
            }
            Uri uri = Uri.parse(strC);
            r rVar = new r();
            rVar.a = uri;
            rVar.b = uri;
            rVar.g = gh.e(gjVar.b().get("bitrate"));
            rVar.c = a(gjVar.b().get("delivery"));
            rVar.f = gh.e(gjVar.b().get("height"));
            rVar.e = gh.e(gjVar.b().get("width"));
            rVar.d = gjVar.b().get("type").toLowerCase(Locale.ENGLISH);
            return rVar;
        } catch (Throwable th) {
            appLovinSdk.getLogger().e("VastVideoFile", "Error occurred while initializing", th);
        }
    }

    private static s a(String str) {
        if (gh.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return s.a;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return s.b;
            }
        }
        return s.a;
    }

    public Uri a() {
        return this.a;
    }

    public void a(Uri uri) {
        this.b = uri;
    }

    public Uri b() {
        return this.b;
    }

    public boolean c() {
        return this.c == s.b;
    }

    public String d() {
        return this.d;
    }

    public int e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        boolean zEquals = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.e != rVar.e || this.f != rVar.f || this.g != rVar.g) {
            return false;
        }
        if (this.a != null) {
            if (!this.a.equals(rVar.a)) {
                return false;
            }
        } else if (rVar.a != null) {
            return false;
        }
        if (this.b != null) {
            if (!this.b.equals(rVar.b)) {
                return false;
            }
        } else if (rVar.b != null) {
            return false;
        }
        if (this.c != rVar.c) {
            return false;
        }
        if (this.d != null) {
            zEquals = this.d.equals(rVar.d);
        } else if (rVar.d != null) {
            zEquals = false;
        }
        return zEquals;
    }

    public int hashCode() {
        return (((((((((this.c != null ? this.c.hashCode() : 0) + (((this.b != null ? this.b.hashCode() : 0) + ((this.a != null ? this.a.hashCode() : 0) * 31)) * 31)) * 31) + (this.d != null ? this.d.hashCode() : 0)) * 31) + this.e) * 31) + this.f) * 31) + this.g;
    }

    public String toString() {
        return "VastVideoFile{sourceVideoUri=" + this.a + ", videoUri=" + this.b + ", deliveryType=" + this.c + ", fileType='" + this.d + "', width=" + this.e + ", height=" + this.f + ", bitrate=" + this.g + '}';
    }
}
