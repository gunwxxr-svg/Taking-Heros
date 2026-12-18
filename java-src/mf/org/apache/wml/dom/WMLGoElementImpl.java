package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLGoElement;

/* JADX INFO: loaded from: classes4.dex */
public class WMLGoElementImpl extends WMLElementImpl implements WMLGoElement {
    private static final long serialVersionUID = -2052250142899797905L;

    public WMLGoElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public void setSendreferer(String newValue) {
        setAttribute("sendreferer", newValue);
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public String getSendreferer() {
        return getAttribute("sendreferer");
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public void setAcceptCharset(String newValue) {
        setAttribute("accept-charset", newValue);
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public String getAcceptCharset() {
        return getAttribute("accept-charset");
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public void setHref(String newValue) {
        setAttribute("href", newValue);
    }

    @Override // mf.org.apache.wml.WMLGoElement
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

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public void setMethod(String newValue) {
        setAttribute("method", newValue);
    }

    @Override // mf.org.apache.wml.WMLGoElement
    public String getMethod() {
        return getAttribute("method");
    }
}
