package mf.org.apache.xerces.xs.datatypes;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface ObjectList extends List {
    @Override // java.util.Collection, java.util.List, mf.org.apache.xerces.xs.datatypes.ObjectList
    boolean contains(Object obj);

    int getLength();

    Object item(int i);
}
