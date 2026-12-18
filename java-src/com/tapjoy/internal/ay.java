package com.tapjoy.internal;

import java.util.AbstractQueue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ay extends AbstractQueue implements bc {
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator() { // from class: com.tapjoy.internal.ay.1
            private int b = 0;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.b < ay.this.size();
            }

            @Override // java.util.Iterator
            public final Object next() {
                ay ayVar = ay.this;
                int i = this.b;
                this.b = i + 1;
                return ayVar.a(i);
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (this.b == 1) {
                    ay.this.b(1);
                    this.b = 0;
                    return;
                }
                throw new UnsupportedOperationException("For the first element only");
            }
        };
    }
}
