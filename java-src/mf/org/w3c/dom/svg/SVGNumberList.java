package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes3.dex */
public interface SVGNumberList {
    SVGNumber appendItem(SVGNumber sVGNumber) throws SVGException, DOMException;

    void clear() throws DOMException;

    SVGNumber getItem(int i) throws DOMException;

    int getNumberOfItems();

    SVGNumber initialize(SVGNumber sVGNumber) throws SVGException, DOMException;

    SVGNumber insertItemBefore(SVGNumber sVGNumber, int i) throws SVGException, DOMException;

    SVGNumber removeItem(int i) throws DOMException;

    SVGNumber replaceItem(SVGNumber sVGNumber, int i) throws SVGException, DOMException;
}
