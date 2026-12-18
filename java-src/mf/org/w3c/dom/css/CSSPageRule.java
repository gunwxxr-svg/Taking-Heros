package mf.org.w3c.dom.css;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes2.dex */
public interface CSSPageRule extends CSSRule {
    String getSelectorText();

    CSSStyleDeclaration getStyle();

    void setSelectorText(String str) throws DOMException;
}
