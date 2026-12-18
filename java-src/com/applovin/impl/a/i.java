package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private j a;
    private Uri b;
    private String c;

    private i() {
    }

    static i a(gj gjVar, i iVar, AppLovinSdk appLovinSdk) {
        i iVar2;
        if (gjVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (iVar != null) {
            iVar2 = iVar;
        } else {
            try {
                iVar2 = new i();
            } catch (Throwable th) {
                appLovinSdk.getLogger().e("VastNonVideoResource", "Error occurred while initializing", th);
                return null;
            }
        }
        if (iVar2.b != null || gh.isValidString(iVar2.c)) {
            return iVar2;
        }
        String strA = a(gjVar, "StaticResource");
        if (URLUtil.isValidUrl(strA)) {
            iVar2.b = Uri.parse(strA);
            iVar2.a = j.b;
            return iVar2;
        }
        String strA2 = a(gjVar, "IFrameResource");
        if (gh.isValidString(strA2)) {
            iVar2.a = j.c;
            if (URLUtil.isValidUrl(strA2)) {
                iVar2.b = Uri.parse(strA2);
                return iVar2;
            }
            iVar2.c = strA2;
            return iVar2;
        }
        String strA3 = a(gjVar, "HTMLResource");
        if (!gh.isValidString(strA3)) {
            return iVar2;
        }
        iVar2.a = j.d;
        if (URLUtil.isValidUrl(strA3)) {
            iVar2.b = Uri.parse(strA3);
            return iVar2;
        }
        iVar2.c = strA3;
        return iVar2;
    }

    private static String a(gj gjVar, String str) {
        gj gjVarB = gjVar.b(str);
        if (gjVarB != null) {
            return gjVarB.c();
        }
        return null;
    }

    public j a() {
        return this.a;
    }

    public void a(Uri uri) {
        this.b = uri;
    }

    public void a(String str) {
        this.c = str;
    }

    public Uri b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        boolean zEquals = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.a != iVar.a) {
            return false;
        }
        if (this.b != null) {
            if (!this.b.equals(iVar.b)) {
                return false;
            }
        } else if (iVar.b != null) {
            return false;
        }
        if (this.c != null) {
            zEquals = this.c.equals(iVar.c);
        } else if (iVar.c != null) {
            zEquals = false;
        }
        return zEquals;
    }

    public int hashCode() {
        return (((this.b != null ? this.b.hashCode() : 0) + ((this.a != null ? this.a.hashCode() : 0) * 31)) * 31) + (this.c != null ? this.c.hashCode() : 0);
    }

    public String toString() {
        return "VastNonVideoResource{type=" + this.a + ", resourceUri=" + this.b + ", resourceContents='" + this.c + "'}";
    }
}
