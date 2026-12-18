package mf.org.apache.wml.dom;

import com.my.target.bg;
import mf.org.apache.wml.WMLImgElement;

/* JADX INFO: loaded from: classes.dex */
public class WMLImgElementImpl extends WMLElementImpl implements WMLImgElement {
    private static final long serialVersionUID = -500092034867051550L;

    public WMLImgElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setWidth(String newValue) {
        setAttribute("width", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getWidth() {
        return getAttribute("width");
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

    @Override // mf.org.apache.wml.WMLImgElement
    public void setLocalSrc(String newValue) {
        setAttribute("localsrc", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getLocalSrc() {
        return getAttribute("localsrc");
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setHeight(String newValue) {
        setAttribute("height", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getHeight() {
        return getAttribute("height");
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setAlign(String newValue) {
        setAttribute("align", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getAlign() {
        return getAttribute("align");
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setVspace(String newValue) {
        setAttribute("vspace", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getVspace() {
        return getAttribute("vspace");
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setAlt(String newValue) {
        setAttribute("alt", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getAlt() {
        return getAttribute("alt");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setHspace(String newValue) {
        setAttribute("hspace", newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getHspace() {
        return getAttribute("hspace");
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public void setSrc(String newValue) {
        setAttribute(bg.a.fs, newValue);
    }

    @Override // mf.org.apache.wml.WMLImgElement
    public String getSrc() {
        return getAttribute(bg.a.fs);
    }
}
