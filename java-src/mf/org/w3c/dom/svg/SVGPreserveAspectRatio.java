package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes4.dex */
public interface SVGPreserveAspectRatio {
    public static final short SVG_MEETORSLICE_MEET = 1;
    public static final short SVG_MEETORSLICE_SLICE = 2;
    public static final short SVG_MEETORSLICE_UNKNOWN = 0;
    public static final short SVG_PRESERVEASPECTRATIO_NONE = 1;
    public static final short SVG_PRESERVEASPECTRATIO_UNKNOWN = 0;
    public static final short SVG_PRESERVEASPECTRATIO_XMAXYMAX = 10;
    public static final short SVG_PRESERVEASPECTRATIO_XMAXYMID = 7;
    public static final short SVG_PRESERVEASPECTRATIO_XMAXYMIN = 4;
    public static final short SVG_PRESERVEASPECTRATIO_XMIDYMAX = 9;
    public static final short SVG_PRESERVEASPECTRATIO_XMIDYMID = 6;
    public static final short SVG_PRESERVEASPECTRATIO_XMIDYMIN = 3;
    public static final short SVG_PRESERVEASPECTRATIO_XMINYMAX = 8;
    public static final short SVG_PRESERVEASPECTRATIO_XMINYMID = 5;
    public static final short SVG_PRESERVEASPECTRATIO_XMINYMIN = 2;

    short getAlign();

    short getMeetOrSlice();

    void setAlign(short s) throws DOMException;

    void setMeetOrSlice(short s) throws DOMException;
}
