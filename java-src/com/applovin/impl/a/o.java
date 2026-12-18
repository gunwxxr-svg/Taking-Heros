package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.ad;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinSdk;
import com.my.target.bj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    private List<r> a;
    private List<String> b;
    private int c;
    private Uri d;
    private final Set<l> e;
    private final Map<String, Set<l>> f;

    private o() {
        this.a = Collections.EMPTY_LIST;
        this.b = Collections.EMPTY_LIST;
        this.e = new HashSet();
        this.f = new HashMap();
    }

    private o(g gVar) {
        this.a = Collections.EMPTY_LIST;
        this.b = Collections.EMPTY_LIST;
        this.e = new HashSet();
        this.f = new HashMap();
        this.b = gVar.h();
    }

    private static int a(String str, AppLovinSdk appLovinSdk) {
        try {
            List<String> listA = ad.a(str, ":");
            if (listA.size() == 3) {
                return (int) (((long) gh.e(listA.get(2))) + TimeUnit.HOURS.toSeconds(gh.e(listA.get(0))) + TimeUnit.MINUTES.toSeconds(gh.e(listA.get(1))));
            }
        } catch (Throwable th) {
            appLovinSdk.getLogger().e("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
        }
        return 0;
    }

    public static o a(gj gjVar, o oVar, g gVar, AppLovinSdk appLovinSdk) {
        o oVar2;
        gj gjVarB;
        List<r> listA;
        gj gjVarB2;
        int iA;
        if (gjVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (gVar == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (oVar != null) {
            oVar2 = oVar;
        } else {
            try {
                oVar2 = new o(gVar);
            } catch (Throwable th) {
                appLovinSdk.getLogger().e("VastVideoCreative", "Error occurred while initializing", th);
                return null;
            }
        }
        if (oVar2.c == 0 && (gjVarB2 = gjVar.b(bj.fN)) != null && (iA = a(gjVarB2.c(), appLovinSdk)) > 0) {
            oVar2.c = iA;
        }
        gj gjVarB3 = gjVar.b(bj.fQ);
        if (gjVarB3 != null && (listA = a(gjVarB3, appLovinSdk)) != null && listA.size() > 0) {
            if (oVar2.a != null) {
                listA.addAll(oVar2.a);
            }
            oVar2.a = listA;
        }
        gj gjVarB4 = gjVar.b(bj.fS);
        if (gjVarB4 != null) {
            if (oVar2.d == null && (gjVarB = gjVarB4.b(bj.fT)) != null) {
                String strC = gjVarB.c();
                if (gh.isValidString(strC)) {
                    oVar2.d = Uri.parse(strC);
                }
            }
            n.a(gjVarB4.a(bj.fU), oVar2.e, gVar, appLovinSdk);
        }
        n.a(gjVar, oVar2.f, gVar, appLovinSdk);
        return oVar2;
    }

    private static List<r> a(gj gjVar, AppLovinSdk appLovinSdk) {
        List<gj> listA = gjVar.a(bj.fR);
        ArrayList arrayList = new ArrayList(listA.size());
        ei eiVar = new ei(appLovinSdk);
        List<String> listA2 = ad.a(eiVar.aa());
        List<String> listA3 = ad.a(eiVar.ab());
        Iterator<gj> it = listA.iterator();
        while (it.hasNext()) {
            r rVarA = r.a(it.next(), appLovinSdk);
            if (rVarA != null) {
                try {
                    String strD = rVarA.d();
                    if (!gh.isValidString(strD) || listA2.contains(strD)) {
                        if (eiVar.ac()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(rVarA.b().toString());
                            if (gh.isValidString(fileExtensionFromUrl) && !listA3.contains(fileExtensionFromUrl)) {
                                arrayList.add(rVarA);
                            }
                        }
                        appLovinSdk.getLogger().w("VastVideoCreative", "Video file not supported: " + rVarA);
                    } else {
                        arrayList.add(rVarA);
                    }
                } catch (Throwable th) {
                    appLovinSdk.getLogger().e("VastVideoCreative", "Failed to validate vidoe file: " + rVarA, th);
                }
            }
        }
        return arrayList;
    }

    public r a(q qVar) {
        if (this.a == null || this.a.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        for (String str : this.b) {
            for (r rVar : this.a) {
                String strD = rVar.d();
                if (gh.isValidString(strD) && str.equalsIgnoreCase(strD)) {
                    arrayList.add(rVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        List<r> list = !arrayList.isEmpty() ? arrayList : this.a;
        Collections.sort(list, new p(this));
        if (qVar == q.b) {
            return list.get(0);
        }
        return qVar == q.c ? list.get(list.size() / 2) : list.get(list.size() - 1);
    }

    public List<r> a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public Uri c() {
        return this.d;
    }

    public Set<l> d() {
        return this.e;
    }

    public Map<String, Set<l>> e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        boolean zEquals = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.c != oVar.c) {
            return false;
        }
        if (this.a != null) {
            if (!this.a.equals(oVar.a)) {
                return false;
            }
        } else if (oVar.a != null) {
            return false;
        }
        if (this.d != null) {
            if (!this.d.equals(oVar.d)) {
                return false;
            }
        } else if (oVar.d != null) {
            return false;
        }
        if (this.e != null) {
            if (!this.e.equals(oVar.e)) {
                return false;
            }
        } else if (oVar.e != null) {
            return false;
        }
        if (this.f != null) {
            zEquals = this.f.equals(oVar.f);
        } else if (oVar.f != null) {
            zEquals = false;
        }
        return zEquals;
    }

    public int hashCode() {
        return (((this.e != null ? this.e.hashCode() : 0) + (((this.d != null ? this.d.hashCode() : 0) + ((((this.a != null ? this.a.hashCode() : 0) * 31) + this.c) * 31)) * 31)) * 31) + (this.f != null ? this.f.hashCode() : 0);
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.a + ", durationSeconds=" + this.c + ", destinationUri=" + this.d + ", clickTrackers=" + this.e + ", eventTrackers=" + this.f + '}';
    }
}
