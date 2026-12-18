package com.my.target;

import android.support.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: AdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ak {

    @NonNull
    private final ArrayList<aq> bP = new ArrayList<>();

    @NonNull
    protected af clickArea = af.cd;

    @NonNull
    private String advertisingLabel = "";

    public abstract int getBannersCount();

    public void setAdvertisingLabel(@NonNull String advertisingLabel) {
        this.advertisingLabel = advertisingLabel;
    }

    @NonNull
    public String getAdvertisingLabel() {
        return this.advertisingLabel;
    }

    public void setClickArea(@NonNull af clickArea) {
        this.clickArea = clickArea;
    }

    @NonNull
    public af getClickArea() {
        return this.clickArea;
    }

    public void e(@NonNull ArrayList<aq> arrayList) {
        this.bP.addAll(arrayList);
    }

    @NonNull
    public ArrayList<aq> F() {
        return new ArrayList<>(this.bP);
    }

    @NonNull
    public ArrayList<aq> p(@NonNull String str) {
        ArrayList<aq> arrayList = new ArrayList<>();
        for (aq aqVar : this.bP) {
            if (str.equals(aqVar.getType())) {
                arrayList.add(aqVar);
            }
        }
        return arrayList;
    }
}
