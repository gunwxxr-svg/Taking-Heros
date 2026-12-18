package mf.org.apache.html.dom;

import com.my.target.bg;
import mf.org.w3c.dom.html.HTMLIFrameElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLIFrameElementImpl extends HTMLElementImpl implements HTMLIFrameElement {
    private static final long serialVersionUID = 2393622754706230429L;

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getFrameBorder() {
        return getAttribute("frameborder");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setFrameBorder(String frameBorder) {
        setAttribute("frameborder", frameBorder);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getHeight() {
        return getAttribute("height");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setHeight(String height) {
        setAttribute("height", height);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getLongDesc() {
        return getAttribute("longdesc");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setLongDesc(String longDesc) {
        setAttribute("longdesc", longDesc);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getMarginHeight() {
        return getAttribute("marginheight");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setMarginHeight(String marginHeight) {
        setAttribute("marginheight", marginHeight);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getMarginWidth() {
        return getAttribute("marginwidth");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setMarginWidth(String marginWidth) {
        setAttribute("marginwidth", marginWidth);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getScrolling() {
        return capitalize(getAttribute("scrolling"));
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setScrolling(String scrolling) {
        setAttribute("scrolling", scrolling);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getSrc() {
        return getAttribute(bg.a.fs);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setSrc(String src) {
        setAttribute(bg.a.fs, src);
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLIFrameElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLIFrameElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
