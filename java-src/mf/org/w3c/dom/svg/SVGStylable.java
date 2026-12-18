package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.css.CSSStyleDeclaration;
import mf.org.w3c.dom.css.CSSValue;

/* JADX INFO: loaded from: classes3.dex */
public interface SVGStylable {
    SVGAnimatedString getClassName();

    CSSValue getPresentationAttribute(String str);

    CSSStyleDeclaration getStyle();
}
