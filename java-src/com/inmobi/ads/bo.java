package com.inmobi.ads;

import android.graphics.Point;
import android.support.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: VastBestFitCompanionFinder.java */
/* JADX INFO: loaded from: classes.dex */
public final class bo {
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    @Nullable
    static bp a(bb bbVar, ag agVar) {
        double d;
        double d2;
        bu buVarB = bbVar.b();
        Point point = agVar.c.a;
        List<bp> listE = buVarB.e();
        float f = com.inmobi.commons.core.utilities.b.c.a().c;
        double d3 = point.y / f;
        double d4 = point.x / f;
        double d5 = d4 / d3;
        double d6 = d4 * d3;
        double d7 = -1.0d;
        double d8 = 0.0d;
        bp bpVar = null;
        for (bp bpVar2 : listE) {
            int i = bpVar2.b;
            int i2 = bpVar2.a;
            if (d5 > ((double) i2) / ((double) i)) {
                d = d3;
                d2 = ((double) i2) * (d3 / ((double) i));
            } else {
                d = ((double) i) * (d4 / ((double) i2));
                d2 = d4;
            }
            if (i >= 0.33d * d && i2 >= 0.33d * d2) {
                double d9 = d2 * d;
                if (d9 > 0.5d * d6) {
                    if (d9 > d7) {
                        d8 = ((double) i) / d;
                        d7 = d9;
                        bpVar = bpVar2;
                    } else {
                        if (d9 == d7) {
                            float f2 = com.inmobi.commons.core.utilities.b.c.a().c;
                            double d10 = ((double) i) / d;
                            if ((d10 <= d8 || d8 >= f2) && (d8 <= f2 || d10 >= d8 || d10 <= f2)) {
                                bpVar2 = bpVar;
                            } else {
                                d8 = d10;
                            }
                        } else {
                            bpVar2 = bpVar;
                        }
                        bpVar = bpVar2;
                    }
                }
            }
        }
        return bpVar;
    }
}
