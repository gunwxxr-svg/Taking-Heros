package mf.org.w3c.dom.svg;

/* JADX INFO: loaded from: classes5.dex */
public interface SVGComponentTransferFunctionElement extends SVGElement {
    public static final short SVG_FECOMPONENTTRANSFER_TYPE_DISCRETE = 3;
    public static final short SVG_FECOMPONENTTRANSFER_TYPE_GAMMA = 5;
    public static final short SVG_FECOMPONENTTRANSFER_TYPE_IDENTITY = 1;
    public static final short SVG_FECOMPONENTTRANSFER_TYPE_LINEAR = 4;
    public static final short SVG_FECOMPONENTTRANSFER_TYPE_TABLE = 2;
    public static final short SVG_FECOMPONENTTRANSFER_TYPE_UNKNOWN = 0;

    SVGAnimatedNumber getAmplitude();

    SVGAnimatedNumber getExponent();

    SVGAnimatedNumber getIntercept();

    SVGAnimatedNumber getOffset();

    SVGAnimatedNumber getSlope();

    SVGAnimatedNumberList getTableValues();

    SVGAnimatedEnumeration getType();
}
