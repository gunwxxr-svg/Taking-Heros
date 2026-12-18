package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLLinkElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLLinkElementImpl extends HTMLElementImpl implements HTMLLinkElement {
    private static final long serialVersionUID = 874345520063418879L;

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getCharset() {
        return getAttribute("charset");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setCharset(String charset) {
        setAttribute("charset", charset);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getHref() {
        return getAttribute("href");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setHref(String href) {
        setAttribute("href", href);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getHreflang() {
        return getAttribute("hreflang");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setHreflang(String hreflang) {
        setAttribute("hreflang", hreflang);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getMedia() {
        return getAttribute("media");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setMedia(String media) {
        setAttribute("media", media);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getRel() {
        return getAttribute("rel");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setRel(String rel) {
        setAttribute("rel", rel);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getRev() {
        return getAttribute("rev");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setRev(String rev) {
        setAttribute("rev", rev);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getTarget() {
        return getAttribute("target");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setTarget(String target) {
        setAttribute("target", target);
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLLinkElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    public HTMLLinkElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
