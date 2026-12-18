package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLOptionElement;

/* JADX INFO: loaded from: classes.dex */
public class WMLOptionElementImpl extends WMLElementImpl implements WMLOptionElement {
    private static final long serialVersionUID = -3432299264888771937L;

    public WMLOptionElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLOptionElement
    public void setValue(String newValue) {
        setAttribute("value", newValue);
    }

    @Override // mf.org.apache.wml.WMLOptionElement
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

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public void setXmlLang(String newValue) {
        setAttribute("xml:lang", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public String getXmlLang() {
        return getAttribute("xml:lang");
    }

    @Override // mf.org.apache.wml.WMLOptionElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLOptionElement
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

    @Override // mf.org.apache.wml.WMLOptionElement
    public void setOnPick(String newValue) {
        setAttribute("onpick", newValue);
    }

    @Override // mf.org.apache.wml.WMLOptionElement
    public String getOnPick() {
        return getAttribute("onpick");
    }
}
