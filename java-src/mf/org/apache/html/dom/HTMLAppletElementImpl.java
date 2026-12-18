package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLAppletElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLAppletElementImpl extends HTMLElementImpl implements HTMLAppletElement {
    private static final long serialVersionUID = 8375794094117740967L;

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getAlign() {
        return getAttribute("align");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getAlt() {
        return getAttribute("alt");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setAlt(String alt) {
        setAttribute("alt", alt);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getArchive() {
        return getAttribute("archive");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setArchive(String archive) {
        setAttribute("archive", archive);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getCode() {
        return getAttribute("code");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setCode(String code) {
        setAttribute("code", code);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getCodeBase() {
        return getAttribute("codebase");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setCodeBase(String codeBase) {
        setAttribute("codebase", codeBase);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getHeight() {
        return getAttribute("height");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setHeight(String height) {
        setAttribute("height", height);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getHspace() {
        return getAttribute("height");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setHspace(String height) {
        setAttribute("height", height);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getObject() {
        return getAttribute("object");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setObject(String object) {
        setAttribute("object", object);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getVspace() {
        return getAttribute("vspace");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setVspace(String vspace) {
        setAttribute("vspace", vspace);
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLAppletElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLAppletElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
