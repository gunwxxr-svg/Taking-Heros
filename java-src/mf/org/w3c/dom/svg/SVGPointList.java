package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes4.dex */
public interface SVGPointList {
    SVGPoint appendItem(SVGPoint sVGPoint) throws SVGException, DOMException;

    void clear() throws DOMException;

    SVGPoint getItem(int i) throws DOMException;

    int getNumberOfItems();

    SVGPoint initialize(SVGPoint sVGPoint) throws SVGException, DOMException;

    SVGPoint insertItemBefore(SVGPoint sVGPoint, int i) throws SVGException, DOMException;

    SVGPoint removeItem(int i) throws DOMException;

    SVGPoint replaceItem(SVGPoint sVGPoint, int i) throws SVGException, DOMException;
}
