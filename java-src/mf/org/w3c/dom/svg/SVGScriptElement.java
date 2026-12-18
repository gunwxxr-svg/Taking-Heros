package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGScriptElement extends SVGElement, SVGURIReference, SVGExternalResourcesRequired {
    String getType();

    void setType(String str) throws DOMException;
}
