package mf.org.apache.html.dom;

import com.applovin.sdk.AppLovinEventTypes;
import mf.org.w3c.dom.html.HTMLMetaElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLMetaElementImpl extends HTMLElementImpl implements HTMLMetaElement {
    private static final long serialVersionUID = -2401961905874264272L;

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public String getContent() {
        return getAttribute(AppLovinEventTypes.USER_VIEWED_CONTENT);
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public void setContent(String content) {
        setAttribute(AppLovinEventTypes.USER_VIEWED_CONTENT, content);
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public String getHttpEquiv() {
        return getAttribute("http-equiv");
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public void setHttpEquiv(String httpEquiv) {
        setAttribute("http-equiv", httpEquiv);
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public String getScheme() {
        return getAttribute("scheme");
    }

    @Override // mf.org.w3c.dom.html.HTMLMetaElement
    public void setScheme(String scheme) {
        setAttribute("scheme", scheme);
    }

    public HTMLMetaElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
