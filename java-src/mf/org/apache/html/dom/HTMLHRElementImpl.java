package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLHRElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLHRElementImpl extends HTMLElementImpl implements HTMLHRElement {
    private static final long serialVersionUID = -4210053417678939270L;

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public boolean getNoShade() {
        return getBinary("noshade");
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public void setNoShade(boolean noShade) {
        setAttribute("noshade", noShade);
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public String getSize() {
        return getAttribute("size");
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public void setSize(String size) {
        setAttribute("size", size);
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLHRElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLHRElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
