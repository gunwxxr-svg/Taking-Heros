package mf.org.w3c.dom.svg;

/* JADX INFO: loaded from: classes3.dex */
public interface SVGTextPathElement extends SVGTextContentElement, SVGURIReference {
    public static final short TEXTPATH_METHODTYPE_ALIGN = 1;
    public static final short TEXTPATH_METHODTYPE_STRETCH = 2;
    public static final short TEXTPATH_METHODTYPE_UNKNOWN = 0;
    public static final short TEXTPATH_SPACINGTYPE_AUTO = 1;
    public static final short TEXTPATH_SPACINGTYPE_EXACT = 2;
    public static final short TEXTPATH_SPACINGTYPE_UNKNOWN = 0;

    SVGAnimatedEnumeration getMethod();

    SVGAnimatedEnumeration getSpacing();

    SVGAnimatedLength getStartOffset();
}
