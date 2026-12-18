package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLBigElement;

/* JADX INFO: loaded from: classes2.dex */
public class WMLBigElementImpl extends WMLElementImpl implements WMLBigElement {
    private static final long serialVersionUID = -8826061369691668904L;

    public WMLBigElementImpl(WMLDocumentImpl owner, String tagName) {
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

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }
}
