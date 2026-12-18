package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes3.dex */
public interface SVGPathSegLinetoRel extends SVGPathSeg {
    float getX();

    float getY();

    void setX(float f) throws DOMException;

    void setY(float f) throws DOMException;
}
