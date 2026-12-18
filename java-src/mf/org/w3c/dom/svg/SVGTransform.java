package mf.org.w3c.dom.svg;

/* JADX INFO: loaded from: classes3.dex */
public interface SVGTransform {
    public static final short SVG_TRANSFORM_MATRIX = 1;
    public static final short SVG_TRANSFORM_ROTATE = 4;
    public static final short SVG_TRANSFORM_SCALE = 3;
    public static final short SVG_TRANSFORM_SKEWX = 5;
    public static final short SVG_TRANSFORM_SKEWY = 6;
    public static final short SVG_TRANSFORM_TRANSLATE = 2;
    public static final short SVG_TRANSFORM_UNKNOWN = 0;

    float getAngle();

    SVGMatrix getMatrix();

    short getType();

    void setMatrix(SVGMatrix sVGMatrix);

    void setRotate(float f, float f2, float f3);

    void setScale(float f, float f2);

    void setSkewX(float f);

    void setSkewY(float f);

    void setTranslate(float f, float f2);
}
