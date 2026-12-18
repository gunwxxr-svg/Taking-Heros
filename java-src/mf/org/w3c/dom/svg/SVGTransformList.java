package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGTransformList {
    SVGTransform appendItem(SVGTransform sVGTransform) throws SVGException, DOMException;

    void clear() throws DOMException;

    SVGTransform consolidate();

    SVGTransform createSVGTransformFromMatrix(SVGMatrix sVGMatrix);

    SVGTransform getItem(int i) throws DOMException;

    int getNumberOfItems();

    SVGTransform initialize(SVGTransform sVGTransform) throws SVGException, DOMException;

    SVGTransform insertItemBefore(SVGTransform sVGTransform, int i) throws SVGException, DOMException;

    SVGTransform removeItem(int i) throws DOMException;

    SVGTransform replaceItem(SVGTransform sVGTransform, int i) throws SVGException, DOMException;
}
