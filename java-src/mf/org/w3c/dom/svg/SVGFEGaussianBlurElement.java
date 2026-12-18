package mf.org.w3c.dom.svg;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGFEGaussianBlurElement extends SVGElement, SVGFilterPrimitiveStandardAttributes {
    SVGAnimatedString getIn1();

    SVGAnimatedNumber getStdDeviationX();

    SVGAnimatedNumber getStdDeviationY();

    void setStdDeviation(float f, float f2);
}
