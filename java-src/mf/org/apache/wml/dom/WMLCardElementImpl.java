package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLCardElement;

/* JADX INFO: loaded from: classes.dex */
public class WMLCardElementImpl extends WMLElementImpl implements WMLCardElement {
    private static final long serialVersionUID = -3571126568344328924L;

    public WMLCardElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public void setOnTimer(String newValue) {
        setAttribute("ontimer", newValue);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public String getOnTimer() {
        return getAttribute("ontimer");
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public void setOrdered(boolean newValue) {
        setAttribute("ordered", newValue);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public boolean getOrdered() {
        return getAttribute("ordered", true);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public void setOnEnterBackward(String newValue) {
        setAttribute("onenterbackward", newValue);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public String getOnEnterBackward() {
        return getAttribute("onenterbackward");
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

    @Override // mf.org.apache.wml.WMLCardElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public String getTitle() {
        return getAttribute("title");
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public void setNewContext(boolean newValue) {
        setAttribute("newcontext", newValue);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public boolean getNewContext() {
        return getAttribute("newcontext", false);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public void setOnEnterForward(String newValue) {
        setAttribute("onenterforward", newValue);
    }

    @Override // mf.org.apache.wml.WMLCardElement
    public String getOnEnterForward() {
        return getAttribute("onenterforward");
    }
}
