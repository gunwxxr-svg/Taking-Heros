package com.google.android.gms.tagmanager;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzay {
    final byte[] zzbbi;
    final String zzoj;

    zzay(String str, byte[] bArr) {
        this.zzoj = str;
        this.zzbbi = bArr;
    }

    public final String toString() {
        String str = this.zzoj;
        return new StringBuilder(String.valueOf(str).length() + 54).append("KeyAndSerialized: key = ").append(str).append(" serialized hash = ").append(Arrays.hashCode(this.zzbbi)).toString();
    }
}
