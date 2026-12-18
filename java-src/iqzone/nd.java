package iqzone;

import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: compiled from: DPUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class nd {
    public static int a(Resources r, int dp) {
        return (int) TypedValue.applyDimension(1, dp, r.getDisplayMetrics());
    }
}
