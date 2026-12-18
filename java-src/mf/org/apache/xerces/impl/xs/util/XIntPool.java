package mf.org.apache.xerces.impl.xs.util;

/* JADX INFO: loaded from: classes5.dex */
public final class XIntPool {
    private static final short POOL_SIZE = 10;
    private static final XInt[] fXIntPool = new XInt[10];

    static {
        for (int i = 0; i < 10; i++) {
            fXIntPool[i] = new XInt(i);
        }
    }

    public final XInt getXInt(int value) {
        return (value < 0 || value >= fXIntPool.length) ? new XInt(value) : fXIntPool[value];
    }
}
