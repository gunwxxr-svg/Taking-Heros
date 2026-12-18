package com.google.obf;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class co {
    public static cn a(ak akVar) throws InterruptedException, IOException {
        dl.a(akVar);
        dw dwVar = new dw(16);
        if (a.a(akVar, dwVar).a != ea.c("RIFF")) {
            return null;
        }
        akVar.c(dwVar.a, 0, 4);
        dwVar.c(0);
        int iM = dwVar.m();
        if (iM != ea.c("WAVE")) {
            Log.e("WavHeaderReader", new StringBuilder(36).append("Unsupported RIFF format: ").append(iM).toString());
            return null;
        }
        a aVarA = a.a(akVar, dwVar);
        while (aVarA.a != ea.c("fmt ")) {
            akVar.c((int) aVarA.b);
            aVarA = a.a(akVar, dwVar);
        }
        dl.b(aVarA.b >= 16);
        akVar.c(dwVar.a, 0, 16);
        dwVar.c(0);
        int iH = dwVar.h();
        int iH2 = dwVar.h();
        int iT = dwVar.t();
        int iT2 = dwVar.t();
        int iH3 = dwVar.h();
        int iH4 = dwVar.h();
        int i = (iH2 * iH4) / 8;
        if (iH3 != i) {
            throw new s(new StringBuilder(55).append("Expected block alignment: ").append(i).append("; got: ").append(iH3).toString());
        }
        int iA = ea.a(iH4);
        if (iA == 0) {
            Log.e("WavHeaderReader", new StringBuilder(38).append("Unsupported WAV bit depth: ").append(iH4).toString());
            return null;
        }
        if (iH == 1 || iH == 65534) {
            akVar.c(((int) aVarA.b) - 16);
            return new cn(iH2, iT, iT2, iH3, iH4, iA);
        }
        Log.e("WavHeaderReader", new StringBuilder(40).append("Unsupported WAV format type: ").append(iH).toString());
        return null;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {
        public final int a;
        public final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static a a(ak akVar, dw dwVar) throws InterruptedException, IOException {
            akVar.c(dwVar.a, 0, 8);
            dwVar.c(0);
            return new a(dwVar.m(), dwVar.l());
        }
    }

    public static void a(ak akVar, cn cnVar) throws InterruptedException, IOException {
        dl.a(akVar);
        dl.a(cnVar);
        akVar.a();
        dw dwVar = new dw(8);
        a aVarA = a.a(akVar, dwVar);
        while (aVarA.a != ea.c("data")) {
            Log.w("WavHeaderReader", new StringBuilder(39).append("Ignoring unknown WAV chunk: ").append(aVarA.a).toString());
            long j = 8 + aVarA.b;
            if (aVarA.a == ea.c("RIFF")) {
                j = 12;
            }
            if (j > 2147483647L) {
                throw new s(new StringBuilder(51).append("Chunk is too large (~2GB+) to skip; id: ").append(aVarA.a).toString());
            }
            akVar.b((int) j);
            aVarA = a.a(akVar, dwVar);
        }
        akVar.b(8);
        cnVar.a(akVar.c(), aVarA.b);
    }
}
