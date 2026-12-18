package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLTemplateElement;

/* JADX INFO: loaded from: classes3.dex */
public class WMLTemplateElementImpl extends WMLElementImpl implements WMLTemplateElement {
    private static final long serialVersionUID = 4231732841621131049L;

    public WMLTemplateElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLTemplateElement
    public void setOnTimer(String newValue) {
        setAttribute("ontimer", newValue);
    }

    @Override // mf.org.apache.wml.WMLTemplateElement
    public String getOnTimer() {
        return getAttribute("ontimer");
    }

    @Override // mf.org.apache.wml.WMLTemplateElement
    public void setOnEnterBackward(String newValue) {
        setAttribute("onenterbackward", newValue);
    }

    @Override // mf.org.apache.wml.WMLTemplateElement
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

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLTemplateElement
    public void setOnEnterForward(String newValue) {
        setAttribute("onenterforward", newValue);
    }

    @Override // mf.org.apache.wml.WMLTemplateElement
    public String getOnEnterForward() {
        return getAttribute("onenterforward");
    }
}
