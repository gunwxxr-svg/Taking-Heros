package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGAnimatedNumber {
    float getAnimVal();

    float getBaseVal();

    void setBaseVal(float f) throws DOMException;
}
