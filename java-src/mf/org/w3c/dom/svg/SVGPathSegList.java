package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGPathSegList {
    SVGPathSeg appendItem(SVGPathSeg sVGPathSeg) throws SVGException, DOMException;

    void clear() throws DOMException;

    SVGPathSeg getItem(int i) throws DOMException;

    int getNumberOfItems();

    SVGPathSeg initialize(SVGPathSeg sVGPathSeg) throws SVGException, DOMException;

    SVGPathSeg insertItemBefore(SVGPathSeg sVGPathSeg, int i) throws SVGException, DOMException;

    SVGPathSeg removeItem(int i) throws DOMException;

    SVGPathSeg replaceItem(SVGPathSeg sVGPathSeg, int i) throws SVGException, DOMException;
}
