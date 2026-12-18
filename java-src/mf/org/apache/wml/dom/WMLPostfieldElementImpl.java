package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLPostfieldElement;

/* JADX INFO: loaded from: classes2.dex */
public class WMLPostfieldElementImpl extends WMLElementImpl implements WMLPostfieldElement {
    private static final long serialVersionUID = -1169432003991642980L;

    public WMLPostfieldElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLPostfieldElement
    public void setValue(String newValue) {
        setAttribute("value", newValue);
    }

    @Override // mf.org.apache.wml.WMLPostfieldElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setClassName(String newValue) {
        setAttribute("class", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getClassName() {
        return getAttribute("class");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLPostfieldElement
    public void setName(String newValue) {
        setAttribute("name", newValue);
    }

    @Override // mf.org.apache.wml.WMLPostfieldElement
    public String getName() {
        return getAttribute("name");
    }
}
