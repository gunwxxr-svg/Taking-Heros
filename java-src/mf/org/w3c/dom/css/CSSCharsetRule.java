package mf.org.w3c.dom.css;

import mf.org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public interface CSSCharsetRule extends CSSRule {
    String getEncoding();

    void setEncoding(String str) throws DOMException;
}
