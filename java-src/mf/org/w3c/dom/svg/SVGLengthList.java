package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes4.dex */
public interface SVGLengthList {
    SVGLength appendItem(SVGLength sVGLength) throws SVGException, DOMException;

    void clear() throws DOMException;

    SVGLength getItem(int i) throws DOMException;

    int getNumberOfItems();

    SVGLength initialize(SVGLength sVGLength) throws SVGException, DOMException;

    SVGLength insertItemBefore(SVGLength sVGLength, int i) throws SVGException, DOMException;

    SVGLength removeItem(int i) throws DOMException;

    SVGLength replaceItem(SVGLength sVGLength, int i) throws SVGException, DOMException;
}
