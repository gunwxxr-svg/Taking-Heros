package mf.org.w3c.dom.svg;

/* JADX INFO: loaded from: classes4.dex */
public interface SVGFECompositeElement extends SVGElement, SVGFilterPrimitiveStandardAttributes {
    public static final short SVG_FECOMPOSITE_OPERATOR_ARITHMETIC = 6;
    public static final short SVG_FECOMPOSITE_OPERATOR_ATOP = 4;
    public static final short SVG_FECOMPOSITE_OPERATOR_IN = 2;
    public static final short SVG_FECOMPOSITE_OPERATOR_OUT = 3;
    public static final short SVG_FECOMPOSITE_OPERATOR_OVER = 1;
    public static final short SVG_FECOMPOSITE_OPERATOR_UNKNOWN = 0;
    public static final short SVG_FECOMPOSITE_OPERATOR_XOR = 5;

    SVGAnimatedString getIn1();

    SVGAnimatedString getIn2();

    SVGAnimatedNumber getK1();

    SVGAnimatedNumber getK2();

    SVGAnimatedNumber getK3();

    SVGAnimatedNumber getK4();

    SVGAnimatedEnumeration getOperator();
}
