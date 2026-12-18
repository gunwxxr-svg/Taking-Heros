package mf.org.apache.html.dom;

import com.my.target.bg;
import mf.org.w3c.dom.html.HTMLFrameElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLFrameElementImpl extends HTMLElementImpl implements HTMLFrameElement {
    private static final long serialVersionUID = 635237057173695984L;

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getFrameBorder() {
        return getAttribute("frameborder");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setFrameBorder(String frameBorder) {
        setAttribute("frameborder", frameBorder);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getLongDesc() {
        return getAttribute("longdesc");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setLongDesc(String longDesc) {
        setAttribute("longdesc", longDesc);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getMarginHeight() {
        return getAttribute("marginheight");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setMarginHeight(String marginHeight) {
        setAttribute("marginheight", marginHeight);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getMarginWidth() {
        return getAttribute("marginwidth");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setMarginWidth(String marginWidth) {
        setAttribute("marginwidth", marginWidth);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public boolean getNoResize() {
        return getBinary("noresize");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setNoResize(boolean noResize) {
        setAttribute("noresize", noResize);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getScrolling() {
        return capitalize(getAttribute("scrolling"));
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setScrolling(String scrolling) {
        setAttribute("scrolling", scrolling);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public String getSrc() {
        return getAttribute(bg.a.fs);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameElement
    public void setSrc(String src) {
        setAttribute(bg.a.fs, src);
    }

    public HTMLFrameElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
