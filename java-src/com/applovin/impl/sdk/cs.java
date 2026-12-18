package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinLogger;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class cs {
    private final String a;
    private final String b;

    cs(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No classname specified");
        }
        this.a = str.toLowerCase(Locale.ENGLISH);
        this.b = str2;
    }

    static cs a(String str, AppLovinLogger appLovinLogger) {
        cs csVar = null;
        if (!gh.isValidString(str)) {
            return null;
        }
        if (!str.contains(":")) {
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            if (cr.a.containsKey(lowerCase)) {
                return new cs(lowerCase, (String) cr.a.get(lowerCase));
            }
            appLovinLogger.userError("MediationAdapterManager", "Unable to create config '" + str + "': unknown name");
            return null;
        }
        try {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf <= 0 || iIndexOf >= str.length() - 1) {
                appLovinLogger.userError("MediationAdapterManager", "Unable to parse config '" + str + "': malformed string");
            } else {
                csVar = new cs(str.substring(0, iIndexOf).toLowerCase(Locale.ENGLISH), str.substring(iIndexOf + 1, str.length()));
            }
            return csVar;
        } catch (Throwable th) {
            appLovinLogger.userError("MediationAdapterManager", "Unable to parse config '" + str + "'", th);
            return csVar;
        }
    }

    static String a(Collection<cs> collection) {
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<cs> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            sb.append(',');
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    static Collection<cs> b(String str, AppLovinLogger appLovinLogger) {
        if (appLovinLogger == null) {
            throw new IllegalArgumentException("No logger specified");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = ad.a(str).iterator();
        while (it.hasNext()) {
            cs csVarA = a(it.next(), appLovinLogger);
            if (csVarA != null) {
                arrayList.add(csVarA);
            }
        }
        return arrayList;
    }

    String a() {
        return this.b;
    }

    String b() {
        return this.a;
    }

    String c() {
        return this.a + ":" + this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        cs csVar = (cs) obj;
        if (this.a == null ? csVar.a != null : !this.a.equals(csVar.a)) {
            return false;
        }
        if (this.b != null) {
            return this.b.equals(csVar.b);
        }
        return csVar.b == null;
    }

    public int hashCode() {
        return ((this.a != null ? this.a.hashCode() : 0) * 31) + (this.b != null ? this.b.hashCode() : 0);
    }

    public String toString() {
        return "[Adapter Spec: " + c() + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
