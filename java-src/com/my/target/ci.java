package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MediaUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class ci {
    @NonNull
    public static float[] a(float f, @NonNull float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = (f / 100.0f) * fArr[i];
        }
        return fArr2;
    }

    @NonNull
    public static <T extends ag> float[] a(@NonNull al<T> alVar, @Nullable float[] fArr, float f) {
        float point;
        float f2;
        float point2;
        float fRound;
        HashSet hashSet = new HashSet();
        if (fArr != null && fArr.length > 0) {
            Arrays.sort(fArr);
        }
        List<aj<T>> listR = alVar.R();
        int i = 0;
        for (aj<T> ajVar : listR) {
            if (fArr == null) {
                if (ajVar.getPointP() > 0.0f) {
                    point2 = (ajVar.getPointP() / 100.0f) * f;
                } else if (ajVar.getPoint() >= 0.0f && ajVar.getPoint() <= f) {
                    point2 = ajVar.getPoint();
                } else {
                    point2 = f / 2.0f;
                }
                fRound = Math.round(point2 * 10.0f) / 10.0f;
                ajVar.setPoint(fRound);
            } else if (i < fArr.length) {
                fRound = fArr[i];
                if (!ajVar.getType().equals("statistics")) {
                    i++;
                }
                if (fRound > f) {
                    g.a("Cannot set midroll position " + fRound + ": out of duration");
                    ajVar.setPoint(-1.0f);
                } else {
                    ajVar.setPoint(fRound);
                }
            } else {
                ajVar.setPoint(-1.0f);
            }
            hashSet.add(Float.valueOf(fRound));
            i = i;
        }
        if (fArr == null || fArr.length > listR.size()) {
            for (ae aeVar : alVar.S()) {
                if (fArr != null) {
                    if (i < fArr.length) {
                        int i2 = i + 1;
                        float f3 = fArr[i];
                        if (f3 > f) {
                            g.a("Cannot set midroll position " + f3 + ": out of duration");
                            aeVar.setPoint(-1.0f);
                            i = i2;
                        } else {
                            aeVar.setPoint(f3);
                            f2 = f3;
                            i = i2;
                        }
                    } else {
                        aeVar.setPoint(-1.0f);
                    }
                } else {
                    if (aeVar.getPointP() >= 0.0f) {
                        point = (aeVar.getPointP() / 100.0f) * f;
                    } else if (aeVar.getPoint() >= 0.0f && aeVar.getPoint() <= f) {
                        point = aeVar.getPoint();
                    } else {
                        point = f / 2.0f;
                    }
                    float fRound2 = Math.round(point * 10.0f) / 10.0f;
                    aeVar.setPoint(fRound2);
                    f2 = fRound2;
                }
                hashSet.add(Float.valueOf(f2));
            }
        }
        float[] fArr2 = new float[hashSet.size()];
        Iterator it = hashSet.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            fArr2[i3] = ((Float) it.next()).floatValue();
            i3++;
        }
        Arrays.sort(fArr2);
        return fArr2;
    }
}
