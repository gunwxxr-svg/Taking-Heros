package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLAreaElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLAreaElementImpl extends HTMLElementImpl implements HTMLAreaElement {
    private static final long serialVersionUID = 7164004431531608995L;

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public String getAccessKey() {
        String accessKey = getAttribute("accesskey");
        if (accessKey != null && accessKey.length() > 1) {
            return accessKey.substring(0, 1);
        }
        return accessKey;
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setAccessKey(String accessKey) {
        if (accessKey != null && accessKey.length() > 1) {
            accessKey = accessKey.substring(0, 1);
        }
        setAttribute("accesskey", accessKey);
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public String getAlt() {
        return getAttribute("alt");
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setAlt(String alt) {
        setAttribute("alt", alt);
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public String getCoords() {
        return getAttribute("coords");
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setCoords(String coords) {
        setAttribute("coords", coords);
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public String getHref() {
        return getAttribute("href");
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setHref(String href) {
        setAttribute("href", href);
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public boolean getNoHref() {
        return getBinary("nohref");
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setNoHref(boolean noHref) {
        setAttribute("nohref", noHref);
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public String getShape() {
        return capitalize(getAttribute("shape"));
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setShape(String shape) {
        setAttribute("shape", shape);
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public int getTabIndex() {
        return getInteger(getAttribute("tabindex"));
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public String getTarget() {
        return getAttribute("target");
    }

    @Override // mf.org.w3c.dom.html.HTMLAreaElement
    public void setTarget(String target) {
        setAttribute("target", target);
    }

    public HTMLAreaElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
