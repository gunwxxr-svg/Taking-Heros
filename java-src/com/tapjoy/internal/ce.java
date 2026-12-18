package com.tapjoy.internal;

import java.io.InputStream;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;
import mf.org.apache.xerces.xinclude.XIncludeHandler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ce extends cf {
    public abstract Object a(bs bsVar);

    @Override // com.tapjoy.internal.cf
    public final Map a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(XIncludeHandler.HTTP_ACCEPT, "application/json");
        return linkedHashMap;
    }

    @Override // com.tapjoy.internal.cf
    public final Object a(URI uri, InputStream inputStream) {
        bs bsVarA = bs.a(inputStream);
        bsVarA.a("BASE_URI", uri);
        int iR = 0;
        try {
            bsVarA.h();
            Object objA = null;
            String strM = null;
            while (bsVarA.j()) {
                String strL = bsVarA.l();
                if ("status".equals(strL)) {
                    iR = bsVarA.r();
                } else if ("message".equals(strL)) {
                    strM = bsVarA.m();
                } else if ("data".equals(strL)) {
                    objA = a(bsVarA);
                } else {
                    bsVarA.s();
                }
            }
            bsVarA.i();
            if (iR != 200) {
                throw new cg(iR, strM);
            }
            bsVarA.close();
            return objA;
        } catch (Throwable th) {
            bsVarA.close();
            throw th;
        }
    }
}
