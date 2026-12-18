package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLFieldsetElement;

/* JADX INFO: loaded from: classes.dex */
public class WMLFieldsetElementImpl extends WMLElementImpl implements WMLFieldsetElement {
    private static final long serialVersionUID = 6941811812235840705L;

    public WMLFieldsetElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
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

    @Override // mf.org.apache.wml.WMLFieldsetElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLFieldsetElement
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
