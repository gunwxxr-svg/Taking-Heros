package com.google.obf;

import android.util.Log;
import android.util.Pair;
import java.util.UUID;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class bi {
    public static UUID a(byte[] bArr) {
        Pair<UUID, byte[]> pairB = b(bArr);
        if (pairB == null) {
            return null;
        }
        return (UUID) pairB.first;
    }

    private static Pair<UUID, byte[]> b(byte[] bArr) {
        dw dwVar = new dw(bArr);
        if (dwVar.c() < 32) {
            return null;
        }
        dwVar.c(0);
        if (dwVar.m() != dwVar.b() + 4 || dwVar.m() != bc.U) {
            return null;
        }
        int iA = bc.a(dwVar.m());
        if (iA > 1) {
            Log.w("PsshAtomUtil", new StringBuilder(37).append("Unsupported pssh version: ").append(iA).toString());
            return null;
        }
        UUID uuid = new UUID(dwVar.o(), dwVar.o());
        if (iA == 1) {
            dwVar.d(dwVar.s() * 16);
        }
        int iS = dwVar.s();
        if (iS != dwVar.b()) {
            return null;
        }
        byte[] bArr2 = new byte[iS];
        dwVar.a(bArr2, 0, iS);
        return Pair.create(uuid, bArr2);
    }
}
