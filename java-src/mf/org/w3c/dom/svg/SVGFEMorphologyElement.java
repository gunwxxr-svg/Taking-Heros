package mf.org.w3c.dom.svg;

/* JADX INFO: loaded from: classes4.dex */
public interface SVGFEMorphologyElement extends SVGElement, SVGFilterPrimitiveStandardAttributes {
    public static final short SVG_MORPHOLOGY_OPERATOR_DILATE = 2;
    public static final short SVG_MORPHOLOGY_OPERATOR_ERODE = 1;
    public static final short SVG_MORPHOLOGY_OPERATOR_UNKNOWN = 0;

    SVGAnimatedString getIn1();

    SVGAnimatedEnumeration getOperator();

    SVGAnimatedNumber getRadiusX();

    SVGAnimatedNumber getRadiusY();
}
