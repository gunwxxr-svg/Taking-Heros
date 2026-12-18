package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes3.dex */
public interface SVGZoomAndPan {
    public static final short SVG_ZOOMANDPAN_DISABLE = 1;
    public static final short SVG_ZOOMANDPAN_MAGNIFY = 2;
    public static final short SVG_ZOOMANDPAN_UNKNOWN = 0;

    short getZoomAndPan();

    void setZoomAndPan(short s) throws DOMException;
}
