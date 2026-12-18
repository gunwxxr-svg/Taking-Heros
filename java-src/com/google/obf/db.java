package com.google.obf;

import android.net.Uri;
import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class db {
    public final Uri a;
    public final byte[] b;
    public final long c;
    public final long d;
    public final long e;
    public final String f;
    public final int g;

    public db(Uri uri, long j, long j2, String str) {
        this(uri, j, j, j2, str, 0);
    }

    public db(Uri uri, long j, long j2, long j3, String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    public db(Uri uri, byte[] bArr, long j, long j2, long j3, String str, int i) {
        dl.a(j >= 0);
        dl.a(j2 >= 0);
        dl.a(j3 > 0 || j3 == -1);
        this.a = uri;
        this.b = bArr;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = str;
        this.g = i;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = Arrays.toString(this.b);
        long j = this.c;
        long j2 = this.d;
        long j3 = this.e;
        String str = this.f;
        return new StringBuilder(String.valueOf(strValueOf).length() + 93 + String.valueOf(string).length() + String.valueOf(str).length()).append("DataSpec[").append(strValueOf).append(", ").append(string).append(", ").append(j).append(", ").append(j2).append(", ").append(j3).append(", ").append(str).append(", ").append(this.g).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
