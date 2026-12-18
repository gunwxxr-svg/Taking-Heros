package mf.org.apache.wml.dom;

import com.applovin.sdk.AppLovinEventTypes;
import mf.org.apache.wml.WMLMetaElement;

/* JADX INFO: loaded from: classes3.dex */
public class WMLMetaElementImpl extends WMLElementImpl implements WMLMetaElement {
    private static final long serialVersionUID = -2791663042188681846L;

    public WMLMetaElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public void setForua(boolean newValue) {
        setAttribute("forua", newValue);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public boolean getForua() {
        return getAttribute("forua", false);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public void setScheme(String newValue) {
        setAttribute("scheme", newValue);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public String getScheme() {
        return getAttribute("scheme");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setClassName(String newValue) {
        setAttribute("class", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getClassName() {
        return getAttribute("class");
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public void setHttpEquiv(String newValue) {
        setAttribute("http-equiv", newValue);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public String getHttpEquiv() {
        return getAttribute("http-equiv");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public void setContent(String newValue) {
        setAttribute(AppLovinEventTypes.USER_VIEWED_CONTENT, newValue);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public String getContent() {
        return getAttribute(AppLovinEventTypes.USER_VIEWED_CONTENT);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public void setName(String newValue) {
        setAttribute("name", newValue);
    }

    @Override // mf.org.apache.wml.WMLMetaElement
    public String getName() {
        return getAttribute("name");
    }
}
