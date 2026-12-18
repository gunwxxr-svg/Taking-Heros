package com.appnext.core;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String placementID;
    private int state = 0;
    private Long kC = 0L;
    private ArrayList<?> aL = null;
    private ArrayList<c.a> kD = new ArrayList<>();

    public void a(c.a aVar) {
        if (aVar != null) {
            this.kD.add(aVar);
        }
    }

    public void a(a aVar) {
        if (aVar != null && aVar.kD != null) {
            this.kD.addAll(aVar.kD);
        }
    }

    public void b(c.a aVar) {
        if (aVar != null) {
            this.kD.remove(aVar);
        }
    }

    public Long cP() {
        return this.kC;
    }

    public ArrayList<?> cQ() {
        if (this.aL == null) {
            return null;
        }
        ArrayList<?> arrayList = new ArrayList<>();
        Iterator<?> it = this.aL.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public void setPlacementID(String str) {
        this.placementID = str;
    }

    public int getState() {
        return this.state;
    }

    public String getPlacementID() {
        return this.placementID;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void a(Long l) {
        this.kC = l;
    }

    public void h(ArrayList<?> arrayList) {
        a(arrayList, true);
    }

    public void a(ArrayList<?> arrayList, boolean z) {
        this.aL = arrayList;
        if (z) {
            a(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public synchronized void i(final ArrayList<?> arrayList) {
        new Handler().post(new Runnable() { // from class: com.appnext.core.a.1
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<c.a> arrayList2 = new ArrayList();
                arrayList2.addAll(a.this.kD);
                for (c.a aVar : arrayList2) {
                    if (aVar != null) {
                        aVar.a(arrayList);
                    }
                }
                a.this.kD.clear();
            }
        });
    }

    public synchronized void aH(final String str) {
        new Handler().post(new Runnable() { // from class: com.appnext.core.a.2
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<c.a> arrayList = new ArrayList();
                arrayList.addAll(a.this.kD);
                for (c.a aVar : arrayList) {
                    if (aVar != null) {
                        aVar.error(str);
                    }
                }
                a.this.kD.clear();
            }
        });
    }
}
