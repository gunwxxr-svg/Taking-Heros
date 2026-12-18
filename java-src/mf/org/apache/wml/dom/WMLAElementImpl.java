package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLAElement;

/* JADX INFO: loaded from: classes4.dex */
public class WMLAElementImpl extends WMLElementImpl implements WMLAElement {
    private static final long serialVersionUID = 2628169803370301255L;

    public WMLAElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLAElement
    public void setHref(String newValue) {
        setAttribute("href", newValue);
    }

    @Override // mf.org.apache.wml.WMLAElement
    public String getHref() {
        return getAttribute("href");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setClassName(String newValue) {
        setAttribute("class", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getClassName() {
        return getAttribute("class");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public void setXmlLang(String newValue) {
        setAttribute("xml:lang", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public String getXmlLang() {
        return getAttribute("xml:lang");
    }

    @Override // mf.org.apache.wml.WMLAElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLAElement
    public String getTitle() {
        return getAttribute("title");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }
}
