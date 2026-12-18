package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
class iq implements io {
    private ka a;
    private byte[] b;
    private final int c;

    public iq(int i) {
        this.c = i;
        a();
    }

    @Override // com.google.obf.io
    public void a() {
        this.b = new byte[this.c];
        this.a = ka.a(this.b);
    }

    @Override // com.google.obf.io
    public void a(int i, long j) throws IOException {
        this.a.a(i, j);
    }

    @Override // com.google.obf.io
    public void a(int i, String str) throws IOException {
        this.a.a(i, str);
    }

    @Override // com.google.obf.io
    public byte[] b() throws IOException {
        int iA = this.a.a();
        if (iA < 0) {
            throw new IOException();
        }
        if (iA == 0) {
            return this.b;
        }
        byte[] bArr = new byte[this.b.length - iA];
        System.arraycopy(this.b, 0, bArr, 0, bArr.length);
        return bArr;
    }
}
