package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public interface SVGStringList {
    String appendItem(String str) throws SVGException, DOMException;

    void clear() throws DOMException;

    String getItem(int i) throws DOMException;

    int getNumberOfItems();

    String initialize(String str) throws SVGException, DOMException;

    String insertItemBefore(String str, int i) throws SVGException, DOMException;

    String removeItem(int i) throws DOMException;

    String replaceItem(String str, int i) throws SVGException, DOMException;
}
