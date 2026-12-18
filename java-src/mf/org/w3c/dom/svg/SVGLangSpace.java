package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes4.dex */
public interface SVGLangSpace {
    String getXMLlang();

    String getXMLspace();

    void setXMLlang(String str) throws DOMException;

    void setXMLspace(String str) throws DOMException;
}
