package com.appnext.base.operations;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final String gQ = "com.appnext.base.operations.imp";
    private static volatile d gR;
    private List<a> gS = new ArrayList();

    public static d bG() {
        if (gR == null) {
            synchronized (d.class) {
                if (gR == null) {
                    gR = new d();
                }
            }
        }
        return gR;
    }

    private d() {
    }

    public void a(String str, com.appnext.base.a.b.c cVar, Bundle bundle) {
        if (cVar != null) {
            try {
                Object objNewInstance = Class.forName(getOperationClassName(str)).getConstructor(com.appnext.base.a.b.c.class, Bundle.class).newInstance(cVar, bundle);
                if (objNewInstance instanceof a) {
                    a aVar = (a) objNewInstance;
                    synchronized (this) {
                        this.gS.add(aVar);
                    }
                    aVar.bB();
                }
            } catch (ClassNotFoundException e) {
            } catch (Throwable th) {
                com.appnext.base.b.a(th);
            }
        }
    }

    public void a(a aVar) {
        if (aVar != null) {
            aVar.bC();
            synchronized (this) {
                this.gS.remove(aVar);
            }
        }
    }

    public void bH() {
        synchronized (this) {
            Iterator<a> it = this.gS.iterator();
            while (it.hasNext()) {
                it.next().bC();
            }
            this.gS.clear();
        }
    }

    public static String getOperationClassName(String str) {
        return "com.appnext.base.operations.imp." + str;
    }
}
