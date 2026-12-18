package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGRect {
    float getHeight();

    float getWidth();

    float getX();

    float getY();

    void setHeight(float f) throws DOMException;

    void setWidth(float f) throws DOMException;

    void setX(float f) throws DOMException;

    void setY(float f) throws DOMException;
}
