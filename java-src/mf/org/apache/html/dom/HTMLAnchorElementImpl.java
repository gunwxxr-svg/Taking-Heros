package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLAnchorElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLAnchorElementImpl extends HTMLElementImpl implements HTMLAnchorElement {
    private static final long serialVersionUID = -140558580924061847L;

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getAccessKey() {
        String accessKey = getAttribute("accesskey");
        if (accessKey != null && accessKey.length() > 1) {
            return accessKey.substring(0, 1);
        }
        return accessKey;
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setAccessKey(String accessKey) {
        if (accessKey != null && accessKey.length() > 1) {
            accessKey = accessKey.substring(0, 1);
        }
        setAttribute("accesskey", accessKey);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getCharset() {
        return getAttribute("charset");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setCharset(String charset) {
        setAttribute("charset", charset);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getCoords() {
        return getAttribute("coords");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setCoords(String coords) {
        setAttribute("coords", coords);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getHref() {
        return getAttribute("href");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setHref(String href) {
        setAttribute("href", href);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getHreflang() {
        return getAttribute("hreflang");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setHreflang(String hreflang) {
        setAttribute("hreflang", hreflang);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getRel() {
        return getAttribute("rel");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setRel(String rel) {
        setAttribute("rel", rel);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getRev() {
        return getAttribute("rev");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setRev(String rev) {
        setAttribute("rev", rev);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getShape() {
        return capitalize(getAttribute("shape"));
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setShape(String shape) {
        setAttribute("shape", shape);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public int getTabIndex() {
        return getInteger(getAttribute("tabindex"));
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getTarget() {
        return getAttribute("target");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setTarget(String target) {
        setAttribute("target", target);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void blur() {
    }

    @Override // mf.org.w3c.dom.html.HTMLAnchorElement
    public void focus() {
    }

    public HTMLAnchorElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
