package mf.org.apache.xerces.xs;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface StringList extends List {
    boolean contains(String str);

    int getLength();

    String item(int i);
}
