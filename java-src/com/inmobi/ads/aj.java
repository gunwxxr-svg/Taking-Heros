package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeCtaAsset.java */
/* JADX INFO: loaded from: classes.dex */
public final class aj extends aw {

    /* JADX INFO: compiled from: NativeCtaAsset.java */
    /* JADX INFO: loaded from: classes5.dex */
    static class a extends aw.a {
        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, @NonNull String str3, @NonNull String str4, int i9, String str5, String[] strArr, @Nullable ax axVar) {
            super(i, i2, i3, i4, i5, i6, i7, i8, str, str2, str3, str4, axVar);
            this.l = i9;
            this.n = Integer.MAX_VALUE;
            this.m = str5.length() == 0 ? "#ff000000" : str5;
            int iMin = Math.min(strArr.length, 1);
            this.o = new String[iMin];
            System.arraycopy(strArr, 0, this.o, 0, iMin);
        }
    }

    public aj(String str, String str2, ah ahVar, String str3, int i, JSONObject jSONObject) {
        this(str, str2, ahVar, str3, new LinkedList(), i, jSONObject);
    }

    public aj(String str, String str2, ah ahVar, String str3, List<NativeTracker> list, int i, JSONObject jSONObject) {
        super(str, str2, "CTA", ahVar, str3);
        a(list);
        if (jSONObject != null) {
            this.i = i;
            this.f = jSONObject;
        }
    }
}
