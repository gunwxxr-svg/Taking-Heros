package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: compiled from: AdService.java */
/* JADX INFO: loaded from: classes4.dex */
public class ae {

    @Nullable
    private ArrayList<aq> bO;

    @Nullable
    private ArrayList<aq> bP;

    @Nullable
    private ae bQ;

    @Nullable
    private String bR;

    @Nullable
    private ArrayList<ap> bS;
    private int bT;
    private boolean bV;
    private boolean bW;
    private boolean bX;

    @Nullable
    private Boolean bY;

    @Nullable
    private Boolean bZ;

    @Nullable
    private Boolean ca;

    @Nullable
    private Boolean cb;

    @Nullable
    private Boolean cc;

    @Nullable
    private ArrayList<ai> companionBanners;

    @Nullable
    private String ctaText;

    @NonNull
    private final String url;

    @NonNull
    private final ArrayList<ae> bM = new ArrayList<>();

    @NonNull
    private final ArrayList<aq> bN = new ArrayList<>();
    private int id = -1;
    private int position = -1;
    private int bU = -1;
    private float point = -1.0f;
    private float pointP = -1.0f;
    private float allowCloseDelay = -1.0f;

    public static ae m(@NonNull String str) {
        return new ae(str);
    }

    private ae(@NonNull String str) {
        this.url = str;
    }

    public boolean y() {
        return this.bW;
    }

    public void c(boolean z) {
        this.bW = z;
    }

    public int z() {
        return this.bU;
    }

    public boolean A() {
        return this.bX;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void a(@Nullable ae aeVar) {
        this.bQ = aeVar;
        if (aeVar != null) {
            aeVar.b(this.position);
        }
    }

    @Nullable
    public ae B() {
        return this.bQ;
    }

    public boolean C() {
        return this.bV;
    }

    public void d(boolean z) {
        this.bV = z;
    }

    @NonNull
    public String getUrl() {
        return this.url;
    }

    @NonNull
    public ArrayList<ae> D() {
        return this.bM;
    }

    public void a(aq aqVar) {
        this.bN.add(aqVar);
    }

    @NonNull
    public ArrayList<aq> n(@NonNull String str) {
        ArrayList<aq> arrayList = new ArrayList<>();
        for (aq aqVar : this.bN) {
            if (str.equals(aqVar.getType())) {
                arrayList.add(aqVar);
            }
        }
        return arrayList;
    }

    @Nullable
    public ArrayList<aq> E() {
        if (this.bO != null) {
            return new ArrayList<>(this.bO);
        }
        return null;
    }

    @Nullable
    public ArrayList<aq> F() {
        if (this.bP != null) {
            return new ArrayList<>(this.bP);
        }
        return null;
    }

    @Nullable
    public ArrayList<ai> getCompanionBanners() {
        return this.companionBanners;
    }

    public void b(@Nullable ArrayList<ai> arrayList) {
        this.companionBanners = arrayList;
    }

    public void c(@Nullable ArrayList<aq> arrayList) {
        this.bO = arrayList;
    }

    public void d(@Nullable ArrayList<aq> arrayList) {
        this.bP = arrayList;
    }

    public int G() {
        return this.bT;
    }

    public void a(int i) {
        this.bT = i;
    }

    public float getPoint() {
        return this.point;
    }

    public void setPoint(float point) {
        this.point = point;
    }

    public float getPointP() {
        return this.pointP;
    }

    public void setPointP(float pointP) {
        this.pointP = pointP;
    }

    public int getPosition() {
        return this.position;
    }

    public void b(int i) {
        this.position = i;
        if (this.bQ != null) {
            this.bQ.b(i);
        }
    }

    @Nullable
    public String H() {
        return this.bR;
    }

    public void o(@Nullable String str) {
        this.bR = str;
    }

    public void c(int i) {
        this.bU = i;
    }

    public void e(boolean z) {
        this.bX = z;
    }

    public void b(@NonNull ae aeVar) {
        this.bM.add(aeVar);
    }

    public void e(@Nullable ArrayList<aq> arrayList) {
        if (this.bP == null) {
            this.bP = arrayList;
        } else if (arrayList != null) {
            this.bP.addAll(arrayList);
        }
    }

    public void f(@Nullable ArrayList<aq> arrayList) {
        if (this.bO == null) {
            this.bO = arrayList;
        } else if (arrayList != null) {
            this.bO.addAll(arrayList);
        }
    }

    public void g(@Nullable ArrayList<ap> arrayList) {
        this.bS = arrayList;
    }

    @Nullable
    public ArrayList<ap> I() {
        return this.bS;
    }

    @Nullable
    public String getCtaText() {
        return this.ctaText;
    }

    public void setCtaText(@Nullable String ctaText) {
        this.ctaText = ctaText;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public void setAllowCloseDelay(float allowCloseDelay) {
        this.allowCloseDelay = allowCloseDelay;
    }

    @Nullable
    public Boolean J() {
        return this.bY;
    }

    public void a(@Nullable Boolean bool) {
        this.bY = bool;
    }

    @Nullable
    public Boolean K() {
        return this.bZ;
    }

    public void b(@Nullable Boolean bool) {
        this.bZ = bool;
    }

    @Nullable
    public Boolean L() {
        return this.ca;
    }

    public void c(@Nullable Boolean bool) {
        this.ca = bool;
    }

    @Nullable
    public Boolean M() {
        return this.cb;
    }

    public void d(@Nullable Boolean bool) {
        this.cb = bool;
    }

    @Nullable
    public Boolean N() {
        return this.cc;
    }

    public void e(@Nullable Boolean bool) {
        this.cc = bool;
    }
}
