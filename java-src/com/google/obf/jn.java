package com.google.obf;

import java.util.Iterator;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class jn {
    public static boolean a(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !iy.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }
}
