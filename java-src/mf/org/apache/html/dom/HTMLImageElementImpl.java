package mf.org.apache.html.dom;

import com.my.target.bg;
import mf.org.w3c.dom.html.HTMLImageElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLImageElementImpl extends HTMLElementImpl implements HTMLImageElement {
    private static final long serialVersionUID = 1424360710977241315L;

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getLowSrc() {
        return getAttribute("lowsrc");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setLowSrc(String lowSrc) {
        setAttribute("lowsrc", lowSrc);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getSrc() {
        return getAttribute(bg.a.fs);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setSrc(String src) {
        setAttribute(bg.a.fs, src);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getAlt() {
        return getAttribute("alt");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setAlt(String alt) {
        setAttribute("alt", alt);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getBorder() {
        return getAttribute("border");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setBorder(String border) {
        setAttribute("border", border);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getHeight() {
        return getAttribute("height");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setHeight(String height) {
        setAttribute("height", height);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getHspace() {
        return getAttribute("hspace");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setHspace(String hspace) {
        setAttribute("hspace", hspace);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public boolean getIsMap() {
        return getBinary("ismap");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setIsMap(boolean isMap) {
        setAttribute("ismap", isMap);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getLongDesc() {
        return getAttribute("longdesc");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setLongDesc(String longDesc) {
        setAttribute("longdesc", longDesc);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getUseMap() {
        return getAttribute("useMap");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setUseMap(String useMap) {
        setAttribute("useMap", useMap);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getVspace() {
        return getAttribute("vspace");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setVspace(String vspace) {
        setAttribute("vspace", vspace);
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLImageElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLImageElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
