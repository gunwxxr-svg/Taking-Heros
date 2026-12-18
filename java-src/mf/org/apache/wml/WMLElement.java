package mf.org.apache.wml;

import mf.org.w3c.dom.Element;

/* JADX INFO: loaded from: classes2.dex */
public interface WMLElement extends Element {
    String getClassName();

    String getId();

    void setClassName(String str);

    void setId(String str);
}
