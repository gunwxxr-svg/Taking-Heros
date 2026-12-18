package com.google.obf;

import android.util.Base64;

/* JADX INFO: renamed from: com.google.obf.if, reason: invalid class name */
/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
class Cif implements in {
    Cif() {
    }

    @Override // com.google.obf.in
    public String a(byte[] bArr, boolean z) {
        return Base64.encodeToString(bArr, z ? 11 : 2);
    }

    @Override // com.google.obf.in
    public byte[] a(String str, boolean z) throws IllegalArgumentException {
        return Base64.decode(str, z ? 11 : 2);
    }
}
