package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLOneventElement;

/* JADX INFO: loaded from: classes3.dex */
public class WMLOneventElementImpl extends WMLElementImpl implements WMLOneventElement {
    private static final long serialVersionUID = -4279215241146570871L;

    public WMLOneventElementImpl(WMLDocumentImpl owner, String tagName) {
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

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLOneventElement
    public void setType(String newValue) {
        setAttribute("type", newValue);
    }

    @Override // mf.org.apache.wml.WMLOneventElement
    public String getType() {
        return getAttribute("type");
    }
}
