package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
final class gw extends ht.a {
    private final String TXXX;

    gw(String str) {
        if (str == null) {
            throw new NullPointerException("Null TXXX");
        }
        this.TXXX = str;
    }

    @Override // com.google.obf.ht.a
    String TXXX() {
        return this.TXXX;
    }

    public String toString() {
        String str = this.TXXX;
        return new StringBuilder(String.valueOf(str).length() + 28).append("TimedMetadataWithKeys{TXXX=").append(str).append("}").toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ht.a) {
            return this.TXXX.equals(((ht.a) obj).TXXX());
        }
        return false;
    }

    public int hashCode() {
        return 1000003 ^ this.TXXX.hashCode();
    }
}
