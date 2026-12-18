package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGAnimatedString {
    String getAnimVal();

    String getBaseVal();

    void setBaseVal(String str) throws DOMException;
}
