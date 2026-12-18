package mf.org.apache.xerces.xs;

import java.util.List;
import mf.org.w3c.dom.ls.LSInput;

/* JADX INFO: loaded from: classes4.dex */
public interface LSInputList extends List {
    int getLength();

    LSInput item(int i);
}
