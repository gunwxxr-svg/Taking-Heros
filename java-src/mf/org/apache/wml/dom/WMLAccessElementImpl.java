package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLAccessElement;

/* JADX INFO: loaded from: classes4.dex */
public class WMLAccessElementImpl extends WMLElementImpl implements WMLAccessElement {
    private static final long serialVersionUID = -235627181817012806L;

    public WMLAccessElementImpl(WMLDocumentImpl owner, String tagName) {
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

    @Override // mf.org.apache.wml.WMLAccessElement
    public void setDomain(String newValue) {
        setAttribute("domain", newValue);
    }

    @Override // mf.org.apache.wml.WMLAccessElement
    public String getDomain() {
        return getAttribute("domain");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLAccessElement
    public void setPath(String newValue) {
        setAttribute("path", newValue);
    }

    @Override // mf.org.apache.wml.WMLAccessElement
    public String getPath() {
        return getAttribute("path");
    }
}
