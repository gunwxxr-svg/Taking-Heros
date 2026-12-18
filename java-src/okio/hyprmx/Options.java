package okio.hyprmx;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] a;

    private Options(ByteString[] byteStrings) {
        this.a = byteStrings;
    }

    public static Options of(ByteString... byteStrings) {
        return new Options((ByteString[]) byteStrings.clone());
    }

    @Override // java.util.AbstractList, java.util.List
    public final ByteString get(int i) {
        return this.a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}
